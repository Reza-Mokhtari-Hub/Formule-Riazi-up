package com.r.m.f.r

import com.r.m.f.r.core.math.AlgebraicEvalResult
import com.r.m.f.r.core.math.Batch4MathEngine
import com.r.m.f.r.core.math.ComparisonRelation
import com.r.m.f.r.core.math.GamePhase
import com.r.m.f.r.core.math.NumberComparisonResult
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.PrimeQuizEngine
import com.r.m.f.r.core.math.ScientificNotationResult
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningModuleActivity
import com.r.m.f.r.feature.reference.ReferenceSectionActivity
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.navigation.LegacyNavigator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal
import kotlin.random.Random

class Batch4ReferenceMigrationTest {

    // -------------------------------------------------------------------------
    // LEVEL_13: Exact BigDecimal Comparison
    // -------------------------------------------------------------------------
    @Test
    fun numberComparisonHandlesPositiveNegativeZeroDecimalsAndPersianDigits() {
        val gt = Batch4MathEngine.compareNumbers("12.5", "12.05") as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.GREATER, gt.relation)
        assertEquals("12.5 > 12.05", gt.ltrExpression)
        assertEquals("0.45", gt.absoluteDifference)

        val neg = Batch4MathEngine.compareNumbers("-2", "-7") as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.GREATER, neg.relation)
        assertEquals("-2 > -7", neg.ltrExpression)
        assertEquals("5", neg.absoluteDifference)

        val lt = Batch4MathEngine.compareNumbers("0.09", "0.1") as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.LESS, lt.relation)
        assertEquals("0.09 < 0.1", lt.ltrExpression)
        assertEquals("0.01", lt.absoluteDifference)

        val eq = Batch4MathEngine.compareNumbers("2.500", "2.5") as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.EQUAL, eq.relation)
        assertEquals("0", eq.absoluteDifference)

        val zeroEq = Batch4MathEngine.compareNumbers("-0.0", "0") as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.EQUAL, zeroEq.relation)
        assertEquals("0", zeroEq.firstDisplay)

        // Exact precision beyond IEEE 754 Double (~17 digits)
        val precisionA = "1.0000000000000000000001"
        val precisionB = "1.0000000000000000000000"
        val exact = Batch4MathEngine.compareNumbers(precisionA, precisionB) as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.GREATER, exact.relation)

        // Persian & Arabic digits
        val persian = Batch4MathEngine.compareNumbers("−۳٫۵", "-٤") as NumberComparisonResult.Success
        assertEquals(ComparisonRelation.GREATER, persian.relation)
        assertEquals("-3.5", persian.firstDisplay)
        assertEquals("-4", persian.secondDisplay)

        listOf("" to "1", "1" to "", "abc" to "2", "NaN" to "1", "1" to "Infinity").forEach { (a, b) ->
            assertTrue(
                "Expected error for ($a, $b)",
                Batch4MathEngine.compareNumbers(a, b) is NumberComparisonResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // LEVEL_14: Timed Prime/Composite Game Engine
    // -------------------------------------------------------------------------
    @Test
    fun primeGamePoolsExcludeInvalidNumbersAndGenerateBalancedDistribution() {
        assertTrue(PrimeQuizEngine.primesInRange.isNotEmpty())
        assertTrue(PrimeQuizEngine.compositesInRange.isNotEmpty())
        assertFalse(PrimeQuizEngine.primesInRange.contains(1))
        assertFalse(PrimeQuizEngine.compositesInRange.contains(1))
        assertTrue(PrimeQuizEngine.primesInRange.all { it in 2..500 && NumberTheoryEngine.isPrime(it.toLong()) })
        assertTrue(PrimeQuizEngine.compositesInRange.all { it in 4..500 && NumberTheoryEngine.isComposite(it.toLong()) })

        val rng = Random(42)
        var primeCount = 0
        var prev: Int? = null
        val samples = 1000
        repeat(samples) {
            val n = PrimeQuizEngine.nextQuestionNumber(previousNumber = prev, random = rng)
            assertTrue("Number $n out of valid range", n in 2..500)
            if (NumberTheoryEngine.isPrime(n.toLong())) primeCount++
            prev = n
        }
        // Balanced random distribution around ~50% (raw uniform 2..500 would only be ~19%!)
        assertTrue("Expected balanced prime ratio, got $primeCount/$samples", primeCount in 420..580)
    }

    @Test
    fun primeGameLifecycleTimerScoringDoubleTapGuardAndRestartWork() {
        val rng = Random(123)
        var state = PrimeQuizEngine.startNewGame(rng)
        assertEquals(GamePhase.PLAYING, state.phase)
        assertEquals(60, state.remainingSeconds)
        assertEquals(0, state.score)
        assertEquals(0, state.totalQuestions)

        // Answer 3 questions correctly to reach score = 3
        val q1Id = state.currentQuestionId
        val q1Prime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, q1Id, q1Prime, rng)
        assertEquals(1, state.score)
        assertEquals(1, state.totalQuestions)
        assertEquals(1, state.correctCount)
        assertNotNull(state.lastFeedback)
        assertTrue(state.lastFeedback!!.wasCorrect)

        // Duplicate tap with stale questionId MUST be ignored
        val afterDup = PrimeQuizEngine.submitAnswer(state, q1Id, q1Prime, rng)
        assertEquals(state.score, afterDup.score)
        assertEquals(state.totalQuestions, afterDup.totalQuestions)
        assertEquals(state.currentQuestionId, afterDup.currentQuestionId)

        repeat(2) {
            val qId = state.currentQuestionId
            val qPrime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
            state = PrimeQuizEngine.submitAnswer(state, qId, qPrime, rng)
        }
        assertEquals(3, state.score)
        assertEquals(3, state.totalQuestions)
        assertEquals(3, state.correctCount)

        // Answer wrong -> score decrements by 2 (3 -> 1), then clamps at 0 (1 - 2 -> 0)
        val qWrong1Id = state.currentQuestionId
        val qWrong1Prime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, qWrong1Id, !qWrong1Prime, rng)
        assertEquals(1, state.score)
        assertEquals(4, state.totalQuestions)
        assertFalse(state.lastFeedback!!.wasCorrect)

        val qWrong2Id = state.currentQuestionId
        val qWrong2Prime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, qWrong2Id, !qWrong2Prime, rng)
        assertEquals("Score must not drop below 0", 0, state.score)
        assertEquals(5, state.totalQuestions)

        // Pause freezes timer and blocks answers
        state = PrimeQuizEngine.pauseGame(state)
        assertEquals(GamePhase.PAUSED, state.phase)
        assertEquals(60, PrimeQuizEngine.tickSecond(state).remainingSeconds)
        val whilePaused = PrimeQuizEngine.submitAnswer(state, state.currentQuestionId, true, rng)
        assertEquals(state.totalQuestions, whilePaused.totalQuestions)

        // Resume and count down to finish
        state = PrimeQuizEngine.resumeGame(state)
        assertEquals(GamePhase.PLAYING, state.phase)
        repeat(60) {
            state = PrimeQuizEngine.tickSecond(state)
        }
        assertEquals(0, state.remainingSeconds)
        assertEquals(GamePhase.FINISHED, state.phase)

        // Submitting after finish must NOT change score
        val afterEnd = PrimeQuizEngine.submitAnswer(state, state.currentQuestionId, true, rng)
        assertEquals(state.score, afterEnd.score)
        assertEquals(state.totalQuestions, afterEnd.totalQuestions)

        // Restart resets cleanly
        val restarted = PrimeQuizEngine.startNewGame(rng)
        assertEquals(GamePhase.PLAYING, restarted.phase)
        assertEquals(60, restarted.remainingSeconds)
        assertEquals(0, restarted.score)
        assertEquals(0, restarted.totalQuestions)
    }

    // -------------------------------------------------------------------------
    // LEVEL_15: Standard Scientific Notation (1 <= |a| < 10, NO engineering)
    // -------------------------------------------------------------------------
    @Test
    fun scientificNotationProducesTrueNormalizedFormAndPreservesValue() {
        val cases = listOf(
            "12345.6" to ("1.23456" to 4),
            "0.0042" to ("4.2" to -3),
            "-890000" to ("-8.9" to 5),
            "7.5" to ("7.5" to 0),
            "1000" to ("1" to 3),
            "10000" to ("1" to 4),
            "12" to ("1.2" to 1),
            "-0.000000705" to ("-7.05" to -7),
            "۱۲۳۴٫۵" to ("1.2345" to 3)
        )
        cases.forEach { (raw, expected) ->
            val res = Batch4MathEngine.toScientificNotation(raw) as ScientificNotationResult.Success
            assertFalse(res.isZero)
            assertEquals("coeff mismatch for $raw", expected.first, res.coefficientDisplay)
            assertEquals("exp mismatch for $raw", expected.second, res.exponent)

            // Coefficient magnitude must strictly be in [1, 10)
            val absCoeff = res.coefficient.abs()
            assertTrue("$raw coeff $absCoeff < 1", absCoeff >= BigDecimal.ONE)
            assertTrue("$raw coeff $absCoeff >= 10", absCoeff < BigDecimal.TEN)

            // Reconstructed value must equal original value
            val reconstructed = res.coefficient.movePointRight(res.exponent)
            val original = NumberTheoryEngine.parseBigDecimalStrict(raw)!!
            assertEquals("value mismatch for $raw", 0, reconstructed.compareTo(original))
        }

        // Zero handling
        val zero = Batch4MathEngine.toScientificNotation("-0.000") as ScientificNotationResult.Success
        assertTrue(zero.isZero)
        assertEquals("0", zero.formattedSuperscript)
        assertEquals(0, zero.exponent)

        // Significant digits rounding (including rollover 9.999 -> 1 × 10^1)
        val rounded = Batch4MathEngine.toScientificNotation("12345.6", "3") as ScientificNotationResult.Success
        assertEquals("1.23", rounded.coefficientDisplay)
        assertEquals(4, rounded.exponent)

        val rollover = Batch4MathEngine.toScientificNotation("9.999", "2") as ScientificNotationResult.Success
        assertEquals("1", rollover.coefficientDisplay)
        assertEquals(1, rollover.exponent)

        // Superscript negative exponent rendering
        val small = Batch4MathEngine.toScientificNotation("0.0042") as ScientificNotationResult.Success
        assertEquals("4.2 × 10⁻³", small.formattedSuperscript)

        // Invalid inputs
        listOf("" to "", "abc" to "", "NaN" to "", "5" to "0", "5" to "-2", "5" to "31").forEach { (num, sig) ->
            assertTrue(
                "Expected error for ($num, $sig)",
                Batch4MathEngine.toScientificNotation(num, sig) is ScientificNotationResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // LEVEL_16: Safe Algebraic Expression Evaluator (BigDecimal, strict lexer)
    // -------------------------------------------------------------------------
    @Test
    fun algebraicEvaluatorHandlesPrecedenceParensUnaryMinusVariablesAndDecimals() {
        val r1 = Batch4MathEngine.evaluateAlgebraicExpression("2*a + 3*b - c", "a=1, b=5, c=4") as AlgebraicEvalResult.Success
        assertEquals("13", r1.resultDisplay)

        val r2 = Batch4MathEngine.evaluateAlgebraicExpression("(x + 2) * (y - 3)", "x=4, y=8") as AlgebraicEvalResult.Success
        assertEquals("30", r2.resultDisplay)

        // Precedence & unary minus
        val r3 = Batch4MathEngine.evaluateAlgebraicExpression("2 + 3 * 4", "") as AlgebraicEvalResult.Success
        assertEquals("14", r3.resultDisplay)

        val r4 = Batch4MathEngine.evaluateAlgebraicExpression("-(a + b)", "a=-2, b=5") as AlgebraicEvalResult.Success
        assertEquals("-3", r4.resultDisplay)

        val r5 = Batch4MathEngine.evaluateAlgebraicExpression("-a + b / 2", "a=3, b=10") as AlgebraicEvalResult.Success
        assertEquals("2", r5.resultDisplay)

        // Exact decimal addition (no Double 0.30000000000000004!)
        val r6 = Batch4MathEngine.evaluateAlgebraicExpression("0.1 + 0.2", "") as AlgebraicEvalResult.Success
        assertEquals("0.3", r6.resultDisplay)

        // Persian digits & Unicode operators
        val r7 = Batch4MathEngine.evaluateAlgebraicExpression("۲×a + ۱۰÷b", "a=۳، b=۲") as AlgebraicEvalResult.Success
        assertEquals("11", r7.resultDisplay)
    }

    @Test
    fun algebraicEvaluatorStrictlyRejectsInvalidExpressionsWithoutSilentSkipping() {
        val invalidCases = listOf(
            "" to "",
            "2 + @3" to "",
            "2 + $5" to "",
            "a + b" to "a=1",           // undefined variable b
            "10 / 0" to "",             // division by zero
            "10 / (a - 2)" to "a=2",    // division by zero via var
            "(2 + 3" to "",             // unclosed paren
            "2 + 3)" to "",             // extra closing paren
            "()" to "",                 // empty parens
            "2 +" to "",                // incomplete trailing operator
            "1.2.3 + 1" to "",          // malformed decimal
            "2(3)" to "",               // missing explicit *
            "2a + 1" to "a=3",          // missing explicit *
            "a + 1" to "a=",            // malformed var assignment
            "a + 1" to "a=abc"          // non-numeric var value
        )
        invalidCases.forEach { (expr, vars) ->
            assertTrue(
                "Expected error for expr='$expr', vars='$vars'",
                Batch4MathEngine.evaluateAlgebraicExpression(expr, vars) is AlgebraicEvalResult.Error
            )
        }
    }

    // -------------------------------------------------------------------------
    // Full 28-Section Integration & Fallback Safety Gate
    // -------------------------------------------------------------------------
    @Test
    fun all28SectionsUseComposeWith16PreservedLegacyFallbacks() {
        assertEquals(28, SectionCatalog.allSections.size)
        assertEquals(16, ReferenceSectionId.entries.size)

        // Every original section LEVEL_1..LEVEL_16 uses ReferenceSectionActivity + valid fallback
        val legacyClasses = listOf(
            level1::class.java, level2::class.java, level3::class.java, level4::class.java,
            level5::class.java, level6::class.java, level7::class.java, level8::class.java,
            level9::class.java, level10::class.java, level11::class.java, level12::class.java,
            level13::class.java, level14::class.java, level15::class.java, level16::class.java
        )
        for (i in 0 until 16) {
            val sectionId = SectionId.entries[i]
            val refId = ReferenceSectionId.fromSectionId(sectionId)
            assertNotNull("Missing ReferenceSectionId for $sectionId", refId)
            assertEquals(refId, ReferenceSectionId.fromWireId(refId!!.wireId))
            assertEquals(ReferenceSectionActivity::class.java, LegacyNavigator.targetActivityFor(sectionId))
            assertEquals(legacyClasses[i], LegacyNavigator.fallbackActivityFor(sectionId))
        }

        // Every Phase 4 & Phase 8 section LEVEL_17..LEVEL_28 uses LearningModuleActivity
        SectionId.entries.drop(16).forEach { id ->
            assertEquals(LearningModuleActivity::class.java, LegacyNavigator.targetActivityFor(id))
            assertNotNull(LegacyNavigator.learningModuleIdFor(id))
        }

        // Every section is findable by its own title in Search
        SectionCatalog.allSections.forEach { section ->
            val hits = SectionCatalog.filterSections(section.title)
            assertTrue(
                "Search failed to find ${section.id} by title '${section.title}'",
                hits.any { it.id == section.id }
            )
        }

        // Unique wireIds
        assertEquals(
            ReferenceSectionId.entries.size,
            ReferenceSectionId.entries.map { it.wireId }.toSet().size
        )
    }
}
