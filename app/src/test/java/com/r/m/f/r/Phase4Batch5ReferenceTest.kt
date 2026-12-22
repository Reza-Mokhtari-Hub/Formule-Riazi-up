package com.r.m.f.r

import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.reference.absolutevalue.AbsoluteValuePracticeTemplates
import com.r.m.f.r.feature.reference.comparison.NumberComparisonPracticeTemplates
import com.r.m.f.r.feature.reference.composite.CompositeNumbersPracticeTemplates
import com.r.m.f.r.feature.reference.divisors.DivisorsPracticeTemplates
import com.r.m.f.r.feature.reference.expanded.ExpandedFormPracticeTemplates
import com.r.m.f.r.feature.reference.factorization.PrimeFactorizationPracticeTemplates
import com.r.m.f.r.feature.reference.gcdlcm.GcdLcmPracticeTemplates
import com.r.m.f.r.feature.reference.prime.PrimeNumbersPracticeTemplates
import com.r.m.f.r.feature.reference.scientific.ScientificNotationPracticeTemplates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class Phase4Batch5ReferenceTest {

    private val sets: List<Pair<String, List<QuestionTemplate>>> = listOf(
        AbsoluteValuePracticeTemplates.MODULE_KEY to AbsoluteValuePracticeTemplates.templates,
        PrimeNumbersPracticeTemplates.MODULE_KEY to PrimeNumbersPracticeTemplates.templates,
        CompositeNumbersPracticeTemplates.MODULE_KEY to CompositeNumbersPracticeTemplates.templates,
        DivisorsPracticeTemplates.MODULE_KEY to DivisorsPracticeTemplates.templates,
        GcdLcmPracticeTemplates.MODULE_KEY to GcdLcmPracticeTemplates.templates,
        ExpandedFormPracticeTemplates.MODULE_KEY to ExpandedFormPracticeTemplates.templates,
        PrimeFactorizationPracticeTemplates.MODULE_KEY to PrimeFactorizationPracticeTemplates.templates,
        NumberComparisonPracticeTemplates.MODULE_KEY to NumberComparisonPracticeTemplates.templates,
        ScientificNotationPracticeTemplates.MODULE_KEY to ScientificNotationPracticeTemplates.templates
    )

    @Test
    fun all9ReferencePracticeSetsProduce200ValidPersianSamples() {
        val rng = Random(20260707)
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")
        val allowedTokens = setOf("AB", "II", "III", "IV")
        val smallPools = mutableListOf<String>()

        assertEquals(9, sets.size)
        assertEquals(9, sets.map { it.first }.toSet().size)

        sets.forEach { (key, tpls) ->
            assertTrue("$key expected >= 30 templates, got ${tpls.size}", tpls.size >= 30)
            assertEquals("$key duplicate template IDs", tpls.size, tpls.map { it.id }.toSet().size)
            assertEquals("$key EASY count", 12, tpls.count { it.difficulty == DifficultyLevel.EASY })
            assertEquals("$key MEDIUM count", 10, tpls.count { it.difficulty == DifficultyLevel.MEDIUM })
            assertEquals("$key HARD count", 8, tpls.count { it.difficulty == DifficultyLevel.HARD })

            tpls.forEach { tpl ->
                val seen = HashSet<String>()
                repeat(200) { sample ->
                    val q = tpl.generator(rng)
                    assertTrue(
                        "Invalid $key/${tpl.id}#$sample: prompt='${q.prompt}', opts=${q.options}, idx=${q.correctOptionIndex}",
                        q.isValid()
                    )
                    assertFalse("NaN in $key/${tpl.id}#$sample", q.prompt.contains("NaN") || q.options.any { it.contains("NaN") })
                    assertFalse("Infinity in $key/${tpl.id}#$sample", q.options.any { it.contains("Infinity") })
                    assertFalse("Raw Pair.toString leak in $key/${tpl.id}#$sample: ${q.prompt}", q.prompt.contains(".first") || q.prompt.contains(".second"))
                    val texts = listOfNotNull(q.prompt, q.mathExpression, q.explanation) + q.options + q.steps
                    texts.forEach { t ->
                        val stripped = tagPattern.replace(t, "{")
                        val bad = multiLatinWord.findAll(stripped).map { it.value }.filterNot { it in allowedTokens }.toList()
                        assertTrue("English word(s) $bad in $key/${tpl.id}: '$t'", bad.isEmpty())
                    }
                    seen.add(q.semanticFingerprint)
                }
                if (seen.size < 60) {
                    smallPools.add("${tpl.id}:${seen.size}/200")
                }
            }
        }
        if (smallPools.isNotEmpty()) {
            println("BATCH5_SMALL_INPUT_SPACES=" + smallPools.joinToString(","))
        }
    }
}
