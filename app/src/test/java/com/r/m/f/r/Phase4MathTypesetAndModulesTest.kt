package com.r.m.f.r

import com.r.m.f.r.core.components.MathMarkupParser
import com.r.m.f.r.core.components.MathNode
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.settings.DecimalSeparator
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.domain.math.Rational
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.random.Random

class Phase4MathTypesetAndModulesTest {

    @Test
    fun mathMarkupParserHandlesAllTagsNestingAndMalformedFallback() {
        assertTrue(MathMarkupParser.parse("").isEmpty())

        val frac = MathMarkupParser.parse("{frac:3|4}").single() as MathNode.Fraction
        assertEquals("3", (frac.numerator.single() as MathNode.Text).value)
        assertEquals("4", (frac.denominator.single() as MathNode.Text).value)

        val mixed = MathMarkupParser.parse("{mixed:2|1|3}").single() as MathNode.Mixed
        assertEquals("2", (mixed.whole.single() as MathNode.Text).value)
        assertEquals("1", (mixed.numerator.single() as MathNode.Text).value)
        assertEquals("3", (mixed.denominator.single() as MathNode.Text).value)

        val pow = MathMarkupParser.parse("{pow:x|2}").single() as MathNode.Power
        assertEquals("x", (pow.base.single() as MathNode.Text).value)
        assertEquals("2", (pow.exponent.single() as MathNode.Text).value)

        val sub = MathMarkupParser.parse("{sub:a|n}").single() as MathNode.Subscript
        assertEquals("a", (sub.base.single() as MathNode.Text).value)
        assertEquals("n", (sub.index.single() as MathNode.Text).value)

        val sqrt = MathMarkupParser.parse("{sqrt:50}").single() as MathNode.Radical
        assertEquals("50", (sqrt.radicand.single() as MathNode.Text).value)

        val abs = MathMarkupParser.parse("{abs:-7}").single() as MathNode.Abs
        assertEquals("-7", (abs.content.single() as MathNode.Text).value)

        val sys = MathMarkupParser.parse("{sys:2x + y = 5|x − y = 1}").single() as MathNode.System
        assertEquals(2, sys.rows.size)

        // Nested tags: {frac:{sqrt:9}|2}
        val nested = MathMarkupParser.parse("{frac:{sqrt:9}|2}").single() as MathNode.Fraction
        assertTrue(nested.numerator.single() is MathNode.Radical)

        // Malformed / unclosed brace safely falls back to literal text
        val broken = MathMarkupParser.parse("{frac:3|4")
        assertEquals(1, broken.size)
        assertTrue(broken.single() is MathNode.Text)

        // Decimal separator + digit localization
        assertEquals(
            "۳/۱۴ + ۰/۵",
            MathMarkupParser.formatMathText("3.14 + 0.5", NumberStyle.PERSIAN, DecimalSeparator.SLASH)
        )
        assertEquals(
            "۳.۱۴ + ۰.۵",
            MathMarkupParser.formatMathText("3.14 + 0.5", NumberStyle.PERSIAN, DecimalSeparator.DOT)
        )
    }

    @Test
    fun noMultiLetterEnglishWordsRemainInAnyModuleFormulas() {
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")
        // Valid math symbols: quadrant Roman numerals (I, II, III, IV) and geometric segment label (AB)
        val allowedTokens = setOf("II", "III", "IV", "AB")

        LearningContentRepository.allModules().forEach { mod ->
            mod.lessons.forEach { lesson ->
                val rawFormula = lesson.formula ?: return@forEach
                val stripped = tagPattern.replace(rawFormula, "{")
                val bad = multiLatinWord.findAll(stripped)
                    .map { it.value }
                    .filterNot { it in allowedTokens }
                    .toList()
                assertTrue(
                    "English word(s) $bad found in ${mod.id}/${lesson.id} formula: '$rawFormula'",
                    bad.isEmpty()
                )
            }
        }
    }

    @Test
    fun fractionsAndDecimalsMeetPhase4ContentAndToolRequirements() {
        listOf(LearningModuleId.FRACTIONS, LearningModuleId.DECIMALS).forEach { moduleId ->
            val mod = LearningContentRepository.getModule(moduleId)
            assertTrue("${moduleId.wireId}: expected >= 14 lessons, got ${mod.lessons.size}", mod.lessons.size >= 14)
            assertTrue("${moduleId.wireId}: expected >= 8 worked examples, got ${mod.workedExamples.size}", mod.workedExamples.size >= 8)

            mod.lessons.forEach { lesson ->
                assertTrue("${lesson.id} missing visual", lesson.visual != null)
                assertTrue("${lesson.id} missing gradeLabel", !lesson.gradeLabel.isNullOrBlank())
                assertTrue("${lesson.id} missing commonMistake", !lesson.commonMistake.isNullOrBlank())
                assertTrue("${lesson.id} missing realLifeUse", !lesson.realLifeUse.isNullOrBlank())
                assertTrue("${lesson.id} missing miniChecks", lesson.miniChecks.isNotEmpty())
                lesson.miniChecks.forEach { mc ->
                    assertEquals(4, mc.options.size)
                    assertEquals(4, mc.options.toSet().size)
                    assertTrue(mc.correctOptionIndex in 0..3)
                }
            }

            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            assertEquals("${moduleId.wireId} must have exactly 40 templates", 40, templates.size)
            assertEquals(40, templates.map { it.id }.toSet().size)
            val easy = templates.count { it.difficulty == DifficultyLevel.EASY }
            val med = templates.count { it.difficulty == DifficultyLevel.MEDIUM }
            val hard = templates.count { it.difficulty == DifficultyLevel.HARD }
            assertTrue("Unbalanced difficulties for $moduleId: E=$easy M=$med H=$hard", easy >= 10 && med >= 10 && hard >= 10)
        }
    }

