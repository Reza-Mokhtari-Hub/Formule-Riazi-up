package com.r.m.f.r.core.math

import com.r.m.f.r.domain.math.DigitParser
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode
import kotlin.math.PI
import kotlin.math.sqrt
import kotlin.math.tan

enum class GeometryCalcUnit(val symbolEn: String, val labelFa: String) {
    CM("cm", "سانتی‌متر"),
    M("m", "متر"),
    UNIT("u", "واحد")
}

enum class PiMode(val value: BigDecimal, val labelFa: String, val shortFormula: String) {
    SCHOOL_3_14(BigDecimal("3.14"), "π ≈ 3.14 (مدارس)", "3.14"),
    PRECISE_3_14159(BigDecimal("3.14159"), "π ≈ 3.14159 (دقیق‌تر)", "3.14159")
}

enum class ExplorerShapeId(
    val titleFa: String,
    val categoryFa: String,
    val usesPi: Boolean = false
) {
    SQUARE("مربع", "دوبعدی"),
    RECTANGLE("مستطیل", "دوبعدی"),
    TRIANGLE_BASE_HEIGHT("مثلث (قاعده و ارتفاع)", "دوبعدی"),
    TRIANGLE_THREE_SIDES("مثلث (سه ضلع / هرون)", "دوبعدی"),
    RIGHT_TRIANGLE("مثلث قائم‌الزاویه (فیثاغورس)", "دوبعدی"),
    PARALLELOGRAM("متوازی‌الاضلاع", "دوبعدی"),
    RHOMBUS_DIAGONALS("لوزی (با دو قطر)", "دوبعدی"),
    TRAPEZOID("ذوزنقه", "دوبعدی"),
    KITE("کایت (بادبادکی)", "دوبعدی"),
    REGULAR_POLYGON("چندضلعی منتظم", "دوبعدی"),
    CIRCLE("دایره", "دایره و قطاع", usesPi = true),
    SEMICIRCLE("نیم‌دایره", "دایره و قطاع", usesPi = true),
    QUARTER_CIRCLE("ربع‌دایره", "دایره و قطاع", usesPi = true),
    SECTOR("قطاع دایره", "دایره و قطاع", usesPi = true),
    CUBE("مکعب", "سه‌بعدی"),
    CUBOID("مکعب‌مستطیل", "سه‌بعدی"),
    CYLINDER("استوانه", "سه‌بعدی", usesPi = true),
    CONE("مخروط", "سه‌بعدی", usesPi = true),
    SPHERE("کره", "سه‌بعدی", usesPi = true),
    HEMISPHERE("نیم‌کره توپر", "سه‌بعدی", usesPi = true),
    SQUARE_PYRAMID("هرم مربع‌القاعده", "سه‌بعدی"),
    COMPOSITE_L_SHAPE("شکل مرکب L (برش مستطیلی)", "شکل‌های مرکب"),
    COMPOSITE_RECT_SEMICIRCLE("شکل مرکب (مستطیل + نیم‌دایره)", "شکل‌های مرکب", usesPi = true)
}

data class GeometryInputFieldSpec(
    val key: String,
    val labelFa: String,
    val defaultValue: String
)

data class GeometryMetricItem(
    val labelFa: String,
    val formulaLtr: String,
    val exactOrRoundedValue: String,
    val unitSuffix: String,
    val stepNote: String
)

sealed class GeometryCalculationResult {
    data class Success(
        val shapeId: ExplorerShapeId,
        val metrics: List<GeometryMetricItem>,
        val steps: List<String>,
        val educationalNote: String? = null
    ) : GeometryCalculationResult()

    data class Error(val messageFa: String) : GeometryCalculationResult()
}

object GeometryMathEngine {

    private val MC = MathContext(16, RoundingMode.HALF_UP)

