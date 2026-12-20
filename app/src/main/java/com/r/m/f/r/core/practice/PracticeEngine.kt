package com.r.m.f.r.core.practice

import kotlin.random.Random

/**
 * Shared non-repeating parametric practice session engine used across all Phase 8 modules.
 *
 * Guarantees:
 * - Diverse skill coverage within each generated session.
 * - Semantic mathematical deduplication (both within a session and across persisted history).
 * - Strict validity check on every generated question (4 unique options, valid answer index).
 * - Safe bounded retry loop so generation always completes instantaneously.
 */
object PracticeEngine {

    const val MAX_HISTORY_PER_MODULE = 600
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
    ): List<GeneratedQuestion> {
        val pool = if (difficultyFilter == null) {
            templates
        } else {
            templates.filter { it.difficulty == difficultyFilter }.ifEmpty { templates }
        }
        if (pool.isEmpty() || count <= 0) return emptyList()

        val historicalSeen = history.getSeenFingerprints(moduleKey)
        val sessionSeen = HashSet<String>()
        val selected = ArrayList<GeneratedQuestion>(count)
        val newlyGeneratedFingerprints = ArrayList<String>(count)

        // Group templates by skill tag and shuffle for balanced multi-skill practice
        val templatesBySkill = pool.groupBy { it.skillTag }
            .values
            .map { it.shuffled(random).toMutableList() }
            .shuffled(random)

        val candidateOrder = ArrayList<QuestionTemplate>(pool.size)
        var round = 0
        while (candidateOrder.size < maxOf(count * 3, pool.size)) {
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

        // First pass: strictly avoid BOTH historical AND session-local mathematical duplicates
        for (template in candidateOrder) {
            if (selected.size >= count) break
            val generated = tryGenerateUnique(
                template = template,
                forbidden = historicalSeen + sessionSeen,
                maxAttempts = 18,
                random = random
            )
            if (generated != null) {
                selected.add(generated)
                sessionSeen.add(generated.semanticFingerprint)
                newlyGeneratedFingerprints.add(generated.semanticFingerprint)
            }
        }

        // Fallback pass (only if a tiny finite template pool is exhausted):
        // avoid duplicates within the current session so the user still gets a complete set.
        if (selected.size < count) {
            for (template in pool.shuffled(random)) {
                if (selected.size >= count) break
                val generated = tryGenerateUnique(
                    template = template,
                    forbidden = sessionSeen,
                    maxAttempts = 12,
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
        return selected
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
        val pair = if (a <= b) "$a|$b" else "$b|$a"
        return "$op:$pair"
    }
}
