package com.r.m.f.r.core.practice

import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.feature.reference.geometry.GeometryPracticeTemplates
import com.r.m.f.r.feature.reference.polygons.ShapePropertiesTemplates
import com.r.m.f.r.feature.reference.units.MeasurementPracticeTemplates
import kotlin.math.roundToInt

/**
 * Deterministic 64-bit FNV-1a + SplitMix64 fingerprint hashing for compact bounded storage.
 * Guarantees non-zero positive/negative 64-bit Long hashes with base-36 serialization.
 */
object FingerprintHasher {
    private const val FNV_OFFSET_BASIS = -3750763034362895579L // 0xcbf29ce484222325UL
    private const val FNV_PRIME = 1099511628211L // 0x100000001b3UL

    fun hash64(rawFingerprint: String): Long {
        val normalized = PracticeEngine.normalizeToken(rawFingerprint)
        var hash = FNV_OFFSET_BASIS
        for (i in normalized.indices) {
            val code = normalized[i].code.toLong()
            hash = hash xor (code and 0xFFL)
            hash *= FNV_PRIME
            if (code > 0xFFL) {
                hash = hash xor ((code ushr 8) and 0xFFL)
                hash *= FNV_PRIME
            }
        }
        // Extra avalanche pass (SplitMix64 finalizer) to minimize clustering
        hash = hash xor (hash ushr 30)
        hash *= -4658895280553007687L
        hash = hash xor (hash ushr 27)
        hash *= -7723592293110705685L
        hash = hash xor (hash ushr 31)
        return if (hash == 0L) 1L else hash
    }

    fun encodeSet(hashes: Collection<Long>): String =
        hashes.joinToString(separator = ",") { it.toString(36) }

    fun decodeSet(raw: String?): LinkedHashSet<Long> {
        val result = LinkedHashSet<Long>()
        if (raw.isNullOrBlank()) return result
        for (token in raw.split(',')) {
            val clean = token.trim()
            if (clean.isEmpty()) continue
            clean.toLongOrNull(36)?.let { result.add(it) }
        }
        return result
    }
}

/**
 * Leitner box and adaptive difficulty state transitions.
 */
object AdaptiveDifficultyEngine {
    const val MAX_LEITNER_BOX = 5
    const val CORRECT_STREAK_TO_STEP_UP = 3
    const val WRONG_STREAK_TO_STEP_DOWN = 2

    fun updateSkillMastery(
        previous: SkillMasteryStats?,
        skillTag: String,
        isCorrect: Boolean,
        nowMs: Long
    ): SkillMasteryStats {
        val base = previous ?: SkillMasteryStats(skillTag = skillTag)
        val nextBox = if (isCorrect) {
            (base.leitnerBox + 1).coerceAtMost(MAX_LEITNER_BOX)
        } else {
            (base.leitnerBox - 2).coerceAtLeast(0)
        }
        return base.copy(
            attempts = base.attempts + 1,
            correct = base.correct + if (isCorrect) 1 else 0,
            leitnerBox = nextBox,
            lastPracticedEpochMs = nowMs
        )
    }

    fun recordOutcome(
        state: AdaptiveDifficultyState,
        isCorrect: Boolean
    ): Pair<AdaptiveDifficultyState, DifficultyLevel?> {
        if (state.mode != DifficultyMode.ADAPTIVE) {
            return state to null
        }
        return if (isCorrect) {
            val nextCorrect = state.consecutiveCorrect + 1
            if (nextCorrect >= CORRECT_STREAK_TO_STEP_UP && state.currentLevel != DifficultyLevel.HARD) {
                val stepped = when (state.currentLevel) {
                    DifficultyLevel.EASY -> DifficultyLevel.MEDIUM
                    DifficultyLevel.MEDIUM, DifficultyLevel.HARD -> DifficultyLevel.HARD
                }
                state.copy(
                    currentLevel = stepped,
                    consecutiveCorrect = 0,
                    consecutiveWrong = 0
                ) to stepped
            } else {
                state.copy(
                    consecutiveCorrect = nextCorrect,
                    consecutiveWrong = 0
                ) to null
            }
        } else {
            val nextWrong = state.consecutiveWrong + 1
            if (nextWrong >= WRONG_STREAK_TO_STEP_DOWN && state.currentLevel != DifficultyLevel.EASY) {
                val stepped = when (state.currentLevel) {
                    DifficultyLevel.HARD -> DifficultyLevel.MEDIUM
                    DifficultyLevel.MEDIUM, DifficultyLevel.EASY -> DifficultyLevel.EASY
                }
                state.copy(
                    currentLevel = stepped,
                    consecutiveCorrect = 0,
                    consecutiveWrong = 0
                ) to stepped
            } else {
                state.copy(
                    consecutiveCorrect = 0,
                    consecutiveWrong = nextWrong
                ) to null
            }
        }
    }

