package com.r.m.f.r

import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.feature.reference.divisibility.DivisibilityCatalog
import com.r.m.f.r.feature.reference.divisibility.DivisibilityPracticeTemplates
import com.r.m.f.r.feature.reference.divisibility.DivisibilityRulesEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class Phase4Batch4DivisibilityTest {

    @Test
    fun catalogPreservesOriginal8AndExposesAll14Rules() {
        assertEquals(listOf(2, 3, 4, 5, 6, 9, 10, 15), DivisibilityCatalog.rules.map { it.divisor })
        assertEquals(14, DivisibilityCatalog.allRules.size)
        assertEquals(
            listOf(2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15, 18),
            DivisibilityCatalog.allRules.map { it.divisor }
        )
        assertTrue(DivisibilityCatalog.extendedRules.all { !it.commonMistake.isNullOrBlank() })
        assertTrue(DivisibilityCatalog.extendedRules.filter { it.divisor in setOf(7, 11, 14, 18) }.all { it.isChallenge })
    }

    @Test
    fun engineMatchesExactModuloAcrossAllSupportedDivisors() {
        val divisors = listOf(2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15, 18)
        val samples = listOf(0L, 1L, 7L, 8L, 11L, 12L, 14L, 18L, 21L, 36L, 49L, 72L, 84L, 108L, 121L, 126L, 252L, 308L, 1001L, 123456L, 987654L, 1000000L)
        divisors.forEach { d ->
            samples.forEach { n ->
                val res = DivisibilityRulesEngine.check(n, d)
                assertEquals("Mismatch for $n ÷ $d", n % d == 0L, res.isDivisible)
                assertTrue("Steps empty for $n ÷ $d", res.steps.isNotEmpty())
                assertTrue("Summary empty for $n ÷ $d", res.summaryFa.isNotBlank())
            }
        }
        // Negative numbers handled via abs()
        val negRes = DivisibilityRulesEngine.check(-252L, 7)
        assertTrue(negRes.isDivisible)
    }

    @Test
    fun all30DivisibilityTemplatesAreBalancedPersianAndValidOver200Samples() {
        val tpls = DivisibilityPracticeTemplates.templates
        assertEquals(30, tpls.size)
        assertEquals(30, tpls.map { it.id }.toSet().size)
        assertEquals(12, tpls.count { it.difficulty == DifficultyLevel.EASY })
        assertEquals(10, tpls.count { it.difficulty == DifficultyLevel.MEDIUM })
        assertEquals(8, tpls.count { it.difficulty == DifficultyLevel.HARD })

        val rng = Random(20260606)
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")
        val allowedTokens = setOf("AB", "II", "III", "IV")
        val smallPools = mutableListOf<String>()

        tpls.forEach { tpl ->
            val seen = HashSet<String>()
            repeat(200) { sample ->
                val q = tpl.generator(rng)
                assertTrue("Invalid ${tpl.id}#$sample: opts=${q.options}, idx=${q.correctOptionIndex}", q.isValid())
                assertFalse("NaN in ${tpl.id}#$sample", q.prompt.contains("NaN") || q.options.any { it.contains("NaN") })
                val texts = listOfNotNull(q.prompt, q.mathExpression, q.explanation) + q.options + q.steps
                texts.forEach { t ->
                    val stripped = tagPattern.replace(t, "{")
                    val bad = multiLatinWord.findAll(stripped).map { it.value }.filterNot { it in allowedTokens }.toList()
                    assertTrue("English word(s) $bad in ${tpl.id}: '$t'", bad.isEmpty())
                }
                seen.add(q.semanticFingerprint)
            }
            if (seen.size < 60) {
                smallPools.add("${tpl.id}:${seen.size}/200")
            }
        }
        if (smallPools.isNotEmpty()) {
            println("BATCH4_SMALL_INPUT_SPACES=" + smallPools.joinToString(","))
        }
    }
}
