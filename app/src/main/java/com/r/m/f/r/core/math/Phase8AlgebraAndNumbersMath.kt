package com.r.m.f.r.core.math

import java.math.BigInteger
import kotlin.math.abs

// -----------------------------------------------------------------------------
// LEVEL_21: Powers & Roots
// -----------------------------------------------------------------------------
data class PowerComputation(
    val base: Long,
    val exponent: Int,
    val value: BigInteger,
    val expansionText: String,
    val stepsFa: List<String>
)

data class SquareRootEstimate(
    val radicand: Long,
    val lowerRoot: Long,
    val upperRoot: Long,
    val lowerSquare: Long,
    val upperSquare: Long,
    val isPerfectSquare: Boolean,
    val closerRoot: Long
)

// -----------------------------------------------------------------------------
// LEVEL_23: Algebra & Linear Equations
// -----------------------------------------------------------------------------
data class LinearEquationSolution(
    val a: Int,
    val b: Int,
    val c: Int,
    val d: Int, // Equation form: ax + b = cx + d
    val solution: Rational?, // null if no unique solution
    val hasInfiniteSolutions: Boolean,
    val stepsFa: List<String>
)

// -----------------------------------------------------------------------------
// LEVEL_24: Patterns & Sequences
// -----------------------------------------------------------------------------
enum class SequenceKind(val labelFa: String) {
    ARITHMETIC("الگوی افزایشی/کاهشی"),
    GEOMETRIC("الگوی ضربی ساده")
}

data class SequenceInfo(
    val kind: SequenceKind,
    val firstTerm: Long,
    val stepOrRatio: Long,
    val terms: List<BigInteger>,
    val ruleFa: String
)

object Phase8AlgebraAndNumbersMath {

    /**
     * Exact integer exponentiation (non-negative exponent) with student-friendly steps.
     */
    fun computePower(base: Long, exponent: Int): PowerComputation {
        require(exponent in 0..20) { "Exponent out of educational range" }
        val bigBase = BigInteger.valueOf(base)
        val value = bigBase.pow(exponent)
        val baseStr = if (base < 0) "($base)" else "$base"
        val expansion = when {
            exponent == 0 -> "1"
            exponent == 1 -> "$base"
            exponent <= 8 -> List(exponent) { baseStr }.joinToString(" × ")
            else -> "$baseStr${NumberTheoryEngine.toSuperscript(exponent)}"
        }
        val steps = buildList {
            when {
                exponent == 0 && base == 0L -> add("0⁰ در ریاضیات مدرسه تعریف‌نشده است (معمولاً برای پایه‌های غیرصفر، a⁰ = 1).")
                exponent == 0 -> add("هر عدد غیرصفر به توان 0 برابر با 1 است: $baseStr⁰ = 1")
                exponent == 1 -> add("هر عدد به توان 1 برابر خودش است: $baseStr¹ = $base")
                else -> {
                    add("عدد $base باید $exponent بار در خودش ضرب شود.")
                    if (exponent <= 8) {
                        add("$baseStr${NumberTheoryEngine.toSuperscript(exponent)} = $expansion")
                    }
                    add("حاصل نهایی = $value")
                }
            }
        }
        return PowerComputation(
            base = base,
            exponent = exponent,
            value = value,
            expansionText = expansion,
            stepsFa = steps
        )
    }

    /**
     * Exact integer square root floor(sqrt(n)) via binary search without Double precision loss.
     */
    fun estimateSquareRoot(n: Long): SquareRootEstimate {
        require(n >= 0L) { "Radicand must be non-negative" }
        var low = 0L
        var high = minOf(n, 3_037_000_499L)
        while (low <= high) {
            val mid = (low + high) ushr 1
            val sq = mid * mid
            when {
                sq == n -> return SquareRootEstimate(
                    radicand = n,
                    lowerRoot = mid,
                    upperRoot = mid,
                    lowerSquare = sq,
                    upperSquare = sq,
                    isPerfectSquare = true,
                    closerRoot = mid
                )
                sq < n -> low = mid + 1
                else -> high = mid - 1
            }
        }
        val floorRoot = high
        val ceilRoot = floorRoot + 1
        val lowerSq = floorRoot * floorRoot
        val upperSq = ceilRoot * ceilRoot
        val closer = if ((n - lowerSq) <= (upperSq - n)) floorRoot else ceilRoot
        return SquareRootEstimate(
            radicand = n,
            lowerRoot = floorRoot,
            upperRoot = ceilRoot,
            lowerSquare = lowerSq,
            upperSquare = upperSq,
            isPerfectSquare = false,
            closerRoot = closer
        )
    }

