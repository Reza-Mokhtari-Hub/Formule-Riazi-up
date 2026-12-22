package com.r.m.f.r

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.r.m.f.r.core.practice.AdaptiveDifficultyEngine
import com.r.m.f.r.core.practice.AdaptiveDifficultyState
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.DifficultyMode
import com.r.m.f.r.core.practice.FingerprintHasher
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.InMemoryPracticeHistoryBackend
import com.r.m.f.r.core.practice.ModulePracticeStats
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.PracticeJsonCodec
import com.r.m.f.r.core.practice.PracticePool
import com.r.m.f.r.core.practice.QuestionHintResolver
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.core.practice.SavedPracticeSession
import com.r.m.f.r.core.practice.SavedQuizSession
import com.r.m.f.r.core.practice.SectionProgressCalculator
import com.r.m.f.r.core.practice.SkillMasteryStats
import com.r.m.f.r.core.practice.XpCalculator
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.job
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import kotlin.random.Random

class Phase2AdaptivePracticeTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private fun sampleQuestion(
        id: String,
        moduleKey: String = "fractions",
        skillTag: String = "skill_a",
        difficulty: DifficultyLevel = DifficultyLevel.EASY,
        fp: String = "fp_$id",
        visual: VisualSpec? = null
    ): GeneratedQuestion {
        val (opts, idx) = ChoiceBuilder.buildChoices("12", listOf("10", "14", "16"), Random(id.hashCode()))
        return GeneratedQuestion(
            id = id,
            templateId = "tpl_$skillTag",
            moduleKey = moduleKey,
            skillTag = skillTag,
            difficulty = difficulty,
            semanticFingerprint = fp,
            prompt = "سؤال آزمایشی $id",
            mathExpression = "6 × 2 = ?",
            options = opts,
            correctOptionIndex = idx,
            steps = listOf("ابتدا ۶ را در ۲ ضرب می‌کنیم.", "حاصل برابر ۱۲ است."),
            explanation = "زیرا دو شش‌تایی برابر ۱۲ می‌شود.",
            visual = visual,
            learningObjective = "تسلط بر ضرب پایه"
        )
    }

    @Test
    fun lazyGenerationDoesNotConsumeUnseenPoolUntilUserAnswers() = runBlocking {
        val history = InMemoryPracticeHistoryBackend()
        val templates = Phase8PracticeTemplates.templatesFor(com.r.m.f.r.feature.learning.LearningModuleId.FRACTIONS)

        // Default recordToHistory = false: generating multiple sessions without answering must record 0 hashes
        val s1 = PracticeEngine.generateSessionOutcome(
            moduleKey = "fractions",
            templates = templates,
            history = history,
            count = 8,
            random = Random(11)
        )
        assertEquals(8, s1.questions.size)
        assertEquals(0, history.getSeenHashes("fractions", PracticePool.PRACTICE).size)

        // Answer only 2 questions -> exactly 2 hashes recorded
        val q0 = s1.questions[0]
        val q1 = s1.questions[1]
        history.recordQuestionAnswered("fractions", q0, q0.correctOptionIndex, isCorrect = true)
        history.recordQuestionAnswered("fractions", q1, (q1.correctOptionIndex + 1) % 4, isCorrect = false)

        val seen = history.getSeenHashes("fractions", PracticePool.PRACTICE)
        assertEquals(2, seen.size)
        assertTrue(FingerprintHasher.hash64(q0.semanticFingerprint) in seen)
        assertTrue(FingerprintHasher.hash64(q1.semanticFingerprint) in seen)
    }

    @Test
    fun practiceAndQuizPoolsAreStrictlyIsolated() = runBlocking {
        val history = InMemoryPracticeHistoryBackend()
        val templates = Phase8PracticeTemplates.templatesFor(com.r.m.f.r.feature.learning.LearningModuleId.POWERS_ROOTS)

        val qPractice = PracticeEngine.generateSessionOutcome(
            moduleKey = "powers_roots",
            templates = templates,
            history = history,
            count = 2,
            pool = PracticePool.PRACTICE,
            random = Random(1)
        ).questions.first()

        history.recordQuestionAnswered(
            moduleKey = "powers_roots",
            question = qPractice,
            selectedOptionIndex = qPractice.correctOptionIndex,
            isCorrect = true,
            pool = PracticePool.PRACTICE
        )

        assertEquals(1, history.getSeenHashes("powers_roots", PracticePool.PRACTICE).size)
        assertEquals(0, history.getSeenHashes("powers_roots", PracticePool.QUIZ).size)

        val qQuiz = sampleQuestion("quiz_1", moduleKey = "powers_roots")
        history.recordQuizSubmission(
            moduleKey = "powers_roots",
            questions = listOf(qQuiz),
            answers = mapOf(qQuiz.id to qQuiz.correctOptionIndex)
        )
        assertEquals(1, history.getSeenHashes("powers_roots", PracticePool.PRACTICE).size)
        assertEquals(1, history.getSeenHashes("powers_roots", PracticePool.QUIZ).size)
    }

    @Test
    fun legacyDataStoreMigratesSeenStringsToCompactHashesWithoutLosingStats() = runBlocking {
        val prefsFile = tempFolder.newFile("legacy_migration.preferences_pb")
        val scope1 = CoroutineScope(Dispatchers.IO + SupervisorJob())
        val ds1 = PreferenceDataStoreFactory.create(scope = scope1) { prefsFile }

        // Seed legacy v5.0 keys directly
        ds1.edit { prefs ->
            prefs[stringPreferencesKey("seen_fractions")] = "legacy_fp_1\nlegacy_fp_2\nlegacy_fp_3"
            prefs[intPreferencesKey("answered_fractions")] = 14
            prefs[intPreferencesKey("correct_fractions")] = 11
            prefs[intPreferencesKey("best_score_fractions")] = 5
            prefs[intPreferencesKey("best_total_fractions")] = 6
        }

        val backend = DataStorePracticeHistoryBackend.createWithDataStore(ds1)
        val practiceHashes = backend.getSeenHashes("fractions", PracticePool.PRACTICE)
        val quizHashes = backend.getSeenHashes("fractions", PracticePool.QUIZ)
        val stats = backend.getStats("fractions")

        assertEquals(3, practiceHashes.size)
        assertTrue(FingerprintHasher.hash64("legacy_fp_1") in practiceHashes)
        assertTrue(FingerprintHasher.hash64("legacy_fp_3") in practiceHashes)
        assertEquals(0, quizHashes.size)
        assertEquals(14, stats.totalAnswered)
        assertEquals(11, stats.totalCorrect)
        assertEquals(5, stats.bestQuizScore)
        assertEquals(6, stats.bestQuizTotal)

        scope1.cancel()
        scope1.coroutineContext.job.join()
    }

    @Test
    fun bounded64BitHashStorageEvictsOldestBeyondCap() = runBlocking {
        val history = InMemoryPracticeHistoryBackend(maxPerModule = 5)
        history.recordSeenFingerprints(
            moduleKey = "decimals",
            fingerprints = (1..8).map { "fp_evict_$it" },
            pool = PracticePool.PRACTICE
        )
        val seen = history.getSeenHashes("decimals", PracticePool.PRACTICE)
        assertEquals(5, seen.size)
        assertFalse(FingerprintHasher.hash64("fp_evict_1") in seen)
        assertFalse(FingerprintHasher.hash64("fp_evict_3") in seen)
        assertTrue(FingerprintHasher.hash64("fp_evict_4") in seen)
        assertTrue(FingerprintHasher.hash64("fp_evict_8") in seen)
    }

    @Test
    fun smartReviewActivatesSeamlessFallbackOnPoolExhaustion() = runBlocking {
        val finiteTemplates = (1..4).map { idx ->
            QuestionTemplate(
                id = "sr_$idx",
                moduleKey = "sr_mod",
                skillTag = if (idx <= 2) "weak_skill" else "strong_skill",
                difficulty = DifficultyLevel.EASY
            ) { r ->
                sampleQuestion("sr_q_$idx", moduleKey = "sr_mod", skillTag = if (idx <= 2) "weak_skill" else "strong_skill", fp = "sr_fp_$idx")
                    .let { base ->
                        val (opts, ans) = ChoiceBuilder.buildChoices("$idx", listOf("${idx + 1}", "${idx + 2}", "${idx + 3}"), r)
                        base.copy(options = opts, correctOptionIndex = ans)
                    }
            }
        }
        val history = InMemoryPracticeHistoryBackend()
        // Answer all 4 questions so unseen pool is exhausted
        finiteTemplates.forEachIndexed { i, tpl ->
            val q = tpl.generator(Random(i))
            val isRight = i >= 2 // wrong on weak_skill, right on strong_skill
            history.recordQuestionAnswered("sr_mod", q, if (isRight) q.correctOptionIndex else (q.correctOptionIndex + 1) % 4, isRight)
        }

        val smartOutcome = PracticeEngine.generateSessionOutcome(
            moduleKey = "sr_mod",
            templates = finiteTemplates,
            history = history,
            count = 4,
            enableSmartReview = true,
            random = Random(9)
        )
        assertTrue(smartOutcome.isPoolExhausted)
        assertTrue(smartOutcome.isSmartReviewActive)
        assertEquals(4, smartOutcome.questions.size)
        // Weak skill templates should appear first in smart review ordering
        assertEquals("weak_skill", smartOutcome.questions.first().skillTag)
    }

    @Test
    fun leitnerMasteryAndAdaptiveDifficultyStepUpAndDownCorrectly() {
        var skill = AdaptiveDifficultyEngine.updateSkillMastery(null, "frac_add", isCorrect = true, nowMs = 1000L)
        assertEquals(1, skill.leitnerBox)
        skill = AdaptiveDifficultyEngine.updateSkillMastery(skill, "frac_add", isCorrect = true, nowMs = 2000L)
        skill = AdaptiveDifficultyEngine.updateSkillMastery(skill, "frac_add", isCorrect = true, nowMs = 3000L)
        assertEquals(3, skill.leitnerBox)
        skill = AdaptiveDifficultyEngine.updateSkillMastery(skill, "frac_add", isCorrect = false, nowMs = 4000L)
        assertEquals(1, skill.leitnerBox)

        // Adaptive stepping: 3 consecutive right -> EASY to MEDIUM -> HARD
        var adaptive = AdaptiveDifficultyState(mode = DifficultyMode.ADAPTIVE, currentLevel = DifficultyLevel.EASY)
        repeat(2) {
            val (next, step) = AdaptiveDifficultyEngine.recordOutcome(adaptive, isCorrect = true)
            adaptive = next
            assertEquals(null, step)
        }
        val (upToMedium, step1) = AdaptiveDifficultyEngine.recordOutcome(adaptive, isCorrect = true)
        adaptive = upToMedium
        assertEquals(DifficultyLevel.MEDIUM, step1)
        assertEquals(DifficultyLevel.MEDIUM, adaptive.currentLevel)

        // 2 consecutive wrong -> step down MEDIUM to EASY
        val (oneWrong, stepW1) = AdaptiveDifficultyEngine.recordOutcome(adaptive, isCorrect = false)
        adaptive = oneWrong
        assertEquals(null, stepW1)
        val (twoWrong, stepW2) = AdaptiveDifficultyEngine.recordOutcome(adaptive, isCorrect = false)
        adaptive = twoWrong
        assertEquals(DifficultyLevel.EASY, stepW2)
        assertEquals(DifficultyLevel.EASY, adaptive.currentLevel)

        // Manual mode must not auto-step
        val manual = AdaptiveDifficultyState(mode = DifficultyMode.HARD, currentLevel = DifficultyLevel.HARD)
        val (afterWrongManual, manualStep) = AdaptiveDifficultyEngine.recordOutcome(manual, isCorrect = false)
        assertEquals(null, manualStep)
        assertEquals(DifficultyLevel.HARD, afterWrongManual.currentLevel)
    }

    @Test
    fun threeStageHintsXpAndLevelProgressionAreNonNegativeAndConsistent() {
        val q = sampleQuestion("hint_q1")
        val hint = QuestionHintResolver.resolve(q)
        assertTrue(hint.stage1Clue.isNotBlank())
        assertTrue(hint.stage2Method.isNotBlank())
        assertTrue(hint.stage3FullSolution.contains(q.explanation))

        assertEquals(20, XpCalculator.xpForPracticeAnswer(isCorrect = true, hintsUsed = 0))
        assertEquals(15, XpCalculator.xpForPracticeAnswer(isCorrect = true, hintsUsed = 1))
        assertEquals(10, XpCalculator.xpForPracticeAnswer(isCorrect = true, hintsUsed = 2))
        assertEquals(5, XpCalculator.xpForPracticeAnswer(isCorrect = true, hintsUsed = 3))
        assertEquals(0, XpCalculator.xpForPracticeAnswer(isCorrect = false, hintsUsed = 0))

        assertEquals(3, XpCalculator.starsForQuiz(6, 6))
        assertEquals(2, XpCalculator.starsForQuiz(4, 6))
        assertEquals(1, XpCalculator.starsForQuiz(3, 6))
        assertEquals(0, XpCalculator.starsForQuiz(2, 6))

        assertEquals(0, XpCalculator.xpThresholdForLevel(1))
        assertEquals(100, XpCalculator.xpThresholdForLevel(2))
        assertEquals(300, XpCalculator.xpThresholdForLevel(3))
        val lvl = XpCalculator.levelProgress(150)
        assertEquals(2, lvl.level)
        assertEquals(0.25f, lvl.progressInLevel, 0.001f)
    }

    @Test
    fun mistakeNotebookDedupsCapsAtMaxAndAwardsXpOnResolve() = runBlocking {
        val history = InMemoryPracticeHistoryBackend(maxMistakes = 5)
        repeat(7) { i ->
            val q = sampleQuestion("m_q_$i", fp = "m_fp_$i")
            history.recordQuestionAnswered(
                moduleKey = "ratio",
                question = q,
                selectedOptionIndex = (q.correctOptionIndex + 1) % 4,
                isCorrect = false,
                nowMs = 1000L + i
            )
        }
        // Recording duplicate fingerprint updates existing instead of inflating size
        val dup = sampleQuestion("m_q_6_dup", fp = "m_fp_6")
        history.recordQuestionAnswered("ratio", dup, (dup.correctOptionIndex + 1) % 4, isCorrect = false, nowMs = 2000L)

        val stored = history.getMistakes()
        assertEquals(5, stored.size)
        val targetId = stored.first().id
        val beforeXp = history.getTotalXp()
        val awarded = history.resolveMistake(targetId)
        assertEquals(XpCalculator.XP_MISTAKE_RESOLVED, awarded)
        assertEquals(beforeXp + XpCalculator.XP_MISTAKE_RESOLVED, history.getTotalXp())
        assertEquals(4, history.getMistakes().size)
    }

    @Test
    fun processDeathSessionJsonRoundTripRestoresQuestionsAnswersAndHintsInDataStore() = runBlocking {
        val prefsFile = tempFolder.newFile("session_roundtrip.preferences_pb")
        val scope1 = CoroutineScope(Dispatchers.IO + SupervisorJob())
        val ds1 = PreferenceDataStoreFactory.create(scope = scope1) { prefsFile }
        val b1 = DataStorePracticeHistoryBackend.createWithDataStore(ds1)

        val qVisual = sampleQuestion(
            id = "vis_q",
            visual = VisualSpec.FractionBarSpec(numerator = 3, denominator = 5, label = "۳ پنجم")
        )
        val qVenn = sampleQuestion(
            id = "venn_q",
            visual = VisualSpec.VennDiagramSpec(
                onlyA = listOf("۱", "۲"),
                both = listOf("۳"),
                onlyB = listOf("۴"),
                label = "نمودار ون"
            )
        )
        val practiceSession = SavedPracticeSession(
            moduleKey = "fractions",
            difficultyMode = DifficultyMode.ADAPTIVE,
            activeLevel = DifficultyLevel.MEDIUM,
            questions = listOf(qVisual, qVenn),
            selectedAnswers = mapOf("vis_q" to qVisual.correctOptionIndex),
            hintsRevealed = mapOf("vis_q" to 2, "venn_q" to 1),
            isSmartReview = true,
            isPoolExhausted = true
        )
        val quizSession = SavedQuizSession(
            moduleKey = "powers_roots",
            questions = listOf(qVisual),
            answers = mapOf("vis_q" to 1),
            submitted = true,
            isSmartReview = false,
            isPoolExhausted = false
        )

        b1.savePracticeSession(practiceSession)
        b1.saveQuizSession(quizSession)
        scope1.cancel()
        scope1.coroutineContext.job.join()

        // Cold restart DataStore
        val scope2 = CoroutineScope(Dispatchers.IO + SupervisorJob())
        val ds2 = PreferenceDataStoreFactory.create(scope = scope2) { prefsFile }
        val b2 = DataStorePracticeHistoryBackend.createWithDataStore(ds2)

        val restoredPractice = b2.getSavedPracticeSession("fractions")
        assertNotNull(restoredPractice)
        assertEquals(DifficultyMode.ADAPTIVE, restoredPractice!!.difficultyMode)
        assertEquals(DifficultyLevel.MEDIUM, restoredPractice.activeLevel)
        assertEquals(2, restoredPractice.questions.size)
        assertEquals(qVisual.visual, restoredPractice.questions[0].visual)
        assertEquals(qVenn.visual, restoredPractice.questions[1].visual)
        assertEquals(2, restoredPractice.hintsRevealed["vis_q"])
        assertEquals(qVisual.correctOptionIndex, restoredPractice.selectedAnswers["vis_q"])
        assertTrue(restoredPractice.isSmartReview)

        val restoredQuiz = b2.getSavedQuizSession("powers_roots")
        assertNotNull(restoredQuiz)
        assertTrue(restoredQuiz!!.submitted)
        assertEquals(1, restoredQuiz.answers["vis_q"])

        scope2.cancel()
        scope2.coroutineContext.job.join()
    }

    @Test
    fun sectionProgressCalculatorCoversAll28SectionsAndReflectsRealActivity() = runBlocking {
        // Every single SectionId maps cleanly without throwing
        SectionCatalog.allSections.forEach { section ->
            val progress = SectionProgressCalculator.sectionProgress(
                sectionId = section.id,
                stats = ModulePracticeStats(SectionProgressCalculator.progressKeyFor(section.id))
            )
            assertEquals("Initial progress for ${section.id} must be 0", 0f, progress, 0.0001f)
        }

        // Phase 8 module reaches 1.0 when lessons studied + 12/12 practice + 3 quiz stars
        val phase8Meta = SectionProgressCalculator.metaFor(SectionId.LEVEL_21)
        val fullPhase8 = SectionProgressCalculator.sectionProgress(
            SectionId.LEVEL_21,
            ModulePracticeStats(
                moduleKey = phase8Meta.moduleKey,
                seenCount = 12,
                totalAnswered = 12,
                totalCorrect = 12,
                bestQuizScore = 6,
                bestQuizTotal = 6,
                bestQuizStars = 3,
                studiedLessonsCount = phase8Meta.totalLessons
            )
        )
        assertEquals(1f, fullPhase8, 0.001f)

        // Pure reference section advances based on toolUseCount
        assertTrue(
            SectionProgressCalculator.sectionProgress(
                SectionId.LEVEL_2,
                ModulePracticeStats("divisibility_rules", toolUseCount = 2)
            ) > 0.6f
        )

        // Reference + Practice section (LEVEL_1 geometry) blends toolUseCount + practice
        val partialGeom = SectionProgressCalculator.sectionProgress(
            SectionId.LEVEL_1,
            ModulePracticeStats("level1_geometry", toolUseCount = 3, totalAnswered = 6, totalCorrect = 6)
        )
        assertTrue(partialGeom in 0.6f..0.95f)

        // Also test JSON codec directly handles empty/corrupted strings gracefully
        assertEquals(null, PracticeJsonCodec.decodePracticeSession("not_json"))
        assertEquals(emptyList<Any>(), PracticeJsonCodec.decodeMistakes("broken"))
    }
}
