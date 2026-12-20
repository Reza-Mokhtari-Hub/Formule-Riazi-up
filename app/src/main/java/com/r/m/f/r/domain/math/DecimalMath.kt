package com.r.m.f.r.domain.math

import java.math.BigDecimal
import java.math.BigInteger
import java.math.RoundingMode

data class PlaceValueEntry(
    val placeLabelFa: String,
    val digit: Char,
    val isFractionPart: Boolean
)

data class DecimalOperationResult(
    val value: BigDecimal,
    val display: String,
    val steps: List<String>
)

data class FractionDecimalConversion(
    val decimal: BigDecimal,
    val isTerminating: Boolean,
    val display: String,
    val steps: List<String>
)

enum class DecimalOp(val symbol: String, val labelFa: String) {
    ADD("+", "جمع"),
    SUBTRACT("-", "تفریق"),
    MULTIPLY("×", "ضرب"),
    DIVIDE("÷", "تقسیم"),
    COMPARE("؟", "مقایسه")
}

object DecimalMath {

    private val integerPlaceNames = listOf(
        "یکان", "دهگان", "صدگان", "یکان هزار", "دهگان هزار", "صدگان هزار", "یکان میلیون"
    )
    private val fractionPlaceNames = listOf(
        "دهم", "صدم", "هزارم", "ده‌هزارم", "صدهزارم", "میلیونم"
    )

    fun formatClean(value: BigDecimal): String {
        val stripped = value.stripTrailingZeros()
        return if (stripped.compareTo(BigDecimal.ZERO) == 0) "0" else stripped.toPlainString()
    }

    fun breakdownPlaceValues(value: BigDecimal): List<PlaceValueEntry> {
        val plain = value.abs().toPlainString()
        val parts = plain.split(".")
        val intPart = parts[0]
        val fracPart = parts.getOrNull(1).orEmpty()

        val result = mutableListOf<PlaceValueEntry>()
        for (i in intPart.indices) {
            val posFromRight = intPart.length - 1 - i
            val label = integerPlaceNames.getOrElse(posFromRight) { "10^$posFromRight" }
            result.add(PlaceValueEntry(label, intPart[i], isFractionPart = false))
        }
        for (i in fracPart.indices) {
            val label = fractionPlaceNames.getOrElse(i) { "10^-${i + 1}" }
            result.add(PlaceValueEntry(label, fracPart[i], isFractionPart = true))
        }
        return result
    }

    fun trailingZeroNote(raw: String): String {
        val parsed = DigitParser.parseBigDecimal(raw) ?: return ""
        val plain = parsed.toPlainString()
        val clean = formatClean(parsed)
        return when {
            plain.contains(".") && plain.endsWith("0") && plain != clean ->
                "صفرهای انتهای بخش اعشاری مقدار عدد را تغییر نمی‌دهند: $plain = $clean"
            !plain.contains(".") && plain.endsWith("0") && plain != "0" ->
                "در عدد صحیح، صفرهای سمت راست جایگاه ارقام را تغییر می‌دهند و حذف آن‌ها مجاز نیست."
            else ->
                "این عدد در ساده‌ترین شکل نوشتاری اعشاری است."
        }
    }

    fun compare(a: BigDecimal, b: BigDecimal): String = when (a.compareTo(b)) {
        1 -> ">"
        -1 -> "<"
        else -> "="
    }

    fun sortAscending(values: List<BigDecimal>): List<BigDecimal> =
        values.sortedWith { x, y -> x.compareTo(y) }

