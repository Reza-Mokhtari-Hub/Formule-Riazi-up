package com.r.m.f.r.core.math

import java.math.BigDecimal
import java.math.BigInteger
import java.math.RoundingMode

// -----------------------------------------------------------------------------
// GCD & LCM (BigInteger, Euclidean steps, overflow-safe LCM)
// -----------------------------------------------------------------------------
data class EuclideanStep(
    val dividend: BigInteger,
    val divisor: BigInteger,
    val quotient: BigInteger,
    val remainder: BigInteger
)

sealed class GcdLcmResult {
    data class Success(
        val firstInput: BigInteger,
        val secondInput: BigInteger,
        val gcd: BigInteger,
        val lcm: BigInteger,
        val steps: List<EuclideanStep>,
        val hasZeroInput: Boolean,
        val hasNegativeInput: Boolean,
        val areCoprime: Boolean
    ) : GcdLcmResult()

    data class Error(val messageFa: String) : GcdLcmResult()
}

// -----------------------------------------------------------------------------
// Expanded Form (exact String-based place value, preserving level9 integer domain)
// -----------------------------------------------------------------------------
data class PlaceValueTerm(
    val digit: Int,
    val powerOfTen: Int,
    val placeNameFa: String,
    val expandedValue: String
) {
    val isZero: Boolean get() = digit == 0
}

sealed class ExpandedFormResult {
    data class Success(
        val normalizedNumber: String,
        val terms: List<PlaceValueTerm>,
        val expression: String
    ) : ExpandedFormResult()

    data class Error(val messageFa: String) : ExpandedFormResult()
}

// -----------------------------------------------------------------------------
// Polygon Angles (preserving level11 exact formulas with BigInteger/BigDecimal)
// -----------------------------------------------------------------------------
sealed class PolygonPropertiesResult {
    data class Success(
        val sides: Long,
        val nameFa: String,
        val sumInteriorDegrees: BigInteger,
        val sumExteriorDegrees: BigInteger,
        val totalInteriorAndExteriorDegrees: BigInteger,
        val eachRegularInteriorAngle: String,
        val eachRegularInteriorExact: Boolean
    ) : PolygonPropertiesResult()

    data class Error(val messageFa: String) : PolygonPropertiesResult()
}

// -----------------------------------------------------------------------------
// Single-number Prime / Composite classification (level10)
// -----------------------------------------------------------------------------
enum class NumberKind {
    PRIME,
    COMPOSITE,
    NEITHER_ONE,
    NEITHER_ZERO,
    NEITHER_NEGATIVE
}

sealed class PrimeClassificationResult {
    data class Success(
        val number: Long,
        val kind: NumberKind,
        val proofFactorPair: FactorPair? = null
    ) : PrimeClassificationResult()

    data class Error(val messageFa: String) : PrimeClassificationResult()
}

/**
 * Pure Kotlin math engines supporting Batch 3 educational sections (LEVEL_8..LEVEL_12).
 * Avoids Int/Long/Double overflow by using BigInteger, BigDecimal, and String algorithms.
 */
object Batch3MathEngine {

    const val MAX_GCD_LCM_DIGITS = 40
    const val MAX_EXPANDED_DIGITS = 40
    const val MAX_POLYGON_SIDES = 1_000_000L
    const val MAX_CLASSIFY_MAGNITUDE = 1_000_000_000_000L

    private val PLACE_NAMES_FA = listOf(
        "یکان",
        "دهگان",
        "صدگان",
        "هزارگان",
        "ده‌هزارگان",
        "صدهزارگان",
        "یکان میلیون",
        "دهگان میلیون",
        "صدگان میلیون",
        "یکان میلیارد",
        "دهگان میلیارد",
        "صدگان میلیارد",
        "یکان تیلیارد",
        "دهگان تیلیارد",
        "صدگان تیلیارد"
    )

    private val POLYGON_NAMES_FA = mapOf(
        3L to "مثلث",
        4L to "چهارضلعی",
        5L to "پنج‌ضلعی",
        6L to "شش‌ضلعی",
        7L to "هفت‌ضلعی",
        8L to "هشت‌ضلعی",
        9L to "نه‌ضلعی",
        10L to "ده‌ضلعی",
        11L to "یازده‌ضلعی",
        12L to "دوازده‌ضلعی"
    )