    fun targetDifficultyFilter(state: AdaptiveDifficultyState): DifficultyLevel? = when (state.mode) {
        DifficultyMode.ADAPTIVE -> state.currentLevel
        DifficultyMode.ALL -> null
        DifficultyMode.EASY -> DifficultyLevel.EASY
        DifficultyMode.MEDIUM -> DifficultyLevel.MEDIUM
        DifficultyMode.HARD -> DifficultyLevel.HARD
    }
}

/**
 * Generates progressive 3-stage Persian hints from each question's objective, steps, and explanation.
 */
data class ThreeStageHint(
    val stage1Clue: String,
    val stage2Method: String,
    val stage3FullSolution: String
)

object QuestionHintResolver {
    fun resolve(question: GeneratedQuestion): ThreeStageHint {
        val objectiveClue = question.learningObjective?.takeIf { it.isNotBlank() }?.let {
            "نکتهٔ کلیدی ($it): به رابطهٔ بین داده‌های مسئله و خواستهٔ سؤال دقت کن."
        } ?: "نکتهٔ کلیدی: داده‌های مسئله را با دقت بخوان و به عملیات اصلی توجه کن."

        val stage1 = if (question.steps.size >= 2) {
            "سرنخ شروع: ${question.steps.first()}"
        } else {
            objectiveClue
        }

        val stage2 = when {
            question.steps.size >= 2 -> {
                val methodSteps = question.steps.dropLast(1)
                "روش حل:\n" + methodSteps.mapIndexed { i, step -> "${i + 1}. $step" }.joinToString("\n")
            }
            question.steps.size == 1 -> "روش حل: ${question.steps.first()}"
            else -> objectiveClue
        }

        val stage3 = buildString {
            append("حل کامل:")
            if (question.steps.isNotEmpty()) {
                append('\n')
                append(question.steps.mapIndexed { i, s -> "${i + 1}. $s" }.joinToString("\n"))
            }
            append('\n')
            append(question.explanation)
        }

        return ThreeStageHint(
            stage1Clue = stage1,
            stage2Method = stage2,
            stage3FullSolution = stage3
        )
    }
}

/**
 * Pure non-negative XP & level progression model.
 */
object XpCalculator {
    const val XP_PRACTICE_NO_HINT = 20
    const val XP_PRACTICE_ONE_HINT = 15
    const val XP_PRACTICE_TWO_HINTS = 10
    const val XP_PRACTICE_THREE_HINTS = 5
    const val XP_PER_LESSON_STUDIED = 25
    const val XP_MISTAKE_RESOLVED = 15
    const val XP_QUIZ_PER_CORRECT = 15
    const val XP_QUIZ_THREE_STARS_BONUS = 30
    const val XP_QUIZ_TWO_STARS_BONUS = 15

    fun xpForPracticeAnswer(isCorrect: Boolean, hintsUsed: Int): Int {
        if (!isCorrect) return 0
        return when (hintsUsed.coerceIn(0, 3)) {
            0 -> XP_PRACTICE_NO_HINT
            1 -> XP_PRACTICE_ONE_HINT
            2 -> XP_PRACTICE_TWO_HINTS
            else -> XP_PRACTICE_THREE_HINTS
        }
    }

    fun starsForQuiz(score: Int, total: Int): Int {
        if (total <= 0) return 0
        val ratio = score.toFloat() / total.toFloat()
        return when {
            ratio >= 0.85f -> 3
            ratio >= 0.65f -> 2
            ratio >= 0.45f -> 1
            else -> 0
        }
    }

    fun xpForQuizSubmission(score: Int, total: Int): Int {
        val safeScore = score.coerceAtLeast(0)
        val base = safeScore * XP_QUIZ_PER_CORRECT
        val bonus = when (starsForQuiz(safeScore, total)) {
            3 -> XP_QUIZ_THREE_STARS_BONUS
            2 -> XP_QUIZ_TWO_STARS_BONUS
            else -> 0
        }
        return base + bonus
    }

    /**
     * Progressive threshold: level L requires 50 * (L - 1) * L total XP.
     * L1: 0..99, L2: 100..299, L3: 300..599, L4: 600..999, ...
     */
    fun xpThresholdForLevel(level: Int): Int {
        val safe = level.coerceAtLeast(1)
        return 50 * (safe - 1) * safe
    }

