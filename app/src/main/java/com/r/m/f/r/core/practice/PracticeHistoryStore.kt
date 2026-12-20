package com.r.m.f.r.core.practice

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import java.io.IOException

private val Context.practiceHistoryDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "formula_riazi_practice_history"
)

/**
 * Storage contract for persistent non-repeating question history and stats.
 * Pure interface keeps [PracticeEngine] 100% JVM-unit-testable without Android.
 */
interface PracticeHistoryBackend {
    suspend fun getSeenFingerprints(moduleKey: String): Set<String>
    suspend fun recordSeenFingerprints(moduleKey: String, fingerprints: Collection<String>)
    suspend fun recordAnswer(moduleKey: String, isCorrect: Boolean)
    suspend fun recordQuizResult(moduleKey: String, score: Int, total: Int)
    suspend fun getStats(moduleKey: String): ModulePracticeStats
    suspend fun clearModuleHistory(moduleKey: String)
}

/**
 * In-memory backend for fast deterministic JVM tests.
 * Uses permanent history by default ([Int.MAX_VALUE]) with zero automatic eviction.
 */
class InMemoryPracticeHistoryBackend(
    private val maxPerModule: Int = PracticeEngine.PERMANENT_HISTORY_UNBOUNDED
) : PracticeHistoryBackend {
    private val seenByModule = mutableMapOf<String, LinkedHashSet<String>>()
    private val answeredByModule = mutableMapOf<String, Int>()
    private val correctByModule = mutableMapOf<String, Int>()
    private val bestQuizByModule = mutableMapOf<String, Pair<Int, Int>>()

    override suspend fun getSeenFingerprints(moduleKey: String): Set<String> =
        seenByModule[moduleKey]?.toSet() ?: emptySet()

    override suspend fun recordSeenFingerprints(moduleKey: String, fingerprints: Collection<String>) {
        val set = seenByModule.getOrPut(moduleKey) { LinkedHashSet() }
        for (fp in fingerprints) {
            val clean = fp.trim()
            if (clean.isEmpty()) continue
            set.add(clean)
        }
        if (maxPerModule < Int.MAX_VALUE) {
            while (set.size > maxPerModule) {
                val iter = set.iterator()
                if (iter.hasNext()) {
                    iter.next()
                    iter.remove()
                }
            }
        }
    }

    override suspend fun recordAnswer(moduleKey: String, isCorrect: Boolean) {
        answeredByModule[moduleKey] = (answeredByModule[moduleKey] ?: 0) + 1
        if (isCorrect) {
            correctByModule[moduleKey] = (correctByModule[moduleKey] ?: 0) + 1
        }
    }

    override suspend fun recordQuizResult(moduleKey: String, score: Int, total: Int) {
        val prev = bestQuizByModule[moduleKey]
        if (prev == null || score.toDouble() / total.coerceAtLeast(1) >= prev.first.toDouble() / prev.second.coerceAtLeast(1)) {
            bestQuizByModule[moduleKey] = score to total
        }
    }

    override suspend fun getStats(moduleKey: String): ModulePracticeStats {
        val best = bestQuizByModule[moduleKey] ?: (0 to 0)
        return ModulePracticeStats(
            moduleKey = moduleKey,
            seenCount = seenByModule[moduleKey]?.size ?: 0,
            totalAnswered = answeredByModule[moduleKey] ?: 0,
            totalCorrect = correctByModule[moduleKey] ?: 0,
            bestQuizScore = best.first,
            bestQuizTotal = best.second
        )
    }

    override suspend fun clearModuleHistory(moduleKey: String) {
        seenByModule.remove(moduleKey)
        answeredByModule.remove(moduleKey)
        correctByModule.remove(moduleKey)
        bestQuizByModule.remove(moduleKey)
    }
}

/**
 * Offline Preferences DataStore backend persisting seen question fingerprints permanently
 * across Activity recreations and app restarts until the user explicitly resets that module.
 */
class DataStorePracticeHistoryBackend private constructor(
    private val dataStore: DataStore<Preferences>,
    private val maxPerModule: Int = PracticeEngine.PERMANENT_HISTORY_UNBOUNDED
) : PracticeHistoryBackend {

    private fun seenKey(moduleKey: String) = stringPreferencesKey("seen_$moduleKey")
    private fun answeredKey(moduleKey: String) = intPreferencesKey("answered_$moduleKey")
    private fun correctKey(moduleKey: String) = intPreferencesKey("correct_$moduleKey")
    private fun bestScoreKey(moduleKey: String) = intPreferencesKey("best_score_$moduleKey")
    private fun bestTotalKey(moduleKey: String) = intPreferencesKey("best_total_$moduleKey")

    private suspend fun readPrefs(): Preferences = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .first()

    override suspend fun getSeenFingerprints(moduleKey: String): Set<String> {
        val raw = readPrefs()[seenKey(moduleKey)].orEmpty()
        if (raw.isEmpty()) return emptySet()
        return raw.split(SEPARATOR).filter { it.isNotBlank() }.toSet()
    }

    override suspend fun recordSeenFingerprints(moduleKey: String, fingerprints: Collection<String>) {
        if (fingerprints.isEmpty()) return
        dataStore.edit { prefs ->
            val key = seenKey(moduleKey)
            val ordered = LinkedHashSet<String>()
            val existing = prefs[key].orEmpty()
            if (existing.isNotEmpty()) {
                existing.split(SEPARATOR).filter { it.isNotBlank() }.forEach { ordered.add(it) }
            }
            for (fp in fingerprints) {
                val clean = fp.trim()
                if (clean.isEmpty()) continue
                ordered.add(clean)
            }
            if (maxPerModule < Int.MAX_VALUE) {
                while (ordered.size > maxPerModule) {
                    val iter = ordered.iterator()
                    if (iter.hasNext()) {
                        iter.next()
                        iter.remove()
                    }
                }
            }
            prefs[key] = ordered.joinToString(SEPARATOR)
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

    override suspend fun getStats(moduleKey: String): ModulePracticeStats {
        val prefs = readPrefs()
        val seenCount = prefs[seenKey(moduleKey)]
            ?.split(SEPARATOR)
            ?.count { it.isNotBlank() } ?: 0
        return ModulePracticeStats(
            moduleKey = moduleKey,
            seenCount = seenCount,
            totalAnswered = prefs[answeredKey(moduleKey)] ?: 0,
            totalCorrect = prefs[correctKey(moduleKey)] ?: 0,
            bestQuizScore = prefs[bestScoreKey(moduleKey)] ?: 0,
            bestQuizTotal = prefs[bestTotalKey(moduleKey)] ?: 0
        )
    }

    override suspend fun clearModuleHistory(moduleKey: String) {
        dataStore.edit { prefs ->
            prefs.remove(seenKey(moduleKey))
            prefs.remove(answeredKey(moduleKey))
            prefs.remove(correctKey(moduleKey))
            prefs.remove(bestScoreKey(moduleKey))
            prefs.remove(bestTotalKey(moduleKey))
        }
    }

    companion object {
        private const val SEPARATOR = "\n"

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
            maxPerModule: Int = PracticeEngine.PERMANENT_HISTORY_UNBOUNDED
        ): DataStorePracticeHistoryBackend = DataStorePracticeHistoryBackend(
            dataStore = dataStore,
            maxPerModule = maxPerModule
        )
    }
}