    /**
     * Computes non-negative GCD via Euclidean algorithm and overflow-safe LCM:
     * lcm(a, b) = |(a / gcd(a, b)) * b|, with explicit zero handling.
     */
    fun calculateGcdLcm(firstRaw: String, secondRaw: String): GcdLcmResult {
        val normA = NumberTheoryEngine.normalizeNumericInput(firstRaw)
        val normB = NumberTheoryEngine.normalizeNumericInput(secondRaw)
        if (normA.isEmpty() || normB.isEmpty()) {
            return GcdLcmResult.Error("لطفاً هر دو عدد صحیح را وارد کنید.")
        }

        val digitCountA = normA.trimStart('+', '-').length
        val digitCountB = normB.trimStart('+', '-').length
        if (digitCountA > MAX_GCD_LCM_DIGITS || digitCountB > MAX_GCD_LCM_DIGITS) {
            return GcdLcmResult.Error("تعداد رقم‌های هر عدد نباید بیشتر از 40 باشد.")
        }

        val a = NumberTheoryEngine.parseSignedBigInteger(firstRaw)
            ?: return GcdLcmResult.Error("عدد اول باید یک عدد صحیح معتبر باشد.")
        val b = NumberTheoryEngine.parseSignedBigInteger(secondRaw)
            ?: return GcdLcmResult.Error("عدد دوم باید یک عدد صحیح معتبر باشد.")

        val absA = a.abs()
        val absB = b.abs()
        val hasZero = absA == BigInteger.ZERO || absB == BigInteger.ZERO
        val hasNegative = a.signum() < 0 || b.signum() < 0

        if (absA == BigInteger.ZERO && absB == BigInteger.ZERO) {
            return GcdLcmResult.Success(
                firstInput = a,
                secondInput = b,
                gcd = BigInteger.ZERO,
                lcm = BigInteger.ZERO,
                steps = emptyList(),
                hasZeroInput = true,
                hasNegativeInput = false,
                areCoprime = false
            )
        }

        // Start Euclidean division with larger magnitude first for clearer steps
        var x = if (absA >= absB) absA else absB
        var y = if (absA >= absB) absB else absA
        val steps = ArrayList<EuclideanStep>()
        while (y != BigInteger.ZERO) {
            val qr = x.divideAndRemainder(y)
            steps.add(EuclideanStep(dividend = x, divisor = y, quotient = qr[0], remainder = qr[1]))
            x = y
            y = qr[1]
        }

        val gcdValue = x
        val lcmValue = if (hasZero) {
            BigInteger.ZERO
        } else {
            // Divide before multiplying to keep intermediate value smaller
            absA.divide(gcdValue).multiply(absB).abs()
        }

        return GcdLcmResult.Success(
            firstInput = a,
            secondInput = b,
            gcd = gcdValue,
            lcm = lcmValue,
            steps = steps,
            hasZeroInput = hasZero,
            hasNegativeInput = hasNegative,
            areCoprime = !hasZero && gcdValue == BigInteger.ONE
        )
    }

    /**
     * String-based place-value expansion matching original level9 (non-negative integers only).
     */
    fun expandWholeNumber(raw: String): ExpandedFormResult {
        val norm = NumberTheoryEngine.normalizeNumericInput(raw)
        if (norm.isEmpty()) {
            return ExpandedFormResult.Error("لطفاً یک عدد طبیعی یا صفر وارد کنید.")
        }
        if (norm.contains('.') || norm.contains('-')) {
            return ExpandedFormResult.Error("در این بخش فقط عددهای صحیح نامنفی (بدون علامت منفی یا اعشار) پشتیبانی می‌شوند.")
        }
        if (!Regex("""^[0-9]+$""").matches(norm)) {
            return ExpandedFormResult.Error("لطفاً فقط رقم‌های معتبر وارد کنید.")
        }
        val stripped = norm.trimStart('0').ifEmpty { "0" }
        if (stripped.length > MAX_EXPANDED_DIGITS) {
            return ExpandedFormResult.Error("تعداد رقم‌های عدد نباید بیشتر از 40 باشد.")
        }

        val len = stripped.length
        val terms = ArrayList<PlaceValueTerm>(len)
        val nonZeroValues = ArrayList<String>()

        for (i in 0 until len) {
            val digit = stripped[i] - '0'
            val power = len - 1 - i
            val placeName = placeNameForPower(power)
            val expanded = if (digit == 0) "0" else "$digit${"0".repeat(power)}"
            terms.add(PlaceValueTerm(digit = digit, powerOfTen = power, placeNameFa = placeName, expandedValue = expanded))
            if (digit != 0) {
                nonZeroValues.add(expanded)
            }
        }

        val expression = if (nonZeroValues.isEmpty()) "0" else nonZeroValues.joinToString(" + ")
        return ExpandedFormResult.Success(
            normalizedNumber = stripped,
            terms = terms,
            expression = expression
        )
    }

