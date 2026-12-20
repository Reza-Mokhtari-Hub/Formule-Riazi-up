package com.r.m.f.r.feature.reference.units

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.RotateRight
import androidx.compose.material.icons.rounded.CropSquare
import androidx.compose.material.icons.rounded.Scale
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.ui.graphics.vector.ImageVector
import com.r.m.f.r.core.math.MeasurementDimension
import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch

enum class ReferenceTier(val titleFa: String, val badgeFa: String, val descriptionFa: String) {
    CORE_SCHOOL(
        "یکاهای پایه درسی",
        "پایه درسی",
        "یکاهای اصلی کتاب‌های درسی ریاضی و علوم ابتدایی تا نهم"
    ),
    COMMON_EVERYDAY(
        "یکاهای کاربردی روزمره",
        "کاربردی",
        "یکاهای پرکاربرد در زندگی واقعی، سرعت و دما"
    ),
    SUPPLEMENTARY(
        "یکاهای تکمیلی و علمی",
        "تکمیلی",
        "یکاهای پیشرفته‌تر مانند ثانیه قوسی، رادیان، کوئینتال و چگالی"
    )
}

data class UnitRowSpec(
    val nameFa: String,
    val symbol: String,
    val relationToNextOrBase: String,
    val everydayExampleFa: String
)

data class ExpandedMeasurementCategory(
    val id: String,
    val titleFa: String,
    val tier: ReferenceTier,
    val converterDimension: MeasurementDimension,
    val icon: ImageVector,
    val swatch: TonalSwatch,
    val baseUnitNoteFa: String,
    val ladderStepsSummary: String,
    val unitsOrdered: List<UnitRowSpec>,
    val commonMistakeFa: String,
    val precisionNoteFa: String? = null
)

object ExpandedUnitsCatalog {

