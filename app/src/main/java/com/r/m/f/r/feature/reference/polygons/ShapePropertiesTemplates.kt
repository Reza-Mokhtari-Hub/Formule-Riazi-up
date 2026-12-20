package com.r.m.f.r.feature.reference.polygons

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import java.util.UUID
import kotlin.random.Random

/**
 * 30 diverse parametric templates for LEVEL_11 (moduleKey = "level11_properties").
 * Covers polygon angles & diagonals, reverse sides from angle sum, regular vs irregular,
 * convex vs concave, inclusive quadrilateral hierarchy, 3D vertices/edges/faces,
 * Euler's relation V - E + F = 2, nets, cross-sections, and shape comparisons.
 */
object ShapePropertiesTemplates {

    const val MODULE_KEY = "level11_properties"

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

    val templates: List<QuestionTemplate> = listOf(
        // 1. Sum of interior angles of n-gon
        QuestionTemplate("prop_t01", MODULE_KEY, "interior_sum", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(5, 16)
            val sum = (n - 2) * 180
            q(
                "prop_t01", "interior_sum", DifficultyLevel.EASY, "int_sum:$n",
                "مجموع زوایای داخلی یک $n‌ضلعی محدب چند درجه است؟",
                "($n − 2) × 180°",
                "$sum°",
                listOf("${n * 180}°", "${(n - 1) * 180}°", "360°", "${sum + 90}°"),
                listOf("از هر رأس $n - 2 = ${n - 2} مثلث تشکیل می‌شود.", "${n - 2} × 180° = $sum°"),
                "مجموع زوایای داخلی هر nضلعی برابر (n − 2) × 180° است.",
                "مجموع زوایای داخلی چندضلعی", r
            )
        },
        // 2. Reverse: find number of sides from sum of interior angles
        QuestionTemplate("prop_t02", MODULE_KEY, "sides_from_sum", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(4, 15)
            val sum = (n - 2) * 180
            q(
                "prop_t02", "sides_from_sum", DifficultyLevel.MEDIUM, "rev_sum:$sum",
                "مجموع زوایای داخلی یک چندضلعی محدب $sum° است. این چندضلعی چند ضلع دارد؟",
                "(n − 2) × 180° = $sum°",
                "$n ضلع",
                listOf("${n - 2} ضلع", "${n + 2} ضلع", "${n - 1} ضلع", "${sum / 90} ضلع"),
                listOf("ابتدا تقسیم بر ۱۸۰ می‌کنیم: $sum ÷ 180 = ${n - 2}.", "سپس ۲ اضافه می‌کنیم: ${n - 2} + 2 = $n ضلع."),
                "تعداد اضلاع برابر (مجموع زوایای داخلی ÷ 180) + 2 است.",
                "یافتن تعداد اضلاع از مجموع زوایا", r
            )
        },
        // 3. Regular polygon each interior angle
        QuestionTemplate("prop_t03", MODULE_KEY, "each_interior", DifficultyLevel.MEDIUM) { r ->
            val validN = listOf(5, 6, 8, 9, 10, 12, 15, 18, 20)
            val n = validN[r.nextInt(validN.size)]
            val each = ((n - 2) * 180) / n
            q(
                "prop_t03", "each_interior", DifficultyLevel.MEDIUM, "each_int:$n",
                "اندازه هر زاویه داخلی در یک $n‌ضلعی منتظم چند درجه است؟",
                "((($n − 2) × 180°) ÷ $n)",
                "$each°",
                listOf("${360 / n}°", "${180 - each / 2}°", "${each + 10}°", "${each - 12}°"),
                listOf("مجموع زوایای داخلی = ${(n - 2) * 180}°.", "تقسیم بر $n می‌شود $each°."),
                "در چندضلعی منتظم همه $n زاویه داخلی برابرند.",
                "زاویه داخلی چندضلعی منتظم", r
            )
        },
        // 4. Regular polygon each exterior angle -> reverse find n
        QuestionTemplate("prop_t04", MODULE_KEY, "sides_from_ext", DifficultyLevel.MEDIUM) { r ->
            val validN = listOf(5, 6, 8, 9, 10, 12, 15, 18, 20, 24)
            val n = validN[r.nextInt(validN.size)]
            val ext = 360 / n
            q(
                "prop_t04", "sides_from_ext", DifficultyLevel.MEDIUM, "ext_rev:$ext",
                "اندازه هر زاویه خارجی یک چندضلعی منتظم $ext° است. این چندضلعی چند ضلع دارد؟",
                "n = 360° ÷ $ext°",
                "$n ضلع",
                listOf("${180 / ext} ضلع", "${n + 2} ضلع", "${maxOf(3, n - 2)} ضلع", "${n * 2} ضلع"),
                listOf("مجموع زوایای خارجی همیشه 360° است.", "n = 360 ÷ $ext = $n ضلع"),
                "در چندضلعی منتظم، تعداد اضلاع همیشه برابر 360° تقسیم بر یک زاویه خارجی است.",
                "زاویه خارجی و تعداد اضلاع", r
            )
        },
        // 5. Diagonals from ONE vertex (n - 3)
        QuestionTemplate("prop_t05", MODULE_KEY, "diag_one_vertex", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(5, 18)
            val d1 = n - 3
            q(
                "prop_t05", "diag_one_vertex", DifficultyLevel.EASY, "d1:$n",
                "از یک رأس یک $n‌ضلعی چند قطر می‌توان رسم کرد؟",
                "d₁ = $n − 3",
                "$d1 قطر",
                listOf("${n - 2} قطر", "${n * (n - 3) / 2} قطر", "${n - 1} قطر", "$n قطر"),
                listOf("قطر به خود رأس و دو رأس مجاور وصل نمی‌شود (۳ رأس کنار گذاشته می‌شوند).", "پس تعداد قطرها از یک رأس = $n − 3 = $d1."),
                "از هر رأس فقط به (n − 3) رأس غیرمجاور می‌توان قطر کشید.",
                "قطرهای رسم‌شده از یک رأس", r
            )
        },
        // 6. Total diagonals of n-gon: n(n-3)/2
        QuestionTemplate("prop_t06", MODULE_KEY, "total_diagonals", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(4, 14)
            val total = (n * (n - 3)) / 2
            q(
                "prop_t06", "total_diagonals", DifficultyLevel.MEDIUM, "dtot:$n",
                "تعداد کل قطرهای یک $n‌ضلعی چند عدد است؟",
                "D = $n($n − 3) ÷ 2",
                "$total قطر",
                listOf("${n * (n - 3)} قطر", "${n - 3} قطر", "${total + n} قطر", "${(n * (n - 1)) / 2} قطر"),
                listOf("از هر رأس $n - 3 = ${n - 3} قطر رسم می‌شود.", "چون هر قطر دو بار شمرده شده، بر ۲ تقسیم می‌کنیم: ($n × ${n - 3}) ÷ 2 = $total."),
                "فرمول کل قطرهای nضلعی: n(n − 3) ÷ 2.",
                "تعداد کل قطرهای چندضلعی", r
            )
        },
        // 7. Reverse: total diagonals -> polygon sides
        QuestionTemplate("prop_t07", MODULE_KEY, "sides_from_diagonals", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(5, 11)
            val total = (n * (n - 3)) / 2
            q(
                "prop_t07", "sides_from_diagonals", DifficultyLevel.HARD, "rev_diag:$total",
                "کدام چندضلعی دقیقاً دارای $total قطر است؟",
                "n(n − 3) ÷ 2 = $total",
                "$n‌ضلعی",
                listOf("${n - 1}‌ضلعی", "${n + 1}‌ضلعی", "${n + 2}‌ضلعی", "${maxOf(3, n - 2)}‌ضلعی"),
                listOf("n(n − 3) = ${2 * total}.", "برای n = $n داریم: $n × ${n - 3} = ${n * (n - 3)} ⇒ $total قطر."),
                "با آزمایش فرمول n(n−3)/2 می‌توانیم تعداد اضلاع را دقیق پیدا کنیم.",
                "یافتن چندضلعی از تعداد قطرها", r
            )
        },
        // 8. Interior + exterior at one vertex = 180
        QuestionTemplate("prop_t08", MODULE_KEY, "int_ext_pair", DifficultyLevel.EASY) { r ->
            val ext = listOf(18, 20, 24, 30, 36, 40, 45, 60, 72)[r.nextInt(9)]
            val interior = 180 - ext
            q(
                "prop_t08", "int_ext_pair", DifficultyLevel.EASY, "ie_pair:$ext",
                "در یک چندضلعی منتظم، هر زاویه داخلی $interior° است. زاویه خارجی نظیر آن چند درجه است؟",
                "زاویه خارجی = 180° − $interior°",
                "$ext°",
                listOf("${360 - interior}°", "${interior / 2}°", "${90 - ext}°", "${ext + 15}°"),
                listOf("در هر رأس زاویه داخلی و خارجی مکمل یکدیگرند: $interior° + $ext° = 180°."),
                "زاویه داخلی و خارجی هم‌رأس همیشه روی یک خط راست قرار دارند و مجموعشان 180° است.",
                "رابطه زاویه داخلی و خارجی", r
            )
        },
        // 9. Sum of interior + exterior (original LEVEL_11 emphasis!)
        QuestionTemplate("prop_t09", MODULE_KEY, "sum_int_plus_ext", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(4, 13)
            val sumInt = (n - 2) * 180
            val total = sumInt + 360 // equals n * 180
            q(
                "prop_t09", "sum_int_plus_ext", DifficultyLevel.EASY, "tot_ie:$n",
                "مجموع کل زوایای داخلی و خارجی یک $n‌ضلعی محدب برابر چند درجه است؟",
                "($n − 2) × 180° + 360°",
                "$total°",
                listOf("$sumInt°", "360°", "${total - 180}°", "${total + 180}°"),
                listOf("مجموع داخلی = $sumInt° و مجموع خارجی = 360°.", "جمع کل = $sumInt° + 360° = $total° (یعنی $n × 180°)."),
                "در هر رأس یک جفت مکمل 180° داریم، پس مجموع کل nضلعی دقیقاً n × 180° است.",
                "مجموع کل زوایای داخلی و خارجی", r
            )
        },
        // 10. Regular polygon definition trap (Rhombus is NOT regular!)
        QuestionTemplate("prop_t10", MODULE_KEY, "regular_definition", DifficultyLevel.MEDIUM) { r ->
            val scenarios = listOf(
                Triple("چهار ضلع برابر دارد اما زاویه‌هایش 60° و 120° هستند (لوزی).", "نامنتظم", "چون زاویه‌های داخلی با هم برابر نیستند."),
                Triple("چهار زاویه 90° دارد اما ضلع‌هایش 4 و 7 سانتی‌متر هستند (مستطیل).", "نامنتظم", "چون همه ضلع‌ها هم‌اندازه نیستند."),
                Triple("شش ضلع 5 سانتی‌متری و شش زاویه 120° دارد.", "منتظم", "چون هم همه ضلع‌ها برابرند و هم همه زاویه‌ها برابرند."),
                Triple("سه ضلع 6 سانتی‌متری و سه زاویه 60° دارد.", "منتظم", "مثلث متساوی‌الاضلاع همیشه منتظم است.")
            )
            val idx = r.nextInt(scenarios.size)
            val (desc, ans, reason) = scenarios[idx]
            q(
                "prop_t10", "regular_definition", DifficultyLevel.MEDIUM, "reg_def:$idx",
                "یک چندضلعی مشخصات زیر را دارد: «$desc» این شکل چگونه است؟",
                null,
                ans,
                listOf(if (ans == "منتظم") "نامنتظم" else "منتظم", "مقعر", "بدون قطر"),
                listOf("شرط منتظم بودن: تساوی هم‌زمان همه ضلع‌ها و همه زاویه‌ها.", reason),
                "چندضلعی منتظم باید هر دو شرطِ برابری تمام ضلع‌ها و برابری تمام زاویه‌ها را داشته باشد.",
                "تشخیص چندضلعی منتظم و نامنتظم", r
            )
        },
        // 11. Convex vs Concave angle threshold (> 180°)
        QuestionTemplate("prop_t11", MODULE_KEY, "convex_concave", DifficultyLevel.EASY) { r ->
            val angle = r.nextInt(19, 27) * 10 // 190..260
            q(
                "prop_t11", "convex_concave", DifficultyLevel.EASY, "conc_ang:$angle",
                "یک پنج‌ضلعی دارای یک زاویه داخلی $angle° است. این پنج‌ضلعی چه نوعی است؟",
                "$angle° > 180°",
                "مقعر (Concave)",
                listOf("محدب (Convex)", "منتظم", "دایره‌ای"),
                listOf("هر زاویه داخلی بزرگ‌تر از 180° باعث فرورفتگی در شکل می‌شود.", "پس این چندضلعی مقعر است و حداقل یک قطرش بیرون می‌افتد."),
                "اگر حتی یک زاویه داخلی بیشتر از 180° باشد، چندضلعی مقعر است.",
                "تشخیص محدب و مقعر", r
            )
        },
        // 12. Quadrilateral inclusive hierarchy: Square is Rectangle & Rhombus!
        QuestionTemplate("prop_t12", MODULE_KEY, "quad_hierarchy", DifficultyLevel.MEDIUM) { r ->
            val cases = listOf(
                Triple("آیا هر مربع یک مستطیل است؟", "بله، چون مربع ۴ زاویه ۹۰ درجه دارد", listOf("خیر، ضلع‌های مستطیل حتماً نابرابرند", "فقط اگر محیطش زوج باشد", "خیر، هیچ مربعی مستطیل نیست")),
                Triple("آیا هر مربع یک لوزی است؟", "بله، چون مربع ۴ ضلع هم‌اندازه دارد", listOf("خیر، قطرهای مربع عمود نیستند", "خیر، لوزی زاویه قائمه ندارد", "فقط در فضای سه‌بعدی")),
                Triple("آیا هر مستطیل یک مربع است؟", "خیر، فقط مستطیل‌هایی که ۴ ضلع برابر دارند مربع‌اند", listOf("بله، همه مستطیل‌ها مربع‌اند", "فقط اگر مساحتشان مربع کامل باشد", "بله، چون هر دو ۴ زاویه ۹۰° دارند")),
                Triple("کدام چندضلعی هم ویژگی‌های مستطیل و هم ویژگی‌های لوزی را یکجا دارد؟", "مربع", listOf("کایت", "ذوزنقه قائم‌الزاویه", "مثلث متساوی‌الساقین"))
            )
            val idx = r.nextInt(cases.size)
            val (prompt, ans, dist) = cases[idx]
            q(
                "prop_t12", "quad_hierarchy", DifficultyLevel.MEDIUM, "qhier:$idx",
                prompt,
                null,
                ans,
                dist,
                listOf("در سلسله‌مراتب هندسه، مربع تلاقی کامل خانواده مستطیل و لوزی است."),
                "تعریف‌های هندسی فراگیر هستند: داشتن ۴ زاویه 90° یعنی مستطیل و داشتن ۴ ضلع برابر یعنی لوزی؛ مربع هر دو را دارد.",
                "سلسله‌مراتب فراگیر چهارضلعی‌ها", r
            )
        },
        // 13. Symmetry axes of shapes
        QuestionTemplate("prop_t13", MODULE_KEY, "symmetry_axes", DifficultyLevel.EASY) { r ->
            val shapes = listOf(
                "مربع" to "4",
                "مستطیل غیرمربع" to "2",
                "لوزی غیرمربع" to "2",
                "مثلث متساوی‌الاضلاع" to "3",
                "پنج‌ضلعی منتظم" to "5",
                "شش‌ضلعی منتظم" to "6",
                "متوازی‌الاضلاع کلی" to "0",
                "کایت غیرلوزی" to "1"
            )
            val (name, axes) = shapes[r.nextInt(shapes.size)]
            q(
                "prop_t13", "symmetry_axes", DifficultyLevel.EASY, "sym:$name",
                "شکل «$name» چند محور تقارن دارد؟",
                null,
                "$axes محور",
                listOf("0 محور", "1 محور", "2 محور", "3 محور", "4 محور", "5 محور", "6 محور").filter { it != "$axes محور" }.take(3),
                listOf("خط تقارن شکل را به دو نیمه کاملاً منطبق تقسیم می‌کند.", "تعداد محورهای تقارن $name برابر $axes است."),
                "تعداد محورهای تقارن یک nضلعی منتظم دقیقاً برابر n است، ولی متوازی‌الاضلاع کلی محور تقارن ندارد.",
                "محورهای تقارن شکل‌ها", r
            )
        },
        // 14. Missing 4th angle in a quadrilateral
        QuestionTemplate("prop_t14", MODULE_KEY, "quad_missing_angle", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(70, 111)
            val a2 = r.nextInt(70, 111)
            val a3 = r.nextInt(65, 101)
            val a4 = 360 - (a1 + a2 + a3)
            q(
                "prop_t14", "quad_missing_angle", DifficultyLevel.EASY, "qmiss:${listOf(a1, a2, a3).sorted()}",
                "سه زاویه داخلی یک چهارضلعی برابر $a1° و $a2° و $a3° هستند. زاویه چهارم چند درجه است؟",
                "360° − ($a1° + $a2° + $a3°)",
                "$a4°",
                listOf("${180 - (a1 + a2 - a3).coerceAtMost(170)}°", "${a4 + 10}°", "${maxOf(5, a4 - 15)}°", "${a1 + a2 + a3}°"),
                listOf("مجموع سه زاویه: ${a1 + a2 + a3}°.", "چهارمین زاویه = 360° − ${a1 + a2 + a3}° = $a4°"),
                "مجموع زوایای داخلی هر چهارضلعی دقیقاً 360° است.",
                "محاسبه زاویه مجهول چهارضلعی", r
            )
        },
        // 15. Adjacent angles in a parallelogram sum to 180°
        QuestionTemplate("prop_t15", MODULE_KEY, "para_adjacent_angle", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(38, 86)
            val b = 180 - a
            q(
                "prop_t15", "para_adjacent_angle", DifficultyLevel.MEDIUM, "para_ang:$a",
                "اگر یکی از زاویه‌های یک متوازی‌الاضلاع $a° باشد، زاویه مجاور آن چند درجه است؟",
                "180° − $a°",
                "$b°",
                listOf("$a°", "${90 - a}°", "${360 - a}°", "${b - 10}°"),
                listOf("دو زاویه مجاور در متوازی‌الاضلاع مکمل یکدیگرند.", "180° − $a° = $b°"),
                "در متوازی‌الاضلاع زاویه‌های روبه‌رو برابر و زاویه‌های مجاور مکمل (جمعشان 180°) هستند.",
                "زوایای متوازی‌الاضلاع", r
            )
        },
        // 16. Diagonals perpendicularity identification
        QuestionTemplate("prop_t16", MODULE_KEY, "perp_diagonals", DifficultyLevel.MEDIUM) { r ->
            val variant = r.nextInt(3)
            when (variant) {
                0 -> q(
                    "prop_t16", "perp_diagonals", DifficultyLevel.MEDIUM, "perp:yes",
                    "در کدام دسته از چهارضلعی‌ها قطرها همیشه بر هم عمودند؟",
                    null,
                    "لوزی، مربع و کایت",
                    listOf("مستطیل و متوازی‌الاضلاع", "فقط مستطیل و ذوزنقه", "همه چهارضلعی‌ها"),
                    listOf("مربع، لوزی و کایت همواره قطرهای عمود بر هم دارند.", "قطرهای مستطیلِ غیرمربع بر هم عمود نیستند!"),
                    "عمود بودن قطرها ویژگی کلیدی لوزی، مربع و کایت است.",
                    "خواص قطر چهارضلعی‌ها", r
                )
                1 -> q(
                    "prop_t16", "perp_diagonals", DifficultyLevel.MEDIUM, "equal_diag",
                    "در کدام چهارضلعی‌ها قطرها همیشه هم‌اندازه (مساوی) هستند؟",
                    null,
                    "مستطیل، مربع و ذوزنقه متساوی‌الساقین",
                    listOf("لوزی و متوازی‌الاضلاع", "فقط لوزی و کایت", "ذوزنقه قائم‌الزاویه"),
                    listOf("در مستطیل، مربع و ذوزنقه متساوی‌الساقین دو قطر مساوی‌اند."),
                    "قطرهای لوزی (غیرمربع) نابرابرند (یک قطر بزرگ و یک قطر کوچک).",
                    "برابری قطر چهارضلعی‌ها", r
                )
                else -> q(
                    "prop_t16", "perp_diagonals", DifficultyLevel.MEDIUM, "bisect_diag",
                    "در کدام یک، قطرها همیشه یکدیگر را نصف می‌کنند؟",
                    null,
                    "متوازی‌الاضلاع (و مستطیل، لوزی، مربع)",
                    listOf("کایتِ غیرلوزی", "ذوزنقهِ غیرمتوازی‌الاضلاع", "فقط ذوزنقه قائم‌الزاویه"),
                    listOf("تنصیف متقابل دو قطر خاصیت تعریف‌کننده متوازی‌الاضلاع و زیرمجموعه‌هایش است."),
                    "در کایت غیرلوزی فقط یک قطر، قطر دیگر را نصف می‌کند.",
                    "تنصیف قطرها", r
                )
            }
        },
        // 17. Prism Faces = n + 2
        QuestionTemplate("prop_t17", MODULE_KEY, "prism_faces", DifficultyLevel.EASY) { r ->
            val n = listOf(3, 4, 5, 6, 7, 8, 10)[r.nextInt(7)]
            val faces = n + 2
            q(
                "prop_t17", "prism_faces", DifficultyLevel.EASY, "pf:$n",
                "یک منشور با قاعده $n‌ضلعی در مجموع چند وجه (Face) دارد؟",
                "F = $n + 2",
                "$faces وجه",
                listOf("$n وجه", "${2 * n} وجه", "${3 * n} وجه", "${n + 1} وجه"),
                listOf("۲ قاعده در بالا و پایین + $n وجه مستطیلی در اطراف = $faces وجه."),
                "منشور nضلعی همیشه (n + 2) وجه دارد.",
                "تعداد وجه‌های منشور", r
            )
        },
        // 18. Prism Edges = 3n & Vertices = 2n
        QuestionTemplate("prop_t18", MODULE_KEY, "prism_edges_vertices", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(3, 4, 5, 6, 8, 10)[r.nextInt(6)]
            val askEdges = r.nextBoolean()
            if (askEdges) {
                val e = 3 * n
                q(
                    "prop_t18", "prism_edges_vertices", DifficultyLevel.MEDIUM, "pe:$n",
                    "یک منشور با قاعده $n‌ضلعی چند یال (Edge) دارد؟",
                    "E = 3 × $n",
                    "$e یال",
                    listOf("${2 * n} یال", "${n + 2} یال", "${3 * n - 2} یال", "${4 * n} یال"),
                    listOf("$n یال در قاعده پایین + $n یال در قاعده بالا + $n یال عمودی جانبی = $e یال."),
                    "تعداد یال‌های منشور nضلعی همیشه 3n است.",
                    "تعداد یال‌های منشور", r
                )
            } else {
                val v = 2 * n
                q(
                    "prop_t18", "prism_edges_vertices", DifficultyLevel.MEDIUM, "pv:$n",
                    "یک منشور با قاعده $n‌ضلعی چند رأس (Vertex) دارد؟",
                    "V = 2 × $n",
                    "$v رأس",
                    listOf("${3 * n} رأس", "$n رأس", "${n + 2} رأس", "${2 * n + 1} رأس"),
                    listOf("$n رأس در قاعده بالا + $n رأس در قاعده پایین = $v رأس."),
                    "تعداد رأس‌های منشور nضلعی برابر 2n است.",
                    "تعداد رأس‌های منشور", r
                )
            }
        },
        // 19. Pyramid Faces = n+1, Edges = 2n, Vertices = n+1
        QuestionTemplate("prop_t19", MODULE_KEY, "pyramid_counts", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(3, 4, 5, 6, 7, 8)[r.nextInt(6)]
            val mode = r.nextInt(3)
            when (mode) {
                0 -> q(
                    "prop_t19", "pyramid_counts", DifficultyLevel.MEDIUM, "pyrf:$n",
                    "یک هرم با قاعده $n‌ضلعی در کل چند وجه دارد؟",
                    "F = $n + 1",
                    "${n + 1} وجه",
                    listOf("$n وجه", "${n + 2} وجه", "${2 * n} وجه", "${3 * n} وجه"),
                    listOf("۱ قاعده + $n مثلث جانبی = ${n + 1} وجه."),
                    "هرم nضلعی دارای n + 1 وجه است.",
                    "تعداد وجه‌های هرم", r
                )
                1 -> q(
                    "prop_t19", "pyramid_counts", DifficultyLevel.MEDIUM, "pyre:$n",
                    "یک هرم با قاعده $n‌ضلعی چند یال دارد؟",
                    "E = 2 × $n",
                    "${2 * n} یال",
                    listOf("${3 * n} یال", "${n + 1} یال", "$n یال", "${2 * n + 1} یال"),
                    listOf("$n یال در قاعده + $n یال متصل به رأس بالایی = ${2 * n} یال."),
                    "تعداد یال‌های هرم nضلعی برابر 2n است.",
                    "تعداد یال‌های هرم", r
                )
                else -> q(
                    "prop_t19", "pyramid_counts", DifficultyLevel.MEDIUM, "pyrv:$n",
                    "یک هرم با قاعده $n‌ضلعی چند رأس دارد؟",
                    "V = $n + 1",
                    "${n + 1} رأس",
                    listOf("${2 * n} رأس", "$n رأس", "${n + 2} رأس", "${2 * n + 2} رأس"),
                    listOf("$n رأس در قاعده + ۱ رأس بالایی هرم = ${n + 1} رأس."),
                    "تعداد رأس‌ها و وجه‌های هر هرم با هم برابر و مساوی n + 1 است.",
                    "تعداد رأس‌های هرم", r
                )
            }
        },
        // 20. Reverse: Identify solid from F, E, V counts
        QuestionTemplate("prop_t20", MODULE_KEY, "identify_solid_fev", DifficultyLevel.HARD) { r ->
            val items = listOf(
                Triple("5 وجه، 9 یال و 6 رأس", "منشور مثلثی", listOf("هرم مربع‌القاعده", "مکعب", "هرم مثلث‌القاعده")),
                Triple("5 وجه، 8 یال و 5 رأس", "هرم مربع‌القاعده", listOf("منشور مثلثی", "مکعب‌مستطیل", "منشور پنج‌ضلعی")),
                Triple("7 وجه، 15 یال و 10 رأس", "منشور پنج‌ضلعی", listOf("هرم پنج‌ضلعی", "منشور شش‌ضلعی", "هرم شش‌ضلعی")),
                Triple("4 وجه، 6 یال و 4 رأس", "هرم مثلث‌القاعده (چهاروجهی)", listOf("منشور مثلثی", "هرم مربع‌القاعده", "مکعب"))
            )
            val idx = r.nextInt(items.size)
            val (clue, ans, dist) = items[idx]
            q(
                "prop_t20", "identify_solid_fev", DifficultyLevel.HARD, "id_fev:$idx",
                "کدام جسم هندسی دقیقاً دارای «$clue» است؟",
                null,
                ans,
                dist,
                listOf("برای منشور: F=n+2, E=3n, V=2n و برای هرم: F=n+1, E=2n, V=n+1."),
                "با بررسی عدد وجه و رأس به‌راحتی نوع منشور یا هرم تشخیص داده می‌شود.",
                "تشخیص جسم از روی وجه، یال و رأس", r
            )
        },
        // 21. Euler's formula V - E + F = 2 (optional / enrichment)
        QuestionTemplate("prop_t21", MODULE_KEY, "euler_formula", DifficultyLevel.HARD) { r ->
            val cases = listOf(
                Triple(8, 12, 6),   // cube / cuboid
                Triple(6, 9, 5),    // tri prism
                Triple(5, 8, 5),    // sq pyramid
                Triple(10, 15, 7),  // pent prism
                Triple(12, 18, 8),  // hex prism
                Triple(12, 30, 20), // icosahedron
                Triple(20, 30, 12)  // dodecahedron
            )
            val (v, e, f) = cases[r.nextInt(cases.size)]
            val askMode = r.nextInt(3)
            when (askMode) {
                0 -> q(
                    "prop_t21", "euler_formula", DifficultyLevel.HARD, "eul_f:$v,$e",
                    "در یک چندوجهی محدب، تعداد رأس‌ها V = $v و تعداد یال‌ها E = $e است. طبق رابطه تکمیلی اویلر (V − E + F = 2)، تعداد وجه‌ها (F) کدام است؟",
                    "$v − $e + F = 2",
                    "$f وجه",
                    listOf("${f + 2} وجه", "${maxOf(3, f - 2)} وجه", "${e - v} وجه", "${v + 2} وجه"),
                    listOf("F = 2 − V + E = 2 − $v + $e = $f."),
                    "برای تمام چندوجهی‌های محدب، رابطه اویلر V − E + F = 2 همیشه برقرار است.",
                    "رابطه اویلر (یافتن F)", r
                )
                1 -> q(
                    "prop_t21", "euler_formula", DifficultyLevel.HARD, "eul_e:$v,$f",
                    "در یک چندوجهی محدب، V = $v رأس و F = $f وجه وجود دارد. طبق رابطه اویلر، تعداد یال‌ها (E) چند است؟",
                    "E = V + F − 2",
                    "$e یال",
                    listOf("${e + 2} یال", "${e - 2} یال", "${v + f} یال", "${f * 2} یال"),
                    listOf("E = $v + $f − 2 = $e."),
                    "تعداد یال‌ها در رابطه اویلر برابر (تعداد رأس‌ها + تعداد وجه‌ها − 2) است.",
                    "رابطه اویلر (یافتن E)", r
                )
                else -> q(
                    "prop_t21", "euler_formula", DifficultyLevel.HARD, "eul_v:$e,$f",
                    "در یک چندوجهی محدب، E = $e یال و F = $f وجه دارد. طبق رابطه اویلر، تعداد رأس‌ها (V) کدام است؟",
                    "V = E − F + 2",
                    "$v رأس",
                    listOf("${v + 2} رأس", "${maxOf(3, v - 2)} رأس", "${e - f} رأس", "${f + 1} رأس"),
                    listOf("V = $e − $f + 2 = $v."),
                    "با داشتن یال‌ها و وجه‌ها: V = E − F + 2.",
                    "رابطه اویلر (یافتن V)", r
                )
            }
        },
        // 22. Curved solids: cylinder vs cone vs sphere properties
        QuestionTemplate("prop_t22", MODULE_KEY, "curved_solids", DifficultyLevel.EASY) { r ->
            val variant = r.nextInt(3)
            when (variant) {
                0 -> q(
                    "prop_t22", "curved_solids", DifficultyLevel.EASY, "cyl_prop",
                    "استوانه چند قاعده تخت دایره‌ای و چند رأس دارد؟",
                    null,
                    "۲ قاعده تخت دایره‌ای و ۰ رأس",
                    listOf("۱ قاعده دایره‌ای و ۱ رأس", "۲ قاعده مربعی و ۸ رأس", "بدون قاعده تخت و ۰ رأس"),
                    listOf("استوانه دو دایره موازی در بالا و پایین دارد و هیچ نقطه تیز (رأس) ندارد."),
                    "استوانه ۲ قاعده تخت و ۱ سطح خمیده بدون رأس دارد.",
                    "ویژگی‌های استوانه", r
                )
                1 -> q(
                    "prop_t22", "curved_solids", DifficultyLevel.EASY, "cone_prop",
                    "مخروط شامل کدام بخش‌ها است؟",
                    null,
                    "۱ قاعده دایره‌ای، ۱ سطح خمیده و ۱ رأس",
                    listOf("۲ قاعده دایره‌ای و ۰ رأس", "۴ وجه مثلثی و ۱ قاعده مربعی", "کاملاً بدون قاعده تخت"),
                    listOf("مخروط یک دایره در کف، یک سطح خمیده و یک قله (رأس) در بالا دارد."),
                    "مخروط ۱ قاعده و ۱ رأس دارد.",
                    "ویژگی‌های مخروط", r
                )
                else -> q(
                    "prop_t22", "curved_solids", DifficultyLevel.EASY, "sph_prop",
                    "در کره، تعداد وجه‌های تخت و تعداد رأس‌ها چندتاست؟",
                    null,
                    "۰ وجه تخت و ۰ رأس",
                    listOf("۱ وجه تخت و ۰ رأس", "۲ وجه تخت و ۱ رأس", "۶ وجه تخت و ۸ رأس"),
                    listOf("تمام سطح کره خمیده است و هیچ صفحه تخت، یال یا رأس ندارد."),
                    "کره نه چندوجهی است و نه رأس و یال دارد.",
                    "ویژگی‌های کره", r
                )
            }
        },
        // 23. 3D Net identification
        QuestionTemplate("prop_t23", MODULE_KEY, "solid_nets", DifficultyLevel.MEDIUM) { r ->
            val nets = listOf(
                Triple("۱ مستطیل و ۲ دایره هم‌اندازه", "استوانه", listOf("مخروط", "منشور مثلثی", "کره")),
                Triple("۱ دایره و ۱ قطاع دایره", "مخروط", listOf("استوانه", "هرم مربع‌القاعده", "نیم‌کره")),
                Triple("۳ مستطیل و ۲ مثلث", "منشور مثلثی", listOf("هرم مثلث‌القاعده", "مکعب‌مستطیل", "استوانه")),
                Triple("۱ مربع و ۴ مثلث", "هرم مربع‌القاعده", listOf("مکعب", "منشور مربع‌القاعده", "هرم مثلث‌القاعده")),
                Triple("۴ مثلث هم‌اندازه (بدون مربع)", "هرم مثلث‌القاعده (چهاروجهی)", listOf("هرم مربع‌القاعده", "منشور مثلثی", "مخروط"))
            )
            val idx = r.nextInt(nets.size)
            val (netDesc, ans, dist) = nets[idx]
            q(
                "prop_t23", "solid_nets", DifficultyLevel.MEDIUM, "net:$idx",
                "اگر «$netDesc» را تا کنیم، کدام جسم سه‌بعدی ساخته می‌شود؟",
                null,
                ans,
                dist,
                listOf("با شمارش قاعده و شکل وجه‌های جانبی در گسترده، جسم به‌سادگی مشخص می‌شود."),
                "گسترده سطح جانبیِ بازشده و قاعده‌های هر جسم، هویت آن جسم را تعیین می‌کند.",
                "تشخیص گسترده اجسام سه‌بعدی", r
            )
        },
        // 24. Cross-section identification
        QuestionTemplate("prop_t24", MODULE_KEY, "cross_sections", DifficultyLevel.MEDIUM) { r ->
            val slices = listOf(
                Triple("یک استوانه را با صفحه‌ای عمود بر قاعده‌اش (طولی) برش می‌دهیم. سطح مقطع کدام است؟", "مستطیل", listOf("دایره", "مثلث", "ذوزنقه")),
                Triple("یک مخروط را با صفحه‌ای موازی با قاعده‌اش برش می‌دهیم. سطح مقطع کدام است؟", "دایره", listOf("مثلث", "مستطیل", "لوزی")),
                Triple("یک هرم مربع‌القاعده را از رأسش و عمود بر قاعده برش می‌دهیم. سطح مقطع کدام است؟", "مثلث", listOf("مربع", "دایره", "پنج‌ضلعی")),
                Triple("یک کره را در هر جهتی با یک صفحه صاف برش بزنیم چه شکلی ظاهر می‌شود؟", "دایره", listOf("مربع", "مثلث", "مستطیل"))
            )
            val idx = r.nextInt(slices.size)
            val (prompt, ans, dist) = slices[idx]
            q(
                "prop_t24", "cross_sections", DifficultyLevel.MEDIUM, "xsec:$idx",
                prompt,
                null,
                ans,
                dist,
                listOf("سطح مقطع شکل دوبعدی محل عبور صفحه از جسم است."),
                "شکل مقطع به زاویه برش و هندسه جسم بستگی دارد.",
                "تشخیص سطح مقطع اجسام سه‌بعدی", r
            )
        },
        // 25. Comparison pair questions (Square vs Rect, Rhombus vs Para, Prism vs Pyramid, etc.)
        QuestionTemplate("prop_t25", MODULE_KEY, "shape_comparison", DifficultyLevel.MEDIUM) { r ->
            val comps = listOf(
                Triple("تفاوت قطعی بین «لوزی» و «متوازی‌الاضلاعِ کلی» کدام است؟", "در لوزی هر ۴ ضلع برابر و قطرها بر هم عمودند", listOf("متوازی‌الاضلاع دو جفت ضلع موازی ندارد", "لوزی همیشه ۴ زاویه ۹۰° دارد", "در متوازی‌الاضلاع قطرها یکدیگر را نصف نمی‌کنند")),
                Triple("تفاوت اصلی «منشور» با «هرم» چیست؟", "منشور ۲ قاعده موازی و وجه جانبی مستطیلی دارد، ولی هرم ۱ قاعده و وجه مثلثی دارد", listOf("هرم دو قاعده دارد و منشور یک قاعده", "وجه‌های جانبی منشور همیشه مثلث هستند", "منشور هیچ یالی ندارد")),
                Triple("تفاوت کلیدی «مربع» و «مستطیلِ غیرمربع» کدام است؟", "قطرهای مربع بر هم عمودند و ۴ ضلعش برابرند", listOf("مستطیل زاویه ۹۰° ندارد", "قطرهای مستطیل برابر نیستند", "مربع فقط ۲ محور تقارن دارد"))
            )
            val idx = r.nextInt(comps.size)
            val (prompt, ans, dist) = comps[idx]
            q(
                "prop_t25", "shape_comparison", DifficultyLevel.MEDIUM, "cmp:$idx",
                prompt,
                null,
                ans,
                dist,
                listOf("هر دو شکل ویژگی‌های مشترک زیادی دارند اما مشخصه متمایزکننده همان ضلع، زاویه یا تعداد قاعده است."),
                "مقایسه دقیق مانع از قاطی کردن فرمول‌ها و خواص می‌شود.",
                "مقایسه دقیق شکل‌ها", r
            )
        },
        // 26. Interactive shape riddle (riddle from properties -> unique shape)
        QuestionTemplate("prop_t26", MODULE_KEY, "shape_riddle", DifficultyLevel.MEDIUM) { r ->
            val riddles = listOf(
                Triple("چهارضلعی‌ام، ۲ جفت ضلع موازی دارم، همه اضلاعم مساوی نیستند و همه زوایایم 90° است.", "مستطیل (غیرمربع)", listOf("مربع", "لوزی", "ذوزنقه")),
                Triple("چهارضلعی‌ام، فقط یک محور تقارن دارم، دو جفت ضلع مجاورم مساوی‌اند و قطرهایم بر هم عمودند.", "کایت (بادبادکی)", listOf("متوازی‌الاضلاع", "مستطیل", "مربع")),
                Triple("چندوجهی‌ام، ۱ قاعده مربعی و ۴ وجه مثلثی دارم و در کل ۸ یال دارم.", "هرم مربع‌القاعده", listOf("منشور مثلثی", "مکعب", "مخروط")),
                Triple("چندضلعی محدب منتظمی هستم که هر زاویه داخلی‌ام دقیقاً 120° است.", "شش‌ضلعی منتظم", listOf("پنج‌ضلعی منتظم", "هشت‌ضلعی منتظم", "مربع"))
            )
            val idx = r.nextInt(riddles.size)
            val (clue, ans, dist) = riddles[idx]
            q(
                "prop_t26", "shape_riddle", DifficultyLevel.MEDIUM, "riddle:$idx",
                "حدس شکل: «$clue» من کدام شکلم؟",
                null,
                ans,
                dist,
                listOf("هر سرنخ دایره گزینه‌ها را محدودتر می‌کند تا یک شکل منحصربه‌فرد باقی بماند."),
                "ترکیب خواص اضلاع، زوایا و تقارن برای شناسایی یکتای شکل.",
                "تشخیص شکل از روی ویژگی‌ها", r
            )
        },
        // 27. Triangle classification by angles/sides
        QuestionTemplate("prop_t27", MODULE_KEY, "triangle_classification", DifficultyLevel.EASY) { r ->
            val sets = listOf(
                Triple(Triple(60, 60, 60), "حاده‌الزاویه و متساوی‌الاضلاع", listOf("قائم‌الزاویه", "منفرجه‌الزاویه", "مختلف‌الاضلاع")),
                Triple(Triple(30, 60, 90), "قائم‌الزاویه و مختلف‌الاضلاع", listOf("متساوی‌الاضلاع", "منفرجه‌الزاویه", "متساوی‌الساقین")),
                Triple(Triple(45, 45, 90), "قائم‌الزاویه و متساوی‌الساقین", listOf("متساوی‌الاضلاع", "منفرجه‌الزاویه", "مختلف‌الاضلاع")),
                Triple(Triple(35, 35, 110), "منفرجه‌الزاویه و متساوی‌الساقین", listOf("حاده‌الزاویه", "قائم‌الزاویه", "متساوی‌الاضلاع"))
            )
            val idx = r.nextInt(sets.size)
            val (angles, ans, dist) = sets[idx]
            q(
                "prop_t27", "triangle_classification", DifficultyLevel.EASY, "tri_cls:$idx",
                "مثلثی با سه زاویه داخلی ${angles.first}° و ${angles.second}° و ${angles.third}° چگونه دسته‌بندی می‌شود؟",
                null,
                ans,
                dist,
                listOf("وجود زاویه 90° ⇒ قائم‌الزاویه؛ بزرگ‌تر از 90° ⇒ منفرجه؛ برابر بودن دو زاویه ⇒ متساوی‌الساقین."),
                "زوایا و اضلاع مثلث مستقیماً با هم در ارتباط‌اند.",
                "دسته‌بندی مثلث‌ها", r
            )
        },
        // 28. Regular polygon angle vs sides quick table lookup (pentagon..decagon)
        QuestionTemplate("prop_t28", MODULE_KEY, "polygon_naming", DifficultyLevel.EASY) { r ->
            val list = ShapePropertiesCatalog.polygonsList.filter { it.sides in 5..12 }
            val entry = list[r.nextInt(list.size)]
            val otherNames = list.filter { it.sides != entry.sides }.shuffled(r).take(3).map { it.nameFa }
            q(
                "prop_t28", "polygon_naming", DifficultyLevel.EASY, "poly_sum_name:${entry.sides}",
                "کدام چندضلعی مجموع زوایای داخلی برابر ${entry.interiorSumDeg}° و تعداد ${entry.diagonalsCount} قطر دارد؟",
                null,
                entry.nameFa,
                otherNames,
                listOf("(${entry.sides} − 2) × 180° = ${entry.interiorSumDeg}° و قطرها = ${entry.diagonalsCount}."),
                "هر چندضلعی از نام تا تعداد اضلاع، قطرها و مجموع زوایا ارتباط یکتا دارد.",
                "نام‌گذاری و خواص چندضلعی‌ها", r
            )
        },
        // 29. Exterior angle of regular polygon -> interior angle
        QuestionTemplate("prop_t29", MODULE_KEY, "reg_ext_to_int", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(5, 6, 8, 9, 10, 12, 15, 18, 20)[r.nextInt(9)]
            val ext = 360 / n
            val interior = 180 - ext
            q(
                "prop_t29", "reg_ext_to_int", DifficultyLevel.MEDIUM, "ext_to_int:$n",
                "هر زاویه خارجی یک چندضلعی منتظم برابر $ext° است. اندازه هر زاویه داخلی آن کدام است؟",
                "زاویه داخلی = 180° − (360° ÷ n)",
                "$interior°",
                listOf("${360 - ext}°", "${90 - ext}°", "${interior - 15}°", "$ext°"),
                listOf("در هر رأس زاویه داخلی و خارجی مکمل‌اند: 180° − $ext° = $interior°."),
                "از تفریق زاویه خارجی از 180° بلافاصله زاویه داخلی به دست می‌آید.",
                "تبدیل زاویه خارجی به داخلی", r
            )
        },
        // 30. Non-polyhedron Euler rule restriction check
        QuestionTemplate("prop_t30", MODULE_KEY, "euler_scope", DifficultyLevel.HARD) { r ->
            val curved = listOf("استوانه", "مخروط", "کره")[r.nextInt(3)]
            q(
                "prop_t30", "euler_scope", DifficultyLevel.HARD, "eul_scope:$curved",
                "چرا رابطه اویلر (V − E + F = 2) را مستقیماً به شکل ساده روی «$curved» اعمال نمی‌کنیم؟",
                null,
                "زیرا $curved سطح خمیده دارد و جزو چندوجهی‌های محدب نیست",
                listOf(
                    "زیرا $curved هیچ حجمی ندارد",
                    "زیرا رابطه اویلر فقط برای شکل‌های دوبعدی است",
                    "زیرا مقدار V − E + F در آن برابر ۱۰ می‌شود"
                ),
                listOf("رابطه V − E + F = 2 برای چندوجهی‌های محدب با وجه‌های تخت چندضلعی تعریف شده است."),
                "تشخیص محدوده اعتبار فرمول‌ها (چندوجهی‌ها در برابر اجسام خمیده) بخشی از سواد هندسی است.",
                "محدوده اعتبار رابطه اویلر", r
            )
        }
    )
}
