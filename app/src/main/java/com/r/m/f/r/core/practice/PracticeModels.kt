package com.r.m.f.r.core.practice

import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

enum class DifficultyLevel(val labelFa: String) {
    EASY("آسان"),
    MEDIUM("متوسط"),
    HARD("سخت")
}

enum class PracticePool(val keySuffix: String) {
    PRACTICE("p"),
    QUIZ("q")
}

enum class DifficultyMode(val labelFa: String) {
    ADAPTIVE("تطبیقی (هوشمند)"),
    ALL("همه سطوح"),
    EASY("آسان"),
    MEDIUM("متوسط"),
    HARD("سخت");

    fun toManualFilterOrNull(): DifficultyLevel? = when (this) {
        ADAPTIVE, ALL -> null
        EASY -> DifficultyLevel.EASY
        MEDIUM -> DifficultyLevel.MEDIUM
        HARD -> DifficultyLevel.HARD
    }
}

/**
 * A single generated, validated math practice question produced by a parametric template.
 * [semanticFingerprint] captures the canonical mathematical identity of the problem
 * so equivalent rewrites are detected as duplicates.
 */
data class GeneratedQuestion(
    val id: String,
    val templateId: String,
    val moduleKey: String,
    val skillTag: String,
    val difficulty: DifficultyLevel,
    val semanticFingerprint: String,
    val prompt: String,
    val mathExpression: String? = null,
    val options: List<String>,
    val correctOptionIndex: Int,
    val steps: List<String>,
    val explanation: String,
    val visual: VisualSpec? = null,
    val learningObjective: String? = null
) {
    fun isValid(): Boolean =
        prompt.isNotBlank() &&
            options.size == 4 &&
            options.all { it.isNotBlank() } &&
            options.toSet().size == 4 &&
            correctOptionIndex in options.indices &&
            explanation.isNotBlank() &&
            semanticFingerprint.isNotBlank()
}

/**
 * Result of generating a non-repeating session.
 * [isPoolExhausted] is true when all distinct unseen canonical questions for the requested
 * pool/difficulty have already been seen.
 * [isSmartReviewActive] is true when smart review re-surfaced weak/missed skills cleanly
 * instead of hitting a dead-end empty screen.
 */
data class PracticeSessionOutcome(
    val questions: List<GeneratedQuestion>,
    val isPoolExhausted: Boolean,
    val totalSeenInModule: Int,
    val isSmartReviewActive: Boolean = false
)

/**
 * A reusable parametric question family capable of generating fresh questions.
 */
data class QuestionTemplate(
    val id: String,
    val moduleKey: String,
    val skillTag: String,
    val difficulty: DifficultyLevel,
    val generator: (Random) -> GeneratedQuestion
)

/**
 * Leitner box & accuracy tracking per skill tag within a module.
 */
data class SkillMasteryStats(
    val skillTag: String,
    val attempts: Int = 0,
    val correct: Int = 0,
    val leitnerBox: Int = 0,
    val lastPracticedEpochMs: Long = 0L
) {
    val accuracy: Float
        get() = if (attempts == 0) 0f else correct.toFloat() / attempts.toFloat()
}

/**
 * Adaptive difficulty progression state per module.
 * - 3 consecutive correct answers step up 1 difficulty level.
 * - 2 consecutive wrong answers step down 1 difficulty level.
 */
data class AdaptiveDifficultyState(
    val mode: DifficultyMode = DifficultyMode.ADAPTIVE,
    val currentLevel: DifficultyLevel = DifficultyLevel.MEDIUM,
    val consecutiveCorrect: Int = 0,
    val consecutiveWrong: Int = 0
)

/**
 * Stored entry in the Mistake Notebook (capped at 100 entries globally).
 */
data class MistakeEntry(
    val id: String,
    val moduleKey: String,
    val question: GeneratedQuestion,
    val wrongOptionIndex: Int,
    val recordedAtEpochMs: Long,
    val reviewAttempts: Int = 0
)

/**
 * Process-death resilient practice session snapshot.
 */
data class SavedPracticeSession(
    val moduleKey: String,
    val difficultyMode: DifficultyMode = DifficultyMode.ADAPTIVE,
    val activeLevel: DifficultyLevel = DifficultyLevel.MEDIUM,
    val questions: List<GeneratedQuestion> = emptyList(),
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val hintsRevealed: Map<String, Int> = emptyMap(),
    val isSmartReview: Boolean = false,
    val isPoolExhausted: Boolean = false
)

