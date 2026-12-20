package com.r.m.f.r.feature.reference.units

import com.r.m.f.r.core.math.MeasurementConverterEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import java.math.BigDecimal
import java.util.UUID
import kotlin.random.Random

/**
 * 30 diverse parametric measurement conversion & unit reasoning templates for LEVEL_3
 * (moduleKey = "level3_units"). Covers Length, Mass, Time, Area (x100^n),
 * Volume (x1000^n), Capacity cross-links (1L=1dm³, 1m³=1000L, 1mL=1cm³),
 * Angle (deg/arcmin/grad/rad), Temperature (°C/°F/K & ΔT), Speed (m/s<->km/h),
 * and Supplementary Density.
 */
object MeasurementPracticeTemplates {

    const val MODULE_KEY = "level3_units"

    private fun q(
        templateId: String,
        skillTag: String,
        difficulty: DifficultyLevel,
        fingerprint: String,
        prompt: String,
        mathExpression: String? = null,
        correct: String,
        distractors: List<String>,
        steps: List<String>,
        explanation: String,
        objective: String,
        random: Random
    ): GeneratedQuestion {
        val (opts, idx) = ChoiceBuilder.buildChoices(correct, distractors, random)
        return GeneratedQuestion(
            id = "${templateId}_${UUID.randomUUID().toString().take(8)}",
            templateId = templateId,
            moduleKey = MODULE_KEY,
            skillTag = skillTag,
            difficulty = difficulty,
            semanticFingerprint = "$MODULE_KEY:$fingerprint",
            prompt = prompt,
            mathExpression = mathExpression,
            options = opts,
            correctOptionIndex = idx,
            steps = steps,
            explanation = explanation,
            learningObjective = objective
        )
    }

    private fun fmt(n: Double): String = MeasurementConverterEngine.formatClean(BigDecimal.valueOf(n), 4)

