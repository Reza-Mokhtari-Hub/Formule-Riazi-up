package com.r.m.f.r.core.practice

import com.r.m.f.r.domain.math.Rational
import kotlin.random.Random

/**
 * Shared non-repeating parametric practice session engine used across all modules
 * (LEVEL_1, LEVEL_3, LEVEL_11, LEVEL_17..LEVEL_28).
 *
 * Phase 2 upgrades:
 * - Lazy record-on-answer: [recordToHistory] defaults to false so simply opening a module or
 *   generating questions never consumes unseen fingerprints until the user answers.
 * - O(1) compact 64-bit hash lookups without creating full `historical + session` set copies.
 * - Separate [PracticePool.PRACTICE] and [PracticePool.QUIZ] history pools.
 * - Leitner-box & recency-weighted template prioritization so weak skills appear sooner.
 * - Smart Review mode: when unseen questions for the pool are exhausted, [enableSmartReview]
 *   seamlessly surfaces fresh parameterizations from weak/missed skills instead of a dead end.
 */
object PracticeEngine {

    const val PERMANENT_HISTORY_UNBOUNDED = Int.MAX_VALUE
    const val DEFAULT_MAX_HISTORY_PER_MODULE = 3000
    const val MAX_MISTAKES_NOTEBOOK = 100
    const val DEFAULT_PRACTICE_COUNT = 8
    const val DEFAULT_QUIZ_COUNT = 6

    suspend fun generateSession(
        moduleKey: String,
        templates: List<QuestionTemplate>,
        history: PracticeHistoryBackend,
        count: Int = DEFAULT_PRACTICE_COUNT,
        difficultyFilter: DifficultyLevel? = null,
        random: Random = Random.Default,
        recordToHistory: Boolean = false,
        pool: PracticePool = PracticePool.PRACTICE,
        enableSmartReview: Boolean = false
    ): List<GeneratedQuestion> = generateSessionOutcome(
        moduleKey = moduleKey,
        templates = templates,
        history = history,
        count = count,
        difficultyFilter = difficultyFilter,
        random = random,
        recordToHistory = recordToHistory,
        pool = pool,
        enableSmartReview = enableSmartReview
    ).questions

    suspend fun generateSessionOutcome(
        moduleKey: String,
        templates: List<QuestionTemplate>,
        history: PracticeHistoryBackend,
        count: Int = DEFAULT_PRACTICE_COUNT,
        difficultyFilter: DifficultyLevel? = null,
        random: Random = Random.Default,
        recordToHistory: Boolean = false,
        pool: PracticePool = PracticePool.PRACTICE,
        enableSmartReview: Boolean = true,
        nowMs: Long = System.currentTimeMillis()
    ): PracticeSessionOutcome {
        val candidatePool = if (difficultyFilter == null) {
            templates
        } else {
            templates.filter { it.difficulty == difficultyFilter }.ifEmpty { templates }
        }
        val historicalHashes = history.getSeenHashes(moduleKey, pool)
        val skillMastery = history.getSkillMastery(moduleKey)

        if (candidatePool.isEmpty() || count <= 0) {
            return PracticeSessionOutcome(
                questions = emptyList(),
                isPoolExhausted = candidatePool.isEmpty(),
                totalSeenInModule = historicalHashes.size,
                isSmartReviewActive = false
            )
        }

        val sessionHashes = HashSet<Long>(count * 2)
        val selected = ArrayList<GeneratedQuestion>(count)
        val newlyRecordedFingerprints = ArrayList<String>(count)

        val prioritizedOrder = buildWeightedCandidateOrder(
            pool = candidatePool,
            skillMastery = skillMastery,
            count = count,
            random = random,
            nowMs = nowMs
        )

        // Pass 1: skill-balanced & Leitner-weighted unseen generation
        for (template in prioritizedOrder) {
            if (selected.size >= count) break
            val generated = tryGenerateUnique(
                template = template,
                historicalHashes = historicalHashes,
                sessionHashes = sessionHashes,
                maxAttempts = 24,
                random = random
            )
            if (generated != null) {
                val fpHash = FingerprintHasher.hash64(generated.semanticFingerprint)
                selected.add(generated)
                sessionHashes.add(fpHash)
                newlyRecordedFingerprints.add(generated.semanticFingerprint)
            }
        }

        // Pass 2: exhaustive backup sweep across every template in pool for remaining unseen variants
        if (selected.size < count) {
            for (template in candidatePool.shuffled(random)) {
                if (selected.size >= count) break
                val generated = tryGenerateUnique(
                    template = template,
                    historicalHashes = historicalHashes,
                    sessionHashes = sessionHashes,
                    maxAttempts = 40,
                    random = random
                )
                if (generated != null) {
                    val fpHash = FingerprintHasher.hash64(generated.semanticFingerprint)
                    selected.add(generated)
                    sessionHashes.add(fpHash)
                    newlyRecordedFingerprints.add(generated.semanticFingerprint)
                }
            }
        }

        val unseenExhausted = selected.size < count
        var smartReviewActive = false

        // Pass 3: Smart Review mode when unseen pool is exhausted — prioritize weak/missed skills
        if (unseenExhausted && enableSmartReview) {
            smartReviewActive = true
            val weakOrderedPool = candidatePool.sortedWith(
                compareBy<QuestionTemplate> { templateWeightScore(skillMastery[it.skillTag], nowMs) }
                    .thenBy { random.nextDouble() }
            ).asReversed()

            for (template in weakOrderedPool) {
                if (selected.size >= count) break
                val reviewQ = tryGenerateUnique(
                    template = template,
                    historicalHashes = emptySet(), // allow re-visiting historical parameterizations in Smart Review
                    sessionHashes = sessionHashes,
                    maxAttempts = 24,
                    random = random
                )
                if (reviewQ != null) {
                    val fpHash = FingerprintHasher.hash64(reviewQ.semanticFingerprint)
                    selected.add(reviewQ)
                    sessionHashes.add(fpHash)
                }
            }

            // If a small test pool still has fewer distinct items than count, relax session hash only as last resort
            if (selected.isEmpty()) {
                for (template in weakOrderedPool) {
                    if (selected.size >= count) break
                    val candidate = runCatching { template.generator(random) }.getOrNull()
                    if (candidate != null && candidate.isValid()) {
                        selected.add(candidate)
                    }
                }
            }
        }

        if (recordToHistory && newlyRecordedFingerprints.isNotEmpty()) {
            history.recordSeenFingerprints(moduleKey, newlyRecordedFingerprints, pool)
        }

        val totalSeen = if (recordToHistory) {
            historicalHashes.size + newlyRecordedFingerprints.size
        } else {
            historicalHashes.size
        }

        return PracticeSessionOutcome(
            questions = selected,
            isPoolExhausted = unseenExhausted,
            totalSeenInModule = totalSeen,
            isSmartReviewActive = smartReviewActive && selected.isNotEmpty()
        )
    }

