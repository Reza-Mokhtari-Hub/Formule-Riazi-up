package com.r.m.f.r.domain.math

import java.math.BigInteger

data class Rational(
    val numerator: BigInteger,
    val denominator: BigInteger
) : Comparable<Rational> {

    init {
        require(denominator != BigInteger.ZERO) { "مخرج کسر نمی‌تواند صفر باشد." }
    }

    /**
     * Normalized canonical form: positive denominator and reduced by gcd.
     */
    fun simplified(): Rational {
        if (numerator == BigInteger.ZERO) {
            return Rational(BigInteger.ZERO, BigInteger.ONE)
        }
        val sign = if (denominator < BigInteger.ZERO) -BigInteger.ONE else BigInteger.ONE
        val num = numerator * sign
        val den = denominator * sign
        val g = num.abs().gcd(den.abs())
        return Rational(num / g, den / g)
    }

    fun gcd(): BigInteger = numerator.abs().gcd(denominator.abs()).coerceAtLeast(BigInteger.ONE)

    fun toDisplayString(): String {
        val s = simplified()
        return if (s.denominator == BigInteger.ONE) {
            s.numerator.toString()
        } else {
            "${s.numerator}/${s.denominator}"
        }
    }

    fun toRawString(): String = "$numerator/$denominator"

    override fun compareTo(other: Rational): Int {
        val a = this.simplified()
        val b = other.simplified()
        return (a.numerator * b.denominator).compareTo(b.numerator * a.denominator)
    }

    companion object {
        fun of(num: Long, den: Long): Rational = Rational(BigInteger.valueOf(num), BigInteger.valueOf(den))
    }
}

data class MixedNumber(
    val whole: BigInteger,
    val remainderNumerator: BigInteger,
    val denominator: BigInteger
) {
    fun toDisplayString(): String = when {
        remainderNumerator == BigInteger.ZERO -> whole.toString()
        whole == BigInteger.ZERO -> "$remainderNumerator/$denominator"
        else -> "$whole + $remainderNumerator/$denominator"
    }
}

enum class FractionOp(val symbol: String, val labelFa: String) {
    ADD("+", "جمع"),
    SUBTRACT("-", "تفریق"),
    MULTIPLY("×", "ضرب"),
    DIVIDE("÷", "تقسیم"),
    COMPARE("؟", "مقایسه")
}

sealed interface MathResult<out T> {
    data class Success<T>(val value: T) : MathResult<T>
    data class Error(val messageFa: String) : MathResult<Nothing>
}

data class FractionCalculation(
    val result: Rational,
    val comparisonSymbol: String? = null,
    val mixedNumber: MixedNumber? = null,
    val steps: List<String>
)

object FractionMath {

    fun parse(numRaw: String, denRaw: String): MathResult<Rational> {
        val n = DigitParser.parseBigInteger(numRaw)
            ?: return MathResult.Error("صورت کسر را به‌صورت عدد صحیح وارد کنید.")
        val d = DigitParser.parseBigInteger(denRaw)
            ?: return MathResult.Error("مخرج کسر را به‌صورت عدد صحیح وارد کنید.")
        if (d == BigInteger.ZERO) {
            return MathResult.Error("مخرج کسر نمی‌تواند صفر باشد.")
        }
        return MathResult.Success(Rational(n, d))
    }

    fun lcm(a: BigInteger, b: BigInteger): BigInteger {
        if (a == BigInteger.ZERO || b == BigInteger.ZERO) return BigInteger.ZERO
        return (a.abs() / a.abs().gcd(b.abs())) * b.abs()
    }

    fun simplifyWithSteps(r: Rational): FractionCalculation {
        val positiveDen = if (r.denominator < BigInteger.ZERO) {
            Rational(-r.numerator, -r.denominator)
        } else {
            r
        }
        val g = positiveDen.numerator.abs().gcd(positiveDen.denominator.abs())
        val simplified = positiveDen.simplified()
        val steps = buildList {
            if (r.denominator < BigInteger.ZERO) {
                add("علامت منفی مخرج به صورت منتقل می‌شود: ${positiveDen.toRawString()}")
            }
            if (r.numerator == BigInteger.ZERO) {
                add("چون صورت صفر است، مقدار کسر برابر 0 است.")
            } else if (g == BigInteger.ONE) {
                add("ب.م.م صورت و مخرج برابر 1 است، پس کسر از قبل ساده است: ${simplified.toRawString()}")
            } else {
                add("ب.م.م (${positiveDen.numerator.abs()}, ${positiveDen.denominator}) = $g")
                add("صورت و مخرج را بر $g تقسیم می‌کنیم: ${simplified.toDisplayString()}")
            }
        }
        return FractionCalculation(
            result = simplified,
            mixedNumber = toMixedOrNull(simplified),
            steps = steps
        )
    }

    fun toMixed(r: Rational): MixedNumber {
        val s = r.simplified()
        val whole = s.numerator.divide(s.denominator)
        val rem = s.numerator.remainder(s.denominator).abs()
        return MixedNumber(whole, rem, s.denominator)
    }

