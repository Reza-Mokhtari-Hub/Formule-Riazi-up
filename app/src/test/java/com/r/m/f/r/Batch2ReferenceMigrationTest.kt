package com.r.m.f.r

import com.r.m.f.r.core.math.AbsoluteValueResult
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.RangeValidationResult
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

class Batch2ReferenceMigrationTest {

    // -------------------------------------------------------------------------
    // Absolute Value Tests
    // -------------------------------------------------------------------------
    @Test
    fun absoluteValueHandlesPositiveNegativeZeroDecimalsLargeAndPersianDigits() {
        val pos = NumberTheoryEngine.calculateAbsoluteValue("5") as AbsoluteValueResult.Success
        assertEquals("5", pos.resultFormatted)
        assertFalse(pos.isNegative)
        assertFalse(pos.isZero)

        val neg = NumberTheoryEngine.calculateAbsoluteValue("-7") as AbsoluteValueResult.Success
        assertEquals("7", neg.resultFormatted)
        assertTrue(neg.isNegative)

        val zero = NumberTheoryEngine.calculateAbsoluteValue("-0.000") as AbsoluteValueResult.Success
        assertEquals("0", zero.resultFormatted)
        assertTrue(zero.isZero)
        assertFalse(zero.isNegative)

        val decimal = NumberTheoryEngine.calculateAbsoluteValue("-3.500") as AbsoluteValueResult.Success
        assertEquals("3.5", decimal.resultFormatted)

        val persian = NumberTheoryEngine.calculateAbsoluteValue("−۷٫۲۵۰") as AbsoluteValueResult.Success
        assertEquals("7.25", persian.resultFormatted)
        assertTrue(persian.isNegative)

        val arabic = NumberTheoryEngine.calculateAbsoluteValue("-٤٢") as AbsoluteValueResult.Success
        assertEquals("42", arabic.resultFormatted)

        val huge = "-1234567890123456789012345678901234567890.50"
        val hugeRes = NumberTheoryEngine.calculateAbsoluteValue(huge) as AbsoluteValueResult.Success
        assertEquals("1234567890123456789012345678901234567890.5", hugeRes.resultFormatted)
    }