    /**
     * Computes prioritization weight for a skill tag:
     * Higher weight => weaker mastery / lower Leitner box / lower accuracy / practiced less recently.
     */
    internal fun templateWeightScore(stats: SkillMasteryStats?, nowMs: Long): Double {
        if (stats == null || stats.attempts == 0) {
            return 6.0 // New or unpracticed skill gets high initial priority
        }
        val boxPenalty = (AdaptiveDifficultyEngine.MAX_LEITNER_BOX - stats.leitnerBox).coerceIn(0, 5) * 1.5
        val accuracyPenalty = (1.0 - stats.accuracy) * 3.0
        val elapsedHours = ((nowMs - stats.lastPracticedEpochMs).coerceAtLeast(0L) / 3_600_000.0).coerceAtMost(72.0)
        val recencyBoost = (elapsedHours / 24.0)
        return 1.0 + boxPenalty + accuracyPenalty + recencyBoost
    }

    private fun buildWeightedCandidateOrder(
        pool: List<QuestionTemplate>,
        skillMastery: Map<String, SkillMasteryStats>,
        count: Int,
        random: Random,
        nowMs: Long
    ): List<QuestionTemplate> {
        val groups = pool.groupBy { it.skillTag }.entries.map { (skillTag, list) ->
            val weight = templateWeightScore(skillMastery[skillTag], nowMs)
            // Weighted random key (Efraimidis-Spirakis style): u^(1/w)
            val u = random.nextDouble().coerceIn(1e-6, 1.0)
            val sortKey = Math.pow(u, 1.0 / weight)
            sortKey to list.shuffled(random)
        }.sortedByDescending { it.first }
            .map { it.second }

        val candidateOrder = ArrayList<QuestionTemplate>(pool.size * 3)
        var round = 0
        while (candidateOrder.size < maxOf(count * 4, pool.size * 2)) {
            var addedAny = false
            for (group in groups) {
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
        return candidateOrder
    }

    private fun tryGenerateUnique(
        template: QuestionTemplate,
        historicalHashes: Set<Long>,
        sessionHashes: Set<Long>,
        maxAttempts: Int,
        random: Random
    ): GeneratedQuestion? {
        repeat(maxAttempts) {
            val candidate = runCatching { template.generator(random) }.getOrNull()
            if (candidate != null && candidate.isValid()) {
                val h = FingerprintHasher.hash64(candidate.semanticFingerprint)
                if (h !in historicalHashes && h !in sessionHashes) {
                    return candidate
                }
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
 * Fast in-memory session cache complemented by DataStore [SavedPracticeSession] / [SavedQuizSession]
 * persistence for survival across process death as well as theme/configuration changes.
 */
object PracticeSessionCache {
    data class CachedPractice(
        val difficultyFilter: DifficultyLevel? = null,
        val outcome: PracticeSessionOutcome,
        val selectedAnswers: Map<String, Int> = emptyMap(),
        val hintsRevealed: Map<String, Int> = emptyMap(),
        val difficultyMode: DifficultyMode = DifficultyMode.ADAPTIVE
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
    fun recordHintRevealed(moduleKey: String, questionId: String, stage: Int) {
        val current = practiceCache[moduleKey] ?: return
        val prev = current.hintsRevealed[questionId] ?: 0
        if (stage > prev) {
            practiceCache[moduleKey] = current.copy(
                hintsRevealed = current.hintsRevealed + (questionId to stage)
            )
        }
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