    val templates: List<QuestionTemplate> = listOf(
        // 1. km <-> m
        QuestionTemplate("unit_t01", MODULE_KEY, "len_km_m", DifficultyLevel.EASY) { r ->
            val km = r.nextInt(1, 25) * 0.5
            val m = (km * 1000).toInt()
            q(
                "unit_t01", "len_km_m", DifficultyLevel.EASY, "km_m:${fmt(km)}",
                "${fmt(km)} کیلومتر برابر چند متر است؟",
                "${fmt(km)} × 1000",
                "$m m",
                listOf("${(km * 100).toInt()} m", "${(km * 10).toInt()} m", "${m * 10} m", "${(km * 10000).toInt()} m"),
                listOf("هر ۱ کیلومتر برابر ۱۰۰۰ متر است.", "${fmt(km)} × 1000 = $m m"),
                "بین متر و کیلومتر ضریب تبدیل ۱۰۰۰ برقرار است.",
                "تبدیل کیلومتر و متر", r
            )
        },
        // 2. m <-> cm <-> mm
        QuestionTemplate("unit_t02", MODULE_KEY, "len_m_mm", DifficultyLevel.EASY) { r ->
            val cm = r.nextInt(4, 48)
            val mm = cm * 10
            q(
                "unit_t02", "len_m_mm", DifficultyLevel.EASY, "cm_mm:$cm",
                "$cm سانتی‌متر برابر چند میلی‌متر است؟",
                "$cm × 10",
                "$mm mm",
                listOf("${cm * 100} mm", "${cm * 1000} mm", "${fmt(cm / 10.0)} mm", "${mm + 10} mm"),
                listOf("هر سانتی‌متر از ۱۰ میلی‌متر تشکیل شده است.", "$cm × 10 = $mm mm"),
                "روی خط‌کش مدرسه بین هر دو عدد متوالی ۱۰ قسمت میلی‌متری وجود دارد.",
                "تبدیل سانتی‌متر به میلی‌متر", r
            )
        },
        // 3. mm <-> micron (μm) & nm
        QuestionTemplate("unit_t03", MODULE_KEY, "len_micro_nano", DifficultyLevel.MEDIUM) { r ->
            val mm = r.nextInt(2, 16)
            val um = mm * 1000
            q(
                "unit_t03", "len_micro_nano", DifficultyLevel.MEDIUM, "mm_um:$mm",
                "$mm میلی‌متر برابر چند میکرون (میکرومتر) است؟",
                "$mm × 1000",
                "$um μm",
                listOf("${mm * 10} μm", "${mm * 100} μm", "${mm * 1_000_000} μm", "${fmt(mm / 1000.0)} μm"),
                listOf("هر ۱ میلی‌متر برابر ۱۰۰۰ میکرون (میکرومتر) است.", "$mm × 1000 = $um μm"),
                "از میلی به میکرو ضریب ۱۰۰۰ داریم.",
                "تبدیل میلی‌متر به میکرون", r
            )
        },
        // 4. kg <-> g
        QuestionTemplate("unit_t04", MODULE_KEY, "mass_kg_g", DifficultyLevel.EASY) { r ->
            val kg = r.nextInt(1, 24) * 0.25
            val g = (kg * 1000).toInt()
            q(
                "unit_t04", "mass_kg_g", DifficultyLevel.EASY, "kg_g:${fmt(kg)}",
                "${fmt(kg)} کیلوگرم برابر چند گرم است؟",
                "${fmt(kg)} × 1000",
                "$g g",
                listOf("${(kg * 100).toInt()} g", "${g * 10} g", "${(kg * 10).toInt()} g", "${g / 2} g"),
                listOf("۱ کیلوگرم = ۱۰۰۰ گرم.", "${fmt(kg)} × 1000 = $g g"),
                "پیشوند «کیلو» همیشه به معنای ۱۰۰۰ برابر است.",
                "تبدیل کیلوگرم به گرم", r
            )
        },
        // 5. g <-> mg
        QuestionTemplate("unit_t05", MODULE_KEY, "mass_g_mg", DifficultyLevel.EASY) { r ->
            val g = r.nextInt(2, 20)
            val mg = g * 1000
            q(
                "unit_t05", "mass_g_mg", DifficultyLevel.EASY, "g_mg:$g",
                "$g گرم معادل چند میلی‌گرم است؟",
                "$g × 1000",
                "$mg mg",
                listOf("${g * 100} mg", "${g * 10} mg", "${mg * 10} mg", "${fmt(g / 1000.0)} mg"),
                listOf("هر ۱ گرم = ۱۰۰۰ میلی‌گرم."),
                "تبدیل گرم به میلی‌گرم با ضرب در ۱۰۰۰ انجام می‌شود.",
                "تبدیل گرم و میلی‌گرم", r
            )
        },
        // 6. Metric ton <-> kg & quintal awareness
        QuestionTemplate("unit_t06", MODULE_KEY, "mass_ton_kg", DifficultyLevel.MEDIUM) { r ->
            val ton = r.nextInt(1, 15) * 0.5
            val kg = (ton * 1000).toInt()
            q(
                "unit_t06", "mass_ton_kg", DifficultyLevel.MEDIUM, "ton_kg:${fmt(ton)}",
                "جرم بار یک کامیون ${fmt(ton)} تُن متریک است. این جرم چند کیلوگرم است؟",
                "${fmt(ton)} × 1000",
                "$kg kg",
                listOf("${(ton * 100).toInt()} kg", "${kg * 10} kg", "${(ton * 10).toInt()} kg", "${kg + 500} kg"),
                listOf("۱ تن متریک = ۱۰۰۰ کیلوگرم."),
                "هر تن دقیقاً ۱۰۰۰ کیلوگرم است.",
                "تبدیل تن به کیلوگرم", r
            )
        },
        // 7. Hours + decimal hours -> minutes trap (e.g. 1.5h = 90 min, NOT 150!)
        QuestionTemplate("unit_t07", MODULE_KEY, "time_decimal_trap", DifficultyLevel.MEDIUM) { r ->
            val whole = r.nextInt(1, 5)
            val quarter = listOf(15, 30, 45)[r.nextInt(3)]
            val fracHours = when (quarter) { 15 -> 0.25; 30 -> 0.5; else -> 0.75 }
            val hours = whole + fracHours
            val totalMin = whole * 60 + quarter
            q(
                "unit_t07", "time_decimal_trap", DifficultyLevel.MEDIUM, "h_min:${fmt(hours)}",
                "${fmt(hours)} ساعت برابر چند دقیقه است؟",
                "${fmt(hours)} × 60",
                "$totalMin دقیقه",
                listOf("${whole * 100 + quarter} دقیقه", "${whole * 60 + (fracHours * 100).toInt()} دقیقه", "${totalMin + 15} دقیقه", "${whole * 3600} دقیقه"),
                listOf("در زمان، پایه ۶۰ است نه ۱۰۰!", "${fmt(hours)} × 60 = $totalMin دقیقه."),
                "اشتباه رایج: نوشتن 0.5 ساعت به صورت 50 دقیقه؛ در حالی که نیم ساعت برابر 30 دقیقه است.",
                "تبدیل ساعت اعشاری به دقیقه", r
            )
        },
        // 8. Hours <-> seconds
        QuestionTemplate("unit_t08", MODULE_KEY, "time_h_s", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 7)
            val s = h * 3600
            q(
                "unit_t08", "time_h_s", DifficultyLevel.EASY, "h_s:$h",
                "$h ساعت دقیقاً چند ثانیه است؟",
                "$h × 60 × 60",
                "$s ثانیه",
                listOf("${h * 60} ثانیه", "${h * 360} ثانیه", "${h * 600} ثانیه", "${s + 600} ثانیه"),
                listOf("هر ساعت ۶۰ دقیقه و هر دقیقه ۶۰ ثانیه است: $h × 3600 = $s ثانیه."),
                "۱ ساعت برابر ۳۶۰۰ ثانیه است.",
                "تبدیل ساعت به ثانیه", r
            )
        },
        // 9. Calendar time nuance (exact week vs non-fixed calendar month)
        QuestionTemplate("unit_t09", MODULE_KEY, "time_calendar", DifficultyLevel.MEDIUM) { r ->
            val weeks = r.nextInt(2, 9)
            val hours = weeks * 7 * 24
            q(
                "unit_t09", "time_calendar", DifficultyLevel.MEDIUM, "wk_h:$weeks",
                "$weeks هفته کامل برابر چند شبانه‌روز و چند ساعت است؟",
                "$weeks × 7 = ${weeks * 7} روز , ${weeks * 7} × 24 = $hours ساعت",
                "${weeks * 7} روز و $hours ساعت",
                listOf(
                    "${weeks * 30} روز و ${weeks * 720} ساعت",
                    "${weeks * 7} روز و ${weeks * 7 * 60} ساعت",
                    "${weeks * 5} روز و ${weeks * 120} ساعت"
                ),
                listOf("هفته و روز ضریب ثابت دارند (۱ هفته = ۷ روز؛ ۱ روز = ۲۴ ساعت)."),
                "برخلاف «ماه» تقویمی که ۲۹ تا ۳۱ روز دارد، هفته همیشه دقیقاً ۷ شبانه‌روز است.",
                "تبدیل هفته و شبانه‌روز", r
            )
        },
        // 10. Area squared factor: m² <-> cm² (× 10,000!)
        QuestionTemplate("unit_t10", MODULE_KEY, "area_m2_cm2", DifficultyLevel.MEDIUM) { r ->
            val m2 = r.nextInt(1, 9) * 0.5
            val cm2 = (m2 * 10000).toInt()
            q(
                "unit_t10", "area_m2_cm2", DifficultyLevel.MEDIUM, "m2_cm2:${fmt(m2)}",
                "${fmt(m2)} متر مربع برابر چند سانتی‌متر مربع است؟",
                "${fmt(m2)} × 100² = ${fmt(m2)} × 10000",
                "$cm2 cm²",
                listOf("${(m2 * 100).toInt()} cm²", "${(m2 * 1000).toInt()} cm²", "${cm2 * 100} cm²", "${(m2 * 10).toInt()} cm²"),
                listOf("1 m = 100 cm ⇒ 1 m² = 100 × 100 = 10,000 cm².", "${fmt(m2)} × 10000 = $cm2 cm²"),
                "در یکاهای مساحت (توان ۲) هر پله متری در ۱۰۰ ضرب می‌شود، پس از m² به cm² (دو پله) ضریب 10,000 داریم!",
                "تبدیل متر مربع به سانتی‌متر مربع", r
            )
        },
        // 11. Hectare & Are <-> m²
        QuestionTemplate("unit_t11", MODULE_KEY, "area_hectare", DifficultyLevel.EASY) { r ->
            val ha = r.nextInt(1, 16) * 0.5
            val m2 = (ha * 10000).toInt()
            q(
                "unit_t11", "area_hectare", DifficultyLevel.EASY, "ha_m2:${fmt(ha)}",
                "مساحت یک زمین کشاورزی ${fmt(ha)} هکتار است. این زمین چند متر مربع است؟",
                "${fmt(ha)} × 10,000",
                "$m2 m²",
                listOf("${(ha * 1000).toInt()} m²", "${(ha * 100).toInt()} m²", "${m2 * 10} m²", "${(ha * 100000).toInt()} m²"),
                listOf("هر ۱ هکتار دقیقاً مساحت مربعی ۱۰۰m × ۱۰۰m یعنی 10,000 m² است."),
                "۱ هکتار = ۱۰,۰۰۰ متر مربع = ۱۰۰ آر.",
                "تبدیل هکتار به متر مربع", r
            )
        },
        // 12. km² <-> hectare
        QuestionTemplate("unit_t12", MODULE_KEY, "area_km2_ha", DifficultyLevel.MEDIUM) { r ->
            val km2 = r.nextInt(2, 20)
            val ha = km2 * 100
            q(
                "unit_t12", "area_km2_ha", DifficultyLevel.MEDIUM, "km2_ha:$km2",
                "$km2 کیلومتر مربع معادل چند هکتار است؟",
                "$km2 × 100",
                "$ha هکتار",
                listOf("${km2 * 10} هکتار", "${km2 * 1000} هکتار", "${km2 * 10000} هکتار", "${ha + 50} هکتار"),
                listOf("1 km² = 1,000,000 m² و 1 هکتار = 10,000 m².", "پس 1 km² = 100 هکتار ⇒ $km2 × 100 = $ha هکتار."),
                "هر کیلومتر مربع برابر ۱۰۰ هکتار است.",
                "تبدیل کیلومتر مربع به هکتار", r
            )
        },
        // 13. cm² <-> mm²
        QuestionTemplate("unit_t13", MODULE_KEY, "area_cm2_mm2", DifficultyLevel.EASY) { r ->
            val cm2 = r.nextInt(2, 25)
            val mm2 = cm2 * 100
            q(
                "unit_t13", "area_cm2_mm2", DifficultyLevel.EASY, "cm2_mm2:$cm2",
                "$cm2 سانتی‌متر مربع چند میلی‌متر مربع است؟",
                "$cm2 × 10² = $cm2 × 100",
                "$mm2 mm²",
                listOf("${cm2 * 10} mm²", "${cm2 * 1000} mm²", "${cm2 * 10000} mm²", "${fmt(cm2 / 100.0)} mm²"),
                listOf("در مساحت بین سانتی‌متر و میلی‌متر یک پله = 10² = 100 است."),
                "۱ سانتی‌متر مربع برابر ۱۰۰ میلی‌متر مربع است.",
                "تبدیل سانتی‌متر مربع به میلی‌متر مربع", r
            )
        },
        // 14. Volume cubed factor: m³ <-> dm³ <-> L (1 m³ = 1000 L!)
        QuestionTemplate("unit_t14", MODULE_KEY, "vol_m3_liter", DifficultyLevel.EASY) { r ->
            val m3 = r.nextInt(1, 14) * 0.5
            val liters = (m3 * 1000).toInt()
            q(
                "unit_t14", "vol_m3_liter", DifficultyLevel.EASY, "m3_L:${fmt(m3)}",
                "ظرفیت یک مخزن آب ${fmt(m3)} متر مکعب است. این مخزن چند لیتر آب جا می‌گیرد؟",
                "1 m³ = 1000 dm³ = 1000 L",
                "$liters لیتر",
                listOf("${(m3 * 100).toInt()} لیتر", "${(m3 * 10).toInt()} لیتر", "${liters * 1000} لیتر", "${liters / 2} لیتر"),
                listOf("هر ۱ متر مکعب برابر ۱۰۰۰ دسی‌متر مکعب است و هر ۱ دسی‌متر مکعب = ۱ لیتر.", "پس ${fmt(m3)} × 1000 = $liters لیتر."),
                "رابطه طلایی حجم و گنجایش: 1 m³ = 1000 L.",
                "تبدیل متر مکعب به لیتر", r
            )
        },
        // 15. L <-> cm³ / mL / cc
        QuestionTemplate("unit_t15", MODULE_KEY, "cap_L_cc", DifficultyLevel.EASY) { r ->
            val liters = r.nextInt(1, 12) * 0.25
            val cc = (liters * 1000).toInt()
            q(
                "unit_t15", "cap_L_cc", DifficultyLevel.EASY, "L_cc:${fmt(liters)}",
                "${fmt(liters)} لیتر برابر چند سانتی‌متر مکعب (سی‌سی / میلی‌لیتر) است؟",
                "1 L = 1 dm³ = 1000 cm³",
                "$cc cm³",
                listOf("${(liters * 100).toInt()} cm³", "${(liters * 10).toInt()} cm³", "${cc * 100} cm³", "${fmt(liters)} cm³"),
                listOf("۱ لیتر = ۱۰۰۰ میلی‌لیتر = ۱۰۰۰ سی‌سی = ۱۰۰۰ سانتی‌متر مکعب."),
                "واحدهای میلی‌لیتر (mL)، سی‌سی (cc) و سانتی‌متر مکعب (cm³) کاملاً هم‌ارز هستند.",
                "هم‌ارزی لیتر و سانتی‌متر مکعب", r
            )
        },
        // 16. dm³ <-> mL
        QuestionTemplate("unit_t16", MODULE_KEY, "vol_dm3_mL", DifficultyLevel.MEDIUM) { r ->
            val dm3 = r.nextInt(1, 9) * 0.5
            val ml = (dm3 * 1000).toInt()
            q(
                "unit_t16", "vol_dm3_mL", DifficultyLevel.MEDIUM, "dm3_mL:${fmt(dm3)}",
                "${fmt(dm3)} دسی‌متر مکعب دقیقاً برابر چند میلی‌لیتر است؟",
                "1 dm³ = 1 L = 1000 mL",
                "$ml mL",
                listOf("${(dm3 * 100).toInt()} mL", "${ml * 1000} mL", "${fmt(dm3)} mL", "${(dm3 * 10).toInt()} mL"),
                listOf("هر دسی‌متر مکعب برابر ۱ لیتر و برابر ۱۰۰۰ میلی‌لیتر است."),
                "1 dm³ = 1 L = 1000 mL.",
                "پیوند دسی‌متر مکعب و میلی‌لیتر", r
            )
        },
        // 17. m³ <-> cm³ (× 1,000,000!)
        QuestionTemplate("unit_t17", MODULE_KEY, "vol_m3_cm3", DifficultyLevel.HARD) { r ->
            val m3 = r.nextInt(1, 7)
            val cm3 = m3 * 1_000_000
            q(
                "unit_t17", "vol_m3_cm3", DifficultyLevel.HARD, "m3_cm3:$m3",
                "$m3 متر مکعب برابر چند سانتی‌متر مکعب است؟",
                "$m3 × 100³ = $m3 × 1,000,000",
                "$cm3 cm³",
                listOf("${m3 * 1000} cm³", "${m3 * 10000} cm³", "${m3 * 100} cm³", "${m3 * 100_000} cm³"),
                listOf("1 m = 100 cm ⇒ 1 m³ = 100 × 100 × 100 = 1,000,000 cm³."),
                "در حجم (توان ۳) هر ۲ پله بین m و cm ضربدر ۱۰۰³ = ۱,۰۰۰,۰۰۰ می‌شود!",
                "تبدیل متر مکعب به سانتی‌متر مکعب", r
            )
        },
        // 18. Angle: degree <-> arcminute (1° = 60′)
        QuestionTemplate("unit_t18", MODULE_KEY, "angle_deg_arcmin", DifficultyLevel.MEDIUM) { r ->
            val deg = r.nextInt(2, 16)
            val arcmin = deg * 60
            q(
                "unit_t18", "angle_deg_arcmin", DifficultyLevel.MEDIUM, "deg_min:$deg",
                "زاویه $deg درجه برابر چند دقیقه قوسی (′) است؟",
                "$deg × 60′",
                "$arcmin′",
                listOf("${deg * 100}′", "${deg * 3600}′", "${deg * 10}′", "${arcmin / 2}′"),
                listOf("هر ۱ درجه زاویه به ۶۰ دقیقه قوسی تقسیم می‌شود (1° = 60′)."),
                "تقسیم‌بندی زاویه نیز مانند ساعت بر پایه ۶۰ است.",
                "تبدیل درجه به دقیقه قوسی", r
            )
        },
        // 19. Angle: degree <-> grad (90° = 100 grad)
        QuestionTemplate("unit_t19", MODULE_KEY, "angle_deg_grad", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(1, 10)
            val deg = k * 9
            val grad = k * 10
            q(
                "unit_t19", "angle_deg_grad", DifficultyLevel.MEDIUM, "deg_grad:$deg",
                "زاویه $deg درجه معادل چند گراد (grad) است؟ (توجه: 90° = 100 grad)",
                "($deg ÷ 90) × 100",
                "$grad گراد",
                listOf("$deg گراد", "${grad + 9} گراد", "${k * 12} گراد", "${grad / 2} گراد"),
                listOf("چون 90° = 100 grad است، نسبت 9° به 10 grad برقرار است.", "$deg° = $grad گراد"),
                "دایره کامل برابر ۳۶۰ درجه و ۴۰۰ گراد است.",
                "تبدیل درجه به گراد", r
            )
        },
        // 20. Angle: degree <-> radian (exact fractions of π)
        QuestionTemplate("unit_t20", MODULE_KEY, "angle_deg_rad", DifficultyLevel.HARD) { r ->
            val pairs = listOf(
                30 to "π/6 رادیان",
                45 to "π/4 رادیان",
                60 to "π/3 رادیان",
                90 to "π/2 رادیان",
                120 to "2π/3 رادیان",
                150 to "5π/6 رادیان",
                180 to "π رادیان",
                270 to "3π/2 رادیان",
                360 to "2π رادیان"
            )
            val (deg, radStr) = pairs[r.nextInt(pairs.size)]
            val dist = pairs.filter { it.first != deg }.shuffled(r).take(3).map { it.second }
            q(
                "unit_t20", "angle_deg_rad", DifficultyLevel.HARD, "deg_rad:$deg",
                "زاویه $deg° بر حسب رادیان کدام است؟ (π رادیان = 180°)",
                "rad = $deg × (π ÷ 180)",
                radStr,
                dist,
                listOf("$deg ÷ 180 را ساده می‌کنیم و در π ضرب می‌کنیم ⇒ $radStr."),
                "برای تبدیل درجه به رادیان، زاویه را در π/180 ضرب می‌کنیم.",
                "تبدیل درجه به رادیان", r
            )
        },
        // 21. Temperature °C -> °F
        QuestionTemplate("unit_t21", MODULE_KEY, "temp_c_f", DifficultyLevel.MEDIUM) { r ->
            val cList = listOf(-40, -10, 0, 5, 10, 15, 20, 25, 30, 35, 40, 100)
            val c = cList[r.nextInt(cList.size)]
            val f = (c * 9) / 5 + 32
            q(
                "unit_t21", "temp_c_f", DifficultyLevel.MEDIUM, "c_to_f:$c",
                "دمای $c °C برابر چند درجه فارنهایت (°F) است؟",
                "°F = ($c × 9/5) + 32",
                "$f °F",
                listOf("${c + 32} °F", "${(c * 9) / 5} °F", "${f + 18} °F", "${(c * 5) / 9 + 32} °F"),
                listOf("ابتدا $c × 9 ÷ 5 = ${(c * 9) / 5}.", "سپس + 32 می‌کنیم ⇒ $f °F."),
                "برای تبدیل سلسیوس به فارنهایت ضرب در ۹/۵ و جمع با ۳۲ الزامی است.",
                "تبدیل سانتی‌گراد به فارنهایت", r
            )
        },
        // 22. Temperature °F -> °C
        QuestionTemplate("unit_t22", MODULE_KEY, "temp_f_c", DifficultyLevel.MEDIUM) { r ->
            val cList = listOf(0, 10, 20, 25, 30, 40, 50, 100)
            val c = cList[r.nextInt(cList.size)]
            val f = (c * 9) / 5 + 32
            q(
                "unit_t22", "temp_f_c", DifficultyLevel.MEDIUM, "f_to_c:$f",
                "دمای $f °F معادل چند درجه سلسیوس (°C) است؟",
                "°C = ($f − 32) × 5/9",
                "$c °C",
                listOf("${f - 32} °C", "${(f * 5) / 9} °C", "${c + 10} °C", "${maxOf(1, c - 5)} °C"),
                listOf("ابتدا 32 کم می‌کنیم: $f − 32 = ${f - 32}.", "سپس در 5/9 ضرب می‌کنیم ⇒ $c °C."),
                "ابتدا ۳۲ را کم کرده و سپس حاصل را در ۵/۹ ضرب کنید.",
                "تبدیل فارنهایت به سانتی‌گراد", r
            )
        },
        // 23. Temperature °C <-> K + Temperature change ΔT distinction!
        QuestionTemplate("unit_t23", MODULE_KEY, "temp_c_k_delta", DifficultyLevel.MEDIUM) { r ->
            val askDelta = r.nextBoolean()
            if (askDelta) {
                val deltaC = r.nextInt(4, 26)
                q(
                    "unit_t23", "temp_c_k_delta", DifficultyLevel.MEDIUM, "delta_t:$deltaC",
                    "اگر دمای اتاق به اندازه $deltaC °C افزایش یابد، تغییر دمای آن (ΔT) بر حسب کلوین (K) چقدر است؟",
                    "ΔT(K) = ΔT(°C)",
                    "$deltaC K",
                    listOf("${fmt(deltaC + 273.15)} K", "${deltaC * 2} K", "${fmt(deltaC - 273.15)} K"),
                    listOf("گام هر درجه کلوین دقیقاً برابر گام هر درجه سلسیوس است؛ بنابراین برای تغییر دما (ΔT)، عدد 273.15 اضافه نمی‌شود!"),
                    "برای «نقطه دمایی» +273.15 می‌کنیم، اما برای «اختلاف دما ΔT» مقدار سلسیوس و کلوین برابر است.",
                    "تفاوت نقطه دمایی و اختلاف دما", r
                )
            } else {
                val c = r.nextInt(10, 80)
                val k = BigDecimal(c).add(BigDecimal("273.15"))
                q(
                    "unit_t23", "temp_c_k_delta", DifficultyLevel.MEDIUM, "c_to_k:$c",
                    "دمای $c °C برابر چند کلوین (K) است؟",
                    "K = $c + 273.15",
                    "${MeasurementConverterEngine.formatClean(k, 2)} K",
                    listOf(
                        "$c K",
                        "${MeasurementConverterEngine.formatClean(BigDecimal(c).subtract(BigDecimal("273.15")), 2)} K",
                        "${c + 100} K",
                        "${c + 32} K"
                    ),
                    listOf("دمای کلوین برابر دمای سلسیوس به‌علاوه 273.15 است."),
                    "0 °C دقیقاً برابر 273.15 K است.",
                    "تبدیل سانتی‌گراد به کلوین", r
                )
            }
        },
        // 24. Speed km/h -> m/s (÷ 3.6)
        QuestionTemplate("unit_t24", MODULE_KEY, "speed_kmh_ms", DifficultyLevel.MEDIUM) { r ->
            val ms = r.nextInt(4, 36)
            val kmh = fmt(ms * 3.6)
            q(
                "unit_t24", "speed_kmh_ms", DifficultyLevel.MEDIUM, "kmh_ms:$ms",
                "خودرویی با سرعت ثابت $kmh کیلومتر بر ساعت حرکت می‌کند. سرعت آن چند متر بر ثانیه (m/s) است؟",
                "$kmh ÷ 3.6",
                "$ms m/s",
                listOf("${fmt(ms * 3.6 * 3.6)} m/s", "${ms * 10} m/s", "${fmt(ms * 0.6)} m/s", "${ms + 5} m/s"),
                listOf("برای تبدیل km/h به m/s بر 3.6 تقسیم می‌کنیم: $kmh ÷ 3.6 = $ms m/s."),
                "قانون سریع سرعت: از km/h به m/s ÷ 3.6 و برعکس × 3.6.",
                "تبدیل سرعت به متر بر ثانیه", r
            )
        },
        // 25. Speed m/s -> km/h (× 3.6)
        QuestionTemplate("unit_t25", MODULE_KEY, "speed_ms_kmh", DifficultyLevel.MEDIUM) { r ->
            val ms = r.nextInt(3, 28) * 5 / 5
            val kmh = fmt(ms * 3.6)
            q(
                "unit_t25", "speed_ms_kmh", DifficultyLevel.MEDIUM, "ms_kmh:$ms",
                "سرعت یک دونده $ms متر بر ثانیه (m/s) است. این سرعت برابر چند کیلومتر بر ساعت (km/h) است؟",
                "$ms × 3.6",
                "$kmh km/h",
                listOf("${fmt(ms / 3.6)} km/h", "${ms * 60} km/h", "${ms * 10} km/h", "${fmt(ms * 3.6 + 10)} km/h"),
                listOf("$ms × 3600 ÷ 1000 = $ms × 3.6 = $kmh km/h."),
                "هر m/s دقیقاً برابر 3.6 km/h است.",
                "تبدیل متر بر ثانیه به کیلومتر بر ساعت", r
            )
        },
        // 26. Supplementary Density: g/cm³ <-> kg/m³
        QuestionTemplate("unit_t26", MODULE_KEY, "density_conv", DifficultyLevel.HARD) { r ->
            val gCm3 = r.nextInt(4, 24) * 0.5
            val kgM3 = (gCm3 * 1000).toInt()
            q(
                "unit_t26", "density_conv", DifficultyLevel.HARD, "dens:${fmt(gCm3)}",
                "(بخش تکمیلی) چگالی ماده‌ای ${fmt(gCm3)} گرم بر سانتی‌متر مکعب (g/cm³) است. چگالی آن بر حسب kg/m³ چقدر است؟",
                "${fmt(gCm3)} × 1000",
                "$kgM3 kg/m³",
                listOf("${fmt(gCm3 / 1000.0)} kg/m³", "${(gCm3 * 100).toInt()} kg/m³", "${kgM3 * 1000} kg/m³", "${(gCm3 * 10).toInt()} kg/m³"),
                listOf("۱ گرم بر سانتی‌متر مکعب = ۱۰۰۰ کیلوگرم بر متر مکعب (مانند چگالی آب: 1 g/cm³ = 1000 kg/m³)."),
                "چون 1 g = 10⁻³ kg و 1 cm³ = 10⁻⁶ m³ است، نسبت 10⁻³/10⁻⁶ برابر ۱۰۰۰ می‌شود.",
                "تبدیل یکاهای چگالی (تکمیلی)", r
            )
        },
        // 27. Multi-step word problem: pouring water from liters into mL glasses
        QuestionTemplate("unit_t27", MODULE_KEY, "word_capacity_division", DifficultyLevel.MEDIUM) { r ->
            val liters = r.nextInt(2, 8)
            val glassMl = listOf(200, 250, 500)[r.nextInt(3)]
            val count = (liters * 1000) / glassMl
            q(
                "unit_t27", "word_capacity_division", DifficultyLevel.MEDIUM, "pour:$liters,$glassMl",
                "یک پارچ حاوی $liters لیتر آب است. با آن چند لیوان $glassMl میلی‌لیتری را می‌توان کاملاً پر کرد؟",
                "($liters × 1000) ÷ $glassMl",
                "$count لیوان",
                listOf("${count / 2} لیوان", "${count * 2} لیوان", "${liters * glassMl / 100} لیوان", "${count + 4} لیوان"),
                listOf("ابتدا هم‌واحد می‌کنیم: $liters لیتر = ${liters * 1000} mL.", "تعداد لیوان = ${liters * 1000} ÷ $glassMl = $count لیوان."),
                "پیش از تقسیم دو مقدار، حتماً یکای آن‌ها را یکسان کنید.",
                "مسئله کاربردی تبدیل گنجایش", r
            )
        },
        // 28. Incompatible unit conversion guard concept
        QuestionTemplate("unit_t28", MODULE_KEY, "incompatible_guard", DifficultyLevel.EASY) { r ->
            val pairs = listOf(
                "متر (طول)" to "کیلوگرم (جرم)",
                "ساعت (زمان)" to "سانتی‌متر مربع (مساحت)",
                "لیتر (حجم)" to "درجه سلسیوس (دما)",
                "متر بر ثانیه (سرعت)" to "درجه زاویه"
            )
            val (a, b) = pairs[r.nextInt(pairs.size)]
            q(
                "unit_t28", "incompatible_guard", DifficultyLevel.EASY, "incompat:$a|$b",
                "آیا تبدیل مستقیم عدد یکای «$a» به «$b» از نظر علمی امکان‌پذیر است؟",
                null,
                "خیر، این دو از دو کمیت متفاوت هستند و یکای هم‌جنس ندارند",
                listOf(
                    "بله، با ضرب در 1000 تبدیل می‌شوند",
                    "بله، اگر هر دو را در π ضرب کنیم",
                    "بله، با تقسیم بر 60 به دست می‌آید"
                ),
                listOf("تبدیل یکا فقط زمانی ممکن است که هر دو یکا از یک جنس فیزیکی (طول به طول، مساحت به مساحت، ...) باشند."),
                "تبدیل کمیت‌های ناهم‌جنس (مثل طول به جرم) بی‌معنی است.",
                "تشخیص هم‌جنس بودن یکاها", r
            )
        },
        // 29. Comparing mixed units (smallest to largest)
        QuestionTemplate("unit_t29", MODULE_KEY, "compare_mixed_units", DifficultyLevel.MEDIUM) { r ->
            val baseMm = r.nextInt(2, 9) * 100 // e.g. 200..800 mm
            val cmSmaller = baseMm / 10 - 5     // strictly smaller
            val mLarger = fmt((baseMm + 300) / 1000.0) // strictly larger
            val smallestStr = "$cmSmaller cm"
            val middleStr = "$baseMm mm"
            val largestStr = "$mLarger m"
            q(
                "unit_t29", "compare_mixed_units", DifficultyLevel.MEDIUM, "cmp_u:$baseMm",
                "کدام اندازه از بقیه بزرگ‌تر است؟ ($smallestStr ، $middleStr ، $largestStr)",
                null,
                largestStr,
                listOf(smallestStr, middleStr, "همه مساوی‌اند"),
                listOf("همه را به میلی‌متر می‌بریم: $smallestStr = ${cmSmaller * 10} mm، $middleStr، $largestStr = ${baseMm + 300} mm."),
                "برای مقایسه یکاهای مختلف، ابتدا همه را به یک یکای مشترک تبدیل کنید.",
                "مقایسه یکاهای مختلف", r
            )
        },
        // 30. Combined length sum in mixed units -> answer in cm or m
        QuestionTemplate("unit_t30", MODULE_KEY, "mixed_unit_sum", DifficultyLevel.MEDIUM) { r ->
            val mPart = r.nextInt(1, 6)
            val cmPart = r.nextInt(2, 9) * 10
            val mmPart = r.nextInt(1, 9) * 10
            val totalCm = mPart * 100 + cmPart + (mmPart / 10)
            q(
                "unit_t30", "mixed_unit_sum", DifficultyLevel.MEDIUM, "mixsum:$mPart,$cmPart,$mmPart",
                "مجموع $mPart متر + $cmPart سانتی‌متر + $mmPart میلی‌متر برابر چند سانتی‌متر است؟",
                "($mPart × 100) + $cmPart + ($mmPart ÷ 10)",
                "$totalCm cm",
                listOf(
                    "${mPart + cmPart + mmPart} cm",
                    "${mPart * 100 + cmPart + mmPart} cm",
                    "${totalCm + 100} cm",
                    "${mPart * 10 + cmPart + mmPart / 10} cm"
                ),
                listOf("$mPart m = ${mPart * 100} cm و $mmPart mm = ${mmPart / 10} cm.", "جمع = ${mPart * 100} + $cmPart + ${mmPart / 10} = $totalCm cm."),
                "پیش از جمع یا تفریق، تمام جمله‌ها را به یک یکای مشترک تبدیل کنید.",
                "جمع و تفریق با یکاهای مرکب", r
            )
        }
    )
}
