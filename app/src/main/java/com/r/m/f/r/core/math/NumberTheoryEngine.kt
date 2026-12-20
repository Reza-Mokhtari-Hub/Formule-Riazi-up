package com.r.m.f.r.core.math

import com.r.m.f.r.core.settings.NumberFormatter
import java.math.BigDecimal
import java.math.BigInteger

data class FactorPair(
    val first: Long,
    val second: Long
) {
    val product: Long get() = first * second
}

sealed class AbsoluteValueResult {
    data class Success(
        val inputNormalized: String,
        val inputFormatted: String,
        val value: BigDecimal,
        val resultFormatted: String,
        val isNegative: Boolean,
        val isZero: Boolean
    ) : AbsoluteValueResult()

    data class Error(val messageFa: String) : AbsoluteValueResult()
}

sealed class RangeValidationResult {
    data class Valid(
        val start: Long,
        val end: Long,
        val wasReversed: Boolean
    ) : RangeValidationResult()

    data class Error(val messageFa: String) : RangeValidationResult()
}

/**
 * Pure Kotlin number-theory and exact-decimal engine shared across Batch 2 screens.
 * Supports Persian, Arabic, and English numerals, prevents integer overflow,
 * and avoids floating-point precision defects.
 */
object NumberTheoryEngine {

    const val MAX_RANGE_WIDTH: Long = 10_000L
    const val MAX_RANGE_MAGNITUDE: Long = 1_000_000_000_000L
    const val MAX_DIVISOR_INPUT: Long = 1_000_000_000L
    const val MAX_ABS_INPUT_LENGTH: Int = 60

    private val INTEGER_REGEX = Regex("""^[+-]?[0-9]+$""")
    private val DECIMAL_REGEX = Regex("""^[+-]?([0-9]+(\.[0-9]+)?|\.[0-9]+)$""")

    /**
     * Converts Persian/Arabic numerals, Persian decimal separators, and typographic minus signs
     * into canonical ASCII math syntax without altering valid signs or decimal points.
     */
    fun normalizeNumericInput(raw: String): String {
        val cleaned = raw
            .replace("\u200C", "")
            .replace("\u200E", "")
            .replace("\u200F", "")
            .trim()
        val asciiDigits = NumberFormatter.toEnglishDigits(cleaned)
        return buildString(asciiDigits.length) {
            for (ch in asciiDigits) {
                when (ch) {
                    '\u2212', '\u2013', '\u2014' -> append('-')
                    '\u066B' -> append('.') // Arabic/Persian decimal separator ٫
                    else -> append(ch)
                }
            }
        }
    }

    fun parseSignedBigInteger(raw: String): BigInteger? {
        val normalized = normalizeNumericInput(raw)
        if (normalized.isEmpty() || !INTEGER_REGEX.matches(normalized)) return null
        return runCatching { BigInteger(normalized) }.getOrNull()
    }

    fun parseSignedLong(raw: String): Long? {
        val normalized = normalizeNumericInput(raw)
        if (normalized.isEmpty() || !INTEGER_REGEX.matches(normalized)) return null
        return normalized.toLongOrNull()
    }

    fun parsePositiveInteger(raw: String, maxValue: Long = MAX_DIVISOR_INPUT): Long? {
        val parsed = parseSignedLong(raw) ?: return null
        return if (parsed in 1L..maxValue) parsed else null
    }

    fun parseBigDecimalStrict(raw: String): BigDecimal? {
        val normalized = normalizeNumericInput(raw)
        if (normalized.isEmpty() || normalized.length > MAX_ABS_INPUT_LENGTH) return null
        if (!DECIMAL_REGEX.matches(normalized)) return null
        return runCatching { BigDecimal(normalized) }.getOrNull()
    }

    fun formatCleanDecimal(value: BigDecimal): String {
        if (value.compareTo(BigDecimal.ZERO) == 0) return "0"
        return value.stripTrailingZeros().toPlainString()
    }

