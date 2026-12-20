package com.r.m.f.r.core.math

import com.r.m.f.r.domain.math.DigitParser
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

enum class MeasurementDimension(val id: String, val titleFa: String, val isSupplementary: Boolean = false) {
    LENGTH("length", "طول"),
    MASS("mass", "جرم"),
    TIME("time", "زمان"),
    AREA("area", "مساحت (سطح)"),
    VOLUME_CAPACITY("volume", "حجم و گنجایش"),
    ANGLE("angle", "زاویه"),
    TEMPERATURE("temperature", "دما"),
    SPEED("speed", "سرعت (کاربردی)"),
    DENSITY("density", "چگالی (تکمیلی)", isSupplementary = true)
}

enum class UnitTierBadge(val labelFa: String) {
    CORE("پایه درسی"),
    APPLIED("کاربردی"),
    SUPPLEMENTARY("تکمیلی / غیراستاندارد")
}

data class MeasurementUnitDef(
    val id: String,
    val dimension: MeasurementDimension,
    val nameFa: String,
    val symbol: String,
    /** Factor relative to canonical dimension base unit (exact BigDecimal). Null for affine Temperature. */
    val toBaseFactor: BigDecimal?,
    val tier: UnitTierBadge = UnitTierBadge.CORE,
    val noteFa: String? = null
)

sealed class MeasurementConversionResult {
    data class Success(
        val inputFormatted: String,
        val outputFormatted: String,
        val fromUnit: MeasurementUnitDef,
        val toUnit: MeasurementUnitDef,
        val formulaLtr: String,
        val stepExplanationFa: String,
        val educationalWarningFa: String? = null
    ) : MeasurementConversionResult()

    data class Error(val messageFa: String) : MeasurementConversionResult()
}

object MeasurementConverterEngine {

    private val MC = MathContext(18, RoundingMode.HALF_UP)
    private val PI_BD = BigDecimal("3.141592653589793238")