    fun fromMixed(whole: BigInteger, num: BigInteger, den: BigInteger): MathResult<Rational> {
        if (den == BigInteger.ZERO) return MathResult.Error("مخرج کسر نمی‌تواند صفر باشد.")
        val sign = if (whole < BigInteger.ZERO) -BigInteger.ONE else BigInteger.ONE
        val absDen = den.abs()
        val absWhole = whole.abs()
        val absNum = num.abs()
        val improperNum = sign * (absWhole * absDen + absNum)
        val finalNum = if (den < BigInteger.ZERO) -improperNum else improperNum
        return MathResult.Success(Rational(finalNum, absDen).simplified())
    }

    private fun toMixedOrNull(s: Rational): MixedNumber? {
        return if (s.numerator.abs() > s.denominator && s.denominator != BigInteger.ONE) {
            toMixed(s)
        } else {
            null
        }
    }

    fun calculate(aRaw: Rational, bRaw: Rational, op: FractionOp): MathResult<FractionCalculation> {
        val a = aRaw.simplified()
        val b = bRaw.simplified()

        return when (op) {
            FractionOp.ADD -> {
                val commonDen = lcm(a.denominator, b.denominator)
                val mulA = commonDen / a.denominator
                val mulB = commonDen / b.denominator
                val numA = a.numerator * mulA
                val numB = b.numerator * mulB
                val sumNum = numA + numB
                val res = Rational(sumNum, commonDen).simplified()
                val steps = listOf(
                    "ک.م.م مخرج‌ها (${a.denominator}, ${b.denominator}) = $commonDen",
                    "هم‌مخرج می‌کنیم: $numA/$commonDen + $numB/$commonDen",
                    "صورت‌ها را جمع می‌کنیم: ($numA + $numB)/$commonDen = $sumNum/$commonDen",
                    "ساده‌شده: ${res.toDisplayString()}"
                )
                MathResult.Success(FractionCalculation(res, mixedNumber = toMixedOrNull(res), steps = steps))
            }

            FractionOp.SUBTRACT -> {
                val commonDen = lcm(a.denominator, b.denominator)
                val mulA = commonDen / a.denominator
                val mulB = commonDen / b.denominator
                val numA = a.numerator * mulA
                val numB = b.numerator * mulB
                val diffNum = numA - numB
                val res = Rational(diffNum, commonDen).simplified()
                val steps = listOf(
                    "ک.م.م مخرج‌ها (${a.denominator}, ${b.denominator}) = $commonDen",
                    "هم‌مخرج می‌کنیم: $numA/$commonDen - $numB/$commonDen",
                    "صورت‌ها را کم می‌کنیم: ($numA - $numB)/$commonDen = $diffNum/$commonDen",
                    "ساده‌شده: ${res.toDisplayString()}"
                )
                MathResult.Success(FractionCalculation(res, mixedNumber = toMixedOrNull(res), steps = steps))
            }

            FractionOp.MULTIPLY -> {
                val rawNum = a.numerator * b.numerator
                val rawDen = a.denominator * b.denominator
                val res = Rational(rawNum, rawDen).simplified()
                val steps = listOf(
                    "صورت در صورت و مخرج در مخرج ضرب می‌شود:",
                    "(${a.numerator} × ${b.numerator}) / (${a.denominator} × ${b.denominator}) = $rawNum/$rawDen",
                    "ساده‌شده: ${res.toDisplayString()}"
                )
                MathResult.Success(FractionCalculation(res, mixedNumber = toMixedOrNull(res), steps = steps))
            }

            FractionOp.DIVIDE -> {
                if (b.numerator == BigInteger.ZERO) {
                    return MathResult.Error("تقسیم بر کسر صفر مجاز نیست.")
                }
                val reciprocal = Rational(b.denominator, b.numerator)
                val rawNum = a.numerator * reciprocal.numerator
                val rawDen = a.denominator * reciprocal.denominator
                val res = Rational(rawNum, rawDen).simplified()
                val steps = listOf(
                    "کسر اول را در معکوس کسر دوم ضرب می‌کنیم:",
                    "${a.toDisplayString()} × (${reciprocal.numerator}/${reciprocal.denominator})",
                    "= $rawNum/$rawDen → ساده‌شده: ${res.toDisplayString()}"
                )
                MathResult.Success(FractionCalculation(res, mixedNumber = toMixedOrNull(res), steps = steps))
            }

            FractionOp.COMPARE -> {
                val commonDen = lcm(a.denominator, b.denominator)
                val numA = a.numerator * (commonDen / a.denominator)
                val numB = b.numerator * (commonDen / b.denominator)
                val symbol = when {
                    numA > numB -> ">"
                    numA < numB -> "<"
                    else -> "="
                }
                val steps = listOf(
                    "برای مقایسه، مخرج‌ها را هم‌مخرج می‌کنیم: ک.م.م = $commonDen",
                    "${a.toDisplayString()} = $numA/$commonDen و ${b.toDisplayString()} = $numB/$commonDen",
                    "مقایسه صورت‌ها: $numA $symbol $numB پس ${a.toDisplayString()} $symbol ${b.toDisplayString()}"
                )
                MathResult.Success(
                    FractionCalculation(
                        result = if (numA >= numB) a else b,
                        comparisonSymbol = symbol,
                        steps = steps
                    )
                )
            }
        }
    }
}