    fun calculateAbsoluteValue(raw: String): AbsoluteValueResult {
        val normalized = normalizeNumericInput(raw)
        if (normalized.isEmpty()) {
            return AbsoluteValueResult.Error("لطفاً یک عدد وارد کنید.")
        }
        val lowered = normalized.lowercase()
        if (lowered.contains("nan") || lowered.contains("inf")) {
            return AbsoluteValueResult.Error("مقدار واردشده یک عدد حقیقی معتبر نیست.")
        }
        if (normalized.length > MAX_ABS_INPUT_LENGTH) {
            return AbsoluteValueResult.Error("تعداد رقم‌های عدد بیش از حد مجاز است (حداکثر ۶۰ نویسه).")
        }
        val parsed = parseBigDecimalStrict(raw)
            ?: return AbsoluteValueResult.Error("لطفاً فقط یک عدد معتبر (صحیح یا اعشاری) وارد کنید.")

        val isZero = parsed.compareTo(BigDecimal.ZERO) == 0
        val isNegative = parsed.signum() < 0
        val absValue = parsed.abs()

        return AbsoluteValueResult.Success(
            inputNormalized = normalized,
            inputFormatted = formatCleanDecimal(parsed),
            value = absValue,
            resultFormatted = formatCleanDecimal(absValue),
            isNegative = isNegative,
            isZero = isZero
        )
    }

    /**
     * Overflow-safe range validator preserving the original maximum width of 10,000.
     * Reversed endpoints are swapped automatically to match original level5/level6 behavior.
     */
    fun validateRange(startRaw: String, endRaw: String): RangeValidationResult {
        val sNorm = normalizeNumericInput(startRaw)
        val eNorm = normalizeNumericInput(endRaw)
        if (sNorm.isEmpty() || eNorm.isEmpty()) {
            return RangeValidationResult.Error("لطفاً عدد شروع و عدد پایان بازه را وارد کنید.")
        }
        val sBig = parseSignedBigInteger(startRaw)
            ?: return RangeValidationResult.Error("عدد شروع باید یک عدد صحیح معتبر باشد.")
        val eBig = parseSignedBigInteger(endRaw)
            ?: return RangeValidationResult.Error("عدد پایان باید یک عدد صحیح معتبر باشد.")

        val maxMag = BigInteger.valueOf(MAX_RANGE_MAGNITUDE)
        if (sBig.abs() > maxMag || eBig.abs() > maxMag) {
            return RangeValidationResult.Error("عددهای بازه بیش از حد بزرگ هستند.")
        }

        val wasReversed = eBig < sBig
        val low = if (wasReversed) eBig else sBig
        val high = if (wasReversed) sBig else eBig
        val width = high.subtract(low)
        if (width > BigInteger.valueOf(MAX_RANGE_WIDTH)) {
            return RangeValidationResult.Error("طول بازه نباید بیشتر از 10000 باشد.")
        }

        return RangeValidationResult.Valid(
            start = low.toLong(),
            end = high.toLong(),
            wasReversed = wasReversed
        )
    }

    /**
     * Overflow-safe deterministic primality check using 6k ± 1 wheel trial division.
     */
    fun isPrime(number: Long): Boolean {
        if (number < 2L) return false
        if (number == 2L || number == 3L) return true
        if (number % 2L == 0L || number % 3L == 0L) return false
        var i = 5L
        while (i <= number / i) {
            if (number % i == 0L || number % (i + 2L) == 0L) return false
            i += 6L
        }
        return true
    }

    /**
     * Natural-number composite classification:
     * 0, 1, and negative integers are NOT composite.
     */
    fun isComposite(number: Long): Boolean = number > 1L && !isPrime(number)

    fun findPrimesInRange(
        start: Long,
        end: Long,
        isActiveCheck: () -> Boolean = { true }
    ): List<Long> {
        val low = minOf(start, end)
        val high = maxOf(start, end)
        if (high < 2L) return emptyList()
        val effectiveStart = maxOf(low, 2L)
        val result = ArrayList<Long>()
        var current = effectiveStart
        while (current <= high) {
            if (!isActiveCheck()) return emptyList()
            if (isPrime(current)) {
                result.add(current)
            }
            if (current == Long.MAX_VALUE) break
            current++
        }
        return result
    }

    fun findCompositeNumbersInRange(
        start: Long,
        end: Long,
        isActiveCheck: () -> Boolean = { true }
    ): List<Long> {
        val low = minOf(start, end)
        val high = maxOf(start, end)
        if (high < 4L) return emptyList()
        val effectiveStart = maxOf(low, 4L)
        val result = ArrayList<Long>()
        var current = effectiveStart
        while (current <= high) {
            if (!isActiveCheck()) return emptyList()
            if (isComposite(current)) {
                result.add(current)
            }
            if (current == Long.MAX_VALUE) break
            current++
        }
        return result
    }

    /**
     * Finds one nontrivial factor pair proving a number is composite (a > 1, b > 1, a * b = n).
     */
    fun findFirstNontrivialFactorPair(number: Long): FactorPair? {
        if (number < 4L) return null
        if (number % 2L == 0L) return FactorPair(2L, number / 2L)
        var i = 3L
        while (i <= number / i) {
            if (number % i == 0L) {
                return FactorPair(i, number / i)
            }
            i += 2L
        }
        return null
    }