    val allUnits: List<MeasurementUnitDef> = listOf(
        // LENGTH (base: meter)
        MeasurementUnitDef("nm", MeasurementDimension.LENGTH, "نانومتر", "nm", BigDecimal("0.000000001")),
        MeasurementUnitDef("um", MeasurementDimension.LENGTH, "میکرومتر (میکرون)", "μm", BigDecimal("0.000001")),
        MeasurementUnitDef("mm", MeasurementDimension.LENGTH, "میلی‌متر", "mm", BigDecimal("0.001")),
        MeasurementUnitDef("cm", MeasurementDimension.LENGTH, "سانتی‌متر", "cm", BigDecimal("0.01")),
        MeasurementUnitDef("dm", MeasurementDimension.LENGTH, "دسی‌متر", "dm", BigDecimal("0.1")),
        MeasurementUnitDef("m", MeasurementDimension.LENGTH, "متر", "m", BigDecimal.ONE),
        MeasurementUnitDef("km", MeasurementDimension.LENGTH, "کیلومتر", "km", BigDecimal("1000")),

        // MASS (base: gram)
        MeasurementUnitDef("mg", MeasurementDimension.MASS, "میلی‌گرم", "mg", BigDecimal("0.001")),
        MeasurementUnitDef("g", MeasurementDimension.MASS, "گرم", "g", BigDecimal.ONE),
        MeasurementUnitDef("kg", MeasurementDimension.MASS, "کیلوگرم", "kg", BigDecimal("1000")),
        MeasurementUnitDef("quintal", MeasurementDimension.MASS, "کوئینتال (۱۰۰ کیلوگرم)", "q", BigDecimal("100000"), UnitTierBadge.SUPPLEMENTARY, "یکای غیر-SI رایج در کشاورزی؛ برابر 100 kg."),
        MeasurementUnitDef("ton", MeasurementDimension.MASS, "تن متریک", "t", BigDecimal("1000000")),

        // TIME (base: second)
        MeasurementUnitDef("ms", MeasurementDimension.TIME, "میلی‌ثانیه", "ms", BigDecimal("0.001")),
        MeasurementUnitDef("s", MeasurementDimension.TIME, "ثانیه", "s", BigDecimal.ONE),
        MeasurementUnitDef("min", MeasurementDimension.TIME, "دقیقه", "min", BigDecimal("60")),
        MeasurementUnitDef("h", MeasurementDimension.TIME, "ساعت", "h", BigDecimal("3600")),
        MeasurementUnitDef("day", MeasurementDimension.TIME, "شبانه روز (روز)", "day", BigDecimal("86400")),
        MeasurementUnitDef("week", MeasurementDimension.TIME, "هفته", "week", BigDecimal("604800")),
        MeasurementUnitDef("month30", MeasurementDimension.TIME, "ماه قراردادی (۳۰ روزه)", "month", BigDecimal("2592000"), UnitTierBadge.APPLIED, "در تقویم واقعی ماه‌ها ۲۹، ۳۰ یا ۳۱ روز دارند؛ در تبدیل حسابی ماه قراردادی ۳۰ روزه (2,592,000 ثانیه) در نظر گرفته می‌شود."),
        MeasurementUnitDef("year365", MeasurementDimension.TIME, "سال عادی (۳۶۵ روزه)", "year", BigDecimal("31536000"), UnitTierBadge.APPLIED, "سال غیرکبیسه برابر 365 روز است (سال کبیسه 366 روز و سال شمسی متوسط 365.2425 روز دارد)."),

        // AREA (base: m²)
        MeasurementUnitDef("mm2", MeasurementDimension.AREA, "میلی‌متر مربع", "mm²", BigDecimal("0.000001")),
        MeasurementUnitDef("cm2", MeasurementDimension.AREA, "سانتی‌متر مربع", "cm²", BigDecimal("0.0001")),
        MeasurementUnitDef("dm2", MeasurementDimension.AREA, "دسی‌متر مربع", "dm²", BigDecimal("0.01")),
        MeasurementUnitDef("m2", MeasurementDimension.AREA, "متر مربع", "m²", BigDecimal.ONE),
        MeasurementUnitDef("are", MeasurementDimension.AREA, "آر", "a", BigDecimal("100"), UnitTierBadge.APPLIED, "1 آر برابر یک مربع 10m × 10m = 100 m² است."),
        MeasurementUnitDef("hectare", MeasurementDimension.AREA, "هکتار", "ha", BigDecimal("10000")),
        MeasurementUnitDef("km2", MeasurementDimension.AREA, "کیلومتر مربع", "km²", BigDecimal("1000000")),

        // VOLUME & CAPACITY (base: liter = dm³ = 0.001 m³)
        MeasurementUnitDef("mm3", MeasurementDimension.VOLUME_CAPACITY, "میلی‌متر مکعب", "mm³", BigDecimal("0.000001")),
        MeasurementUnitDef("cm3", MeasurementDimension.VOLUME_CAPACITY, "سانتی‌متر مکعب (سی‌سی)", "cm³ / cc", BigDecimal("0.001"), noteFa = "دقیقاً برابر 1 میلی‌لیتر (1 mL) است."),
        MeasurementUnitDef("mL", MeasurementDimension.VOLUME_CAPACITY, "میلی‌لیتر", "mL", BigDecimal("0.001"), noteFa = "1 mL = 1 cm³ = 1 cc"),
        MeasurementUnitDef("cL", MeasurementDimension.VOLUME_CAPACITY, "سانتی‌لیتر", "cL", BigDecimal("0.01"), UnitTierBadge.APPLIED),
        MeasurementUnitDef("L", MeasurementDimension.VOLUME_CAPACITY, "لیتر (= دسی‌متر مکعب)", "L", BigDecimal.ONE, noteFa = "1 L = 1 dm³ = 1000 mL = 1000 cm³"),
        MeasurementUnitDef("dm3", MeasurementDimension.VOLUME_CAPACITY, "دسی‌متر مکعب", "dm³", BigDecimal.ONE, noteFa = "دقیقاً هم‌ارز 1 لیتر (1 L)."),
        MeasurementUnitDef("m3", MeasurementDimension.VOLUME_CAPACITY, "متر مکعب", "m³", BigDecimal("1000"), noteFa = "1 m³ = 1000 لیتر = 1,000,000 cm³"),

        // ANGLE (base: degree)
        MeasurementUnitDef("deg", MeasurementDimension.ANGLE, "درجه", "°", BigDecimal.ONE),
        MeasurementUnitDef("arcmin", MeasurementDimension.ANGLE, "دقیقه قوسی (۱/۶۰ درجه)", "′", BigDecimal.ONE.divide(BigDecimal("60"), MC), UnitTierBadge.SUPPLEMENTARY),
        MeasurementUnitDef("arcsec", MeasurementDimension.ANGLE, "ثانیه قوسی (۱/۳۶۰۰ درجه)", "″", BigDecimal.ONE.divide(BigDecimal("3600"), MC), UnitTierBadge.SUPPLEMENTARY),
        MeasurementUnitDef("grad", MeasurementDimension.ANGLE, "گراد (۴۰۰ گراد = ۳۶۰°)", "grad", BigDecimal("0.9")),
        MeasurementUnitDef("rad", MeasurementDimension.ANGLE, "رادیان (π rad = ۱۸۰°)", "rad", BigDecimal("180").divide(PI_BD, MC)),

        // TEMPERATURE (affine)
        MeasurementUnitDef("C", MeasurementDimension.TEMPERATURE, "درجه سانتی‌گراد (سلسیوس)", "°C", null),
        MeasurementUnitDef("F", MeasurementDimension.TEMPERATURE, "درجه فارنهایت", "°F", null, UnitTierBadge.APPLIED),
        MeasurementUnitDef("K", MeasurementDimension.TEMPERATURE, "کلوین (دمای مطلق)", "K", null, UnitTierBadge.APPLIED),

        // SPEED (base: m/s)
        MeasurementUnitDef("cm_s", MeasurementDimension.SPEED, "سانتی‌متر بر ثانیه", "cm/s", BigDecimal("0.01"), UnitTierBadge.APPLIED),
        MeasurementUnitDef("m_s", MeasurementDimension.SPEED, "متر بر ثانیه", "m/s", BigDecimal.ONE, UnitTierBadge.APPLIED),
        MeasurementUnitDef("km_h", MeasurementDimension.SPEED, "کیلومتر بر ساعت", "km/h", BigDecimal("1000").divide(BigDecimal("3600"), MC), UnitTierBadge.APPLIED),

        // DENSITY (base: kg/m³)
        MeasurementUnitDef("kg_m3", MeasurementDimension.DENSITY, "کیلوگرم بر متر مکعب", "kg/m³", BigDecimal.ONE, UnitTierBadge.SUPPLEMENTARY),
        MeasurementUnitDef("g_cm3", MeasurementDimension.DENSITY, "گرم بر سانتی‌متر مکعب", "g/cm³", BigDecimal("1000"), UnitTierBadge.SUPPLEMENTARY)
    )

