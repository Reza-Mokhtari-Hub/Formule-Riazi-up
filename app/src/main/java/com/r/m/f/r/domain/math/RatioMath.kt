package com.r.m.f.r.domain.math

import java.math.BigDecimal
import java.math.BigInteger
import java.math.RoundingMode

data class RatioResult(
    val left: BigInteger,
    val right: BigInteger,
    val equivalentExamples: List<Pair<BigInteger, BigInteger>>,
    val steps: List<String>
) {
    val display: String get() = "$left : $right"
}

data class ProportionResult(
    val unknownX: BigDecimal,
    val displayX: String,
    val steps: List<String>
)

object RatioMath {

    fun simplify(left: BigInteger, right: BigInteger): MathResult<RatioResult> {
        if (left == BigInteger.ZERO && right == BigInteger.ZERO) {
            return MathResult.Error("هر دو طرف نسبت نمی‌توانند صفر باشند.")
        }
        if (right == BigInteger.ZERO) {
            return MathResult.Error("مقدار دوم نسبت نمی‌تواند صفر باشد.")
        }
        val sign = if (right < BigInteger.ZERO) -BigInteger.ONE else BigInteger.ONE
        val a = left * sign
        val b = right * sign
        val g = a.abs().gcd(b.abs()).coerceAtLeast(BigInteger.ONE)
        val sa = a / g
        val sb = b / g
        val equivalents = listOf(2L, 3L, 4L).map { factor ->
            val f = BigInteger.valueOf(factor)
            (sa * f) to (sb * f)
        }
        val steps = listOf(
            "ب.م.م دو مقدار (${a.abs()}, ${b.abs()}) = $g",
            "هر دو طرف را بر $g تقسیم می‌کنیم: $sa : $sb",
            "نمونه نسبت‌های مساوی: " + equivalents.joinToString(" ، ") { "${it.first}:${it.second}" }
        )
        return MathResult.Success(RatioResult(sa, sb, equivalents, steps))
    }

    /**
     * Solves direct proportion a : b = c : x  →  x = (b × c) / a
     */
    fun solveDirectProportion(a: BigDecimal, b: BigDecimal, c: BigDecimal): MathResult<ProportionResult> {
        if (a.compareTo(BigDecimal.ZERO) == 0) {
            return MathResult.Error("مقدار اول (a) در تناسب نمی‌تواند صفر باشد.")
        }
        val product = b.multiply(c)
        val exact = runCatching { product.divide(a) }.getOrNull()
        val x = exact ?: product.divide(a, 4, RoundingMode.HALF_UP)
        val displayX = DecimalMath.formatClean(x)
        val cleanA = DecimalMath.formatClean(a)
        val cleanB = DecimalMath.formatClean(b)
        val cleanC = DecimalMath.formatClean(c)
        val cleanProd = DecimalMath.formatClean(product)
        val approxSign = if (exact != null) "=" else "≈"
        val steps = listOf(
            "تناسب مستقیم: $cleanA / $cleanB = $cleanC / x",
            "ضرب طرفین و وسطین: $cleanA × x = $cleanB × $cleanC = $cleanProd",
            "تقسیم بر $cleanA: x $approxSign $cleanProd ÷ $cleanA $approxSign $displayX"
        )
        return MathResult.Success(ProportionResult(x, displayX, steps))
    }
}