    /**
     * Finds all unique positive factor pairs (a, b) with a <= b and a * b = n in O(√n) time.
     * Overflow-safe via i <= n / i.
     */
    fun findFactorPairs(
        n: Long,
        isActiveCheck: () -> Boolean = { true }
    ): List<FactorPair> {
        if (n <= 0L) return emptyList()
        val pairs = ArrayList<FactorPair>()
        var i = 1L
        while (i <= n / i) {
            if (!isActiveCheck()) return emptyList()
            if (n % i == 0L) {
                pairs.add(FactorPair(i, n / i))
            }
            i++
        }
        return pairs
    }

    /**
     * Finds all positive divisors of n in strictly ascending sorted order in O(√n) time,
     * with perfect-square roots included exactly once.
     */
    fun findDivisors(
        n: Long,
        isActiveCheck: () -> Boolean = { true }
    ): List<Long> {
        if (n <= 0L) return emptyList()
        val small = ArrayList<Long>()
        val large = ArrayList<Long>()
        var i = 1L
        while (i <= n / i) {
            if (!isActiveCheck()) return emptyList()
            if (n % i == 0L) {
                small.add(i)
                val other = n / i
                if (other != i) {
                    large.add(other)
                }
            }
            i++
        }
        val result = ArrayList<Long>(small.size + large.size)
        result.addAll(small)
        for (idx in large.lastIndex downTo 0) {
            result.add(large[idx])
        }
        return result
    }

    const val MAX_FACTORIZE_INPUT: Long = 1_000_000_000_000L // 10^12 -> sqrt <= 10^6, fast & safe

    /**
     * Converts a positive integer exponent into Unicode superscript characters (e.g. 12 -> "¹²").
     */
    fun toSuperscript(exponent: Int): String {
        val map = charArrayOf('⁰', '¹', '²', '³', '⁴', '⁵', '⁶', '⁷', '⁸', '⁹')
        return exponent.toString().map { ch ->
            if (ch in '0'..'9') map[ch - '0'] else ch
        }.joinToString("")
    }

    /**
     * Trial-division prime factorization (overflow-safe via i <= remaining / i)
     * returning flat factors, grouped prime-power terms, and step-by-step divisions.
     */
    fun primeFactorize(
        number: Long,
        isActiveCheck: () -> Boolean = { true }
    ): PrimeFactorizationResult? {
        if (number < 2L || number > MAX_FACTORIZE_INPUT) return null
        val flatFactors = ArrayList<Long>()
        val steps = ArrayList<DivisionStep>()
        var remaining = number

        while (remaining % 2L == 0L) {
            if (!isActiveCheck()) return null
            val next = remaining / 2L
            flatFactors.add(2L)
            steps.add(DivisionStep(dividend = remaining, divisor = 2L, quotient = next))
            remaining = next
        }

        var d = 3L
        while (d <= remaining / d) {
            if (!isActiveCheck()) return null
            while (remaining % d == 0L) {
                if (!isActiveCheck()) return null
                val next = remaining / d
                flatFactors.add(d)
                steps.add(DivisionStep(dividend = remaining, divisor = d, quotient = next))
                remaining = next
            }
            d += 2L
        }

        if (remaining > 1L) {
            flatFactors.add(remaining)
            steps.add(DivisionStep(dividend = remaining, divisor = remaining, quotient = 1L))
        }

        val grouped = flatFactors
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedBy { it.key }
            .map { (prime, exp) -> PrimeFactorTerm(prime = prime, exponent = exp) }

        val flatExpression = flatFactors.joinToString(" × ")
        val exponentialExpression = grouped.joinToString(" × ") { term ->
            if (term.exponent == 1) term.prime.toString() else "${term.prime}${toSuperscript(term.exponent)}"
        }

        return PrimeFactorizationResult(
            original = number,
            flatFactors = flatFactors,
            terms = grouped,
            steps = steps,
            flatExpression = flatExpression,
            exponentialExpression = exponentialExpression,
            isPrimeNumber = flatFactors.size == 1
        )
    }
}

data class PrimeFactorTerm(
    val prime: Long,
    val exponent: Int
)

data class DivisionStep(
    val dividend: Long,
    val divisor: Long,
    val quotient: Long
)

data class PrimeFactorizationResult(
    val original: Long,
    val flatFactors: List<Long>,
    val terms: List<PrimeFactorTerm>,
    val steps: List<DivisionStep>,
    val flatExpression: String,
    val exponentialExpression: String,
    val isPrimeNumber: Boolean
)
