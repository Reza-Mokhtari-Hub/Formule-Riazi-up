package com.r.m.f.r.core.practice

import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

enum class DifficultyLevel(val labelFa: String) {
    EASY("آسان"),
    MEDIUM("متوسط"),
    HARD("سخت")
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
 * [isPoolExhausted] is true when all distinct canonical questions for the requested
 * pool/difficulty have already been seen and no unseen questions remain.
 */
data class PracticeSessionOutcome(
    val questions: List<GeneratedQuestion>,
    val isPoolExhausted: Boolean,
    val totalSeenInModule: Int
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
 * Summary of persistent practice progress for a module.
 */
data class ModulePracticeStats(
    val moduleKey: String,
    val seenCount: Int,
    val totalAnswered: Int,
    val totalCorrect: Int,
    val bestQuizScore: Int,
    val bestQuizTotal: Int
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
}