    fun unitsFor(dimension: MeasurementDimension): List<MeasurementUnitDef> =
        allUnits.filter { it.dimension == dimension }

    fun findUnit(id: String): MeasurementUnitDef? = allUnits.firstOrNull { it.id == id }

    fun formatClean(bd: BigDecimal, maxDecimals: Int = 8): String {
        val rounded = bd.setScale(maxDecimals, RoundingMode.HALF_UP).stripTrailingZeros()
        return rounded.toPlainString()
    }

    fun convert(
        rawValue: String,
        fromId: String,
        toId: String
    ): MeasurementConversionResult {
        val from = findUnit(fromId)
            ?: return MeasurementConversionResult.Error("یکای مبدأ ناشناخته است.")
        val to = findUnit(toId)
            ?: return MeasurementConversionResult.Error("یکای مقصد ناشناخته است.")

        if (from.dimension != to.dimension) {
            return MeasurementConversionResult.Error(
                "تبدیل بین دو کمیت ناسازگار (${from.dimension.titleFa} و ${to.dimension.titleFa}) از نظر فیزیکی و ریاضی ممکن نیست."
            )
        }

        val normalized = DigitParser.normalizeNumberInput(rawValue)
        if (normalized.isEmpty()) {
            return MeasurementConversionResult.Error("لطفاً یک مقدار عددی وارد کنید.")
        }
        val inputBd = normalized.toBigDecimalOrNull()
            ?: return MeasurementConversionResult.Error("عدد واردشده معتبر نیست.")

        if (from.dimension != MeasurementDimension.TEMPERATURE && inputBd < BigDecimal.ZERO) {
            return MeasurementConversionResult.Error("اندازه ${from.dimension.titleFa} نمی‌تواند منفی باشد.")
        }

        if (from.dimension == MeasurementDimension.TEMPERATURE) {
            return convertTemperature(inputBd, from, to)
        }

        val fromFactor = from.toBaseFactor
            ?: return MeasurementConversionResult.Error("ضریب تبدیل یافت نشد.")
        val toFactor = to.toBaseFactor
            ?: return MeasurementConversionResult.Error("ضریب تبدیل یافت نشد.")

        val ratio = fromFactor.divide(toFactor, MC)
        val resultBd = inputBd.multiply(ratio, MC)

        val inputStr = formatClean(inputBd)
        val outputStr = formatClean(resultBd, maxDecimals = if (from.dimension == MeasurementDimension.ANGLE) 6 else 8)
        val ratioStr = formatClean(ratio, maxDecimals = 8)

        val formulaLtr = "$inputStr ${from.symbol} × $ratioStr = $outputStr ${to.symbol}"
        val stepText = when {
            from.id == to.id -> "یکای مبدأ و مقصد یکسان هستند، بنابراین مقدار تغییر نمی‌کند."
            ratio >= BigDecimal.ONE -> "هر ۱ ${from.nameFa} برابر $ratioStr ${to.nameFa} است؛ پس مقدار ورودی را در $ratioStr ضرب می‌کنیم."
            else -> {
                val invRatio = formatClean(toFactor.divide(fromFactor, MC), maxDecimals = 8)
                "هر ۱ ${to.nameFa} برابر $invRatio ${from.nameFa} است؛ پس مقدار ورودی را بر $invRatio تقسیم می‌کنیم."
            }
        }

        val warning = listOfNotNull(from.noteFa, to.noteFa).distinct().joinToString("\n").ifBlank { null }

        return MeasurementConversionResult.Success(
            inputFormatted = inputStr,
            outputFormatted = outputStr,
            fromUnit = from,
            toUnit = to,
            formulaLtr = formulaLtr,
            stepExplanationFa = stepText,
            educationalWarningFa = warning
        )
    }

