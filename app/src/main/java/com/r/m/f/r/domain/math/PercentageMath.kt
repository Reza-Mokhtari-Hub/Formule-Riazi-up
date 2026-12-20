package com.r.m.f.r.domain.math

import java.math.BigDecimal
import java.math.RoundingMode

data class PercentageResult(
    val value: BigDecimal,
    val display: String,
    val visualPercent: Float,
    val steps: List<String>
)

data class PercentageConversion(
    val percentDisplay: String,
    val decimalDisplay: String,
    val fractionDisplay: String,
    val visualPercent: Float,
    val steps: List<String>
)

object PercentageMath {

    private val HUNDRED = BigDecimal("100")

    fun percentToAll(percent: BigDecimal): PercentageConversion {
        val decimal = percent.divide(HUNDRED)
        val scale = percent.scale().coerceAtLeast(0)
        val num = percent.movePointRight(scale).toBigInteger()
        val den = BigDecimal.TEN.pow(scale + 2).toBigInteger()
        val simplified = Rational(num, den).simplified()
        val pClean = DecimalMath.formatClean(percent)
        val dClean = DecimalMath.formatClean(decimal)
        val fClean = simplified.toDisplayString()
        val visual = percent.toFloat().coerceIn(0f, 100f)
        val steps = listOf(
            "درصد یعنی تقسیم بر 100: $pClean% = $pClean / 100",
            "نمایش اعشاری: $dClean",
            "کسر ساده‌شده: $fClean"
        )
        return PercentageConversion("$pClean%", dClean, fClean, visual, steps)
    }

    fun decimalToPercent(decimal: BigDecimal): PercentageResult {
        val percent = decimal.multiply(HUNDRED)
        val pClean = DecimalMath.formatClean(percent)
        val dClean = DecimalMath.formatClean(decimal)
        return PercentageResult(
            value = percent,
            display = "$pClean%",
            visualPercent = percent.toFloat().coerceIn(0f, 100f),
            steps = listOf(
                "برای تبدیل اعشار به درصد، آن را در 100 ضرب می‌کنیم.",
                "$dClean × 100 = $pClean%"
            )
        )
    }

    fun fractionToPercent(numerator: BigDecimal, denominator: BigDecimal): MathResult<PercentageResult> {
        if (denominator.compareTo(BigDecimal.ZERO) == 0) {
            return MathResult.Error("مخرج کسر نمی‌تواند صفر باشد.")
        }
        val product = numerator.multiply(HUNDRED)
        val exact = runCatching { product.divide(denominator) }.getOrNull()
        val percent = exact ?: product.divide(denominator, 2, RoundingMode.HALF_UP)
        val pClean = DecimalMath.formatClean(percent)
        val approx = if (exact != null) "=" else "≈"
        return MathResult.Success(
            PercentageResult(
                value = percent,
                display = "$pClean%",
                visualPercent = percent.toFloat().coerceIn(0f, 100f),
                steps = listOf(
                    "کسر را در 100 ضرب می‌کنیم: (${DecimalMath.formatClean(numerator)} / ${DecimalMath.formatClean(denominator)}) × 100",
                    "حاصل $approx $pClean%"
                )
            )
        )
    }

    fun percentOf(percent: BigDecimal, base: BigDecimal): PercentageResult {
        val value = base.multiply(percent).divide(HUNDRED)
        val pClean = DecimalMath.formatClean(percent)
        val bClean = DecimalMath.formatClean(base)
        val vClean = DecimalMath.formatClean(value)
        return PercentageResult(
            value = value,
            display = vClean,
            visualPercent = percent.toFloat().coerceIn(0f, 100f),
            steps = listOf(
                "ابتدا درصد را به عدد اعشاری یا کسر صدم تبدیل می‌کنیم: $pClean/100",
                "سپس در مقدار کل ضرب می‌کنیم: ($pClean × $bClean) ÷ 100 = $vClean"
            )
        )
    }

    fun whatPercentOf(part: BigDecimal, whole: BigDecimal): MathResult<PercentageResult> {
        if (whole.compareTo(BigDecimal.ZERO) == 0) {
            return MathResult.Error("مقدار کل نمی‌تواند صفر باشد.")
        }
        val product = part.multiply(HUNDRED)
        val exact = runCatching { product.divide(whole) }.getOrNull()
        val percent = exact ?: product.divide(whole, 2, RoundingMode.HALF_UP)
        val pClean = DecimalMath.formatClean(percent)
        val approx = if (exact != null) "=" else "≈"
        return MathResult.Success(
            PercentageResult(
                value = percent,
                display = "$pClean%",
                visualPercent = percent.toFloat().coerceIn(0f, 100f),
                steps = listOf(
                    "نسبت جزء به کل را می‌نویسیم: ${DecimalMath.formatClean(part)} / ${DecimalMath.formatClean(whole)}",
                    "در 100 ضرب می‌کنیم: $approx $pClean%"
                )
            )
        )
    }

    fun increaseByPercent(base: BigDecimal, percent: BigDecimal): PercentageResult {
        val delta = base.multiply(percent).divide(HUNDRED)
        val finalVal = base.add(delta)
        val bClean = DecimalMath.formatClean(base)
        val pClean = DecimalMath.formatClean(percent)
        val dClean = DecimalMath.formatClean(delta)
        val fClean = DecimalMath.formatClean(finalVal)
        return PercentageResult(
            value = finalVal,
            display = fClean,
            visualPercent = percent.toFloat().coerceIn(0f, 100f),
            steps = listOf(
                "مقدار افزایش: $pClean% از $bClean = $dClean",
                "مقدار نهایی: $bClean + $dClean = $fClean"
            )
        )
    }

    fun decreaseByPercent(base: BigDecimal, percent: BigDecimal): PercentageResult {
        val delta = base.multiply(percent).divide(HUNDRED)
        val finalVal = base.subtract(delta)
        val bClean = DecimalMath.formatClean(base)
        val pClean = DecimalMath.formatClean(percent)
        val dClean = DecimalMath.formatClean(delta)
        val fClean = DecimalMath.formatClean(finalVal)
        return PercentageResult(
            value = finalVal,
            display = fClean,
            visualPercent = percent.toFloat().coerceIn(0f, 100f),
            steps = listOf(
                "مقدار کاهش: $pClean% از $bClean = $dClean",
                "مقدار نهایی: $bClean - $dClean = $fClean"
            )
        )
    }
}