    fun placeNameForPower(power: Int): String =
        PLACE_NAMES_FA.getOrNull(power) ?: "مرتبهٔ 10${NumberTheoryEngine.toSuperscript(power)}"

    /**
     * Single-number prime/composite classification reusing NumberTheoryEngine (level10).
     */
    fun classifyNumber(raw: String): PrimeClassificationResult {
        val norm = NumberTheoryEngine.normalizeNumericInput(raw)
        if (norm.isEmpty()) {
            return PrimeClassificationResult.Error("لطفاً یک عدد صحیح وارد کنید.")
        }
        val big = NumberTheoryEngine.parseSignedBigInteger(raw)
            ?: return PrimeClassificationResult.Error("لطفاً فقط یک عدد صحیح معتبر وارد کنید.")
        val maxMag = BigInteger.valueOf(MAX_CLASSIFY_MAGNITUDE)
        if (big.abs() > maxMag) {
            return PrimeClassificationResult.Error("عدد واردشده خارج از محدودهٔ مجاز است (حداکثر 1000000000000).")
        }

        val value = big.toLong()
        return when {
            value < 0L -> PrimeClassificationResult.Success(value, NumberKind.NEITHER_NEGATIVE)
            value == 0L -> PrimeClassificationResult.Success(value, NumberKind.NEITHER_ZERO)
            value == 1L -> PrimeClassificationResult.Success(value, NumberKind.NEITHER_ONE)
            NumberTheoryEngine.isPrime(value) -> PrimeClassificationResult.Success(value, NumberKind.PRIME)
            else -> PrimeClassificationResult.Success(
                number = value,
                kind = NumberKind.COMPOSITE,
                proofFactorPair = NumberTheoryEngine.findFirstNontrivialFactorPair(value)
            )
        }
    }

    /**
     * Exact polygon angle formulas matching original level11:
     * - sumInterior = (n - 2) * 180
     * - sumExterior = 360
     * - totalSum = sumInterior + sumExterior
     * - eachRegularInterior = sumInterior / n (exact or rounded to 2 decimal places)
     */
    fun calculatePolygonProperties(rawSides: String): PolygonPropertiesResult {
        val norm = NumberTheoryEngine.normalizeNumericInput(rawSides)
        if (norm.isEmpty()) {
            return PolygonPropertiesResult.Error("لطفاً تعداد ضلع‌های چندضلعی را وارد کنید.")
        }
        val parsed = NumberTheoryEngine.parseSignedBigInteger(rawSides)
            ?: return PolygonPropertiesResult.Error("تعداد ضلع‌ها باید یک عدد صحیح معتبر باشد.")
        if (parsed < BigInteger.valueOf(3L)) {
            return PolygonPropertiesResult.Error("تعداد ضلع‌های چندضلعی باید حداقل 3 باشد.")
        }
        if (parsed > BigInteger.valueOf(MAX_POLYGON_SIDES)) {
            return PolygonPropertiesResult.Error("تعداد ضلع‌ها نباید بیشتر از 1000000 باشد.")
        }

        val n = parsed.toLong()
        val nBig = BigInteger.valueOf(n)
        val sumInterior = nBig.subtract(BigInteger.valueOf(2L)).multiply(BigInteger.valueOf(180L))
        val sumExterior = BigInteger.valueOf(360L)
        val total = sumInterior.add(sumExterior)

        val num = BigDecimal(sumInterior)
        val den = BigDecimal(nBig)
        val isExact = sumInterior.remainder(nBig) == BigInteger.ZERO
        val eachAngle = if (isExact) {
            sumInterior.divide(nBig).toString()
        } else {
            num.divide(den, 2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()
        }

        val name = POLYGON_NAMES_FA[n] ?: "چندضلعی $n ضلعی"
        return PolygonPropertiesResult.Success(
            sides = n,
            nameFa = name,
            sumInteriorDegrees = sumInterior,
            sumExteriorDegrees = sumExterior,
            totalInteriorAndExteriorDegrees = total,
            eachRegularInteriorAngle = eachAngle,
            eachRegularInteriorExact = isExact
        )
    }
}
