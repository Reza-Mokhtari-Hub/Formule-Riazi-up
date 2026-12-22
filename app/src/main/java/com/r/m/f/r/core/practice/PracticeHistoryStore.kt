package com.r.m.f.r.core.practice

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.IOException

private val Context.practiceHistoryDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "formula_riazi_practice_history"
)

/**
 * Storage contract for persistent non-repeating question history, Leitner skill mastery,
 * adaptive difficulty, mistake notebook (max 100), real section progress, XP, and active sessions.
 * Pure interface keeps [PracticeEngine] and domain logic 100% JVM-unit-testable without Android.
 */
interface PracticeHistoryBackend {
    suspend fun getSeenHashes(moduleKey: String, pool: PracticePool = PracticePool.PRACTICE): Set<Long>

    /**
     * Compatibility view returning encoded hash tokens or raw fingerprints when using older callers.
     */
    suspend fun getSeenFingerprints(moduleKey: String, pool: PracticePool = PracticePool.PRACTICE): Set<String>

    suspend fun recordSeenFingerprints(
        moduleKey: String,
        fingerprints: Collection<String>,
        pool: PracticePool = PracticePool.PRACTICE
    )

    suspend fun recordAnswer(moduleKey: String, isCorrect: Boolean)

    suspend fun recordQuestionAnswered(
        moduleKey: String,
        question: GeneratedQuestion,
        selectedOptionIndex: Int,
        isCorrect: Boolean,
        hintsUsed: Int = 0,
        pool: PracticePool = PracticePool.PRACTICE,
        nowMs: Long = System.currentTimeMillis()
    ): AnswerRecordResult

    suspend fun recordQuizResult(moduleKey: String, score: Int, total: Int)

    suspend fun recordQuizSubmission(
        moduleKey: String,
        questions: List<GeneratedQuestion>,
        answers: Map<String, Int>,
        nowMs: Long = System.currentTimeMillis()
    ): QuizSubmissionResult

    suspend fun getStats(moduleKey: String): ModulePracticeStats
    suspend fun clearModuleHistory(moduleKey: String)

    // Skill mastery & Adaptive difficulty
    suspend fun getSkillMastery(moduleKey: String): Map<String, SkillMasteryStats>
    suspend fun getAdaptiveState(moduleKey: String): AdaptiveDifficultyState
    suspend fun setDifficultyMode(moduleKey: String, mode: DifficultyMode): AdaptiveDifficultyState

    // Process-death resilient session persistence
    suspend fun getSavedPracticeSession(moduleKey: String): SavedPracticeSession?
    suspend fun savePracticeSession(session: SavedPracticeSession)
    suspend fun clearSavedPracticeSession(moduleKey: String)

    suspend fun getSavedQuizSession(moduleKey: String): SavedQuizSession?
    suspend fun saveQuizSession(session: SavedQuizSession)
    suspend fun clearSavedQuizSession(moduleKey: String)

    // Mistake notebook (max 100 global entries)
    suspend fun getMistakes(): List<MistakeEntry>
    suspend fun resolveMistake(mistakeId: String, nowMs: Long = System.currentTimeMillis()): Int
    suspend fun removeMistake(mistakeId: String)
    suspend fun clearAllMistakes()

    // Studied lessons, tool usage, XP & section progress
    suspend fun getStudiedLessonIds(moduleKey: String): Set<String>
    suspend fun toggleLessonStudied(
        moduleKey: String,
        lessonId: String,
        studied: Boolean,
        nowMs: Long = System.currentTimeMillis()
    ): Int

    suspend fun recordToolUse(moduleKey: String, nowMs: Long = System.currentTimeMillis())
    suspend fun getTotalXp(): Int
    suspend fun getLevelProgress(): LevelProgress
    suspend fun getAllSectionProgress(): Map<SectionId, SectionProgressSnapshot>
    suspend fun clearAllProgress()
}

/**
 * In-memory backend for fast deterministic JVM tests.
 */