    fun inputSpecsFor(shape: ExplorerShapeId): List<GeometryInputFieldSpec> = when (shape) {
        ExplorerShapeId.SQUARE -> listOf(GeometryInputFieldSpec("a", "طول ضلع (a)", "6"))
        ExplorerShapeId.RECTANGLE -> listOf(
            GeometryInputFieldSpec("l", "طول (l)", "8"),
            GeometryInputFieldSpec("w", "عرض (w)", "5")
        )
        ExplorerShapeId.TRIANGLE_BASE_HEIGHT -> listOf(
            GeometryInputFieldSpec("b", "قاعده (b)", "10"),
            GeometryInputFieldSpec("h", "ارتفاع (h)", "6")
        )
        ExplorerShapeId.TRIANGLE_THREE_SIDES -> listOf(
            GeometryInputFieldSpec("a", "ضلع اول (a)", "5"),
            GeometryInputFieldSpec("b", "ضلع دوم (b)", "6"),
            GeometryInputFieldSpec("c", "ضلع سوم (c)", "7")
        )
        ExplorerShapeId.RIGHT_TRIANGLE -> listOf(
            GeometryInputFieldSpec("a", "ضلع قائمه اول (a)", "3"),
            GeometryInputFieldSpec("b", "ضلع قائمه دوم (b)", "4")
        )
        ExplorerShapeId.PARALLELOGRAM -> listOf(
            GeometryInputFieldSpec("b", "قاعده (b)", "9"),
            GeometryInputFieldSpec("a", "ضلع مایل (a)", "5"),
            GeometryInputFieldSpec("h", "ارتفاع (h)", "4")
        )
        ExplorerShapeId.RHOMBUS_DIAGONALS -> listOf(
            GeometryInputFieldSpec("D", "قطر بزرگ (D)", "8"),
            GeometryInputFieldSpec("d", "قطر کوچک (d)", "6")
        )
        ExplorerShapeId.TRAPEZOID -> listOf(
            GeometryInputFieldSpec("b1", "قاعده بزرگ (B)", "10"),
            GeometryInputFieldSpec("b2", "قاعده کوچک (b)", "6"),
            GeometryInputFieldSpec("h", "ارتفاع (h)", "4"),
            GeometryInputFieldSpec("s1", "ساق اول (c)", "4.5"),
            GeometryInputFieldSpec("s2", "ساق دوم (d)", "4.5")
        )
        ExplorerShapeId.KITE -> listOf(
            GeometryInputFieldSpec("D", "قطر اول (D)", "10"),
            GeometryInputFieldSpec("d", "قطر دوم (d)", "6"),
            GeometryInputFieldSpec("a", "ضلع کوتاه (a)", "4"),
            GeometryInputFieldSpec("b", "ضلع بلند (b)", "7")
        )
        ExplorerShapeId.REGULAR_POLYGON -> listOf(
            GeometryInputFieldSpec("n", "تعداد اضلاع (n ≥ 3)", "6"),
            GeometryInputFieldSpec("a", "طول هر ضلع (a)", "5")
        )
        ExplorerShapeId.CIRCLE -> listOf(GeometryInputFieldSpec("r", "شعاع (r)", "5"))
        ExplorerShapeId.SEMICIRCLE -> listOf(GeometryInputFieldSpec("r", "شعاع (r)", "4"))
        ExplorerShapeId.QUARTER_CIRCLE -> listOf(GeometryInputFieldSpec("r", "شعاع (r)", "4"))
        ExplorerShapeId.SECTOR -> listOf(
            GeometryInputFieldSpec("r", "شعاع (r)", "6"),
            GeometryInputFieldSpec("theta", "زاویه مرکزی بر حسب درجه (θ°)", "60")
        )
        ExplorerShapeId.CUBE -> listOf(GeometryInputFieldSpec("a", "طول یال (a)", "4"))
        ExplorerShapeId.CUBOID -> listOf(
            GeometryInputFieldSpec("l", "طول (l)", "6"),
            GeometryInputFieldSpec("w", "عرض (w)", "4"),
            GeometryInputFieldSpec("h", "ارتفاع (h)", "3")
        )
        ExplorerShapeId.CYLINDER -> listOf(
            GeometryInputFieldSpec("r", "شعاع قاعده (r)", "3"),
            GeometryInputFieldSpec("h", "ارتفاع (h)", "10")
        )
        ExplorerShapeId.CONE -> listOf(
            GeometryInputFieldSpec("r", "شعاع قاعده (r)", "3"),
            GeometryInputFieldSpec("h", "ارتفاع عمودی (h)", "4")
        )
        ExplorerShapeId.SPHERE -> listOf(GeometryInputFieldSpec("r", "شعاع (r)", "3"))
        ExplorerShapeId.HEMISPHERE -> listOf(GeometryInputFieldSpec("r", "شعاع (r)", "3"))
        ExplorerShapeId.SQUARE_PYRAMID -> listOf(
            GeometryInputFieldSpec("a", "ضلع قاعده مربع (a)", "6"),
            GeometryInputFieldSpec("h", "ارتفاع عمودی هرم (h)", "4")
        )
        ExplorerShapeId.COMPOSITE_L_SHAPE -> listOf(
            GeometryInputFieldSpec("W", "عرض کل (W)", "10"),
            GeometryInputFieldSpec("H", "ارتفاع کل (H)", "8"),
            GeometryInputFieldSpec("w", "عرض برش (w < W)", "4"),
            GeometryInputFieldSpec("h", "ارتفاع برش (h < H)", "3")
        )
        ExplorerShapeId.COMPOSITE_RECT_SEMICIRCLE -> listOf(
            GeometryInputFieldSpec("l", "طول مستطیل (l)", "8"),
            GeometryInputFieldSpec("w", "عرض مستطیل / قطر نیم‌دایره (w)", "6")
        )
    }

    private fun parsePositiveDecimal(raw: String?, labelFa: String): BigDecimal? {
        val cleaned = DigitParser.normalizeNumberInput(raw.orEmpty())
        if (cleaned.isEmpty()) return null
        val bd = cleaned.toBigDecimalOrNull() ?: return null
        return if (bd > BigDecimal.ZERO) bd else null
    }

    fun formatDecimal(bd: BigDecimal, maxDecimals: Int = 4): String {
        val rounded = bd.setScale(maxDecimals, RoundingMode.HALF_UP).stripTrailingZeros()
        return rounded.toPlainString()
    }

    private fun bdSqrt(value: BigDecimal): BigDecimal {
        val d = value.toDouble()
        return if (d <= 0.0) BigDecimal.ZERO else BigDecimal(sqrt(d), MC)
    }