    fun calculate(a: BigDecimal, b: BigDecimal, op: DecimalOp): MathResult<DecimalOperationResult> {
        return when (op) {
            DecimalOp.ADD -> {
                val res = a.add(b)
                val clean = formatClean(res)
                MathResult.Success(
                    DecimalOperationResult(
                        value = res,
                        display = clean,
                        steps = listOf(
                            "ممیزها را دقیقاً زیر هم قرار می‌دهیم.",
                            "${a.toPlainString()} + ${b.toPlainString()} = $clean"
                        )
                    )
                )
            }
            DecimalOp.SUBTRACT -> {
                val res = a.subtract(b)
                val clean = formatClean(res)
                MathResult.Success(
                    DecimalOperationResult(
                        value = res,
                        display = clean,
                        steps = listOf(
                            "ممیزها را هم‌تراز کرده و کمبود ارقام اعشار را با صفر پر می‌کنیم.",
                            "${a.toPlainString()} - ${b.toPlainString()} = $clean"
                        )
                    )
                )
            }
            DecimalOp.MULTIPLY -> {
                val res = a.multiply(b)
                val clean = formatClean(res)
                val decPlaces = a.scale().coerceAtLeast(0) + b.scale().coerceAtLeast(0)
                MathResult.Success(
                    DecimalOperationResult(
                        value = res,
                        display = clean,
                        steps = listOf(
                            "ابتدا بدون ممیز ضرب می‌کنیم؛ مجموع ارقام اعشار برابر $decPlaces است.",
                            "${formatClean(a)} × ${formatClean(b)} = $clean"
                        )
                    )
                )
            }
            DecimalOp.DIVIDE -> {
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    return MathResult.Error("تقسیم بر صفر مجاز نیست.")
                }
                val exact = runCatching { a.divide(b) }.getOrNull()
                val res = exact ?: a.divide(b, 6, RoundingMode.HALF_UP)
                val clean = formatClean(res)
                val steps = if (exact != null) {
                    listOf(
                        "تقسیم دقیق انجام شد:",
                        "${formatClean(a)} ÷ ${formatClean(b)} = $clean"
                    )
                } else {
                    listOf(
                        "حاصل تقسیم غیرمتناهی است؛ با گردکردن تا ۶ رقم اعشار:",
                        "${formatClean(a)} ÷ ${formatClean(b)} ≈ $clean"
                    )
                }
                MathResult.Success(DecimalOperationResult(res, clean, steps))
            }
            DecimalOp.COMPARE -> {
                val symbol = compare(a, b)
                val cleanA = formatClean(a)
                val cleanB = formatClean(b)
                MathResult.Success(
                    DecimalOperationResult(
                        value = if (a.compareTo(b) >= 0) a else b,
                        display = "$cleanA $symbol $cleanB",
                        steps = listOf(
                            "ابتدا بخش صحیح دو عدد را مقایسه می‌کنیم.",
                            "اگر برابر بودند، به‌ترتیب دهم، صدم و هزارم را می‌سنجیم.",
                            "نتیجه: $cleanA $symbol $cleanB"
                        )
                    )
                )
            }
        }
    }

    fun roundTo(value: BigDecimal, decimalPlaces: Int): DecimalOperationResult {
        val safePlaces = decimalPlaces.coerceIn(0, 6)
        val rounded = value.setScale(safePlaces, RoundingMode.HALF_UP)
        val clean = rounded.toPlainString()
        val placeLabel = when (safePlaces) {
            0 -> "یکان (عدد صحیح)"
            1 -> "دهم"
            2 -> "صدم"
            3 -> "هزارم"
            else -> "$safePlaces رقم اعشار"
        }
        return DecimalOperationResult(
            value = rounded,
            display = clean,
            steps = listOf(
                "رقم بعد از جایگاه $placeLabel را بررسی می‌کنیم.",
                "اگر ۵ یا بیشتر بود، یک واحد به جایگاه $placeLabel اضافه می‌شود.",
                "${formatClean(value)} ≈ $clean"
            )
        )
    }

    fun fractionToDecimal(numerator: BigInteger, denominator: BigInteger): MathResult<FractionDecimalConversion> {
        if (denominator == BigInteger.ZERO) {
            return MathResult.Error("مخرج کسر نمی‌تواند صفر باشد.")
        }
        val simplified = Rational(numerator, denominator).simplified()
        var remDen = simplified.denominator
        while (remDen.mod(BigInteger.valueOf(2)) == BigInteger.ZERO) {
            remDen = remDen.divide(BigInteger.valueOf(2))
        }
        while (remDen.mod(BigInteger.valueOf(5)) == BigInteger.ZERO) {
            remDen = remDen.divide(BigInteger.valueOf(5))
        }
        val terminating = remDen == BigInteger.ONE
        val numBd = simplified.numerator.toBigDecimal()
        val denBd = simplified.denominator.toBigDecimal()
        val result = if (terminating) {
            numBd.divide(denBd)
        } else {
            numBd.divide(denBd, 6, RoundingMode.HALF_UP)
        }
        val clean = formatClean(result)
        val steps = if (terminating) {
            listOf(
                "ساده‌شده کسر: ${simplified.toDisplayString()}",
                "چون مخرج فقط عامل‌های ۲ و ۵ دارد، تبدیل اعشاری دقیق است.",
                "${simplified.toDisplayString()} = $clean"
            )
        } else {
            listOf(
                "ساده‌شده کسر: ${simplified.toDisplayString()}",
                "این کسر به اعشار دوره‌ای تبدیل می‌شود؛ تقریب تا ۶ رقم اعشار:",
                "${simplified.toDisplayString()} ≈ $clean"
            )
        }
        return MathResult.Success(FractionDecimalConversion(result, terminating, clean, steps))
    }
}
