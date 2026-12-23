package com.r.m.f.r

import com.r.m.f.r.core.settings.FontScaleOption
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.settings.ThemeMode
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.DecimalOp
import com.r.m.f.r.domain.math.DigitParser
import com.r.m.f.r.domain.math.FractionMath
import com.r.m.f.r.domain.math.FractionOp
import com.r.m.f.r.domain.math.MathResult
import com.r.m.f.r.domain.math.PercentageMath
import com.r.m.f.r.domain.math.RatioMath
import com.r.m.f.r.domain.math.Rational
import com.r.m.f.r.feature.learning.LearningContentRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal
import java.math.BigInteger

class MathDomainEnginesTest {

    @Test
    fun digitParserHandlesPersianArabicAndEnglishDigits() {
        assertEquals(BigInteger.valueOf(-123), DigitParser.parseBigInteger("−۱۲۳"))
        assertEquals(BigInteger.valueOf(456), DigitParser.parseBigInteger("٤٥٦"))
        assertEquals(BigDecimal("12.34"), DigitParser.parseBigDecimal("۱۲٫۳۴"))
        assertEquals("۱۲۳", NumberFormatter.formatDigits("123", NumberStyle.PERSIAN))
        assertEquals("123", NumberFormatter.formatDigits("۱۲۳", NumberStyle.ENGLISH))
    }

    @Test
    fun settingsEnumsMatchRequiredScalesAndRoundTripKeys() {
        assertEquals(0.90f, FontScaleOption.SMALL.factor, 0.0001f)
        assertEquals(1.00f, FontScaleOption.NORMAL.factor, 0.0001f)
        assertEquals(1.15f, FontScaleOption.LARGE.factor, 0.0001f)
        assertEquals(1.30f, FontScaleOption.EXTRA_LARGE.factor, 0.0001f)
        ThemeMode.entries.forEach { assertEquals(it, ThemeMode.fromKey(it.key)) }
        FontScaleOption.entries.forEach { assertEquals(it, FontScaleOption.fromKey(it.key)) }
        NumberStyle.entries.forEach { assertEquals(it, NumberStyle.fromKey(it.key)) }
    }

    @Test
    fun fractionOperationsAreExactAndRejectZeroDenominator() {
        assertTrue(FractionMath.parse("3", "0") is MathResult.Error)
        assertTrue(FractionMath.calculate(Rational.of(1, 2), Rational.of(0, 5), FractionOp.DIVIDE) is MathResult.Error)

        val add = FractionMath.calculate(Rational.of(1, 4), Rational.of(1, 2), FractionOp.ADD) as MathResult.Success
        assertEquals("3/4", add.value.result.toDisplayString())

        val subNeg = FractionMath.calculate(Rational.of(-1, 3), Rational.of(5, 6), FractionOp.ADD) as MathResult.Success
        assertEquals("1/2", subNeg.value.result.toDisplayString())

        val mul = FractionMath.calculate(Rational.of(2, 3), Rational.of(3, 5), FractionOp.MULTIPLY) as MathResult.Success
        assertEquals("2/5", mul.value.result.toDisplayString())

        val div = FractionMath.calculate(Rational.of(2, 5), Rational.of(4, 15), FractionOp.DIVIDE) as MathResult.Success
        assertEquals("3/2", div.value.result.toDisplayString())

        val cmp = FractionMath.calculate(Rational.of(3, 4), Rational.of(5, 6), FractionOp.COMPARE) as MathResult.Success
        assertEquals("<", cmp.value.comparisonSymbol)

        val mixed = FractionMath.toMixed(Rational.of(11, 4))
        assertEquals("2 + 3/4", mixed.toDisplayString())
        val backToImproper = FractionMath.fromMixed(BigInteger.valueOf(2), BigInteger.valueOf(3), BigInteger.valueOf(4)) as MathResult.Success
        assertEquals("11/4", backToImproper.value.toDisplayString())

        val simplify = FractionMath.simplifyWithSteps(Rational.of(12, -18))
        assertEquals("-2/3", simplify.result.toDisplayString())
    }