/**
 * Process-death resilient quiz session snapshot.
 */
data class SavedQuizSession(
    val moduleKey: String,
    val questions: List<GeneratedQuestion> = emptyList(),
    val answers: Map<String, Int> = emptyMap(),
    val submitted: Boolean = false,
    val isPoolExhausted: Boolean = false,
    val isSmartReview: Boolean = false
)

/**
 * Result returned after recording a student's answer to a practice question.
 */
data class AnswerRecordResult(
    val isCorrect: Boolean,
    val xpAwarded: Int,
    val totalXp: Int,
    val adaptiveState: AdaptiveDifficultyState,
    val levelChangedTo: DifficultyLevel? = null
)

/**
 * Result returned after submitting a quiz.
 */
data class QuizSubmissionResult(
    val score: Int,
    val total: Int,
    val stars: Int,
    val xpAwarded: Int,
    val totalXp: Int
)

/**
 * Summary of persistent practice and learning progress for a module/section.
 */
data class ModulePracticeStats(
    val moduleKey: String,
    val seenCount: Int = 0,
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val bestQuizScore: Int = 0,
    val bestQuizTotal: Int = 0,
    val quizSeenCount: Int = 0,
    val bestQuizStars: Int = 0,
    val studiedLessonsCount: Int = 0,
    val toolUseCount: Int = 0,
    val lastUsedEpochMs: Long = 0L,
    val masteryAverage: Float = 0f
)

data class SectionProgressSnapshot(
    val sectionId: SectionId,
    val moduleKey: String,
    val studiedLessonsCount: Int,
    val totalLessonsCount: Int,
    val totalAnswered: Int,
    val totalCorrect: Int,
    val bestQuizStars: Int,
    val toolUseCount: Int,
    val lastUsedEpochMs: Long,
    val progressFraction: Float
)

data class LevelProgress(
    val totalXp: Int,
    val level: Int,
    val currentLevelStartXp: Int,
    val nextLevelStartXp: Int,
    val progressInLevel: Float
)

/**
 * Helper for safely constructing shuffled 4-option multiple choice lists
 * with guaranteed unique distractors and exact tracking of the correct index.
 */
object ChoiceBuilder {
    fun buildChoices(
        correct: String,
        distractorCandidates: List<String>,
        random: Random,
        fallbackPrefix: String = ""
    ): Pair<List<String>, Int> {
        val uniqueDistractors = ArrayList<String>(3)
        for (candidate in distractorCandidates) {
            val trimmed = candidate.trim()
            if (trimmed.isNotEmpty() && trimmed != correct && trimmed !in uniqueDistractors) {
                uniqueDistractors.add(trimmed)
                if (uniqueDistractors.size == 3) break
            }
        }
        var extra = 1
        while (uniqueDistractors.size < 3) {
            val alt = if (fallbackPrefix.isNotEmpty()) "$fallbackPrefix $extra" else "گزینه $extra"
            if (alt != correct && alt !in uniqueDistractors) {
                uniqueDistractors.add(alt)
            }
            extra++
        }
        val all = (listOf(correct) + uniqueDistractors).shuffled(random)
        return all to all.indexOf(correct)
    }

    fun buildNumericChoices(
        correct: Long,
        offsets: List<Long> = listOf(-3, -2, -1, 1, 2, 3, 4, -4, 5, 10, -5),
        random: Random,
        formatter: (Long) -> String = { it.toString() }
    ): Pair<List<String>, Int> {
        val distractors = offsets.shuffled(random).map { formatter(correct + it) }
        return buildChoices(formatter(correct), distractors, random)
    }

    fun buildNumericChoices(
        correct: Int,
        offsets: List<Int> = listOf(-3, -2, -1, 1, 2, 3, 4, -4, 5, 10, -5),
        random: Random,
        formatter: (Int) -> String = { it.toString() }
    ): Pair<List<String>, Int> = buildNumericChoices(
        correct = correct.toLong(),
        offsets = offsets.map { it.toLong() },
        random = random,
        formatter = { formatter(it.toInt()) }
    )
}