    fun calculate(
        shape: ExplorerShapeId,
        rawInputs: Map<String, String>,
        piMode: PiMode = PiMode.SCHOOL_3_14,
        unit: GeometryCalcUnit = GeometryCalcUnit.CM
    ): GeometryCalculationResult {
        val uLen = unit.symbolEn
        val uArea = "${unit.symbolEn}²"
        val uVol = "${unit.symbolEn}³"
        val pi = piMode.value

        fun getPos(key: String, labelFa: String): BigDecimal? = parsePositiveDecimal(rawInputs[key], labelFa)

        return when (shape) {
            ExplorerShapeId.SQUARE -> {
                val a = getPos("a", "ضلع") ?: return errPositive()
                val p = a.multiply(BigDecimal(4), MC)
                val area = a.multiply(a, MC)
                val diag = a.multiply(bdSqrt(BigDecimal(2)), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط مربع", "P = 4 × a", formatDecimal(p), uLen, "4 × ${formatDecimal(a)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت مربع", "A = a²", formatDecimal(area), uArea, "${formatDecimal(a)} × ${formatDecimal(a)} = ${formatDecimal(area)}"),
                        GeometryMetricItem("طول قطر (تقریبی)", "d = a√2", formatDecimal(diag), uLen, "${formatDecimal(a)} × √2 ≈ ${formatDecimal(diag)}")
                    ),
                    listOf("محیط مربع از چهار ضلع مساوی تشکیل شده است.", "مساحت مربع برابر توان دوم ضلع است.")
                )
            }

            ExplorerShapeId.RECTANGLE -> {
                val l = getPos("l", "طول") ?: return errPositive()
                val w = getPos("w", "عرض") ?: return errPositive()
                val p = l.add(w, MC).multiply(BigDecimal(2), MC)
                val area = l.multiply(w, MC)
                val diag = bdSqrt(l.pow(2).add(w.pow(2)))
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط مستطیل", "P = 2 × (l + w)", formatDecimal(p), uLen, "2 × (${formatDecimal(l)} + ${formatDecimal(w)}) = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت مستطیل", "A = l × w", formatDecimal(area), uArea, "${formatDecimal(l)} × ${formatDecimal(w)} = ${formatDecimal(area)}"),
                        GeometryMetricItem("طول قطر (فیثاغورس)", "d = √(l² + w²)", formatDecimal(diag), uLen, "√(${formatDecimal(l)}² + ${formatDecimal(w)}²) ≈ ${formatDecimal(diag)}")
                    ),
                    listOf("جمع طول و عرض در ۲ ضرب می‌شود تا محیط به دست آید.")
                )
            }