    private fun convertTemperature(
        inputBd: BigDecimal,
        from: MeasurementUnitDef,
        to: MeasurementUnitDef
    ): MeasurementConversionResult {
        val kOffset = BigDecimal("273.15")
        val cTemp = when (from.id) {
            "C" -> inputBd
            "K" -> inputBd.subtract(kOffset, MC)
            "F" -> inputBd.subtract(BigDecimal("32"), MC)
                .multiply(BigDecimal("5"), MC)
                .divide(BigDecimal("9"), MC)
            else -> return MeasurementConversionResult.Error("یکای دما پشتیبانی نمی‌شود.")
        }

        if (cTemp < BigDecimal("-273.15")) {
            return MeasurementConversionResult.Error(
                "دمای واردشده کمتر از صفر مطلق (−273.15 °C = 0 K = −459.67 °F) است که از نظر فیزیکی ممکن نیست."
            )
        }

        val outBd = when (to.id) {
            "C" -> cTemp
            "K" -> cTemp.add(kOffset, MC)
            "F" -> cTemp.multiply(BigDecimal("9"), MC)
                .divide(BigDecimal("5"), MC)
                .add(BigDecimal("32"), MC)
            else -> return MeasurementConversionResult.Error("یکای دما پشتیبانی نمی‌شود.")
        }

        val inputStr = formatClean(inputBd, 4)
        val outStr = formatClean(outBd, 4)
        val formulaLtr = when (from.id to to.id) {
            "C" to "F" -> "°F = ($inputStr × 9/5) + 32 = $outStr °F"
            "F" to "C" -> "°C = ($inputStr − 32) × 5/9 = $outStr °C"
            "C" to "K" -> "K = $inputStr + 273.15 = $outStr K"
            "K" to "C" -> "°C = $inputStr − 273.15 = $outStr °C"
            "F" to "K" -> "K = (($inputStr − 32) × 5/9) + 273.15 = $outStr K"
            "K" to "F" -> "°F = (($inputStr − 273.15) × 9/5) + 32 = $outStr °F"
            else -> "$inputStr ${from.symbol} = $outStr ${to.symbol}"
        }

        return MeasurementConversionResult.Success(
            inputFormatted = inputStr,
            outputFormatted = outStr,
            fromUnit = from,
            toUnit = to,
            formulaLtr = formulaLtr,
            stepExplanationFa = "در تبدیل نقطه‌های دمایی، علاوه بر ضریب مقیاس (۹/۵ یا ۵/۹)، عدد مبدأ (+32 یا +273.15) نیز جابه‌جا می‌شود.",
            educationalWarningFa = "نکته مهم: این تبدیل برای دمای دقیق است. برای «تغییر دما» (ΔT)، یک درجه افزایش سلسیوس دقیقاً برابر ۱ کلوین و ۱.۸ درجه فارنهایت است (بدون +32 یا +273.15)."
        )
    }
}
