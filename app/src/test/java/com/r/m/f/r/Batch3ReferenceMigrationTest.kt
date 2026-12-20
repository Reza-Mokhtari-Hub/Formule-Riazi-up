package com.r.m.f.r

import com.r.m.f.r.core.math.Batch3MathEngine
import com.r.m.f.r.core.math.ExpandedFormResult
import com.r.m.f.r.core.math.GcdLcmResult
import com.r.m.f.r.core.math.NumberKind
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.PolygonPropertiesResult
import com.r.m.f.r.core.math.PrimeClassificationResult
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.reference.ReferenceSectionActivity
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.navigation.LegacyNavigator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigInteger

class Batch3ReferenceMigrationTest {

    // -------------------------------------------------------------------------
    // GCD & LCM Tests (LEVEL_8)
    // -------------------------------------------------------------------------
    @Test
    fun gcdLcmHandlesCoprimeSharedEqualZeroNegativeAndLargeBigInteger() {
        val coprime = Batch3MathEngine.calculateGcdLcm("8", "15") as GcdLcmResult.Success
        assertEquals(BigInteger.ONE, coprime.gcd)
        assertEquals(BigInteger.valueOf(120L), coprime.lcm)
        assertTrue(coprime.areCoprime)
        assertFalse(coprime.hasZeroInput)
        assertFalse(coprime.hasNegativeInput)
        assertTrue(coprime.steps.isNotEmpty())
        assertEquals(BigInteger.ZERO, coprime.steps.last().remainder)

        val shared = Batch3MathEngine.calculateGcdLcm("24", "18") as GcdLcmResult.Success
        assertEquals(BigInteger.valueOf(6L), shared.gcd)
        assertEquals(BigInteger.valueOf(72L), shared.lcm)
        assertFalse(shared.areCoprime)
        assertEquals(BigInteger.valueOf(6L), shared.steps.last().divisor)

        val equal = Batch3MathEngine.calculateGcdLcm("12", "12") as GcdLcmResult.Success
        assertEquals(BigInteger.valueOf(12L), equal.gcd)
        assertEquals(BigInteger.valueOf(12L), equal.lcm)

        val withZero = Batch3MathEngine.calculateGcdLcm("0", "14") as GcdLcmResult.Success
        assertEquals(BigInteger.valueOf(14L), withZero.gcd)
        assertEquals(BigInteger.ZERO, withZero.lcm)
        assertTrue(withZero.hasZeroInput)
        assertFalse(withZero.areCoprime)

        val bothZero = Batch3MathEngine.calculateGcdLcm("0", "0") as GcdLcmResult.Success
        assertEquals(BigInteger.ZERO, bothZero.gcd)
        assertEquals(BigInteger.ZERO, bothZero.lcm)
        assertTrue(bothZero.hasZeroInput)
        assertTrue(bothZero.steps.isEmpty())

        val negative = Batch3MathEngine.calculateGcdLcm("-12", "18") as GcdLcmResult.Success
        assertEquals(BigInteger.valueOf(6L), negative.gcd)
        assertEquals(BigInteger.valueOf(36L), negative.lcm)
        assertTrue(negative.hasNegativeInput)

        // Persian digits
        val persian = Batch3MathEngine.calculateGcdLcm("۲۴", "۱۸") as GcdLcmResult.Success
        assertEquals(BigInteger.valueOf(6L), persian.gcd)
        assertEquals(BigInteger.valueOf(72L), persian.lcm)

        // Huge 30-digit numbers — must not overflow Long
        val bigA = "100000000000000000000000000000" // 10^29
        val bigB = "250000000000000000000000000000" // 2.5 * 10^29
        val huge = Batch3MathEngine.calculateGcdLcm(bigA, bigB) as GcdLcmResult.Success
        assertEquals(BigInteger("50000000000000000000000000000"), huge.gcd)
        assertEquals(BigInteger("500000000000000000000000000000"), huge.lcm)
    }