            ExplorerShapeId.TRIANGLE_BASE_HEIGHT -> {
                val b = getPos("b", "قاعده") ?: return errPositive()
                val h = getPos("h", "ارتفاع") ?: return errPositive()
                val area = b.multiply(h, MC).divide(BigDecimal(2), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت مثلث", "A = (b × h) ÷ 2", formatDecimal(area), uArea, "(${formatDecimal(b)} × ${formatDecimal(h)}) ÷ 2 = ${formatDecimal(area)}")
                    ),
                    listOf("برای محاسبه محیط مثلث علاوه بر قاعده و ارتفاع، اندازه هر سه ضلع لازم است (بخش «مثلث با سه ضلع» را ببینید)."),
                    educationalNote = "ارتفاع مثلث باید حتماً بر قاعده نظیر خود عمود باشد."
                )
            }

            ExplorerShapeId.TRIANGLE_THREE_SIDES -> {
                val a = getPos("a", "ضلع اول") ?: return errPositive()
                val b = getPos("b", "ضلع دوم") ?: return errPositive()
                val c = getPos("c", "ضلع سوم") ?: return errPositive()
                if (a + b <= c || a + c <= b || b + c <= a) {
                    return GeometryCalculationResult.Error("نامساوی مثلثی برقرار نیست! مجموع هر دو ضلع باید اکیداً بزرگ‌تر از ضلع سوم باشد.")
                }
                val p = a + b + c
                val s = p.divide(BigDecimal(2), MC)
                val area = bdSqrt(s.multiply(s - a, MC).multiply(s - b, MC).multiply(s - c, MC))
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط مثلث", "P = a + b + c", formatDecimal(p), uLen, "${formatDecimal(a)} + ${formatDecimal(b)} + ${formatDecimal(c)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("نصف محیط (s)", "s = P ÷ 2", formatDecimal(s), uLen, "${formatDecimal(p)} ÷ 2 = ${formatDecimal(s)}"),
                        GeometryMetricItem("مساحت با فرمول هرون (تکمیلی)", "A = √(s(s−a)(s−b)(s−c))", formatDecimal(area), uArea, "√(${formatDecimal(s)} × ${formatDecimal(s - a)} × ${formatDecimal(s - b)} × ${formatDecimal(s - c)}) ≈ ${formatDecimal(area)}")
                    ),
                    listOf("ابتدا نامساوی مثلثی بررسی شد و سپس محیط و مساحت هرون محاسبه گردید."),
                    educationalNote = "فرمول هرون مبحث تکمیلی برای محاسبه مساحت مثلث بدون داشتن ارتفاع است."
                )
            }

            ExplorerShapeId.RIGHT_TRIANGLE -> {
                val a = getPos("a", "ضلع قائمه اول") ?: return errPositive()
                val b = getPos("b", "ضلع قائمه دوم") ?: return errPositive()
                val c = bdSqrt(a.pow(2).add(b.pow(2)))
                val p = a.add(b, MC).add(c, MC)
                val area = a.multiply(b, MC).divide(BigDecimal(2), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("وتر مثلث (فیثاغورس)", "c = √(a² + b²)", formatDecimal(c), uLen, "√(${formatDecimal(a)}² + ${formatDecimal(b)}²) = ${formatDecimal(c)}"),
                        GeometryMetricItem("محیط مثلث قائم‌الزاویه", "P = a + b + c", formatDecimal(p), uLen, "${formatDecimal(a)} + ${formatDecimal(b)} + ${formatDecimal(c)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت مثلث قائم‌الزاویه", "A = (a × b) ÷ 2", formatDecimal(area), uArea, "(${formatDecimal(a)} × ${formatDecimal(b)}) ÷ 2 = ${formatDecimal(area)}")
                    ),
                    listOf("در مثلث قائم‌الزاویه دو ضلع عمود بر هم نقش قاعده و ارتفاع را دارند.")
                )
            }

            ExplorerShapeId.PARALLELOGRAM -> {
                val b = getPos("b", "قاعده") ?: return errPositive()
                val a = getPos("a", "ضلع مایل") ?: return errPositive()
                val h = getPos("h", "ارتفاع") ?: return errPositive()
                if (h > a) {
                    return GeometryCalculationResult.Error("در متوازی‌الاضلاع ارتفاع عمود (h) نمی‌تواند بزرگ‌تر از ضلع مایل (a) باشد.")
                }
                val p = b.add(a, MC).multiply(BigDecimal(2), MC)
                val area = b.multiply(h, MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط متوازی‌الاضلاع", "P = 2 × (a + b)", formatDecimal(p), uLen, "2 × (${formatDecimal(a)} + ${formatDecimal(b)}) = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت متوازی‌الاضلاع", "A = b × h", formatDecimal(area), uArea, "${formatDecimal(b)} × ${formatDecimal(h)} = ${formatDecimal(area)}")
                    ),
                    listOf("در محاسبه مساحت از «ارتفاع عمود» استفاده می‌شود نه ضلع مایل.")
                )
            }

            ExplorerShapeId.RHOMBUS_DIAGONALS -> {
                val dBig = getPos("D", "قطر بزرگ") ?: return errPositive()
                val dSmall = getPos("d", "قطر کوچک") ?: return errPositive()
                val area = dBig.multiply(dSmall, MC).divide(BigDecimal(2), MC)
                val halfD = dBig.divide(BigDecimal(2), MC)
                val halfd = dSmall.divide(BigDecimal(2), MC)
                val side = bdSqrt(halfD.pow(2).add(halfd.pow(2)))
                val p = side.multiply(BigDecimal(4), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت لوزی", "A = (D × d) ÷ 2", formatDecimal(area), uArea, "(${formatDecimal(dBig)} × ${formatDecimal(dSmall)}) ÷ 2 = ${formatDecimal(area)}"),
                        GeometryMetricItem("طول ضلع لوزی (از دو قطر)", "a = √((D/2)² + (d/2)²)", formatDecimal(side), uLen, "√(${formatDecimal(halfD)}² + ${formatDecimal(halfd)}²) ≈ ${formatDecimal(side)}"),
                        GeometryMetricItem("محیط لوزی", "P = 4 × a", formatDecimal(p), uLen, "4 × ${formatDecimal(side)} ≈ ${formatDecimal(p)}")
                    ),
                    listOf("قطرهای لوزی عمودمنصف یکدیگرند و ۴ مثلث قائم‌الزاویه هم‌نهشت می‌سازند.")
                )
            }

            ExplorerShapeId.TRAPEZOID -> {
                val b1 = getPos("b1", "قاعده بزرگ") ?: return errPositive()
                val b2 = getPos("b2", "قاعده کوچک") ?: return errPositive()
                val h = getPos("h", "ارتفاع") ?: return errPositive()
                val s1 = getPos("s1", "ساق اول") ?: return errPositive()
                val s2 = getPos("s2", "ساق دوم") ?: return errPositive()
                if (h > s1 || h > s2) {
                    return GeometryCalculationResult.Error("ارتفاع ذوزنقه نمی‌تواند از طول ساق‌ها بزرگ‌تر باشد.")
                }
                val p = b1 + b2 + s1 + s2
                val area = (b1 + b2).multiply(h, MC).divide(BigDecimal(2), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط ذوزنقه", "P = B + b + c + d", formatDecimal(p), uLen, "${formatDecimal(b1)} + ${formatDecimal(b2)} + ${formatDecimal(s1)} + ${formatDecimal(s2)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت ذوزنقه", "A = ((B + b) ÷ 2) × h", formatDecimal(area), uArea, "((${formatDecimal(b1)} + ${formatDecimal(b2)}) ÷ 2) × ${formatDecimal(h)} = ${formatDecimal(area)}")
                    ),
                    listOf("دو قاعده موازی را جمع کرده بر ۲ تقسیم کنید و در ارتفاع ضرب نمایید.")
                )
            }

            ExplorerShapeId.KITE -> {
                val dBig = getPos("D", "قطر اول") ?: return errPositive()
                val dSmall = getPos("d", "قطر دوم") ?: return errPositive()
                val a = getPos("a", "ضلع کوتاه") ?: return errPositive()
                val b = getPos("b", "ضلع بلند") ?: return errPositive()
                val p = a.add(b, MC).multiply(BigDecimal(2), MC)
                val area = dBig.multiply(dSmall, MC).divide(BigDecimal(2), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط کایت", "P = 2 × (a + b)", formatDecimal(p), uLen, "2 × (${formatDecimal(a)} + ${formatDecimal(b)}) = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت کایت", "A = (D × d) ÷ 2", formatDecimal(area), uArea, "(${formatDecimal(dBig)} × ${formatDecimal(dSmall)}) ÷ 2 = ${formatDecimal(area)}")
                    ),
                    listOf("در کایت دو جفت ضلع مجاور با هم برابرند و قطرها بر هم عمودند.")
                )
            }

            ExplorerShapeId.REGULAR_POLYGON -> {
                val nVal = DigitParser.normalizeNumberInput(rawInputs["n"].orEmpty()).toIntOrNull()
                    ?: return GeometryCalculationResult.Error("تعداد اضلاع باید یک عدد صحیح حداقل برابر ۳ باشد.")
                if (nVal < 3 || nVal > 360) {
                    return GeometryCalculationResult.Error("تعداد اضلاع باید بین ۳ تا ۳۶۰ باشد.")
                }
                val a = getPos("a", "طول ضلع") ?: return errPositive()
                val nBd = BigDecimal(nVal)
                val p = nBd.multiply(a, MC)
                val apothem = BigDecimal(a.toDouble() / (2.0 * tan(PI / nVal)), MC)
                val area = p.multiply(apothem, MC).divide(BigDecimal(2), MC)
                val eachAngle = BigDecimal((nVal - 2) * 180.0 / nVal, MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط چندضلعی منتظم", "P = n × a", formatDecimal(p), uLen, "$nVal × ${formatDecimal(a)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("طول آپوتم (عمود منصف مرکز)", "r_in = a ÷ (2·tan(180°/n))", formatDecimal(apothem), uLen, "≈ ${formatDecimal(apothem)}"),
                        GeometryMetricItem("مساحت چندضلعی منتظم", "A = (P × apothem) ÷ 2", formatDecimal(area), uArea, "(${formatDecimal(p)} × ${formatDecimal(apothem)}) ÷ 2 ≈ ${formatDecimal(area)}"),
                        GeometryMetricItem("هر زاویه داخلی", "θ = (n − 2) × 180° ÷ n", formatDecimal(eachAngle), "°", "($nVal − 2) × 180 ÷ $nVal = ${formatDecimal(eachAngle)}°")
                    ),
                    listOf("آپوتم فاصله عمودی مرکز چندضلعی منتظم تا وسط هر ضلع است.")
                )
            }

            ExplorerShapeId.CIRCLE -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val d = r.multiply(BigDecimal(2), MC)
                val p = pi.multiply(d, MC)
                val area = pi.multiply(r.pow(2), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("قطر دایره", "d = 2 × r", formatDecimal(d), uLen, "2 × ${formatDecimal(r)} = ${formatDecimal(d)}"),
                        GeometryMetricItem("محیط دایره", "C = 2πr = πd", formatDecimal(p), uLen, "${piMode.shortFormula} × ${formatDecimal(d)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت دایره", "A = πr²", formatDecimal(area), uArea, "${piMode.shortFormula} × ${formatDecimal(r)}² = ${formatDecimal(area)}")
                    ),
                    listOf("مساحت بر حسب واحد مربع (${uArea}) و محیط بر حسب واحد طول (${uLen}) است.")
                )
            }

            ExplorerShapeId.SEMICIRCLE -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val d = r.multiply(BigDecimal(2), MC)
                val arc = pi.multiply(r, MC)
                val p = arc.add(d, MC)
                val area = pi.multiply(r.pow(2), MC).divide(BigDecimal(2), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("طول کمان خمیده (نصف محیط دایره)", "L_arc = πr", formatDecimal(arc), uLen, "${piMode.shortFormula} × ${formatDecimal(r)} = ${formatDecimal(arc)}"),
                        GeometryMetricItem("محیط بسته نیم‌دایره (+ قطر)", "P = πr + 2r", formatDecimal(p), uLen, "${formatDecimal(arc)} + ${formatDecimal(d)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت نیم‌دایره", "A = (πr²) ÷ 2", formatDecimal(area), uArea, "(${piMode.shortFormula} × ${formatDecimal(r)}²) ÷ 2 = ${formatDecimal(area)}")
                    ),
                    listOf("در محیط شکل بسته نیم‌دایره، جمع قطر (2r) با طول کمان (πr) ضروری است!"),
                    educationalNote = "خطای رایج: فراموش کردن ضلع صافِ قطر در محیط نیم‌دایره."
                )
            }

            ExplorerShapeId.QUARTER_CIRCLE -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val arc = pi.multiply(r, MC).divide(BigDecimal(2), MC)
                val p = arc.add(r.multiply(BigDecimal(2), MC), MC)
                val area = pi.multiply(r.pow(2), MC).divide(BigDecimal(4), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("طول کمان ربع‌دایره", "L_arc = πr ÷ 2", formatDecimal(arc), uLen, "${piMode.shortFormula} × ${formatDecimal(r)} ÷ 2 = ${formatDecimal(arc)}"),
                        GeometryMetricItem("محیط بسته ربع‌دایره (+ دو شعاع)", "P = (πr ÷ 2) + 2r", formatDecimal(p), uLen, "${formatDecimal(arc)} + 2×${formatDecimal(r)} = ${formatDecimal(p)}"),
                        GeometryMetricItem("مساحت ربع‌دایره", "A = (πr²) ÷ 4", formatDecimal(area), uArea, "(${piMode.shortFormula} × ${formatDecimal(r)}²) ÷ 4 = ${formatDecimal(area)}")
                    ),
                    listOf("ربع‌دایره دو شعاع عمود بر هم در مرز خود دارد که به کمان اضافه می‌شوند.")
                )
            }

            ExplorerShapeId.SECTOR -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val theta = getPos("theta", "زاویه مرکزی") ?: return errPositive()
                if (theta > BigDecimal(360)) {
                    return GeometryCalculationResult.Error("زاویه مرکزی قطاع باید بین ۰ تا ۳۶۰ درجه باشد.")
                }
                val ratio = theta.divide(BigDecimal(360), MC)
                val arc = BigDecimal(2).multiply(pi, MC).multiply(r, MC).multiply(ratio, MC)
                val perimeter = arc.add(r.multiply(BigDecimal(2), MC), MC)
                val area = pi.multiply(r.pow(2), MC).multiply(ratio, MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("طول کمان قطاع", "L = (θ ÷ 360) × 2πr", formatDecimal(arc), uLen, "(${formatDecimal(theta)} ÷ 360) × 2πr = ${formatDecimal(arc)}"),
                        GeometryMetricItem("محیط قطاع بسته", "P = L + 2r", formatDecimal(perimeter), uLen, "${formatDecimal(arc)} + 2×${formatDecimal(r)} = ${formatDecimal(perimeter)}"),
                        GeometryMetricItem("مساحت قطاع", "A = (θ ÷ 360) × πr²", formatDecimal(area), uArea, "(${formatDecimal(theta)} ÷ 360) × πr² = ${formatDecimal(area)}")
                    ),
                    listOf("نسبت زاویه قطاع به ۳۶۰ درجه سهم قطاع را از کل دایره مشخص می‌کند.")
                )
            }

            ExplorerShapeId.CUBE -> {
                val a = getPos("a", "یال") ?: return errPositive()
                val latArea = BigDecimal(4).multiply(a.pow(2), MC)
                val totalArea = BigDecimal(6).multiply(a.pow(2), MC)
                val volume = a.pow(3)
                val faceDiag = a.multiply(bdSqrt(BigDecimal(2)), MC)
                val spaceDiag = a.multiply(bdSqrt(BigDecimal(3)), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت جانبی مکعب", "S_lat = 4a²", formatDecimal(latArea), uArea, "4 × ${formatDecimal(a)}² = ${formatDecimal(latArea)}"),
                        GeometryMetricItem("مساحت کل مکعب", "S_total = 6a²", formatDecimal(totalArea), uArea, "6 × ${formatDecimal(a)}² = ${formatDecimal(totalArea)}"),
                        GeometryMetricItem("حجم مکعب", "V = a³", formatDecimal(volume), uVol, "${formatDecimal(a)}³ = ${formatDecimal(volume)}"),
                        GeometryMetricItem("قطر وجه / قطر فضایی", "d_face = a√2 , d_3D = a√3", "${formatDecimal(faceDiag)} / ${formatDecimal(spaceDiag)}", uLen, "تقریبی")
                    ),
                    listOf("مکعب ۶ وجه مربعی برابر، ۱۲ یال مساوی و ۸ رأس دارد.")
                )
            }

            ExplorerShapeId.CUBOID -> {
                val l = getPos("l", "طول") ?: return errPositive()
                val w = getPos("w", "عرض") ?: return errPositive()
                val h = getPos("h", "ارتفاع") ?: return errPositive()
                val lat = BigDecimal(2).multiply(h, MC).multiply(l.add(w, MC), MC)
                val total = BigDecimal(2).multiply(l.multiply(w, MC).add(l.multiply(h, MC), MC).add(w.multiply(h, MC), MC), MC)
                val vol = l.multiply(w, MC).multiply(h, MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت جانبی", "S_lat = 2h(l + w)", formatDecimal(lat), uArea, "2 × ${formatDecimal(h)} × (${formatDecimal(l)} + ${formatDecimal(w)}) = ${formatDecimal(lat)}"),
                        GeometryMetricItem("مساحت کل", "S_total = 2(lw + lh + wh)", formatDecimal(total), uArea, "= ${formatDecimal(total)}"),
                        GeometryMetricItem("حجم مکعب‌مستطیل", "V = l × w × h", formatDecimal(vol), uVol, "${formatDecimal(l)} × ${formatDecimal(w)} × ${formatDecimal(h)} = ${formatDecimal(vol)}")
                    ),
                    listOf("مساحت جانبی برابر «محیط قاعده × ارتفاع» است.")
                )
            }

            ExplorerShapeId.CYLINDER -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val h = getPos("h", "ارتفاع") ?: return errPositive()
                val baseArea = pi.multiply(r.pow(2), MC)
                val lat = BigDecimal(2).multiply(pi, MC).multiply(r, MC).multiply(h, MC)
                val total = lat.add(BigDecimal(2).multiply(baseArea, MC), MC)
                val vol = baseArea.multiply(h, MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت جانبی استوانه", "S_lat = 2πrh", formatDecimal(lat), uArea, "2 × ${piMode.shortFormula} × ${formatDecimal(r)} × ${formatDecimal(h)} = ${formatDecimal(lat)}"),
                        GeometryMetricItem("مساحت کل استوانه", "S_total = 2πr(r + h)", formatDecimal(total), uArea, "مساحت جانبی + دو قاعده = ${formatDecimal(total)}"),
                        GeometryMetricItem("حجم استوانه", "V = πr²h", formatDecimal(vol), uVol, "${piMode.shortFormula} × ${formatDecimal(r)}² × ${formatDecimal(h)} = ${formatDecimal(vol)}")
                    ),
                    listOf("گسترده سطح جانبی استوانه یک مستطیل به طول محیط دایره قاعده (2πr) و عرض ارتفاع (h) است.")
                )
            }

            ExplorerShapeId.CONE -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val h = getPos("h", "ارتفاع") ?: return errPositive()
                val slant = bdSqrt(r.pow(2).add(h.pow(2)))
                val lat = pi.multiply(r, MC).multiply(slant, MC)
                val total = lat.add(pi.multiply(r.pow(2), MC), MC)
                val vol = pi.multiply(r.pow(2), MC).multiply(h, MC).divide(BigDecimal(3), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("یال / مولد جانبی (l)", "l = √(r² + h²)", formatDecimal(slant), uLen, "√(${formatDecimal(r)}² + ${formatDecimal(h)}²) = ${formatDecimal(slant)}"),
                        GeometryMetricItem("مساحت جانبی مخروط", "S_lat = πrl", formatDecimal(lat), uArea, "${piMode.shortFormula} × ${formatDecimal(r)} × ${formatDecimal(slant)} = ${formatDecimal(lat)}"),
                        GeometryMetricItem("مساحت کل مخروط", "S_total = πr(r + l)", formatDecimal(total), uArea, "= ${formatDecimal(total)}"),
                        GeometryMetricItem("حجم مخروط", "V = (1/3)πr²h", formatDecimal(vol), uVol, "یک‌سوم حجم استوانه هم‌قاعده و هم‌ارتفاع = ${formatDecimal(vol)}")
                    ),
                    listOf("در مساحت جانبی مخروط باید از مولد مایل (l) استفاده شود، در حالی که حجم با ارتفاع عمودی (h) محاسبه می‌شود.")
                )
            }

            ExplorerShapeId.SPHERE -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val surface = BigDecimal(4).multiply(pi, MC).multiply(r.pow(2), MC)
                val volume = BigDecimal(4).multiply(pi, MC).multiply(r.pow(3), MC).divide(BigDecimal(3), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت رویه (سطح کره)", "S = 4πr²", formatDecimal(surface), uArea, "4 × ${piMode.shortFormula} × ${formatDecimal(r)}² = ${formatDecimal(surface)}"),
                        GeometryMetricItem("حجم کره", "V = (4/3)πr³", formatDecimal(volume), uVol, "(4 ÷ 3) × ${piMode.shortFormula} × ${formatDecimal(r)}³ = ${formatDecimal(volume)}")
                    ),
                    listOf("کره یک جسم سه‌بعدی بدون رأس و یال است و محیط خطی ندارد.")
                )
            }

            ExplorerShapeId.HEMISPHERE -> {
                val r = getPos("r", "شعاع") ?: return errPositive()
                val curved = BigDecimal(2).multiply(pi, MC).multiply(r.pow(2), MC)
                val total = BigDecimal(3).multiply(pi, MC).multiply(r.pow(2), MC)
                val volume = BigDecimal(2).multiply(pi, MC).multiply(r.pow(3), MC).divide(BigDecimal(3), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("مساحت رویه خمیده نیم‌کره", "S_curved = 2πr²", formatDecimal(curved), uArea, "نصف رویه کره کامل = ${formatDecimal(curved)}"),
                        GeometryMetricItem("مساحت کل نیم‌کره توپر (+ قاعده دایره‌ای)", "S_total = 3πr²", formatDecimal(total), uArea, "2πr² + πr² = 3πr² = ${formatDecimal(total)}"),
                        GeometryMetricItem("حجم نیم‌کره", "V = (2/3)πr³", formatDecimal(volume), uVol, "نصف حجم کره = ${formatDecimal(volume)}")
                    ),
                    listOf("یک نیم‌کره توپر علاوه بر سطح خمیده (2πr²)، یک قاعده دایره‌ای مسطح (πr²) هم دارد؛ پس مساحت کل 3πr² است!"),
                    educationalNote = "تفاوت مهم در امتحان: «مساحت کل نیم‌کره توپر» 3πr² و «مساحت رویه خمیده» 2πr² است."
                )
            }

            ExplorerShapeId.SQUARE_PYRAMID -> {
                val a = getPos("a", "ضلع قاعده") ?: return errPositive()
                val h = getPos("h", "ارتفاع عمودی") ?: return errPositive()
                val halfA = a.divide(BigDecimal(2), MC)
                val slantHeight = bdSqrt(halfA.pow(2).add(h.pow(2)))
                val baseArea = a.pow(2)
                val latArea = BigDecimal(2).multiply(a, MC).multiply(slantHeight, MC)
                val totalArea = baseArea.add(latArea, MC)
                val vol = baseArea.multiply(h, MC).divide(BigDecimal(3), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("ارتفاع وجه مثلثی (l)", "l = √((a/2)² + h²)", formatDecimal(slantHeight), uLen, "√(${formatDecimal(halfA)}² + ${formatDecimal(h)}²) = ${formatDecimal(slantHeight)}"),
                        GeometryMetricItem("مساحت جانبی (۴ مثلث)", "S_lat = 2al", formatDecimal(latArea), uArea, "4 × (a × l ÷ 2) = ${formatDecimal(latArea)}"),
                        GeometryMetricItem("مساحت کل هرم", "S_total = a² + 2al", formatDecimal(totalArea), uArea, "${formatDecimal(baseArea)} + ${formatDecimal(latArea)} = ${formatDecimal(totalArea)}"),
                        GeometryMetricItem("حجم هرم", "V = (1/3) × a² × h", formatDecimal(vol), uVol, "(1/3) × ${formatDecimal(baseArea)} × ${formatDecimal(h)} = ${formatDecimal(vol)}")
                    ),
                    listOf("حجم هر هرم برابر یک‌سوم «مساحت قاعده × ارتفاع عمودی» است.")
                )
            }

            ExplorerShapeId.COMPOSITE_L_SHAPE -> {
                val wBig = getPos("W", "عرض کل") ?: return errPositive()
                val hBig = getPos("H", "ارتفاع کل") ?: return errPositive()
                val wCut = getPos("w", "عرض برش") ?: return errPositive()
                val hCut = getPos("h", "ارتفاع برش") ?: return errPositive()
                if (wCut >= wBig || hCut >= hBig) {
                    return GeometryCalculationResult.Error("ابعاد برش (w و h) باید اکیداً کوچک‌تر از ابعاد مستطیل بیرونی (W و H) باشد.")
                }
                val perimeter = wBig.add(hBig, MC).multiply(BigDecimal(2), MC)
                val area = wBig.multiply(hBig, MC).subtract(wCut.multiply(hCut, MC), MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط شکل L", "P = 2(W + H)", formatDecimal(perimeter), uLen, "اضلاع پله‌ای داخل برش با اضلاع مستطیل اصلی برابرند -> ${formatDecimal(perimeter)}"),
                        GeometryMetricItem("مساحت شکل L", "A = (W × H) − (w × h)", formatDecimal(area), uArea, "${formatDecimal(wBig * hBig)} − ${formatDecimal(wCut * hCut)} = ${formatDecimal(area)}")
                    ),
                    listOf("بریدن یک گوشه مستطیلی از گوشه، مساحت را کم می‌کند ولی محیط بیرونی شکل L دقیقاً برابر محیط مستطیل کامل باقی می‌ماند!")
                )
            }

            ExplorerShapeId.COMPOSITE_RECT_SEMICIRCLE -> {
                val l = getPos("l", "طول مستطیل") ?: return errPositive()
                val w = getPos("w", "عرض مستطیل") ?: return errPositive()
                val r = w.divide(BigDecimal(2), MC)
                val arc = pi.multiply(r, MC)
                val perimeter = BigDecimal(2).multiply(l, MC).add(w, MC).add(arc, MC)
                val rectArea = l.multiply(w, MC)
                val semiArea = pi.multiply(r.pow(2), MC).divide(BigDecimal(2), MC)
                val totalArea = rectArea.add(semiArea, MC)
                GeometryCalculationResult.Success(
                    shape,
                    listOf(
                        GeometryMetricItem("محیط بیرونی شکل مرکب", "P = 2l + w + π(w/2)", formatDecimal(perimeter), uLen, "ضلع مشترک داخلی حساب نمی‌شود! فقط ۳ ضلع مستطیل + کمان نیم‌دایره = ${formatDecimal(perimeter)}"),
                        GeometryMetricItem("مساحت کل شکل مرکب", "A = (l × w) + (π(w/2)² ÷ 2)", formatDecimal(totalArea), uArea, "${formatDecimal(rectArea)} + ${formatDecimal(semiArea)} = ${formatDecimal(totalArea)}")
                    ),
                    listOf("در محیط شکل‌های مرکب فقط مرز بیرونی جمع می‌شود و مرز مشترک داخلی حذف می‌گردد.")
                )
            }
        }
    }

    private fun errPositive(): GeometryCalculationResult.Error =
        GeometryCalculationResult.Error("لطفاً تمام اندازه‌ها را با عددهای مثبت و معتبر وارد کنید.")
}