    fun levelProgress(totalXp: Int): LevelProgress {
        val safeXp = totalXp.coerceAtLeast(0)
        var level = 1
        while (xpThresholdForLevel(level + 1) <= safeXp) {
            level++
        }
        val startXp = xpThresholdForLevel(level)
        val nextXp = xpThresholdForLevel(level + 1)
        val span = (nextXp - startXp).coerceAtLeast(1)
        val fraction = ((safeXp - startXp).toFloat() / span.toFloat()).coerceIn(0f, 1f)
        return LevelProgress(
            totalXp = safeXp,
            level = level,
            currentLevelStartXp = startXp,
            nextLevelStartXp = nextXp,
            progressInLevel = fraction
        )
    }
}

/**
 * Canonical mapping and real progress computation for all 28 sections.
 */
data class SectionProgressMeta(
    val sectionId: SectionId,
    val moduleKey: String,
    val totalLessons: Int,
    val hasPractice: Boolean,
    val hasQuiz: Boolean
)

object SectionProgressCalculator {

    fun metaFor(sectionId: SectionId): SectionProgressMeta {
        val learningModuleId = when (sectionId) {
            SectionId.LEVEL_17 -> LearningModuleId.FRACTIONS
            SectionId.LEVEL_18 -> LearningModuleId.DECIMALS
            SectionId.LEVEL_19 -> LearningModuleId.RATIO
            SectionId.LEVEL_20 -> LearningModuleId.PERCENTAGE
            SectionId.LEVEL_21 -> LearningModuleId.POWERS_ROOTS
            SectionId.LEVEL_22 -> LearningModuleId.INTEGERS_RATIONALS
            SectionId.LEVEL_23 -> LearningModuleId.ALGEBRA_EQUATIONS
            SectionId.LEVEL_24 -> LearningModuleId.PATTERNS_SEQUENCES
            SectionId.LEVEL_25 -> LearningModuleId.LINES_ANGLES_TRIANGLES
            SectionId.LEVEL_26 -> LearningModuleId.COORDINATE_GRAPHS
            SectionId.LEVEL_27 -> LearningModuleId.STATISTICS_PROBABILITY
            SectionId.LEVEL_28 -> LearningModuleId.SETS_NUMBER_SYSTEMS
            SectionId.LEVEL_29 -> LearningModuleId.PRIMARY_COUNTING_100
            SectionId.LEVEL_30 -> LearningModuleId.PRIMARY_ADD_SUB
            SectionId.LEVEL_31 -> LearningModuleId.PRIMARY_MULT_DIV
            SectionId.LEVEL_32 -> LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR
            SectionId.LEVEL_33 -> LearningModuleId.PRIMARY_MONEY_SHOPPING
            SectionId.LEVEL_34 -> LearningModuleId.PRIMARY_SHAPES_SYMMETRY
            SectionId.LEVEL_35 -> LearningModuleId.PRIMARY_MEASUREMENT_UNITS
            SectionId.LEVEL_36 -> LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME
            SectionId.LEVEL_37 -> LearningModuleId.PRIMARY_ROUNDING_ESTIMATION
            SectionId.LEVEL_38 -> LearningModuleId.PRIMARY_CHARTS_DATA
            SectionId.LEVEL_39 -> LearningModuleId.PRIMARY_PATTERNS
            SectionId.LEVEL_40 -> LearningModuleId.PRIMARY_PROBLEM_SOLVING
            SectionId.LEVEL_41 -> LearningModuleId.MIDDLE_VECTORS
            SectionId.LEVEL_42 -> LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY
            SectionId.LEVEL_43 -> LearningModuleId.MIDDLE_POLYGONS_ANGLES
            SectionId.LEVEL_44 -> LearningModuleId.MIDDLE_CIRCLE_ANGLES
            SectionId.LEVEL_45 -> LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE
            SectionId.LEVEL_46 -> LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES
            SectionId.LEVEL_47 -> LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS
            SectionId.LEVEL_48 -> LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS
            SectionId.LEVEL_49 -> LearningModuleId.MIDDLE_LINEAR_SYSTEMS
            SectionId.LEVEL_50 -> LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS
            SectionId.LEVEL_51 -> LearningModuleId.MIDDLE_IRRATIONAL_REALS
            SectionId.LEVEL_52 -> LearningModuleId.MIDDLE_GEOMETRIC_PROOF
            SectionId.LEVEL_53 -> LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS
            SectionId.LEVEL_54 -> LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS
            SectionId.LEVEL_55 -> LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES
            SectionId.LEVEL_56 -> LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING
            SectionId.LEVEL_57 -> LearningModuleId.MIDDLE_TRANSFORMATIONS
            SectionId.LEVEL_58 -> LearningModuleId.MIDDLE_COUNTING_PROB_EXT
            else -> null
        }
        if (sectionId == SectionId.LEVEL_59) {
            return SectionProgressMeta(
                sectionId = sectionId,
                moduleKey = "formula_notebook",
                totalLessons = 0,
                hasPractice = false,
                hasQuiz = false
            )
        }
        if (learningModuleId != null) {
            val module = LearningContentRepository.getModule(learningModuleId)
            return SectionProgressMeta(
                sectionId = sectionId,
                moduleKey = learningModuleId.wireId,
                totalLessons = module.lessons.size,
                hasPractice = true,
                hasQuiz = learningModuleId.isPhase8Module
            )
        }
        val refId = ReferenceSectionId.fromSectionId(sectionId)
            ?: error("Unknown SectionId: $sectionId")
        val key = when (refId) {
            ReferenceSectionId.GEOMETRY_FORMULAS -> GeometryPracticeTemplates.MODULE_KEY
            ReferenceSectionId.MEASUREMENT_UNITS -> MeasurementPracticeTemplates.MODULE_KEY
            ReferenceSectionId.POLYGON_PROPERTIES -> ShapePropertiesTemplates.MODULE_KEY
            else -> refId.wireId
        }
        val hasPractice = refId == ReferenceSectionId.GEOMETRY_FORMULAS ||
            refId == ReferenceSectionId.MEASUREMENT_UNITS ||
            refId == ReferenceSectionId.POLYGON_PROPERTIES
        return SectionProgressMeta(
            sectionId = sectionId,
            moduleKey = key,
            totalLessons = 0,
            hasPractice = hasPractice,
            hasQuiz = false
        )
    }