    @Test
    fun gcdLcmRejectsInvalidAndOverlongInputs() {
        val tooLong = "9".repeat(Batch3MathEngine.MAX_GCD_LCM_DIGITS + 1)
        listOf("" to "5", "5" to "", "abc" to "5", "3.5" to "7", tooLong to "5").forEach { (a, b) ->
            assertTrue(
                "Expected error for ($a, $b)",
                Batch3MathEngine.calculateGcdLcm(a, b) is GcdLcmResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // Expanded Form Tests (LEVEL_9 — non-negative integers only)
    // -------------------------------------------------------------------------
    @Test
    fun expandedFormHandlesSingleMultiMiddleZeroLeadingZerosAndHugeStrings() {
        val single = Batch3MathEngine.expandWholeNumber("7") as ExpandedFormResult.Success
        assertEquals("7", single.normalizedNumber)
        assertEquals("7", single.expression)
        assertEquals(1, single.terms.size)
        assertEquals("یکان", single.terms.first().placeNameFa)

        val multi = Batch3MathEngine.expandWholeNumber("12345") as ExpandedFormResult.Success
        assertEquals("10000 + 2000 + 300 + 40 + 5", multi.expression)
        assertEquals(5, multi.terms.size)

        val midZero = Batch3MathEngine.expandWholeNumber("4056") as ExpandedFormResult.Success
        assertEquals("4000 + 50 + 6", midZero.expression)
        assertTrue(midZero.terms[1].isZero)
        assertEquals("صدگان", midZero.terms[1].placeNameFa)

        val multiZero = Batch3MathEngine.expandWholeNumber("100200") as ExpandedFormResult.Success
        assertEquals("100000 + 200", multiZero.expression)

        val zero = Batch3MathEngine.expandWholeNumber("0") as ExpandedFormResult.Success
        assertEquals("0", zero.normalizedNumber)
        assertEquals("0", zero.expression)

        val leadingZeros = Batch3MathEngine.expandWholeNumber("0045") as ExpandedFormResult.Success
        assertEquals("45", leadingZeros.normalizedNumber)
        assertEquals("40 + 5", leadingZeros.expression)

        val persian = Batch3MathEngine.expandWholeNumber("۴۰۵۶") as ExpandedFormResult.Success
        assertEquals("4056", persian.normalizedNumber)
        assertEquals("4000 + 50 + 6", persian.expression)

        val huge35 = "5" + "0".repeat(33) + "7"
        val hugeRes = Batch3MathEngine.expandWholeNumber(huge35) as ExpandedFormResult.Success
        assertEquals(35, hugeRes.normalizedNumber.length)
        assertEquals("5${"0".repeat(34)} + 7", hugeRes.expression)
    }

    @Test
    fun expandedFormRejectsDecimalsNegativesEmptyAndTooLong() {
        val tooLong = "1".repeat(Batch3MathEngine.MAX_EXPANDED_DIGITS + 1)
        listOf("", "   ", "-5", "3.14", "۰٫۵", "abc", tooLong).forEach { bad ->
            assertTrue(
                "Expected error for '$bad'",
                Batch3MathEngine.expandWholeNumber(bad) is ExpandedFormResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // Prime / Composite Single-Number Classification Tests (LEVEL_10)
    // -------------------------------------------------------------------------
    @Test
    fun primeClassificationCoversSpecialCasesPrimesCompositesAndBounds() {
        val one = Batch3MathEngine.classifyNumber("1") as PrimeClassificationResult.Success
        assertEquals(NumberKind.NEITHER_ONE, one.kind)
        assertNull(one.proofFactorPair)

        val zero = Batch3MathEngine.classifyNumber("0") as PrimeClassificationResult.Success
        assertEquals(NumberKind.NEITHER_ZERO, zero.kind)

        val neg = Batch3MathEngine.classifyNumber("-5") as PrimeClassificationResult.Success
        assertEquals(NumberKind.NEITHER_NEGATIVE, neg.kind)

        val two = Batch3MathEngine.classifyNumber("2") as PrimeClassificationResult.Success
        assertEquals(NumberKind.PRIME, two.kind)

        val prime97 = Batch3MathEngine.classifyNumber("97") as PrimeClassificationResult.Success
        assertEquals(NumberKind.PRIME, prime97.kind)

        val comp24 = Batch3MathEngine.classifyNumber("24") as PrimeClassificationResult.Success
        assertEquals(NumberKind.COMPOSITE, comp24.kind)
        assertNotNull(comp24.proofFactorPair)
        assertEquals(24L, comp24.proofFactorPair!!.product)

        val largePrime = Batch3MathEngine.classifyNumber("999999937") as PrimeClassificationResult.Success
        assertEquals(NumberKind.PRIME, largePrime.kind)

        listOf("", "abc", "12.5", "10000000000000").forEach { bad ->
            assertTrue(
                "Expected error for '$bad'",
                Batch3MathEngine.classifyNumber(bad) is PrimeClassificationResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // Polygon Angle Properties Tests (LEVEL_11)
    // -------------------------------------------------------------------------
    @Test
    fun polygonPropertiesMatchExactOriginalFormulasAndEdgeCases() {
        val tri = Batch3MathEngine.calculatePolygonProperties("3") as PolygonPropertiesResult.Success
        assertEquals("مثلث", tri.nameFa)
        assertEquals(BigInteger.valueOf(180L), tri.sumInteriorDegrees)
        assertEquals(BigInteger.valueOf(360L), tri.sumExteriorDegrees)
        assertEquals(BigInteger.valueOf(540L), tri.totalInteriorAndExteriorDegrees)
        assertEquals("60", tri.eachRegularInteriorAngle)
        assertTrue(tri.eachRegularInteriorExact)

        val quad = Batch3MathEngine.calculatePolygonProperties("4") as PolygonPropertiesResult.Success
        assertEquals("چهارضلعی", quad.nameFa)
        assertEquals(BigInteger.valueOf(360L), quad.sumInteriorDegrees)
        assertEquals(BigInteger.valueOf(720L), quad.totalInteriorAndExteriorDegrees)
        assertEquals("90", quad.eachRegularInteriorAngle)

        val pent = Batch3MathEngine.calculatePolygonProperties("5") as PolygonPropertiesResult.Success
        assertEquals(BigInteger.valueOf(540L), pent.sumInteriorDegrees)
        assertEquals("108", pent.eachRegularInteriorAngle)

        val hex = Batch3MathEngine.calculatePolygonProperties("6") as PolygonPropertiesResult.Success
        assertEquals("شش‌ضلعی", hex.nameFa)
        assertEquals(BigInteger.valueOf(720L), hex.sumInteriorDegrees)
        assertEquals("120", hex.eachRegularInteriorAngle)

        val hept = Batch3MathEngine.calculatePolygonProperties("7") as PolygonPropertiesResult.Success
        assertEquals(BigInteger.valueOf(900L), hept.sumInteriorDegrees)
        assertEquals("128.57", hept.eachRegularInteriorAngle)
        assertFalse(hept.eachRegularInteriorExact)

        val oct = Batch3MathEngine.calculatePolygonProperties("8") as PolygonPropertiesResult.Success
        assertEquals(BigInteger.valueOf(1080L), oct.sumInteriorDegrees)
        assertEquals("135", oct.eachRegularInteriorAngle)

        val thousand = Batch3MathEngine.calculatePolygonProperties("1000") as PolygonPropertiesResult.Success
        assertEquals(BigInteger.valueOf(179_640L), thousand.sumInteriorDegrees)
        assertEquals(BigInteger.valueOf(180_000L), thousand.totalInteriorAndExteriorDegrees)
        assertEquals("179.64", thousand.eachRegularInteriorAngle)

        listOf("", "0", "2", "-3", "1000001", "abc", "4.5").forEach { bad ->
            assertTrue(
                "Expected error for '$bad'",
                Batch3MathEngine.calculatePolygonProperties(bad) is PolygonPropertiesResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // Prime Factorization Tests (LEVEL_12)
    // -------------------------------------------------------------------------
    @Test
    fun primeFactorizationComputesFlatExponentialAndVerifiedProducts() {
        val prime97 = NumberTheoryEngine.primeFactorize(97L)!!
        assertTrue(prime97.isPrimeNumber)
        assertEquals(listOf(97L), prime97.flatFactors)
        assertEquals("97", prime97.flatExpression)
        assertEquals("97", prime97.exponentialExpression)

        val twelve = NumberTheoryEngine.primeFactorize(12L)!!
        assertFalse(twelve.isPrimeNumber)
        assertEquals("2 × 2 × 3", twelve.flatExpression)
        assertEquals("2² × 3", twelve.exponentialExpression)

        val seventyTwo = NumberTheoryEngine.primeFactorize(72L)!!
        assertEquals("2 × 2 × 2 × 3 × 3", seventyTwo.flatExpression)
        assertEquals("2³ × 3²", seventyTwo.exponentialExpression)
        assertEquals(1L, seventyTwo.steps.last().quotient)

        val sixtyFour = NumberTheoryEngine.primeFactorize(64L)!!
        assertEquals("2⁶", sixtyFour.exponentialExpression)

        val twoTen = NumberTheoryEngine.primeFactorize(210L)!!
        assertEquals("2 × 3 × 5 × 7", twoTen.flatExpression)
        assertEquals("2 × 3 × 5 × 7", twoTen.exponentialExpression)

        listOf(97L, 12L, 72L, 64L, 210L, 1_000_000_000L, NumberTheoryEngine.MAX_FACTORIZE_INPUT).forEach { n ->
            val res = NumberTheoryEngine.primeFactorize(n)!!
            val product = res.flatFactors.fold(1L) { acc, f -> acc * f }
            assertEquals(n, product)
            res.flatFactors.forEach { f -> assertTrue("$f must be prime", NumberTheoryEngine.isPrime(f)) }
        }

        assertNull(NumberTheoryEngine.primeFactorize(1L))
        assertNull(NumberTheoryEngine.primeFactorize(0L))
        assertNull(NumberTheoryEngine.primeFactorize(-4L))
        assertNull(NumberTheoryEngine.primeFactorize(NumberTheoryEngine.MAX_FACTORIZE_INPUT + 1L))
    }

    // -------------------------------------------------------------------------
    // Navigation & Fallback Tests (LEVEL_8..LEVEL_12 migrated, LEVEL_13..LEVEL_16 legacy)
    // -------------------------------------------------------------------------
    @Test
    fun batch3NavigationRoutesToComposeWithLegacyFallbacksAndLeavesBatch4Untouched() {
        val mappings = listOf(
            SectionId.LEVEL_8 to ReferenceSectionId.GCD_LCM to level8::class.java,
            SectionId.LEVEL_9 to ReferenceSectionId.EXPANDED_FORM to level9::class.java,
            SectionId.LEVEL_10 to ReferenceSectionId.PRIME_CHECK to level10::class.java,
            SectionId.LEVEL_11 to ReferenceSectionId.POLYGON_PROPERTIES to level11::class.java,
            SectionId.LEVEL_12 to ReferenceSectionId.PRIME_FACTORIZATION to level12::class.java
        )
        mappings.forEach { (pair, fallbackClass) ->
            val (sectionId, refId) = pair
            assertEquals(refId, ReferenceSectionId.fromSectionId(sectionId))
            assertEquals(refId, ReferenceSectionId.fromWireId(refId.wireId))
            assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(sectionId))
            assertEquals(fallbackClass, LegacyNavigator.fallbackActivityFor(sectionId))
        }

        // Batch 4 (sections 13..16) now also routes to Compose with preserved legacy Java fallbacks
        assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(SectionId.LEVEL_13))
        assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(SectionId.LEVEL_14))
        assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(SectionId.LEVEL_15))
        assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(SectionId.LEVEL_16))
        assertEquals(level13::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_13))
        assertEquals(level14::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_14))
        assertEquals(level15::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_15))
        assertEquals(level16::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_16))
    }
}
