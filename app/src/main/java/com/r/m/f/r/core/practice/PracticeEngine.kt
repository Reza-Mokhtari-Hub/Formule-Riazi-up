package com.r.m.f.r.core.practice

import com.r.m.f.r.domain.math.Rational
import kotlin.random.Random

/**
 * Shared non-repeating parametric practice session engine used across all modules
 * (LEVEL_1, LEVEL_3, LEVEL_11, LEVEL_17..LEVEL_28).
 *
 * Guarantees:
 * - Permanent semantic deduplication across sessions and restarts until user explicitly resets.
 * - NO silent duplicate fallback: if the finite pool for a filter/module is exhausted,
 *   [PracticeSessionOutcome.isPoolExhausted] is true so UI can invite the user to reset or change difficulty.
 * - Diverse skill coverage within each generated session.
 * - Strict validity check on every generated question (4 unique options, valid answer index).
 * - Session cache preserving active sessions across theme/font/configuration changes.
 */
object PracticeEngine {

    const val PERMANENT_HISTORY_UNBOUNDED = Int.MAX_VALUE
    const val DEFAULT_PRACTICE_COUNT = 8
    const val DEFAULT_QUIZ_COUNT = 6

    suspend fun generateSession(
        moduleKey: String,
        templates: List<QuestionTemplate>,
        history: PracticeHistoryBackend,
        count: Int = DEFAULT_PRACTICE_COUNT,
        difficultyFilter: DifficultyLevel? = null,
        random: Random = Random.Default,
        recordToHistory: Boolean = true
    ): List<GeneratedQuestion> = generateSessionOutcome(
        moduleKey = moduleKey,
        templates = templates,
        history = history,
        count = count,
        difficultyFilter = difficultyFilter,
        random = random,
        recordToHistory = recordToHistory
    ).questions

    suspend fun generateSessionOutcome(
        moduleKey: String,
        templates: List<QuestionTemplate>,
        history: PracticeHistoryBackend,
        count: Int = DEFAULT_PRACTICE_COUNT,
        difficultyFilter: DifficultyLevel? = null,
        random: Random = Random.Default,
        recordToHistory: Boolean = true
    ): PracticeSessionOutcome {
        val pool = if (difficultyFilter == null) {
            templates
        } else {
            templates.filter { it.difficulty == difficultyFilter }.ifEmpty { templates }
        }
        val historicalSeen = history.getSeenFingerprints(moduleKey)
        if (pool.isEmpty() || count <= 0) {
            return PracticeSessionOutcome(
                questions = emptyList(),
                isPoolExhausted = pool.isEmpty(),
                totalSeenInModule = historicalSeen.size
            )
        }

        val sessionSeen = HashSet<String>()
        val selected = ArrayList<GeneratedQuestion>(count)
        val newlyGeneratedFingerprints = ArrayList<String>(count)

        // Group templates by skill tag and shuffle for balanced multi-skill practice
        val templatesBySkill = pool.groupBy { it.skillTag }
            .values
            .map { it.shuffled(random).toMutableList() }
            .shuffled(random)

        val candidateOrder = ArrayList<QuestionTemplate>(pool.size * 3)
        var round = 0
        while (candidateOrder.size < maxOf(count * 4, pool.size * 2)) {
            var addedAny = false
            for (group in templatesBySkill) {
                if (round < group.size) {
                    candidateOrder.add(group[round])
                    addedAny = true
                }
            }
            if (!addedAny) {
                candidateOrder.addAll(pool.shuffled(random))
            }
            round++
        }

        // Strict single-pass + second thorough sweep across all pool templates forbidding BOTH historical and session duplicates
        for (template in candidateOrder) {
            if (selected.size >= count) break
            val generated = tryGenerateUnique(
                template = template,
                forbidden = historicalSeen + sessionSeen,
                maxAttempts = 24,
                random = random
            )
            if (generated != null) {
                selected.add(generated)
                sessionSeen.add(generated.semanticFingerprint)
                newlyGeneratedFingerprints.add(generated.semanticFingerprint)
            }
        }

        // Exhaustive backup sweep across every template in pool in case one template still has unseen parameters
        if (selected.size < count) {
            for (template in pool.shuffled(random)) {
                if (selected.size >= count) break
                val generated = tryGenerateUnique(
                    template = template,
                    forbidden = historicalSeen + sessionSeen,
                    maxAttempts = 40,
                    random = random
                )
                if (generated != null) {
                    selected.add(generated)
                    sessionSeen.add(generated.semanticFingerprint)
                    newlyGeneratedFingerprints.add(generated.semanticFingerprint)
                }
            }
        }

        if (recordToHistory && newlyGeneratedFingerprints.isNotEmpty()) {
            history.recordSeenFingerprints(moduleKey, newlyGeneratedFingerprints)
        }

        return PracticeSessionOutcome(
            questions = selected,
            isPoolExhausted = selected.size < count,
            totalSeenInModule = historicalSeen.size + newlyGeneratedFingerprints.size
        )
    }