    @Test
    fun decimalOperationsAreExactWithoutFloatingPointErrors() {
        val sum = DecimalMath.calculate(BigDecimal("0.1"), BigDecimal("0.2"), DecimalOp.ADD) as MathResult.Success
        assertEquals("0.3", sum.value.display)

        val sub = DecimalMath.calculate(BigDecimal("5.0"), BigDecimal("1.35"), DecimalOp.SUBTRACT) as MathResult.Success
        assertEquals("3.65", sub.value.display)

        val mul = DecimalMath.calculate(BigDecimal("0.25"), BigDecimal("0.4"), DecimalOp.MULTIPLY) as MathResult.Success
        assertEquals("0.1", mul.value.display)

        assertTrue(DecimalMath.calculate(BigDecimal("4"), BigDecimal.ZERO, DecimalOp.DIVIDE) is MathResult.Error)

        val cmp = DecimalMath.calculate(BigDecimal("0.6"), BigDecimal("0.59"), DecimalOp.COMPARE) as MathResult.Success
        assertEquals("0.6 > 0.59", cmp.value.display)

        val rounded = DecimalMath.roundTo(BigDecimal("7.368"), 2)
        assertEquals("7.37", rounded.display)

        val terminating = DecimalMath.fractionToDecimal(BigInteger.valueOf(3), BigInteger.valueOf(4)) as MathResult.Success
        assertTrue(terminating.value.isTerminating)
        assertEquals("0.75", terminating.value.display)

        val repeating = DecimalMath.fractionToDecimal(BigInteger.valueOf(1), BigInteger.valueOf(3)) as MathResult.Success
        assertFalse(repeating.value.isTerminating)
        assertEquals("0.333333", repeating.value.display)

        val sorted = DecimalMath.sortAscending(listOf(BigDecimal("0.8"), BigDecimal("0.75"), BigDecimal("0.800")))
        assertEquals(0, sorted[0].compareTo(BigDecimal("0.75")))
    }

    @Test
    fun ratioAndProportionCalculationsWorkAccurately() {
        assertTrue(RatioMath.simplify(BigInteger.ZERO, BigInteger.ZERO) is MathResult.Error)
        assertTrue(RatioMath.simplify(BigInteger.TEN, BigInteger.ZERO) is MathResult.Error)
        val simplified = RatioMath.simplify(BigInteger.valueOf(24), BigInteger.valueOf(36)) as MathResult.Success
        assertEquals("2 : 3", simplified.value.display)

        assertTrue(RatioMath.solveDirectProportion(BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.ONE) is MathResult.Error)
        val prop = RatioMath.solveDirectProportion(BigDecimal("4"), BigDecimal("10"), BigDecimal("6")) as MathResult.Success
        assertEquals("15", prop.value.displayX)
    }

    @Test
    fun percentageCalculationsWorkAccurately() {
        val conv = PercentageMath.percentToAll(BigDecimal("25"))
        assertEquals("0.25", conv.decimalDisplay)
        assertEquals("1/4", conv.fractionDisplay)

        val d2p = PercentageMath.decimalToPercent(BigDecimal("0.7"))
        assertEquals("70%", d2p.display)

        val f2p = PercentageMath.fractionToPercent(BigDecimal("2"), BigDecimal("5")) as MathResult.Success
        assertEquals("40%", f2p.value.display)

        val pOf = PercentageMath.percentOf(BigDecimal("20"), BigDecimal("200"))
        assertEquals("40", pOf.display)

        val whatP = PercentageMath.whatPercentOf(BigDecimal("15"), BigDecimal("20")) as MathResult.Success
        assertEquals("75%", whatP.value.display)
        assertTrue(PercentageMath.whatPercentOf(BigDecimal("1"), BigDecimal.ZERO) is MathResult.Error)

        assertEquals("108", PercentageMath.decreaseByPercent(BigDecimal("120"), BigDecimal("10")).display)
        assertEquals("60", PercentageMath.increaseByPercent(BigDecimal("50"), BigDecimal("20")).display)
    }

    @Test
    fun allFourModulesHaveCompleteValidatedContent() {
        val allModules = LearningContentRepository.allModules()
        assertEquals(42, allModules.size)
        val phase4Modules = allModules.filterNot { it.id.isPhase8Module }
        assertEquals(4, phase4Modules.size)
        phase4Modules.forEach { mod ->
            assertTrue("Module ${mod.title} must have lessons", mod.lessons.size >= 9)
            assertTrue("Module ${mod.title} must have >= 3 worked examples", mod.workedExamples.size >= 3)
            assertTrue("Module ${mod.title} must have >= 4 practice questions", mod.questions.size >= 4)
            mod.questions.forEach { q ->
                assertTrue("Valid answer index for ${q.id}", q.correctOptionIndex in q.options.indices)
                assertTrue("Non-empty explanation for ${q.id}", q.explanation.isNotBlank())
            }
        }
    }
}