    @Test
    fun all80FractionsAndDecimalsTemplatesProduce200ValidUniqueSamplesEach() {
        val rng = Random(42026)
        listOf(LearningModuleId.FRACTIONS, LearningModuleId.DECIMALS).forEach { moduleId ->
            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            templates.forEach { tpl ->
                repeat(200) { sample ->
                    val q = tpl.generator(rng)
                    assertTrue(
                        "Invalid question ${tpl.id}#$sample: prompt='${q.prompt}', opts=${q.options}, idx=${q.correctOptionIndex}",
                        q.isValid()
                    )
                    assertFalse("NaN found in ${tpl.id}#$sample", q.options.any { it.contains("NaN") } || q.prompt.contains("NaN"))
                    assertFalse("Infinity found in ${tpl.id}#$sample", q.options.any { it.contains("Infinity") })
                    assertFalse("Division by zero found in ${tpl.id}#$sample", q.options.any { it.endsWith("/0") })
                }
            }
        }
    }

    @Test
    fun independentMathEngineDoubleChecksNewFractionAndDecimalTemplates() {
        val rng = Random(9988)
        val fracTemplates = Phase8PracticeTemplates.templatesFor(LearningModuleId.FRACTIONS).associateBy { it.id }
        val decTemplates = Phase8PracticeTemplates.templatesFor(LearningModuleId.DECIMALS).associateBy { it.id }

        // frac_t33: fraction of amount
        repeat(200) {
            val q = fracTemplates.getValue("frac_t33").generator(rng)
            val m = Regex("(\\d+)/(\\d+) از عدد (\\d+)").find(q.prompt)!!
            val n = m.groupValues[1].toLong()
            val d = m.groupValues[2].toLong()
            val total = m.groupValues[3].toLong()
            val expected = Rational.of(n * total, d).toDisplayString()
            assertEquals("frac_t33 mismatch: ${q.prompt}", expected, q.options[q.correctOptionIndex])
        }

        // dec_t31: multiply by 10/100/1000
        repeat(200) {
            val q = decTemplates.getValue("dec_t31").generator(rng)
            val parts = q.mathExpression!!.split(" × ")
            val expected = BigDecimal(parts[0]).multiply(BigDecimal(parts[1])).stripTrailingZeros().toPlainString()
            assertEquals("dec_t31 mismatch: ${q.mathExpression}", expected, q.options[q.correctOptionIndex])
        }

        // dec_t32: divide by 10/100/1000
        repeat(200) {
            val q = decTemplates.getValue("dec_t32").generator(rng)
            val parts = q.mathExpression!!.split(" ÷ ")
            val expected = BigDecimal(parts[0]).divide(BigDecimal(parts[1])).stripTrailingZeros().toPlainString()
            assertEquals("dec_t32 mismatch: ${q.mathExpression}", expected, q.options[q.correctOptionIndex])
        }

        // dec_t34: round to integer HALF_UP
        repeat(200) {
            val q = decTemplates.getValue("dec_t34").generator(rng)
            val raw = q.mathExpression!!.substringBefore(" ≈")
            val expected = BigDecimal(raw).setScale(0, RoundingMode.HALF_UP).toPlainString()
            assertEquals("dec_t34 mismatch: ${q.mathExpression}", expected, q.options[q.correctOptionIndex])
        }

        // dec_t35: round to hundredths HALF_UP
        repeat(200) {
            val q = decTemplates.getValue("dec_t35").generator(rng)
            val raw = q.mathExpression!!.substringBefore(" ≈")
            val expected = BigDecimal(raw).setScale(2, RoundingMode.HALF_UP).toPlainString()
            assertEquals("dec_t35 mismatch: ${q.mathExpression}", expected, q.options[q.correctOptionIndex])
        }

        // dec_t38: exact decimal division
        repeat(200) {
            val q = decTemplates.getValue("dec_t38").generator(rng)
            val parts = q.mathExpression!!.split(" ÷ ")
            val expected = BigDecimal(parts[0]).divide(BigDecimal(parts[1])).stripTrailingZeros().toPlainString()
            assertEquals("dec_t38 mismatch: ${q.mathExpression}", expected, q.options[q.correctOptionIndex])
        }
    }
}