    fun progressKeyFor(sectionId: SectionId): String = metaFor(sectionId).moduleKey

    fun sectionProgress(
        sectionId: SectionId,
        stats: ModulePracticeStats
    ): Float {
        val meta = metaFor(sectionId)
        return computeFraction(meta, stats)
    }

    fun computeFraction(
        meta: SectionProgressMeta,
        stats: ModulePracticeStats
    ): Float {
        val practiceScore = if (meta.hasPractice) {
            val volumeFactor = (stats.totalAnswered.coerceAtMost(12) / 12f)
            val accuracyFactor = if (stats.totalAnswered == 0) 0f
            else (stats.totalCorrect.toFloat() / stats.totalAnswered.toFloat()).coerceIn(0f, 1f)
            (0.6f * volumeFactor + 0.4f * accuracyFactor * volumeFactor).coerceIn(0f, 1f)
        } else 0f

        val toolFactor = (stats.toolUseCount.coerceAtMost(3) / 3f).coerceIn(0f, 1f)

        return if (meta.totalLessons > 0) {
            val lessonFactor = (stats.studiedLessonsCount.toFloat() / meta.totalLessons.toFloat()).coerceIn(0f, 1f)
            if (meta.hasQuiz) {
                val quizFactor = (stats.bestQuizStars.coerceIn(0, 3) / 3f)
                (0.40f * lessonFactor + 0.35f * practiceScore + 0.25f * quizFactor).coerceIn(0f, 1f)
            } else {
                (0.50f * lessonFactor + 0.50f * practiceScore).coerceIn(0f, 1f)
            }
        } else {
            if (meta.hasPractice) {
                (0.40f * toolFactor + 0.60f * practiceScore).coerceIn(0f, 1f)
            } else {
                toolFactor
            }
        }
    }

    fun snapshotFor(sectionId: SectionId, stats: ModulePracticeStats): SectionProgressSnapshot {
        val meta = metaFor(sectionId)
        return SectionProgressSnapshot(
            sectionId = sectionId,
            moduleKey = meta.moduleKey,
            studiedLessonsCount = stats.studiedLessonsCount,
            totalLessonsCount = meta.totalLessons,
            totalAnswered = stats.totalAnswered,
            totalCorrect = stats.totalCorrect,
            bestQuizStars = stats.bestQuizStars,
            toolUseCount = stats.toolUseCount,
            lastUsedEpochMs = stats.lastUsedEpochMs,
            progressFraction = computeFraction(meta, stats)
        )
    }

    fun toPercent(fraction: Float): Int = (fraction.coerceIn(0f, 1f) * 100f).roundToInt()
}