    val categories: List<ExpandedMeasurementCategory> = listOf(
        // TIER 1: CORE SCHOOL
        ExpandedMeasurementCategory(
            id = "length",
            titleFa = "طول (Length)",
            tier = ReferenceTier.CORE_SCHOOL,
            converterDimension = MeasurementDimension.LENGTH,
            icon = Icons.Rounded.Straighten,
            swatch = CategorySwatches.Rose,
            baseUnitNoteFa = "یکای استاندارد SI: متر (m)",
            ladderStepsSummary = "1 km = 1000 m  |  1 m = 10 dm = 100 cm = 1000 mm  |  1 mm = 1000 μm  |  1 μm = 1000 nm",
            unitsOrdered = listOf(
                UnitRowSpec("نانومتر", "nm", "10⁻⁹ m", "مقیاس مولکول و تراشه‌های الکترونیکی"),
                UnitRowSpec("میکرومتر (میکرون)", "μm", "10⁻⁶ m (1000 nm)", "ضخامت تار مو حدود 70 میکرون"),
                UnitRowSpec("میلی‌متر", "mm", "0.001 m (1000 μm)", "ضخامت یک سکه یا نوک مداد"),
                UnitRowSpec("سانتی‌متر", "cm", "0.01 m (10 mm)", "عرض یک ناخن یا خط‌کش مدرسه"),
                UnitRowSpec("دسی‌متر", "dm", "0.1 m (10 cm)", "طول یک گوشی کوچک (۱۰ سانتی‌متر)"),
                UnitRowSpec("متر", "m", "یکای پایه (100 cm)", "قد یک کودک حدود ۱.۳ متر"),
                UnitRowSpec("کیلومتر", "km", "1000 m", "مسافت بین دو شهر یا ۱۰ دقیقه پیاده‌روی")
            ),
            commonMistakeFa = "هر پله میان mm و cm و dm و m برابر ۱۰ است، اما بین m و km ناگهان ضریب ۱۰۰۰ داریم (سه پله)!"
        ),
        ExpandedMeasurementCategory(
            id = "mass",
            titleFa = "جرم (Mass)",
            tier = ReferenceTier.CORE_SCHOOL,
            converterDimension = MeasurementDimension.MASS,
            icon = Icons.Rounded.Scale,
            swatch = CategorySwatches.Amber,
            baseUnitNoteFa = "یکای استاندارد SI: کیلوگرم (kg)",
            ladderStepsSummary = "1 t = 1000 kg  |  1 kg = 1000 g  |  1 g = 1000 mg  |  تکمیلی غیراستاندارد: 1 کوئینتال = 100 kg",
            unitsOrdered = listOf(
                UnitRowSpec("میلی‌گرم", "mg", "0.001 g", "وزن یک دانه نمک یا قرص کوچک"),
                UnitRowSpec("گرم", "g", "0.001 kg (1000 mg)", "وزن یک گیره کاغذ فلزی"),
                UnitRowSpec("کیلوگرم", "kg", "1000 g", "وزن یک بطری یک‌لیتری آب خالص"),
                UnitRowSpec("کوئینتال (غیراستاندارد)", "q", "100 kg", "گونی بزرگ محصولات کشاورزی (در کتاب قدیم)"),
                UnitRowSpec("تن متریک", "t", "1000 kg", "وزن یک خودروی سواری کوچک")
            ),
            commonMistakeFa = "اشتباه گرفتن جرم با وزن (نیرو بر حسب نیوتن) یا فراموش کردن اینکه تن برابر ۱۰۰۰ کیلوگرم است نه ۱۰۰ کیلوگرم."
        ),
        ExpandedMeasurementCategory(
            id = "time",
            titleFa = "زمان (Time)",
            tier = ReferenceTier.CORE_SCHOOL,
            converterDimension = MeasurementDimension.TIME,
            icon = Icons.Rounded.Schedule,
            swatch = CategorySwatches.Plum,
            baseUnitNoteFa = "یکای استاندارد SI: ثانیه (s) — تبدیل‌ها بر پایه ۶۰ و ۲۴ هستند نه ۱۰!",
            ladderStepsSummary = "1 s = 1000 ms  |  1 min = 60 s  |  1 h = 60 min = 3600 s  |  1 day = 24 h  |  1 week = 7 days",
            unitsOrdered = listOf(
                UnitRowSpec("میلی‌ثانیه", "ms", "0.001 s", "زمان واکنش چشم یا پینگ شبکه"),
                UnitRowSpec("ثانیه", "s", "یکای پایه", "یک تپش آهسته نبض"),
                UnitRowSpec("دقیقه", "min", "60 s", "مدت یک زنگ کوتاه استراحت یا چند مسئله"),
                UnitRowSpec("ساعت", "h", "60 min = 3600 s", "مدت یک جلسه کامل تدریس"),
                UnitRowSpec("شبانه روز", "day", "24 h = 86400 s", "یک چرخش کامل زمین به دور خودش"),
                UnitRowSpec("هفته", "week", "7 روز = 168 h", "چهار بخش ماهانه مدرسه"),
                UnitRowSpec("ماه (قراردادی / تقویمی)", "month", "قراردادی ۳۰ روز؛ تقویمی ۲۹ تا ۳۱ روز", "ماه اول تا ششم شمسی ۳۱ روز و هفتم تا یازدهم ۳۰ روز"),
                UnitRowSpec("سال (عادی / کبیسه)", "year", "عادی ۳۶۵ روز | کبیسه ۳۶۶ روز", "یک دور کامل زمین به دور خورشید")
            ),
            commonMistakeFa = "نوشتن 1.5 ساعت به‌صورت 1 ساعت و 50 دقیقه (در حالی که 0.5 ساعت = 30 دقیقه است)!",
            precisionNoteFa = "دقت تقویمی: فقط روابط تا «هفته» ضریب کاملاً ثابت دارند؛ ماه تقویمی متغیر (۲۹/۳۰/۳۱ روز) و سال متغیر (۳۶۵/۳۶۶ روز) است."
        ),
        ExpandedMeasurementCategory(
            id = "area",
            titleFa = "مساحت / سطح (Area — توان ۲)",
            tier = ReferenceTier.CORE_SCHOOL,
            converterDimension = MeasurementDimension.AREA,
            icon = Icons.Rounded.CropSquare,
            swatch = CategorySwatches.Teal,
            baseUnitNoteFa = "در مساحت هر پله متری مربع‌شونده است (×100 یا ÷100 به جای ×10)!",
            ladderStepsSummary = "1 km² = 100 ha  |  1 ha = 10,000 m² (100 آر)  |  1 m² = 100 dm² = 10,000 cm²  |  1 cm² = 100 mm²",
            unitsOrdered = listOf(
                UnitRowSpec("میلی‌متر مربع", "mm²", "10⁻⁶ m²", "سطح نوک یک سنجاق"),
                UnitRowSpec("سانتی‌متر مربع", "cm²", "100 mm²", "سطح یک کلید صفحه‌کلید"),
                UnitRowSpec("دسی‌متر مربع", "dm²", "100 cm²", "سطح یک صفحه دفترچه کوچک"),
                UnitRowSpec("متر مربع", "m²", "100 dm² = 10,000 cm²", "مساحت یک میز متوسط یا در اتاق"),
                UnitRowSpec("آر (Are)", "a", "100 m²", "یک باغچه 10m × 10m"),
                UnitRowSpec("هکتار (Hectare)", "ha", "100 a = 10,000 m²", "یک زمین بزرگ 100m × 100m (حدود ۱.۴ زمین فوتبال)"),
                UnitRowSpec("کیلومتر مربع", "km²", "100 ha = 1,000,000 m²", "مساحت یک محله یا شهرک")
            ),
            commonMistakeFa = "ضرب کردن m² در 100 به‌جای 10,000 هنگام تبدیل به cm² (چون 1m = 100cm ⇒ 1m² = 100×100 = 10,000 cm²)."
        ),
        ExpandedMeasurementCategory(
            id = "volume_capacity",
            titleFa = "حجم و گنجایش (Volume & Capacity — توان ۳)",
            tier = ReferenceTier.CORE_SCHOOL,
            converterDimension = MeasurementDimension.VOLUME_CAPACITY,
            icon = Icons.Rounded.ViewInAr,
            swatch = CategorySwatches.Rose,
            baseUnitNoteFa = "پل طلایی حجم و گنجایش: 1 لیتر = 1 دسی‌متر مکعب | 1 میلی‌لیتر = 1 سی‌سی = 1 سانتی‌متر مکعب",
            ladderStepsSummary = "1 m³ = 1000 dm³ (= 1000 L)  |  1 dm³ (= 1 L) = 1000 cm³ (= 1000 mL / cc)  |  1 cm³ = 1000 mm³",
            unitsOrdered = listOf(
                UnitRowSpec("میلی‌متر مکعب", "mm³", "0.001 cm³", "حجم یک دانه شن بسیار ریز"),
                UnitRowSpec("سانتی‌متر مکعب / سی‌سی / میلی‌لیتر", "cm³ / cc / mL", "0.001 L", "حجم یک حبه قند کوچک یا سرنگ ۱ سی‌سی"),
                UnitRowSpec("سانتی‌لیتر (کاربردی)", "cL", "10 mL", "پیمانه کوچک آشپزی یا دارو"),
                UnitRowSpec("لیتر = دسی‌متر مکعب", "L = dm³", "1000 cm³ = 1000 mL", "یک مکعب 10cm × 10cm × 10cm پر از آب"),
                UnitRowSpec("متر مکعب", "m³", "1000 L = 1,000,000 cm³", "تانکر آب ۱۰۰۰ لیتری روی بام")
            ),
            commonMistakeFa = "فکر کردن اینکه ۱ متر مکعب برابر ۱۰۰ لیتر است؛ در حالی که 1 m³ دقیقاً ۱۰۰۰ لیتر است!"
        ),

        // TIER 2: EVERYDAY / APPLIED
        ExpandedMeasurementCategory(
            id = "angle",
            titleFa = "زاویه (Angle)",
            tier = ReferenceTier.COMMON_EVERYDAY,
            converterDimension = MeasurementDimension.ANGLE,
            icon = Icons.AutoMirrored.Rounded.RotateRight,
            swatch = CategorySwatches.Coral,
            baseUnitNoteFa = "یک دور کامل دایره = 360° = 400 گراد = 2π رادیان",
            ladderStepsSummary = "1° = 60′ (دقیقه قوسی)  |  1′ = 60″ (ثانیه قوسی)  |  180° = 200 grad = π rad",
            unitsOrdered = listOf(
                UnitRowSpec("ثانیه قوسی (تکمیلی)", "″", "1/60 دقیقه قوسی = 1/3600°", "دقت نجومی و رصد ستارگان"),
                UnitRowSpec("دقیقه قوسی (تکمیلی)", "′", "1/60 درجه", "یک‌شصتم یک درجه نقاله"),
                UnitRowSpec("گراد", "grad", "0.9 درجه (90° = 100 grad)", "نقشه‌برداری مهندسی"),
                UnitRowSpec("درجه", "°", "زاویه قائمه = 90° | نیم‌صفحه = 180°", "نقاله دانش‌آموزی"),
                UnitRowSpec("رادیان", "rad", "1 rad ≈ 57.2958° | π rad = 180°", "مثلثات و حساب دیفرانسیل دبیرستان")
            ),
            commonMistakeFa = "اشتباه گرفتن دقیقه قوسی (′) با دقیقه زمانی؛ در زاویه هر ۱° برابر ۶۰′ است."
        ),
        ExpandedMeasurementCategory(
            id = "temperature",
            titleFa = "دما (Temperature)",
            tier = ReferenceTier.COMMON_EVERYDAY,
            converterDimension = MeasurementDimension.TEMPERATURE,
            icon = Icons.Rounded.Thermostat,
            swatch = CategorySwatches.Amber,
            baseUnitNoteFa = "سلسیوس (°C)، فارنهایت (°F) و کلوین (K) — صفر مطلق برابر 0 K = −273.15 °C است.",
            ladderStepsSummary = "°F = (°C × 9/5) + 32  |  K = °C + 273.15  |  انجماد آب: 0°C = 32°F = 273.15 K",
            unitsOrdered = listOf(
                UnitRowSpec("سانتی‌گراد (سلسیوس)", "°C", "انجماد آب: 0°C | جوش: 100°C", "دماسنج هوا و بدن انسان (37°C)"),
                UnitRowSpec("فارنهایت", "°F", "انجماد: 32°F | جوش: 212°F", "پزشکی و آب‌وهوای برخی کشورها (98.6°F)"),
                UnitRowSpec("کلوین (یکای SI دما)", "K", "0 K = −273.15 °C", "فیزیک و شیمی دبیرستان (بدون علامت °)")
            ),
            commonMistakeFa = "در اختلاف دما (ΔT) عدد 32 یا 273.15 اضافه نمی‌شود: تغییر 10°C یعنی تغییر 10 K یا 18°F.",
            precisionNoteFa = "تفاوت نقطه دمایی T با تغییرات دما ΔT را همیشه در نظر بگیرید."
        ),
        ExpandedMeasurementCategory(
            id = "speed",
            titleFa = "سرعت (Speed — کاربردی)",
            tier = ReferenceTier.COMMON_EVERYDAY,
            converterDimension = MeasurementDimension.SPEED,
            icon = Icons.Rounded.Speed,
            swatch = CategorySwatches.Teal,
            baseUnitNoteFa = "نسبت مسافت به زمان: قانون سریع ۳.۶",
            ladderStepsSummary = "m/s ──(× 3.6)──▶ km/h   |   km/h ──(÷ 3.6)──▶ m/s",
            unitsOrdered = listOf(
                UnitRowSpec("سانتی‌متر بر ثانیه", "cm/s", "0.01 m/s", "حرکت حلزون یا لاک‌پشت"),
                UnitRowSpec("متر بر ثانیه", "m/s", "3.6 km/h", "سرعت دونده سریع حدود 10 m/s = 36 km/h"),
                UnitRowSpec("کیلومتر بر ساعت", "km/h", "1000m ÷ 3600s = 1/3.6 m/s", "سرعت‌سنج خودرو (72 km/h = 20 m/s)")
            ),
            commonMistakeFa = "ضرب کردن km/h در 3.6 به‌جای تقسیم بر 3.6 هنگام تبدیل به m/s!"
        ),

        // TIER 3: SUPPLEMENTARY
        ExpandedMeasurementCategory(
            id = "density",
            titleFa = "چگالی (Density — تکمیلی)",
            tier = ReferenceTier.SUPPLEMENTARY,
            converterDimension = MeasurementDimension.DENSITY,
            icon = Icons.Rounded.Science,
            swatch = CategorySwatches.Plum,
            baseUnitNoteFa = "جرم یکای حجم (ρ = m / V) — کاربردی در علوم پایه هفتم تا نهم",
            ladderStepsSummary = "1 g/cm³ = 1000 kg/m³   |   چگالی آب خالص ≈ 1 g/cm³ = 1000 kg/m³",
            unitsOrdered = listOf(
                UnitRowSpec("کیلوگرم بر متر مکعب", "kg/m³", "0.001 g/cm³", "آب = 1000 kg/m³، یخ ≈ 917 kg/m³"),
                UnitRowSpec("گرم بر سانتی‌متر مکعب", "g/cm³", "1000 kg/m³", "آب = 1 g/cm³، آهن ≈ 7.87 g/cm³")
            ),
            commonMistakeFa = "اشتباه گرفتن تبدیل حجم (÷1000) با تبدیل چگالی (×1000): 1 g/cm³ بزرگ‌تر است و برابر 1000 kg/m³ می‌شود!",
            precisionNoteFa = "بخش تکمیلی پیوند ریاضی و علوم تجربی."
        )
    )
}