class InMemoryPracticeHistoryBackend(
    private val maxPerModule: Int = PracticeEngine.DEFAULT_MAX_HISTORY_PER_MODULE,
    private val maxMistakes: Int = PracticeEngine.MAX_MISTAKES_NOTEBOOK
) : PracticeHistoryBackend {

    private val seenByModulePool = mutableMapOf<Pair<String, PracticePool>, LinkedHashSet<Long>>()
    private val answeredByModule = mutableMapOf<String, Int>()
    private val correctByModule = mutableMapOf<String, Int>()
    private val bestQuizByModule = mutableMapOf<String, Triple<Int, Int, Int>>() // score, total, stars
    private val skillMasteryByModule = mutableMapOf<String, MutableMap<String, SkillMasteryStats>>()
    private val adaptiveByModule = mutableMapOf<String, AdaptiveDifficultyState>()
    private val practiceSessionByModule = mutableMapOf<String, SavedPracticeSession>()
    private val quizSessionByModule = mutableMapOf<String, SavedQuizSession>()
    private val studiedLessonsByModule = mutableMapOf<String, MutableSet<String>>()
    private val toolUseCountByModule = mutableMapOf<String, Int>()
    private val lastUsedByModule = mutableMapOf<String, Long>()
    private val mistakes = mutableListOf<MistakeEntry>()
    private var totalXp: Int = 0

    override suspend fun getSeenHashes(moduleKey: String, pool: PracticePool): Set<Long> =
        seenByModulePool[moduleKey to pool]?.toSet() ?: emptySet()

    override suspend fun getSeenFingerprints(moduleKey: String, pool: PracticePool): Set<String> =
        seenByModulePool[moduleKey to pool]?.map { it.toString(36) }?.toSet() ?: emptySet()

    override suspend fun recordSeenFingerprints(
        moduleKey: String,
        fingerprints: Collection<String>,
        pool: PracticePool
    ) {
        if (fingerprints.isEmpty()) return
        val set = seenByModulePool.getOrPut(moduleKey to pool) { LinkedHashSet() }
        for (fp in fingerprints) {
            val clean = fp.trim()
            if (clean.isEmpty()) continue
            val h = FingerprintHasher.hash64(clean)
            if (set.contains(h)) set.remove(h)
            set.add(h)
        }
        trimOldest(set, maxPerModule)
    }

    override suspend fun recordAnswer(moduleKey: String, isCorrect: Boolean) {
        answeredByModule[moduleKey] = (answeredByModule[moduleKey] ?: 0) + 1
        if (isCorrect) {
            correctByModule[moduleKey] = (correctByModule[moduleKey] ?: 0) + 1
        }
    }

    override suspend fun recordQuestionAnswered(
        moduleKey: String,
        question: GeneratedQuestion,
        selectedOptionIndex: Int,
        isCorrect: Boolean,
        hintsUsed: Int,
        pool: PracticePool,
        nowMs: Long
    ): AnswerRecordResult {
        recordSeenFingerprints(moduleKey, listOf(question.semanticFingerprint), pool)
        recordAnswer(moduleKey, isCorrect)
        lastUsedByModule[moduleKey] = nowMs

        val skills = skillMasteryByModule.getOrPut(moduleKey) { LinkedHashMap() }
        skills[question.skillTag] = AdaptiveDifficultyEngine.updateSkillMastery(
            previous = skills[question.skillTag],
            skillTag = question.skillTag,
            isCorrect = isCorrect,
            nowMs = nowMs
        )

        val prevAdaptive = adaptiveByModule[moduleKey] ?: AdaptiveDifficultyState()
        val (nextAdaptive, steppedTo) = AdaptiveDifficultyEngine.recordOutcome(prevAdaptive, isCorrect)
        adaptiveByModule[moduleKey] = nextAdaptive

        if (!isCorrect) {
            addMistakeInternal(moduleKey, question, selectedOptionIndex, nowMs)
        }

        val xpAwarded = XpCalculator.xpForPracticeAnswer(isCorrect, hintsUsed)
        totalXp += xpAwarded
        return AnswerRecordResult(
            isCorrect = isCorrect,
            xpAwarded = xpAwarded,
            totalXp = totalXp,
            adaptiveState = nextAdaptive,
            levelChangedTo = steppedTo
        )
    }

    override suspend fun recordQuizResult(moduleKey: String, score: Int, total: Int) {
        val prev = bestQuizByModule[moduleKey]
        val newRatio = if (total == 0) 0.0 else score.toDouble() / total.toDouble()
        val prevRatio = if (prev == null || prev.second == 0) -1.0 else prev.first.toDouble() / prev.second.toDouble()
        if (newRatio >= prevRatio) {
            bestQuizByModule[moduleKey] = Triple(score, total, XpCalculator.starsForQuiz(score, total))
        }
    }

    override suspend fun recordQuizSubmission(
        moduleKey: String,
        questions: List<GeneratedQuestion>,
        answers: Map<String, Int>,
        nowMs: Long
    ): QuizSubmissionResult {
        var score = 0
        val answeredFingerprints = ArrayList<String>(questions.size)
        val skills = skillMasteryByModule.getOrPut(moduleKey) { LinkedHashMap() }

        for (q in questions) {
            val selected = answers[q.id]
            if (selected != null) {
                answeredFingerprints.add(q.semanticFingerprint)
                val right = selected == q.correctOptionIndex
                if (right) score++ else addMistakeInternal(moduleKey, q, selected, nowMs)
                skills[q.skillTag] = AdaptiveDifficultyEngine.updateSkillMastery(
                    previous = skills[q.skillTag],
                    skillTag = q.skillTag,
                    isCorrect = right,
                    nowMs = nowMs
                )
            }
        }
        recordSeenFingerprints(moduleKey, answeredFingerprints, PracticePool.QUIZ)
        recordQuizResult(moduleKey, score, questions.size)
        lastUsedByModule[moduleKey] = nowMs

        val stars = XpCalculator.starsForQuiz(score, questions.size)
        val xpAwarded = XpCalculator.xpForQuizSubmission(score, questions.size)
        totalXp += xpAwarded
        return QuizSubmissionResult(
            score = score,
            total = questions.size,
            stars = stars,
            xpAwarded = xpAwarded,
            totalXp = totalXp
        )
    }

    override suspend fun getStats(moduleKey: String): ModulePracticeStats {
        val best = bestQuizByModule[moduleKey] ?: Triple(0, 0, 0)
        val skills = skillMasteryByModule[moduleKey]?.values.orEmpty()
        val masteryAvg = if (skills.isEmpty()) 0f
        else skills.map { it.leitnerBox / AdaptiveDifficultyEngine.MAX_LEITNER_BOX.toFloat() }.average().toFloat()
        return ModulePracticeStats(
            moduleKey = moduleKey,
            seenCount = seenByModulePool[moduleKey to PracticePool.PRACTICE]?.size ?: 0,
            totalAnswered = answeredByModule[moduleKey] ?: 0,
            totalCorrect = correctByModule[moduleKey] ?: 0,
            bestQuizScore = best.first,
            bestQuizTotal = best.second,
            quizSeenCount = seenByModulePool[moduleKey to PracticePool.QUIZ]?.size ?: 0,
            bestQuizStars = best.third,
            studiedLessonsCount = studiedLessonsByModule[moduleKey]?.size ?: 0,
            toolUseCount = toolUseCountByModule[moduleKey] ?: 0,
            lastUsedEpochMs = lastUsedByModule[moduleKey] ?: 0L,
            masteryAverage = masteryAvg
        )
    }

    override suspend fun clearModuleHistory(moduleKey: String) {
        seenByModulePool.remove(moduleKey to PracticePool.PRACTICE)
        seenByModulePool.remove(moduleKey to PracticePool.QUIZ)
        answeredByModule.remove(moduleKey)
        correctByModule.remove(moduleKey)
        bestQuizByModule.remove(moduleKey)
        skillMasteryByModule.remove(moduleKey)
        adaptiveByModule.remove(moduleKey)
        practiceSessionByModule.remove(moduleKey)
        quizSessionByModule.remove(moduleKey)
    }

    override suspend fun getSkillMastery(moduleKey: String): Map<String, SkillMasteryStats> =
        skillMasteryByModule[moduleKey]?.toMap() ?: emptyMap()

    override suspend fun getAdaptiveState(moduleKey: String): AdaptiveDifficultyState =
        adaptiveByModule[moduleKey] ?: AdaptiveDifficultyState()

    override suspend fun setDifficultyMode(moduleKey: String, mode: DifficultyMode): AdaptiveDifficultyState {
        val current = adaptiveByModule[moduleKey] ?: AdaptiveDifficultyState()
        val updated = current.copy(
            mode = mode,
            currentLevel = mode.toManualFilterOrNull() ?: current.currentLevel,
            consecutiveCorrect = 0,
            consecutiveWrong = 0
        )
        adaptiveByModule[moduleKey] = updated
        return updated
    }

    override suspend fun getSavedPracticeSession(moduleKey: String): SavedPracticeSession? =
        practiceSessionByModule[moduleKey]

    override suspend fun savePracticeSession(session: SavedPracticeSession) {
        practiceSessionByModule[session.moduleKey] = session
    }

    override suspend fun clearSavedPracticeSession(moduleKey: String) {
        practiceSessionByModule.remove(moduleKey)
    }

    override suspend fun getSavedQuizSession(moduleKey: String): SavedQuizSession? =
        quizSessionByModule[moduleKey]

    override suspend fun saveQuizSession(session: SavedQuizSession) {
        quizSessionByModule[session.moduleKey] = session
    }

    override suspend fun clearSavedQuizSession(moduleKey: String) {
        quizSessionByModule.remove(moduleKey)
    }

    override suspend fun getMistakes(): List<MistakeEntry> =
        mistakes.sortedByDescending { it.recordedAtEpochMs }

    override suspend fun resolveMistake(mistakeId: String, nowMs: Long): Int {
        val removed = mistakes.removeAll { it.id == mistakeId }
        if (!removed) return 0
        totalXp += XpCalculator.XP_MISTAKE_RESOLVED
        return XpCalculator.XP_MISTAKE_RESOLVED
    }

    override suspend fun removeMistake(mistakeId: String) {
        mistakes.removeAll { it.id == mistakeId }
    }

    override suspend fun clearAllMistakes() {
        mistakes.clear()
    }

    override suspend fun getStudiedLessonIds(moduleKey: String): Set<String> =
        studiedLessonsByModule[moduleKey]?.toSet() ?: emptySet()

    override suspend fun toggleLessonStudied(
        moduleKey: String,
        lessonId: String,
        studied: Boolean,
        nowMs: Long
    ): Int {
        val set = studiedLessonsByModule.getOrPut(moduleKey) { LinkedHashSet() }
        lastUsedByModule[moduleKey] = nowMs
        return if (studied) {
            if (set.add(lessonId)) {
                totalXp += XpCalculator.XP_PER_LESSON_STUDIED
                XpCalculator.XP_PER_LESSON_STUDIED
            } else 0
        } else {
            set.remove(lessonId)
            0
        }
    }

    override suspend fun recordToolUse(moduleKey: String, nowMs: Long) {
        toolUseCountByModule[moduleKey] = (toolUseCountByModule[moduleKey] ?: 0) + 1
        lastUsedByModule[moduleKey] = nowMs
    }

    override suspend fun getTotalXp(): Int = totalXp

    override suspend fun getLevelProgress(): LevelProgress = XpCalculator.levelProgress(totalXp)

    override suspend fun getAllSectionProgress(): Map<SectionId, SectionProgressSnapshot> =
        SectionCatalog.allSections.associate { section ->
            val key = SectionProgressCalculator.progressKeyFor(section.id)
            val stats = getStats(key)
            section.id to SectionProgressCalculator.snapshotFor(section.id, stats)
        }

    override suspend fun clearAllProgress() {
        seenByModulePool.clear()
        answeredByModule.clear()
        correctByModule.clear()
        bestQuizByModule.clear()
        skillMasteryByModule.clear()
        adaptiveByModule.clear()
        practiceSessionByModule.clear()
        quizSessionByModule.clear()
        studiedLessonsByModule.clear()
        toolUseCountByModule.clear()
        lastUsedByModule.clear()
        mistakes.clear()
        totalXp = 0
    }

    private fun addMistakeInternal(
        moduleKey: String,
        question: GeneratedQuestion,
        wrongOptionIndex: Int,
        nowMs: Long
    ) {
        val fpHash = FingerprintHasher.hash64(question.semanticFingerprint)
        val existingIdx = mistakes.indexOfFirst {
            it.moduleKey == moduleKey && FingerprintHasher.hash64(it.question.semanticFingerprint) == fpHash
        }
        val entry = MistakeEntry(
            id = "m_${moduleKey}_${fpHash.toString(36)}",
            moduleKey = moduleKey,
            question = question,
            wrongOptionIndex = wrongOptionIndex,
            recordedAtEpochMs = nowMs,
            reviewAttempts = if (existingIdx >= 0) mistakes[existingIdx].reviewAttempts + 1 else 0
        )
        if (existingIdx >= 0) {
            mistakes.removeAt(existingIdx)
        }
        mistakes.add(entry)
        while (mistakes.size > maxMistakes) {
            mistakes.removeAt(0)
        }
    }
}

