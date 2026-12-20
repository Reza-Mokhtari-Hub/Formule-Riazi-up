package com.r.m.f.r.core.math

import java.math.BigDecimal
import java.math.BigInteger
import java.math.MathContext
import java.math.RoundingMode

/**
 * Immutable exact rational number backed by BigInteger (reduced, denominator > 0).
 * Eliminates floating-point rounding drift in rational comparison, equations, slopes, and probability.
 */
class Rational private constructor(
    val numerator: BigInteger,
    val denominator: BigInteger
) : Comparable<Rational> {

    val isInteger: Boolean get() = denominator == BigInteger.ONE
    val isZero: Boolean get() = numerator == BigInteger.ZERO

    operator fun plus(other: Rational): Rational =
        of(numerator * other.denominator + other.numerator * denominator, denominator * other.denominator)

    operator fun minus(other: Rational): Rational =
        of(numerator * other.denominator - other.numerator * denominator, denominator * other.denominator)

    operator fun times(other: Rational): Rational =
        of(numerator * other.numerator, denominator * other.denominator)

    operator fun div(other: Rational): Rational {
        require(!other.isZero) { "Division by zero" }
        return of(numerator * other.denominator, denominator * other.numerator)
    }

    operator fun unaryMinus(): Rational = Rational(numerator.negate(), denominator)

    fun abs(): Rational = if (numerator.signum() < 0) unaryMinus() else this

    override fun compareTo(other: Rational): Int =
        (numerator * other.denominator).compareTo(other.numerator * denominator)

    fun toDecimalString(scale: Int = 2): String {
        if (isInteger) return numerator.toString()
        val dec = BigDecimal(numerator).divide(BigDecimal(denominator), scale, RoundingMode.HALF_UP)
        return NumberTheoryEngine.formatCleanDecimal(dec)
    }

    fun toDisplayString(): String =
        if (isInteger) numerator.toString() else "$numerator/$denominator"

    fun toCanonicalKey(): String = "$numerator/$denominator"

    fun toDouble(): Double =
        BigDecimal(numerator).divide(BigDecimal(denominator), MathContext.DECIMAL64).toDouble()

    override fun equals(other: Any?): Boolean =
        other is Rational && numerator == other.numerator && denominator == other.denominator

    override fun hashCode(): Int = 31 * numerator.hashCode() + denominator.hashCode()

    override fun toString(): String = toDisplayString()

    companion object {
        val ZERO = Rational(BigInteger.ZERO, BigInteger.ONE)
        val ONE = Rational(BigInteger.ONE, BigInteger.ONE)

        fun of(num: Long, den: Long = 1L): Rational =
            of(BigInteger.valueOf(num), BigInteger.valueOf(den))

        fun of(num: Int, den: Int = 1): Rational =
            of(BigInteger.valueOf(num.toLong()), BigInteger.valueOf(den.toLong()))

        fun of(num: BigInteger, den: BigInteger = BigInteger.ONE): Rational {
            require(den != BigInteger.ZERO) { "Denominator cannot be zero" }
            if (num == BigInteger.ZERO) return ZERO
            val sign = if (den.signum() < 0) -1 else 1
            val n = if (sign < 0) num.negate() else num
            val d = if (sign < 0) den.negate() else den
            val g = n.abs().gcd(d)
            return Rational(n.divide(g), d.divide(g))
        }
    }
}