    @Test
    fun absoluteValueRejectsInvalidInputs() {
        listOf("", "   ", "NaN", "Infinity", "-Infinity", "12abc", "1.2.3", "--5", "1e999").forEach { bad ->
            assertTrue(
                "Expected error for '$bad'",
                NumberTheoryEngine.calculateAbsoluteValue(bad) is AbsoluteValueResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // Composite Numbers Tests
    // -------------------------------------------------------------------------
    @Test
    fun compositeClassificationFollowsNaturalNumberRules() {
        assertFalse(NumberTheoryEngine.isComposite(-10))
        assertFalse(NumberTheoryEngine.isComposite(-1))
        assertFalse(NumberTheoryEngine.isComposite(0))
        assertFalse(NumberTheoryEngine.isComposite(1))
        assertFalse(NumberTheoryEngine.isComposite(2))
        assertFalse(NumberTheoryEngine.isComposite(3))
        assertTrue(NumberTheoryEngine.isComposite(4))
        assertTrue(NumberTheoryEngine.isComposite(9))
        assertTrue(NumberTheoryEngine.isComposite(15))
    }

    @Test
    fun compositeRangeHandlesEmptyNegativeReversedAndBoundaryWidths() {
        assertTrue(NumberTheoryEngine.findCompositeNumbersInRange(-20, -1).isEmpty())
        assertTrue(NumberTheoryEngine.findCompositeNumbersInRange(0, 3).isEmpty())
        assertEquals(
            listOf(10L, 12L, 14L, 15L, 16L, 18L, 20L),
            NumberTheoryEngine.findCompositeNumbersInRange(20, 10)
        )

        val validMax = NumberTheoryEngine.validateRange("1", "10001") as RangeValidationResult.Valid
        assertEquals(1L, validMax.start)
        assertEquals(10001L, validMax.end)

        assertTrue(NumberTheoryEngine.validateRange("1", "10002") is RangeValidationResult.Error)
        assertTrue(NumberTheoryEngine.validateRange("-1000000000", "1000000000") is RangeValidationResult.Error)

        val reversed = NumberTheoryEngine.validateRange("۲۰", "۱۰") as RangeValidationResult.Valid
        assertTrue(reversed.wasReversed)
        assertEquals(10L, reversed.start)
        assertEquals(20L, reversed.end)

        val proof12 = NumberTheoryEngine.findFirstNontrivialFactorPair(12)
        assertNotNull(proof12)
        assertEquals(2L, proof12!!.first)
        assertEquals(6L, proof12.second)
        assertNull(NumberTheoryEngine.findFirstNontrivialFactorPair(13))
    }

    // -------------------------------------------------------------------------
    // Prime Numbers Tests
    // -------------------------------------------------------------------------
    @Test
    fun primeEngineChecksEdgesPerfectSquaresAndLargeValues() {
        assertFalse(NumberTheoryEngine.isPrime(-5))
        assertFalse(NumberTheoryEngine.isPrime(0))
        assertFalse(NumberTheoryEngine.isPrime(1))
        assertTrue(NumberTheoryEngine.isPrime(2))
        assertTrue(NumberTheoryEngine.isPrime(3))
        assertTrue(NumberTheoryEngine.isPrime(97))
        assertFalse(NumberTheoryEngine.isPrime(4))
        assertFalse(NumberTheoryEngine.isPrime(100))

        // Perfect squares must never be prime
        listOf(4L, 9L, 25L, 49L, 121L, 169L, 961L).forEach { sq ->
            assertFalse("Perfect square $sq cannot be prime", NumberTheoryEngine.isPrime(sq))
        }

        // Large primes (10^9 scale)
        assertTrue(NumberTheoryEngine.isPrime(999_999_937L))
        assertTrue(NumberTheoryEngine.isPrime(1_000_000_007L))
        assertFalse(NumberTheoryEngine.isPrime(1_000_000_008L))

        // 1..100 contains exactly 25 primes
        assertEquals(25, NumberTheoryEngine.findPrimesInRange(1, 100).size)
        // Reversed endpoints produce the same list
        assertEquals(
            listOf(2L, 3L, 5L, 7L, 11L, 13L),
            NumberTheoryEngine.findPrimesInRange(15, 0)
        )
    }

    @Test
    fun primesAndCompositesPartitionIntegersAboveOne() {
        val primes = NumberTheoryEngine.findPrimesInRange(1, 10001).toSet()
        val composites = NumberTheoryEngine.findCompositeNumbersInRange(1, 10001).toSet()
        assertEquals(10_000, primes.size + composites.size) // 1 is in neither set
        assertTrue(primes.intersect(composites).isEmpty())
    }

    // -------------------------------------------------------------------------
    // Divisors & Factor Pairs Tests
    // -------------------------------------------------------------------------
    @Test
    fun divisorsAndFactorPairsMatchExpectedMathAndAvoidDuplicates() {
        assertEquals(listOf(1L), NumberTheoryEngine.findDivisors(1))
        assertEquals(1, NumberTheoryEngine.findFactorPairs(1).size)

        assertEquals(listOf(1L, 2L), NumberTheoryEngine.findDivisors(2))
        assertEquals(listOf(1L, 2L, 3L, 4L, 6L, 12L), NumberTheoryEngine.findDivisors(12))

        val pairs12 = NumberTheoryEngine.findFactorPairs(12)
        assertEquals(3, pairs12.size)
        assertEquals(listOf(1L to 12L, 2L to 6L, 3L to 4L), pairs12.map { it.first to it.second })

        // Perfect square 36 must list 6 exactly once in divisors
        val divs36 = NumberTheoryEngine.findDivisors(36)
        assertEquals(listOf(1L, 2L, 3L, 4L, 6L, 9L, 12L, 18L, 36L), divs36)
        assertEquals(divs36.size, divs36.toSet().size)

        // Prime 17
        assertEquals(listOf(1L, 17L), NumberTheoryEngine.findDivisors(17))

        // Invalid inputs rejected by parsePositiveInteger
        listOf("", "0", "-5", "abc", "1000000001", "12.5").forEach { bad ->
            assertNull("Expected null for '$bad'", NumberTheoryEngine.parsePositiveInteger(bad))
        }

        // Large supported value: 10^9 = 2^9 * 5^9 -> (9+1)*(9+1) = 100 divisors
        val divsMax = NumberTheoryEngine.findDivisors(1_000_000_000L)
        assertEquals(100, divsMax.size)
        assertEquals(divsMax.sorted(), divsMax)
        val pairsMax = NumberTheoryEngine.findFactorPairs(1_000_000_000L)
        assertEquals(50, pairsMax.size)
        pairsMax.forEach { pair ->
            assertTrue(pair.first <= pair.second)
            assertEquals(1_000_000_000L, pair.product)
        }
    }

    // -------------------------------------------------------------------------
    // Navigation & Fallback Tests
    // -------------------------------------------------------------------------
    @Test
    fun batch2NavigationRoutesToComposeWithLegacyFallbacks() {
        val mappings = listOf(
            SectionId.LEVEL_4 to ReferenceSectionId.ABSOLUTE_VALUE to level4::class.java,
            SectionId.LEVEL_5 to ReferenceSectionId.COMPOSITE_NUMBERS to level5::class.java,
            SectionId.LEVEL_6 to ReferenceSectionId.PRIME_NUMBERS to level6::class.java,
            SectionId.LEVEL_7 to ReferenceSectionId.DIVISORS to level7::class.java
        )
        mappings.forEach { (pair, fallbackClass) ->
            val (sectionId, refId) = pair
            assertEquals(refId, ReferenceSectionId.fromSectionId(sectionId))
            assertEquals(refId, ReferenceSectionId.fromWireId(refId.wireId))
            assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(sectionId))
            assertEquals(fallbackClass, LegacyNavigator.fallbackActivityFor(sectionId))
        }

        // All original sections 1..16 now route to Compose with preserved legacy fallbacks
        assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(SectionId.LEVEL_13))
        assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(SectionId.LEVEL_16))
        assertEquals(level13::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_13))
        assertEquals(level16::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_16))
    }
}