/**
 * Offline Preferences DataStore backend with:
 * - Compact 64-bit hash storage capped at [maxPerModule] (default 3,000) per pool
 * - Fast synchronized in-memory hash cache to avoid repeated DataStore deserialization
 * - Separate PRACTICE and QUIZ history pools
 * - Zero-loss migration from legacy `seen_<moduleKey>` into `seen_p_<moduleKey>`
 * - Process-death resilient active sessions, Leitner skill mastery, adaptive difficulty,
 *   mistake notebook (cap 100), studied lessons, tool usage, and XP.
 */
class DataStorePracticeHistoryBackend private constructor(
    private val dataStore: DataStore<Preferences>,
    private val maxPerModule: Int = PracticeEngine.DEFAULT_MAX_HISTORY_PER_MODULE,
    private val maxMistakes: Int = PracticeEngine.MAX_MISTAKES_NOTEBOOK
) : PracticeHistoryBackend {

    private val cacheMutex = Mutex()
    private val hashCache = mutableMapOf<Pair<String, PracticePool>, LinkedHashSet<Long>>()
    private val skillCache = mutableMapOf<String, MutableMap<String, SkillMasteryStats>>()

    // Legacy v1 keys (preserved for stats + seamless migration)
    private fun legacySeenKey(moduleKey: String) = stringPreferencesKey("seen_$moduleKey")
    private fun answeredKey(moduleKey: String) = intPreferencesKey("answered_$moduleKey")
    private fun correctKey(moduleKey: String) = intPreferencesKey("correct_$moduleKey")
    private fun bestScoreKey(moduleKey: String) = intPreferencesKey("best_score_$moduleKey")
    private fun bestTotalKey(moduleKey: String) = intPreferencesKey("best_total_$moduleKey")

    // v2 Phase 2 compact & adaptive keys inside the same DataStore
    private fun seenHashKey(moduleKey: String, pool: PracticePool) =
        stringPreferencesKey("seen_${pool.keySuffix}_$moduleKey")
    private fun migratedKey(moduleKey: String) = booleanPreferencesKey("migrated_v2_$moduleKey")
    private fun skillsKey(moduleKey: String) = stringPreferencesKey("skills_$moduleKey")
    private fun adaptiveKey(moduleKey: String) = stringPreferencesKey("adaptive_$moduleKey")
    private fun practiceSessionKey(moduleKey: String) = stringPreferencesKey("session_p_$moduleKey")
    private fun quizSessionKey(moduleKey: String) = stringPreferencesKey("session_q_$moduleKey")
    private fun studiedLessonsKey(moduleKey: String) = stringPreferencesKey("lessons_$moduleKey")
    private fun toolUseKey(moduleKey: String) = intPreferencesKey("tool_use_$moduleKey")
    private fun lastUsedKey(moduleKey: String) = longPreferencesKey("last_used_$moduleKey")

    private val mistakesKey = stringPreferencesKey("mistakes_v2")
    private val totalXpKey = intPreferencesKey("total_xp_v2")

    private suspend fun readPrefs(): Preferences = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .first()

    /**
     * Ensures any legacy `seen_<moduleKey>` newline fingerprints are migrated into compact 64-bit
     * hashes in `seen_p_<moduleKey>` (capped to [maxPerModule], preserving most recent entries).
     */
    private suspend fun ensureModuleMigratedAndHydratedLocked(
        moduleKey: String,
        pool: PracticePool
    ): LinkedHashSet<Long> {
        hashCache[moduleKey to pool]?.let { return it }

        val prefs = readPrefs()
        val practiceHashes = FingerprintHasher.decodeSet(prefs[seenHashKey(moduleKey, PracticePool.PRACTICE)])
        val quizHashes = FingerprintHasher.decodeSet(prefs[seenHashKey(moduleKey, PracticePool.QUIZ)])

        val legacyRaw = prefs[legacySeenKey(moduleKey)]
        val alreadyMigrated = prefs[migratedKey(moduleKey)] == true

        if (!alreadyMigrated && !legacyRaw.isNullOrBlank()) {
            val legacyEntries = legacyRaw.split(LEGACY_SEPARATOR).filter { it.isNotBlank() }
            val merged = LinkedHashSet<Long>()
            for (fp in legacyEntries) {
                val h = FingerprintHasher.hash64(fp)
                if (merged.contains(h)) merged.remove(h)
                merged.add(h)
            }
            for (h in practiceHashes) {
                if (merged.contains(h)) merged.remove(h)
                merged.add(h)
            }
            trimOldest(merged, maxPerModule)
            practiceHashes.clear()
            practiceHashes.addAll(merged)

            dataStore.edit { editPrefs ->
                editPrefs[seenHashKey(moduleKey, PracticePool.PRACTICE)] = FingerprintHasher.encodeSet(practiceHashes)
                editPrefs[migratedKey(moduleKey)] = true
                editPrefs.remove(legacySeenKey(moduleKey))
            }
        } else if (!alreadyMigrated) {
            dataStore.edit { editPrefs ->
                editPrefs[migratedKey(moduleKey)] = true
            }
        }

        trimOldest(practiceHashes, maxPerModule)
        trimOldest(quizHashes, maxPerModule)
        hashCache[moduleKey to PracticePool.PRACTICE] = practiceHashes
        hashCache[moduleKey to PracticePool.QUIZ] = quizHashes

        return if (pool == PracticePool.PRACTICE) practiceHashes else quizHashes
    }

    override suspend fun getSeenHashes(moduleKey: String, pool: PracticePool): Set<Long> =
        cacheMutex.withLock {
            ensureModuleMigratedAndHydratedLocked(moduleKey, pool).toSet()
        }

    override suspend fun getSeenFingerprints(moduleKey: String, pool: PracticePool): Set<String> =
        cacheMutex.withLock {
            ensureModuleMigratedAndHydratedLocked(moduleKey, pool).map { it.toString(36) }.toSet()
        }

    override suspend fun recordSeenFingerprints(
        moduleKey: String,
        fingerprints: Collection<String>,
        pool: PracticePool
    ) {
        if (fingerprints.isEmpty()) return
        cacheMutex.withLock {
            val cached = ensureModuleMigratedAndHydratedLocked(moduleKey, pool)
            var changed = false
            for (fp in fingerprints) {
                val clean = fp.trim()
                if (clean.isEmpty()) continue
                val h = FingerprintHasher.hash64(clean)
                if (cached.contains(h)) cached.remove(h)
                cached.add(h)
                changed = true
            }
            if (!changed) return
            trimOldest(cached, maxPerModule)
            val encoded = FingerprintHasher.encodeSet(cached)
            dataStore.edit { prefs ->
                prefs[seenHashKey(moduleKey, pool)] = encoded
                prefs[migratedKey(moduleKey)] = true
            }
        }
    }

    override suspend fun recordAnswer(moduleKey: String, isCorrect: Boolean) {
        dataStore.edit { prefs ->
            val aKey = answeredKey(moduleKey)
            prefs[aKey] = (prefs[aKey] ?: 0) + 1
            if (isCorrect) {
                val cKey = correctKey(moduleKey)
                prefs[cKey] = (prefs[cKey] ?: 0) + 1
            }
        }
    }

    override suspend fun recordQuestionAnswered(
        moduleKey: String,
        question: GeneratedQuestion,
        selectedOptionIndex: Int,
        isCorrect: Boolean,
        hintsUsed: Int,
        pool: PracticePool,
        nowMs: Long
    ): AnswerRecordResult = cacheMutex.withLock {
        val set = ensureModuleMigratedAndHydratedLocked(moduleKey, pool)
        val fpHash = FingerprintHasher.hash64(question.semanticFingerprint)
        if (set.contains(fpHash)) set.remove(fpHash)
        set.add(fpHash)
        trimOldest(set, maxPerModule)
        val encodedHashes = FingerprintHasher.encodeSet(set)

        val skillsMap = skillCache.getOrPut(moduleKey) {
            val prefs = readPrefs()
            PracticeJsonCodec.decodeSkillMasteryMap(prefs[skillsKey(moduleKey)]).toMutableMap()
        }
        skillsMap[question.skillTag] = AdaptiveDifficultyEngine.updateSkillMastery(
            previous = skillsMap[question.skillTag],
            skillTag = question.skillTag,
            isCorrect = isCorrect,
            nowMs = nowMs
        )
        val encodedSkills = PracticeJsonCodec.encodeSkillMasteryMap(skillsMap)

        var resultingAdaptive = AdaptiveDifficultyState()
        var steppedTo: DifficultyLevel? = null
        var resultingXp = 0
        val xpAwarded = XpCalculator.xpForPracticeAnswer(isCorrect, hintsUsed)

        dataStore.edit { prefs ->
            prefs[seenHashKey(moduleKey, pool)] = encodedHashes
            prefs[migratedKey(moduleKey)] = true

            val aKey = answeredKey(moduleKey)
            prefs[aKey] = (prefs[aKey] ?: 0) + 1
            if (isCorrect) {
                val cKey = correctKey(moduleKey)
                prefs[cKey] = (prefs[cKey] ?: 0) + 1
            }

            prefs[skillsKey(moduleKey)] = encodedSkills

            val prevAdaptive = PracticeJsonCodec.decodeAdaptiveState(prefs[adaptiveKey(moduleKey)])
            val (nextAdaptive, step) = AdaptiveDifficultyEngine.recordOutcome(prevAdaptive, isCorrect)
            resultingAdaptive = nextAdaptive
            steppedTo = step
            prefs[adaptiveKey(moduleKey)] = PracticeJsonCodec.encodeAdaptiveState(nextAdaptive)

            if (!isCorrect) {
                val updatedMistakes = upsertMistake(
                    existing = PracticeJsonCodec.decodeMistakes(prefs[mistakesKey]),
                    moduleKey = moduleKey,
                    question = question,
                    wrongOptionIndex = selectedOptionIndex,
                    nowMs = nowMs,
                    maxMistakes = maxMistakes
                )
                prefs[mistakesKey] = PracticeJsonCodec.encodeMistakes(updatedMistakes)
            }

            resultingXp = (prefs[totalXpKey] ?: 0) + xpAwarded
            prefs[totalXpKey] = resultingXp
            prefs[lastUsedKey(moduleKey)] = nowMs
        }

        AnswerRecordResult(
            isCorrect = isCorrect,
            xpAwarded = xpAwarded,
            totalXp = resultingXp,
            adaptiveState = resultingAdaptive,
            levelChangedTo = steppedTo
        )
    }

    override suspend fun recordQuizResult(moduleKey: String, score: Int, total: Int) {
        dataStore.edit { prefs ->
            val sKey = bestScoreKey(moduleKey)
            val tKey = bestTotalKey(moduleKey)
            val prevScore = prefs[sKey] ?: 0
            val prevTotal = prefs[tKey] ?: 0
            val prevRatio = if (prevTotal == 0) -1.0 else prevScore.toDouble() / prevTotal
            val newRatio = if (total == 0) 0.0 else score.toDouble() / total
            if (newRatio >= prevRatio) {
                prefs[sKey] = score
                prefs[tKey] = total
            }
        }
    }

    override suspend fun recordQuizSubmission(
        moduleKey: String,
        questions: List<GeneratedQuestion>,
        answers: Map<String, Int>,
        nowMs: Long
    ): QuizSubmissionResult = cacheMutex.withLock {
        val quizSet = ensureModuleMigratedAndHydratedLocked(moduleKey, PracticePool.QUIZ)
        val skillsMap = skillCache.getOrPut(moduleKey) {
            val prefs = readPrefs()
            PracticeJsonCodec.decodeSkillMasteryMap(prefs[skillsKey(moduleKey)]).toMutableMap()
        }

        var score = 0
        val wrongItems = ArrayList<Pair<GeneratedQuestion, Int>>()
        for (q in questions) {
            val selected = answers[q.id] ?: continue
            val h = FingerprintHasher.hash64(q.semanticFingerprint)
            if (quizSet.contains(h)) quizSet.remove(h)
            quizSet.add(h)

            val right = selected == q.correctOptionIndex
            if (right) score++ else wrongItems.add(q to selected)
            skillsMap[q.skillTag] = AdaptiveDifficultyEngine.updateSkillMastery(
                previous = skillsMap[q.skillTag],
                skillTag = q.skillTag,
                isCorrect = right,
                nowMs = nowMs
            )
        }
        trimOldest(quizSet, maxPerModule)
        val encodedQuizHashes = FingerprintHasher.encodeSet(quizSet)
        val encodedSkills = PracticeJsonCodec.encodeSkillMasteryMap(skillsMap)

        val stars = XpCalculator.starsForQuiz(score, questions.size)
        val xpAwarded = XpCalculator.xpForQuizSubmission(score, questions.size)
        var newTotalXp = 0

        dataStore.edit { prefs ->
            prefs[seenHashKey(moduleKey, PracticePool.QUIZ)] = encodedQuizHashes
            prefs[skillsKey(moduleKey)] = encodedSkills

            val sKey = bestScoreKey(moduleKey)
            val tKey = bestTotalKey(moduleKey)
            val prevScore = prefs[sKey] ?: 0
            val prevTotal = prefs[tKey] ?: 0
            val prevRatio = if (prevTotal == 0) -1.0 else prevScore.toDouble() / prevTotal
            val newRatio = if (questions.isEmpty()) 0.0 else score.toDouble() / questions.size
            if (newRatio >= prevRatio) {
                prefs[sKey] = score
                prefs[tKey] = questions.size
            }

            if (wrongItems.isNotEmpty()) {
                var mistakesList = PracticeJsonCodec.decodeMistakes(prefs[mistakesKey])
                for ((wrongQ, wrongIdx) in wrongItems) {
                    mistakesList = upsertMistake(mistakesList, moduleKey, wrongQ, wrongIdx, nowMs, maxMistakes)
                }
                prefs[mistakesKey] = PracticeJsonCodec.encodeMistakes(mistakesList)
            }

            newTotalXp = (prefs[totalXpKey] ?: 0) + xpAwarded
            prefs[totalXpKey] = newTotalXp
            prefs[lastUsedKey(moduleKey)] = nowMs
        }

        QuizSubmissionResult(
            score = score,
            total = questions.size,
            stars = stars,
            xpAwarded = xpAwarded,
            totalXp = newTotalXp
        )
    }

    override suspend fun getStats(moduleKey: String): ModulePracticeStats = cacheMutex.withLock {
        val practiceHashes = ensureModuleMigratedAndHydratedLocked(moduleKey, PracticePool.PRACTICE)
        val quizHashes = ensureModuleMigratedAndHydratedLocked(moduleKey, PracticePool.QUIZ)
        val prefs = readPrefs()
        val bestScore = prefs[bestScoreKey(moduleKey)] ?: 0
        val bestTotal = prefs[bestTotalKey(moduleKey)] ?: 0
        val skills = skillCache.getOrPut(moduleKey) {
            PracticeJsonCodec.decodeSkillMasteryMap(prefs[skillsKey(moduleKey)]).toMutableMap()
        }.values
        val masteryAvg = if (skills.isEmpty()) 0f
        else skills.map { it.leitnerBox / AdaptiveDifficultyEngine.MAX_LEITNER_BOX.toFloat() }.average().toFloat()
        val studiedCount = decodeLessonSet(prefs[studiedLessonsKey(moduleKey)]).size
        return@withLock ModulePracticeStats(
            moduleKey = moduleKey,
            seenCount = practiceHashes.size,
            totalAnswered = prefs[answeredKey(moduleKey)] ?: 0,
            totalCorrect = prefs[correctKey(moduleKey)] ?: 0,
            bestQuizScore = bestScore,
            bestQuizTotal = bestTotal,
            quizSeenCount = quizHashes.size,
            bestQuizStars = XpCalculator.starsForQuiz(bestScore, bestTotal),
            studiedLessonsCount = studiedCount,
            toolUseCount = prefs[toolUseKey(moduleKey)] ?: 0,
            lastUsedEpochMs = prefs[lastUsedKey(moduleKey)] ?: 0L,
            masteryAverage = masteryAvg
        )
    }

    override suspend fun clearModuleHistory(moduleKey: String) {
        cacheMutex.withLock {
            hashCache.remove(moduleKey to PracticePool.PRACTICE)
            hashCache.remove(moduleKey to PracticePool.QUIZ)
            skillCache.remove(moduleKey)
            dataStore.edit { prefs ->
                prefs.remove(legacySeenKey(moduleKey))
                prefs.remove(seenHashKey(moduleKey, PracticePool.PRACTICE))
                prefs.remove(seenHashKey(moduleKey, PracticePool.QUIZ))
                prefs.remove(answeredKey(moduleKey))
                prefs.remove(correctKey(moduleKey))
                prefs.remove(bestScoreKey(moduleKey))
                prefs.remove(bestTotalKey(moduleKey))
                prefs.remove(skillsKey(moduleKey))
                prefs.remove(adaptiveKey(moduleKey))
                prefs.remove(practiceSessionKey(moduleKey))
                prefs.remove(quizSessionKey(moduleKey))
            }
        }
    }

    override suspend fun getSkillMastery(moduleKey: String): Map<String, SkillMasteryStats> =
        cacheMutex.withLock {
            skillCache[moduleKey]?.toMap() ?: run {
                val prefs = readPrefs()
                val decoded = PracticeJsonCodec.decodeSkillMasteryMap(prefs[skillsKey(moduleKey)])
                skillCache[moduleKey] = decoded.toMutableMap()
                decoded
            }
        }

    override suspend fun getAdaptiveState(moduleKey: String): AdaptiveDifficultyState {
        val prefs = readPrefs()
        return PracticeJsonCodec.decodeAdaptiveState(prefs[adaptiveKey(moduleKey)])
    }

    override suspend fun setDifficultyMode(moduleKey: String, mode: DifficultyMode): AdaptiveDifficultyState {
        var result = AdaptiveDifficultyState()
        dataStore.edit { prefs ->
            val current = PracticeJsonCodec.decodeAdaptiveState(prefs[adaptiveKey(moduleKey)])
            val updated = current.copy(
                mode = mode,
                currentLevel = mode.toManualFilterOrNull() ?: current.currentLevel,
                consecutiveCorrect = 0,
                consecutiveWrong = 0
            )
            result = updated
            prefs[adaptiveKey(moduleKey)] = PracticeJsonCodec.encodeAdaptiveState(updated)
        }
        return result
    }

    override suspend fun getSavedPracticeSession(moduleKey: String): SavedPracticeSession? {
        val prefs = readPrefs()
        return PracticeJsonCodec.decodePracticeSession(prefs[practiceSessionKey(moduleKey)])
    }

    override suspend fun savePracticeSession(session: SavedPracticeSession) {
        val json = PracticeJsonCodec.encodePracticeSession(session)
        dataStore.edit { prefs ->
            prefs[practiceSessionKey(session.moduleKey)] = json
        }
    }

    override suspend fun clearSavedPracticeSession(moduleKey: String) {
        dataStore.edit { prefs ->
            prefs.remove(practiceSessionKey(moduleKey))
        }
    }

    override suspend fun getSavedQuizSession(moduleKey: String): SavedQuizSession? {
        val prefs = readPrefs()
        return PracticeJsonCodec.decodeQuizSession(prefs[quizSessionKey(moduleKey)])
    }

    override suspend fun saveQuizSession(session: SavedQuizSession) {
        val json = PracticeJsonCodec.encodeQuizSession(session)
        dataStore.edit { prefs ->
            prefs[quizSessionKey(session.moduleKey)] = json
        }
    }

    override suspend fun clearSavedQuizSession(moduleKey: String) {
        dataStore.edit { prefs ->
            prefs.remove(quizSessionKey(moduleKey))
        }
    }

    override suspend fun getMistakes(): List<MistakeEntry> {
        val prefs = readPrefs()
        return PracticeJsonCodec.decodeMistakes(prefs[mistakesKey])
            .sortedByDescending { it.recordedAtEpochMs }
    }

    override suspend fun resolveMistake(mistakeId: String, nowMs: Long): Int {
        var awarded = 0
        dataStore.edit { prefs ->
            val current = PracticeJsonCodec.decodeMistakes(prefs[mistakesKey])
            val filtered = current.filterNot { it.id == mistakeId }
            if (filtered.size != current.size) {
                prefs[mistakesKey] = PracticeJsonCodec.encodeMistakes(filtered)
                awarded = XpCalculator.XP_MISTAKE_RESOLVED
                prefs[totalXpKey] = (prefs[totalXpKey] ?: 0) + awarded
            }
        }
        return awarded
    }

    override suspend fun removeMistake(mistakeId: String) {
        dataStore.edit { prefs ->
            val current = PracticeJsonCodec.decodeMistakes(prefs[mistakesKey])
            val filtered = current.filterNot { it.id == mistakeId }
            if (filtered.size != current.size) {
                prefs[mistakesKey] = PracticeJsonCodec.encodeMistakes(filtered)
            }
        }
    }

    override suspend fun clearAllMistakes() {
        dataStore.edit { prefs ->
            prefs.remove(mistakesKey)
        }
    }

    override suspend fun getStudiedLessonIds(moduleKey: String): Set<String> {
        val prefs = readPrefs()
        return decodeLessonSet(prefs[studiedLessonsKey(moduleKey)])
    }

    override suspend fun toggleLessonStudied(
        moduleKey: String,
        lessonId: String,
        studied: Boolean,
        nowMs: Long
    ): Int {
        var awarded = 0
        dataStore.edit { prefs ->
            val set = decodeLessonSet(prefs[studiedLessonsKey(moduleKey)]).toMutableSet()
            if (studied) {
                if (set.add(lessonId)) {
                    awarded = XpCalculator.XP_PER_LESSON_STUDIED
                    prefs[totalXpKey] = (prefs[totalXpKey] ?: 0) + awarded
                }
            } else {
                set.remove(lessonId)
            }
            prefs[studiedLessonsKey(moduleKey)] = set.joinToString(LEGACY_SEPARATOR)
            prefs[lastUsedKey(moduleKey)] = nowMs
        }
        return awarded
    }

    override suspend fun recordToolUse(moduleKey: String, nowMs: Long) {
        dataStore.edit { prefs ->
            val key = toolUseKey(moduleKey)
            prefs[key] = (prefs[key] ?: 0) + 1
            prefs[lastUsedKey(moduleKey)] = nowMs
        }
    }

    override suspend fun getTotalXp(): Int = readPrefs()[totalXpKey] ?: 0

    override suspend fun getLevelProgress(): LevelProgress = XpCalculator.levelProgress(getTotalXp())

    override suspend fun getAllSectionProgress(): Map<SectionId, SectionProgressSnapshot> =
        SectionCatalog.allSections.associate { section ->
            val key = SectionProgressCalculator.progressKeyFor(section.id)
            val stats = getStats(key)
            section.id to SectionProgressCalculator.snapshotFor(section.id, stats)
        }

    override suspend fun clearAllProgress() {
        cacheMutex.withLock {
            hashCache.clear()
            skillCache.clear()
            dataStore.edit { prefs ->
                prefs.clear()
            }
        }
    }

    companion object {
        private const val LEGACY_SEPARATOR = "\n"

        @Volatile
        private var instance: DataStorePracticeHistoryBackend? = null

        fun getInstance(context: Context): DataStorePracticeHistoryBackend =
            instance ?: synchronized(this) {
                instance ?: DataStorePracticeHistoryBackend(
                    dataStore = context.applicationContext.practiceHistoryDataStore
                ).also { instance = it }
            }

        /**
         * Creates an instance bound to a caller-supplied [DataStore] (e.g., file-backed test store).
         */
        fun createWithDataStore(
            dataStore: DataStore<Preferences>,
            maxPerModule: Int = PracticeEngine.DEFAULT_MAX_HISTORY_PER_MODULE,
            maxMistakes: Int = PracticeEngine.MAX_MISTAKES_NOTEBOOK
        ): DataStorePracticeHistoryBackend = DataStorePracticeHistoryBackend(
            dataStore = dataStore,
            maxPerModule = maxPerModule,
            maxMistakes = maxMistakes
        )

        private fun decodeLessonSet(raw: String?): Set<String> {
            if (raw.isNullOrBlank()) return emptySet()
            return raw.split(LEGACY_SEPARATOR).filter { it.isNotBlank() }.toSet()
        }

        private fun upsertMistake(
            existing: List<MistakeEntry>,
            moduleKey: String,
            question: GeneratedQuestion,
            wrongOptionIndex: Int,
            nowMs: Long,
            maxMistakes: Int
        ): List<MistakeEntry> {
            val fpHash = FingerprintHasher.hash64(question.semanticFingerprint)
            val mutable = existing.toMutableList()
            val prevIdx = mutable.indexOfFirst {
                it.moduleKey == moduleKey && FingerprintHasher.hash64(it.question.semanticFingerprint) == fpHash
            }
            val nextEntry = MistakeEntry(
                id = "m_${moduleKey}_${fpHash.toString(36)}",
                moduleKey = moduleKey,
                question = question,
                wrongOptionIndex = wrongOptionIndex,
                recordedAtEpochMs = nowMs,
                reviewAttempts = if (prevIdx >= 0) mutable[prevIdx].reviewAttempts + 1 else 0
            )
            if (prevIdx >= 0) {
                mutable.removeAt(prevIdx)
            }
            mutable.add(nextEntry)
            while (mutable.size > maxMistakes) {
                mutable.removeAt(0)
            }
            return mutable
        }
    }
}

private fun trimOldest(set: LinkedHashSet<Long>, maxPerModule: Int) {
    if (maxPerModule >= Int.MAX_VALUE) return
    val safeCap = maxPerModule.coerceAtLeast(1)
    while (set.size > safeCap) {
        val iter = set.iterator()
        if (iter.hasNext()) {
            iter.next()
            iter.remove()
        } else break
    }
}