    /**
     * Simplifies a linear expression (c1*x + k1) + (c2*x + k2) -> "${c}x + $k".
     */
    fun formatLinear(coeff: Int, constant: Int, variable: String = "x"): String {
        if (coeff == 0) return constant.toString()
        val xPart = when (coeff) {
            1 -> variable
            -1 -> "-$variable"
            else -> "$coeff$variable"
        }
        return when {
            constant == 0 -> xPart
            constant > 0 -> "$xPart + $constant"
            else -> "$xPart - ${abs(constant)}"
        }
    }

    /**
     * Exact step-by-step solver for a*x + b = c*x + d using balance operations.
     */
    fun solveLinearEquation(a: Int, b: Int, c: Int, d: Int): LinearEquationSolution {
        val leftStr = formatLinear(a, b)
        val rightStr = formatLinear(c, d)
        val netA = a - c
        val netRhs = d - b
        val steps = ArrayList<String>()
        steps.add("معادله اولیه: $leftStr = $rightStr")

        if (c != 0) {
            val opDesc = if (c > 0) "کم کردن ${formatLinear(c, 0)} از دو طرف" else "افزودن ${formatLinear(-c, 0)} به دو طرف"
            steps.add("$opDesc: ${formatLinear(netA, b)} = $d")
        }
        if (b != 0) {
            val opDesc = if (b > 0) "کم کردن $b از دو طرف" else "افزودن ${-b} به دو طرف"
            steps.add("$opDesc: ${formatLinear(netA, 0)} = $netRhs")
        }

        if (netA == 0) {
            return if (netRhs == 0) {
                steps.add("تساوی همیشه برقرار است ← بی‌نهایت جواب دارد.")
                LinearEquationSolution(a, b, c, d, null, true, steps)
            } else {
                steps.add("تساوی ناممکن است ← جواب ندارد.")
                LinearEquationSolution(a, b, c, d, null, false, steps)
            }
        }

        val sol = Rational.of(netRhs, netA)
        if (netA != 1) {
            steps.add("تقسیم دو طرف بر $netA: x = ${sol.toDisplayString()}")
        } else {
            steps.add("پاسخ نهایی: x = ${sol.toDisplayString()}")
        }
        return LinearEquationSolution(a, b, c, d, sol, false, steps)
    }

    /**
     * Generates arithmetic or geometric sequence terms cleanly with BigInteger.
     */
    fun generateSequence(
        kind: SequenceKind,
        firstTerm: Long,
        stepOrRatio: Long,
        count: Int
    ): SequenceInfo {
        val safeCount = count.coerceIn(1, 12)
        val terms = ArrayList<BigInteger>(safeCount)
        val a1 = BigInteger.valueOf(firstTerm)
        val param = BigInteger.valueOf(stepOrRatio)
        for (i in 0 until safeCount) {
            val term = when (kind) {
                SequenceKind.ARITHMETIC -> a1 + param * BigInteger.valueOf(i.toLong())
                SequenceKind.GEOMETRIC -> a1 * param.pow(i)
            }
            terms.add(term)
        }
        val rule = when (kind) {
            SequenceKind.ARITHMETIC -> if (stepOrRatio >= 0) {
                "شروع از $firstTerm و در هر مرحله +$stepOrRatio"
            } else {
                "شروع از $firstTerm و در هر مرحله $stepOrRatio"
            }
            SequenceKind.GEOMETRIC -> "شروع از $firstTerm و در هر مرحله ×$stepOrRatio"
        }
        return SequenceInfo(kind, firstTerm, stepOrRatio, terms, rule)
    }
}