    private fun tryGenerateUnique(
        template: QuestionTemplate,
        forbidden: Set<String>,
        maxAttempts: Int,
        random: Random
    ): GeneratedQuestion? {
        repeat(maxAttempts) {
            val candidate = runCatching { template.generator(random) }.getOrNull()
            if (candidate != null && candidate.isValid() && candidate.semanticFingerprint !in forbidden) {
                return candidate
            }
        }
        return null
    }

    /**
     * Generates a canonical commutative fingerprint for binary ops like `a + b` or `a × b`
     * so `2 + 5` and `5 + 2` collide as mathematically identical.
     */
    fun commutativeFingerprint(op: String, a: String, b: String): String {
        val na = normalizeToken(a)
        val nb = normalizeToken(b)
        val pair = if (na <= nb) "$na|$nb" else "$nb|$na"
        return "$op:$pair"
    }

    fun canonicalFractionKey(r: Rational): String = r.simplified().toDisplayString()

    fun normalizeToken(raw: String): String =
        raw.trim()
            .replace('\u200C', ' ')
            .replace(Regex("\\s+"), " ")
}

/**
 * Process-scoped cache preserving active practice/quiz questions and answers across
 * UI recompositions, theme switches, font-size changes, and Activity configuration recreations.
 * Only updated on explicit "generate fresh" or "reset history".
 */
object PracticeSessionCache {
    data class CachedPractice(
        val difficultyFilter: DifficultyLevel? = null,
        val outcome: PracticeSessionOutcome,
        val selectedAnswers: Map<String, Int> = emptyMap()
    )

    data class CachedQuiz(
        val outcome: PracticeSessionOutcome,
        val answers: Map<String, Int> = emptyMap(),
        val submitted: Boolean = false
    )

    private val practiceCache = mutableMapOf<String, CachedPractice>()
    private val quizCache = mutableMapOf<String, CachedQuiz>()

    @Synchronized
    fun getPractice(moduleKey: String): CachedPractice? = practiceCache[moduleKey]

    @Synchronized
    fun putPractice(moduleKey: String, state: CachedPractice) {
        practiceCache[moduleKey] = state
    }

    @Synchronized
    fun recordPracticeAnswer(moduleKey: String, questionId: String, optionIndex: Int) {
        val current = practiceCache[moduleKey] ?: return
        practiceCache[moduleKey] = current.copy(
            selectedAnswers = current.selectedAnswers + (questionId to optionIndex)
        )
    }

    @Synchronized
    fun clearPractice(moduleKey: String) {
        practiceCache.remove(moduleKey)
    }

    @Synchronized
    fun getQuiz(moduleKey: String): CachedQuiz? = quizCache[moduleKey]

    @Synchronized
    fun putQuiz(moduleKey: String, state: CachedQuiz) {
        quizCache[moduleKey] = state
    }

    @Synchronized
    fun clearQuiz(moduleKey: String) {
        quizCache.remove(moduleKey)
    }

    @Synchronized
    fun clearAllForModule(moduleKey: String) {
        practiceCache.remove(moduleKey)
        quizCache.remove(moduleKey)
    }
}
