package com.r.m.f.r.feature.reference.geometry

import com.r.m.f.r.core.math.GeometryMathEngine.formatDecimal
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import java.math.BigDecimal
import java.util.UUID
import kotlin.random.Random

/**
 * 32 diverse parametric geometry templates for LEVEL_1 (moduleKey = "level1_geometry").
 * Covers 2D shapes, Pythagorean triangles, circles/semicircles/sectors, 3D solids,
 * composite shapes, reverse missing-dimension problems, and unit/π conceptual traps.
 */
object GeometryPracticeTemplates {

    const val MODULE_KEY = "level1_geometry"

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

    private fun bd(n: Int): BigDecimal = BigDecimal(n)

    val templates: List<QuestionTemplate> = listOf(
        // 1. Square perimeter
        QuestionTemplate("geo_t01", MODULE_KEY, "square_perimeter", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(3, 25)
            val p = 4 * a
            q(
                "geo_t01", "square_perimeter", DifficultyLevel.EASY, "sq_p:$a",
                "محیط مربعی به ضلع $a سانتی‌متر چند سانتی‌متر است؟",
                "P = 4 × $a",
                "$p cm",
                listOf("${a * a} cm", "${2 * a} cm", "${p + 4} cm", "${p - 2} cm"),
                listOf("مربع ۴ ضلع برابر دارد.", "P = 4 × $a = $p cm"),
                "محیط مربع برابر ۴ برابر ضلع است و یکای آن سانتی‌متر (cm) است.",
                "محیط مربع", r
            )
        },
        // 2. Square area
        QuestionTemplate("geo_t02", MODULE_KEY, "square_area", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(3, 20)
            val area = a * a
            q(
                "geo_t02", "square_area", DifficultyLevel.EASY, "sq_a:$a",
                "مساحت مربعی به ضلع $a سانتی‌متر کدام است؟",
                "A = $a²",
                "$area cm²",
                listOf("${4 * a} cm²", "${2 * a} cm²", "$area cm", "${area + a} cm²"),
                listOf("مساحت مربع برابر توان دوم ضلع است.", "A = $a × $a = $area cm²"),
                "دقت کنید یکای مساحت مربع سانتی‌متر مربع (cm²) است.",
                "مساحت مربع و یکا", r
            )
        },
        // 3. Rectangle perimeter
        QuestionTemplate("geo_t03", MODULE_KEY, "rect_perimeter", DifficultyLevel.EASY) { r ->
            val l = r.nextInt(6, 22)
            val w = r.nextInt(2, l)
            val p = 2 * (l + w)
            q(
                "geo_t03", "rect_perimeter", DifficultyLevel.EASY, "rect_p:$l,$w",
                "محیط مستطیلی با طول $l cm و عرض $w cm کدام است؟",
                "P = 2 × ($l + $w)",
                "$p cm",
                listOf("${l + w} cm", "${l * w} cm", "${2 * l + w} cm", "${p + 2} cm"),
                listOf("ابتدا طول و عرض را جمع می‌کنیم: $l + $w = ${l + w}.", "سپس در ۲ ضرب می‌کنیم: ${l + w} × 2 = $p cm"),
                "محیط مستطیل دو برابر مجموع طول و عرض است.",
                "محیط مستطیل", r
            )
        },
        // 4. Rectangle area
        QuestionTemplate("geo_t04", MODULE_KEY, "rect_area", DifficultyLevel.EASY) { r ->
            val l = r.nextInt(5, 20)
            val w = r.nextInt(2, l)
            val area = l * w
            q(
                "geo_t04", "rect_area", DifficultyLevel.EASY, "rect_a:$l,$w",
                "مساحت مستطیلی به طول $l m و عرض $w m چند متر مربع است؟",
                "A = $l × $w",
                "$area m²",
                listOf("${2 * (l + w)} m²", "${l + w} m²", "${area + l} m²", "$area m"),
                listOf("A = طول × عرض = $l × $w = $area m²"),
                "مساحت مستطیل حاصل‌ضرب طول در عرض با یکای مربع است.",
                "مساحت مستطیل", r
            )
        },
        // 5. Triangle area
        QuestionTemplate("geo_t05", MODULE_KEY, "tri_area", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(4, 20)
            val h = r.nextInt(3, 16) * 2 / 2
            val areaBd = bd(b * h).divide(bd(2))
            val ans = "${formatDecimal(areaBd)} cm²"
            q(
                "geo_t05", "tri_area", DifficultyLevel.EASY, "tri_a:$b,$h",
                "مساحت مثلثی با قاعده $b cm و ارتفاع $h cm چقدر است؟",
                "A = ($b × $h) ÷ 2",
                ans,
                listOf("${b * h} cm²", "${b + h} cm²", "${formatDecimal(areaBd.add(bd(2)))} cm²", "${formatDecimal(areaBd)} cm"),
                listOf("ابتدا قاعده × ارتفاع = ${b * h}.", "سپس بر ۲ تقسیم می‌کنیم: ${formatDecimal(areaBd)} cm²"),
                "مساحت مثلث نصف حاصل‌ضرب قاعده در ارتفاع عمود است.",
                "مساحت مثلث", r
            )
        },
        // 6. Triangle perimeter + inequality check
        QuestionTemplate("geo_t06", MODULE_KEY, "tri_perimeter", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(4, 14)
            val b = r.nextInt(4, 14)
            val minC = kotlin.math.abs(a - b) + 1
            val maxC = a + b - 1
            val c = r.nextInt(minC, maxC + 1)
            val p = a + b + c
            q(
                "geo_t06", "tri_perimeter", DifficultyLevel.EASY, "tri_p:${listOf(a, b, c).sorted()}",
                "محیط مثلثی با اضلاع $a و $b و $c سانتی‌متر چند سانتی‌متر است؟",
                "P = $a + $b + $c",
                "$p cm",
                listOf("${p - c} cm", "${a + b + c + 2} cm", "${p / 2} cm", "${a * b} cm"),
                listOf("محیط برابر مجموع سه ضلع است: $a + $b + $c = $p cm"),
                "مجموع دو ضلع ($a + $b = ${a + b}) از ضلع سوم ($c) بزرگ‌تر است و محیط برابر مجموع هر سه ضلع است.",
                "محیط مثلث", r
            )
        },
        // 7. Parallelogram area trap (base * height, NOT slant side)
        QuestionTemplate("geo_t07", MODULE_KEY, "para_area", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(6, 18)
            val slant = r.nextInt(5, 14)
            val h = r.nextInt(2, slant)
            val area = b * h
            q(
                "geo_t07", "para_area", DifficultyLevel.MEDIUM, "para_a:$b,$slant,$h",
                "در یک متوازی‌الاضلاع قاعده $b cm، ضلع مایل $slant cm و ارتفاع عمود $h cm است. مساحت آن کدام است؟",
                "A = b × h",
                "$area cm²",
                listOf("${b * slant} cm²", "${2 * (b + slant)} cm²", "${area / 2} cm²", "${slant * h} cm²"),
                listOf("برای مساحت متوازی‌الاضلاع فقط قاعده در ارتفاع عمود ضرب می‌شود.", "A = $b × $h = $area cm²"),
                "ضلع مایل ($slant cm) در محاسبه محیط کاربرد دارد، نه مساحت!",
                "تشخیص قاعده و ارتفاع متوازی‌الاضلاع", r
            )
        },
        // 8. Parallelogram perimeter
        QuestionTemplate("geo_t08", MODULE_KEY, "para_perimeter", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(4, 16)
            val b = r.nextInt(5, 18)
            val p = 2 * (a + b)
            q(
                "geo_t08", "para_perimeter", DifficultyLevel.EASY, "para_p:${minOf(a, b)},${maxOf(a, b)}",
                "محیط متوازی‌الاضلاعی با دو ضلع مجاور $a cm و $b cm کدام است؟",
                "P = 2 × ($a + $b)",
                "$p cm",
                listOf("${a + b} cm", "${a * b} cm", "${p + 4} cm", "${2 * a + b} cm"),
                listOf("اضلاع روبه‌رو برابرند؛ پس P = 2 × ($a + $b) = $p cm"),
                "محیط متوازی‌الاضلاع دو برابر مجموع دو ضلع مجاور است.",
                "محیط متوازی‌الاضلاع", r
            )
        },
        // 9. Rhombus area from diagonals
        QuestionTemplate("geo_t09", MODULE_KEY, "rhombus_area", DifficultyLevel.EASY) { r ->
            val dBig = r.nextInt(4, 14) * 2
            val dSmall = r.nextInt(2, dBig / 2) * 2
            val area = (dBig * dSmall) / 2
            q(
                "geo_t09", "rhombus_area", DifficultyLevel.EASY, "rhom_a:$dBig,$dSmall",
                "مساحت لوزی به قطرهای $dBig cm و $dSmall cm چقدر است؟",
                "A = ($dBig × $dSmall) ÷ 2",
                "$area cm²",
                listOf("${dBig * dSmall} cm²", "${2 * (dBig + dSmall)} cm²", "${area + dSmall} cm²", "$area cm"),
                listOf("حاصل‌ضرب دو قطر = ${dBig * dSmall}.", "تقسیم بر ۲ می‌کنیم: $area cm²"),
                "مساحت لوزی برابر نصف حاصل‌ضرب دو قطر است.",
                "مساحت لوزی", r
            )
        },
        // 10. Rhombus reverse: area + one diagonal -> other diagonal
        QuestionTemplate("geo_t10", MODULE_KEY, "rhombus_reverse", DifficultyLevel.MEDIUM) { r ->
            val d1 = r.nextInt(3, 12) * 2
            val d2 = r.nextInt(2, 11) * 2
            val area = (d1 * d2) / 2
            q(
                "geo_t10", "rhombus_reverse", DifficultyLevel.MEDIUM, "rhom_rev:$area,$d1",
                "مساحت یک لوزی $area cm² و یکی از قطرهای آن $d1 cm است. قطر دیگر چند سانتی‌متر است؟",
                "d₂ = (2 × $area) ÷ $d1",
                "$d2 cm",
                listOf("${area / d1} cm", "${d2 * 2} cm", "${d2 + 2} cm", "${d1 + d2} cm"),
                listOf("مساحت دو برابر می‌شود: 2 × $area = ${2 * area}.", "بر قطر معلوم تقسیم می‌کنیم: ${2 * area} ÷ $d1 = $d2 cm"),
                "وقتی یک قطر و مساحت را داریم، ابتدا مساحت را در ۲ ضرب و سپس بر قطر معلوم تقسیم می‌کنیم.",
                "پیدا کردن قطر مجهول لوزی", r
            )
        },
        // 11. Trapezoid area
        QuestionTemplate("geo_t11", MODULE_KEY, "trap_area", DifficultyLevel.MEDIUM) { r ->
            val b1 = r.nextInt(8, 22)
            val b2 = r.nextInt(3, b1 - 1)
            val h = r.nextInt(2, 12) * 2
            val area = ((b1 + b2) * h) / 2
            q(
                "geo_t11", "trap_area", DifficultyLevel.MEDIUM, "trap_a:$b1,$b2,$h",
                "ذوزنقه‌ای با قاعده‌های $b1 cm و $b2 cm و ارتفاع $h cm چه مساحتی دارد؟",
                "A = (($b1 + $b2) ÷ 2) × $h",
                "$area cm²",
                listOf("${(b1 + b2) * h} cm²", "${b1 * h} cm²", "${area + b2} cm²", "${((b1 - b2) * h) / 2} cm²"),
                listOf("جمع دو قاعده: $b1 + $b2 = ${b1 + b2}.", "نصف آن (${(b1 + b2) / 2.0}) ضربدر ارتفاع $h برابر $area cm² می‌شود."),
                "مساحت ذوزنقه برابر نصف مجموع دو قاعده ضربدر ارتفاع است.",
                "مساحت ذوزنقه", r
            )
        },
        // 12. Trapezoid reverse: find height from bases and area
        QuestionTemplate("geo_t12", MODULE_KEY, "trap_reverse", DifficultyLevel.HARD) { r ->
            val b2 = r.nextInt(4, 12)
            val b1 = b2 + r.nextInt(2, 10) * 2
            val h = r.nextInt(3, 15)
            val area = ((b1 + b2) / 2) * h
            q(
                "geo_t12", "trap_reverse", DifficultyLevel.HARD, "trap_h:$b1,$b2,$area",
                "مساحت ذوزنقه‌ای $area cm² و دو قاعده آن $b1 cm و $b2 cm است. ارتفاع آن چند سانتی‌متر است؟",
                "h = (2 × $area) ÷ ($b1 + $b2)",
                "$h cm",
                listOf("${h * 2} cm", "${area / (b1 + b2)} cm", "${h + 2} cm", "${(b1 - b2)} cm"),
                listOf("میانگین قاعده‌ها = ($b1 + $b2) ÷ 2 = ${(b1 + b2) / 2}.", "ارتفاع = $area ÷ ${(b1 + b2) / 2} = $h cm"),
                "ارتفاع ذوزنقه از تقسیم ۲ برابر مساحت بر مجموع دو قاعده به دست می‌آید.",
                "یافتن ارتفاع مجهول ذوزنقه", r
            )
        },
        // 13. Kite area
        QuestionTemplate("geo_t13", MODULE_KEY, "kite_area", DifficultyLevel.MEDIUM) { r ->
            val d1 = r.nextInt(4, 15) * 2
            val d2 = r.nextInt(3, 12) * 2
            val area = (d1 * d2) / 2
            q(
                "geo_t13", "kite_area", DifficultyLevel.MEDIUM, "kite_a:$d1,$d2",
                "دو قطر یک کایت عمود بر هم به طول‌های $d1 cm و $d2 cm هستند. مساحت کایت کدام است؟",
                "A = ($d1 × $d2) ÷ 2",
                "$area cm²",
                listOf("${d1 * d2} cm²", "${2 * (d1 + d2)} cm²", "${area - 4} cm²", "${area + d2} cm²"),
                listOf("قطرهای کایت بر هم عمودند؛ پس مساحت = ($d1 × $d2) ÷ 2 = $area cm²"),
                "هر چهارضلعی با قطرهای عمود بر هم مساحت (D × d) ÷ 2 دارد.",
                "مساحت کایت", r
            )
        },
        // 14. Right triangle hypotenuse (Pythagorean triple scaled)
        QuestionTemplate("geo_t14", MODULE_KEY, "pythagoras_hyp", DifficultyLevel.MEDIUM) { r ->
            val triples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(8, 15, 17), Triple(7, 24, 25))
            val t = triples[r.nextInt(triples.size)]
            val k = r.nextInt(1, 5)
            val a = t.first * k
            val b = t.second * k
            val c = t.third * k
            q(
                "geo_t14", "pythagoras_hyp", DifficultyLevel.MEDIUM, "pyth:$a,$b",
                "دو ضلع قائمه مثلث قائم‌الزاویه‌ای $a cm و $b cm است. طول وتر کدام است؟",
                "c = √($a² + $b²)",
                "$c cm",
                listOf("${a + b} cm", "${c + 2} cm", "${b - a} cm", "${c * c} cm"),
                listOf("مربع دو ضلع قائمه: ${a * a} + ${b * b} = ${c * c}.", "جذر می‌گیریم: √${c * c} = $c cm"),
                "طبق قضیه فیثاغورس، مربع وتر برابر مجموع مربعات دو ضلع قائمه است.",
                "یافتن وتر با فیثاغورس", r
            )
        },
        // 15. Right triangle reverse (leg from hypotenuse and other leg) + area
        QuestionTemplate("geo_t15", MODULE_KEY, "pythagoras_leg", DifficultyLevel.HARD) { r ->
            val triples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(8, 15, 17))
            val t = triples[r.nextInt(triples.size)]
            val k = r.nextInt(1, 4)
            val a = t.first * k
            val b = t.second * k
            val c = t.third * k
            val area = (a * b) / 2
            q(
                "geo_t15", "pythagoras_leg", DifficultyLevel.HARD, "pyth_area:$a,$c",
                "وتر مثلث قائم‌الزاویه‌ای $c cm و یکی از ضلع‌های قائمه $a cm است. مساحت این مثلث کدام است؟",
                "b = √($c² − $a²) , A = (a × b) ÷ 2",
                "$area cm²",
                listOf("${(a * c) / 2} cm²", "${a * b} cm²", "${b} cm²", "${area + a} cm²"),
                listOf("ابتدا ضلع قائمه دوم: b = √(${c * c} − ${a * a}) = $b cm.", "سپس مساحت = ($a × $b) ÷ 2 = $area cm²"),
                "هرگز وتر را مستقیماً در فرمول مساحت ضرب نکنید؛ ابتدا ضلع قائمه دوم را با فیثاغورس بیابید.",
                "فیثاغورس و مساحت مثلث قائم‌الزاویه", r
            )
        },
        // 16. Regular polygon perimeter
        QuestionTemplate("geo_t16", MODULE_KEY, "reg_poly_p", DifficultyLevel.EASY) { r ->
            val n = listOf(5, 6, 7, 8, 9, 10, 12)[r.nextInt(7)]
            val a = r.nextInt(3, 15)
            val p = n * a
            q(
                "geo_t16", "reg_poly_p", DifficultyLevel.EASY, "regp:$n,$a",
                "محیط یک $n‌ضلعی منتظم به ضلع $a cm کدام است؟",
                "P = $n × $a",
                "$p cm",
                listOf("${p + a} cm", "${(n - 2) * 180}°", "${a * a} cm", "${p - a} cm"),
                listOf("در چندضلعی منتظم همه $n ضلع مساوی‌اند.", "P = $n × $a = $p cm"),
                "محیط چندضلعی منتظم برابر تعداد اضلاع ضربدر طول یک ضلع است.",
                "محیط چندضلعی منتظم", r
            )
        },
        // 17. Regular polygon area with given apothem
        QuestionTemplate("geo_t17", MODULE_KEY, "reg_poly_apothem", DifficultyLevel.HARD) { r ->
            val n = listOf(5, 6, 8)[r.nextInt(3)]
            val a = r.nextInt(2, 9) * 2
            val apothem = r.nextInt(3, 12)
            val p = n * a
            val area = (p * apothem) / 2
            q(
                "geo_t17", "reg_poly_apothem", DifficultyLevel.HARD, "reg_apo:$n,$a,$apothem",
                "محیط یک $n‌ضلعی منتظم $p cm و آپوتم (فاصله مرکز تا ضلع) آن $apothem cm است. مساحت آن چقدر است؟",
                "A = ($p × $apothem) ÷ 2",
                "$area cm²",
                listOf("${p * apothem} cm²", "${area / 2} cm²", "${p + apothem} cm²", "${a * apothem} cm²"),
                listOf("مساحت چندضلعی منتظم = (محیط × آپوتم) ÷ 2.", "A = ($p × $apothem) ÷ 2 = $area cm²"),
                "چندضلعی منتظم را می‌توان به $n مثلث هم‌نهشت با ارتفاعِ آپوتم تقسیم کرد.",
                "مساحت چندضلعی منتظم با آپوتم", r
            )
        },
        // 18. Circle circumference
        QuestionTemplate("geo_t18", MODULE_KEY, "circle_c", DifficultyLevel.EASY) { r ->
            val rad = r.nextInt(2, 16)
            val d = 2 * rad
            val cBd = BigDecimal("3.14").multiply(bd(d))
            val ans = "${formatDecimal(cBd)} cm"
            q(
                "geo_t18", "circle_c", DifficultyLevel.EASY, "circ_c:$rad",
                "محیط دایره‌ای به شعاع $rad cm با فرض π ≈ 3.14 چقدر است؟",
                "C = 2 × 3.14 × $rad",
                ans,
                listOf(
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(rad)))} cm",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(rad * rad)))} cm",
                    "${formatDecimal(cBd.add(bd(rad)))} cm",
                    "${d} cm"
                ),
                listOf("قطر d = 2 × $rad = $d.", "محیط = $d × 3.14 = ${formatDecimal(cBd)} cm"),
                "برای محیط دایره باید قطر (2r) را در عدد پی ضرب کنید، نه فقط شعاع را.",
                "محیط دایره", r
            )
        },
        // 19. Circle area
        QuestionTemplate("geo_t19", MODULE_KEY, "circle_a", DifficultyLevel.MEDIUM) { r ->
            val rad = r.nextInt(2, 13)
            val aBd = BigDecimal("3.14").multiply(bd(rad * rad))
            val ans = "${formatDecimal(aBd)} cm²"
            q(
                "geo_t19", "circle_a", DifficultyLevel.MEDIUM, "circ_a:$rad",
                "مساحت دایره‌ای به قطر ${2 * rad} cm با فرض π ≈ 3.14 کدام است؟",
                "r = $rad  ⇒  A = 3.14 × $rad²",
                ans,
                listOf(
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(4 * rad * rad)))} cm²",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(2 * rad)))} cm²",
                    "${formatDecimal(aBd)} cm",
                    "${rad * rad} cm²"
                ),
                listOf("ابتدا شعاع را می‌یابیم: r = ${2 * rad} ÷ 2 = $rad cm.", "مساحت = 3.14 × $rad² = ${formatDecimal(aBd)} cm²"),
                "دقت کنید: در صورت سؤال «قطر» داده شده است، پس باید نصف آن را به توان ۲ برسانید!",
                "مساحت دایره با قطر معلوم", r
            )
        },
        // 20. Circle reverse: circumference -> diameter
        QuestionTemplate("geo_t20", MODULE_KEY, "circle_reverse", DifficultyLevel.MEDIUM) { r ->
            val rad = r.nextInt(3, 18)
            val d = 2 * rad
            val cStr = formatDecimal(BigDecimal("3.14").multiply(bd(d)))
            q(
                "geo_t20", "circle_reverse", DifficultyLevel.MEDIUM, "circ_rev:$d",
                "محیط دایره‌ای $cStr cm است (π ≈ 3.14). شعاع این دایره چند سانتی‌متر است؟",
                "d = $cStr ÷ 3.14 , r = d ÷ 2",
                "$rad cm",
                listOf("$d cm", "${rad + 1} cm", "${rad * 3} cm", "${maxOf(1, rad - 2)} cm"),
                listOf("قطر d = $cStr ÷ 3.14 = $d cm.", "شعاع = $d ÷ 2 = $rad cm"),
                "با تقسیم محیط بر 3.14 ابتدا «قطر» به دست می‌آید و با نصف کردن قطر به «شعاع» می‌رسیم.",
                "یافتن شعاع از محیط دایره", r
            )
        },
        // 21. Semicircle CLOSED perimeter trap (πr + 2r!)
        QuestionTemplate("geo_t21", MODULE_KEY, "semicircle_perimeter", DifficultyLevel.HARD) { r ->
            val rad = r.nextInt(2, 16)
            val arc = BigDecimal("3.14").multiply(bd(rad))
            val total = arc.add(bd(2 * rad))
            val ans = "${formatDecimal(total)} cm"
            q(
                "geo_t21", "semicircle_perimeter", DifficultyLevel.HARD, "semi_p:$rad",
                "محیط یک شکل بسته نیم‌دایره به شعاع $rad cm چقدر است؟ (π ≈ 3.14)",
                "P = πr + 2r",
                ans,
                listOf(
                    "${formatDecimal(arc)} cm",
                    "${formatDecimal(arc.add(bd(rad)))} cm",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(2 * rad)))} cm",
                    "${formatDecimal(total)} cm²"
                ),
                listOf("طول کمان نصف دایره = 3.14 × $rad = ${formatDecimal(arc)} cm.", "ضلع صافِ قطر = 2 × $rad = ${2 * rad} cm.", "جمع کل = ${formatDecimal(total)} cm"),
                "در شکل بسته نیم‌دایره، محیط شامل کمان به علاوه قطر مستقیم است (πr + 2r)!",
                "محیط بسته نیم‌دایره", r
            )
        },
        // 22. Quarter circle area
        QuestionTemplate("geo_t22", MODULE_KEY, "quarter_circle_area", DifficultyLevel.MEDIUM) { r ->
            val rad = r.nextInt(2, 12) * 2
            val area = BigDecimal("3.14").multiply(bd(rad * rad)).divide(bd(4))
            q(
                "geo_t22", "quarter_circle_area", DifficultyLevel.MEDIUM, "qcirc_a:$rad",
                "مساحت ربع‌دایره‌ای به شعاع $rad cm با فرض π ≈ 3.14 کدام است؟",
                "A = (3.14 × $rad²) ÷ 4",
                "${formatDecimal(area)} cm²",
                listOf(
                    "${formatDecimal(area.multiply(bd(2)))} cm²",
                    "${formatDecimal(area.multiply(bd(4)))} cm²",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(rad)).divide(bd(2)))} cm²",
                    "${formatDecimal(area)} cm"
                ),
                listOf("ربع‌دایره یک‌چهارم مساحت دایره کامل است: (3.14 × ${rad * rad}) ÷ 4 = ${formatDecimal(area)} cm²"),
                "مساحت ربع‌دایره برابر (πr²) ÷ 4 است.",
                "مساحت ربع‌دایره", r
            )
        },
        // 23. Sector arc length
        QuestionTemplate("geo_t23", MODULE_KEY, "sector_arc", DifficultyLevel.HARD) { r ->
            val angle = listOf(30, 45, 60, 90, 120)[r.nextInt(5)]
            val rad = r.nextInt(2, 11) * (if (angle == 45) 4 else 3)
            val arc = BigDecimal("6.28").multiply(bd(rad)).multiply(bd(angle)).divide(bd(360))
            q(
                "geo_t23", "sector_arc", DifficultyLevel.HARD, "sec_arc:$rad,$angle",
                "طول کمان قطاعی به شعاع $rad cm و زاویه مرکزی $angle° چقدر است؟ (π ≈ 3.14)",
                "L = ($angle ÷ 360) × 2 × 3.14 × $rad",
                "${formatDecimal(arc)} cm",
                listOf(
                    "${formatDecimal(arc.divide(bd(2)))} cm",
                    "${formatDecimal(arc.multiply(bd(2)))} cm",
                    "${formatDecimal(arc.add(bd(2 * rad)))} cm",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(rad * rad)).multiply(bd(angle)).divide(bd(360)))} cm"
                ),
                listOf("نسبت زاویه به کل دایره = $angle / 360.", "پس کمان = ($angle/360) × 2 × 3.14 × $rad = ${formatDecimal(arc)} cm"),
                "طول کمان قطاع برابر سهم زاویه از محیط کامل دایره است.",
                "طول کمان قطاع", r
            )
        },
        // 24. Cube volume vs surface area + unit distinction
        QuestionTemplate("geo_t24", MODULE_KEY, "cube_surface_volume", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 11)
            val askVolume = r.nextBoolean()
            val surface = 6 * a * a
            val vol = a * a * a
            if (askVolume) {
                q(
                    "geo_t24", "cube_surface_volume", DifficultyLevel.EASY, "cube_v:$a",
                    "حجم مکعبی به یال $a cm کدام است؟",
                    "V = $a³",
                    "$vol cm³",
                    listOf("$surface cm³", "$vol cm²", "${4 * a * a} cm³", "${3 * a} cm³"),
                    listOf("حجم مکعب = $a × $a × $a = $vol cm³"),
                    "حجم یک کمیت سه‌بعدی با یکای سانتی‌متر مکعب (cm³) است.",
                    "حجم و یکای مکعب", r
                )
            } else {
                q(
                    "geo_t24", "cube_surface_volume", DifficultyLevel.EASY, "cube_s:$a",
                    "مساحت کل یک مکعب به یال $a cm کدام است؟",
                    "S_total = 6 × $a²",
                    "$surface cm²",
                    listOf("${4 * a * a} cm²", "$vol cm²", "$surface cm³", "${6 * a} cm²"),
                    listOf("مکعب ۶ وجه مربعی برابر به مساحت ${a * a} cm² دارد.", "S_total = 6 × ${a * a} = $surface cm²"),
                    "مکعب ۶ وجه مساوی دارد و یکای مساحت کل cm² است.",
                    "مساحت کل مکعب", r
                )
            }
        },
        // 25. Cuboid volume
        QuestionTemplate("geo_t25", MODULE_KEY, "cuboid_volume", DifficultyLevel.EASY) { r ->
            val l = r.nextInt(4, 12)
            val w = r.nextInt(3, 10)
            val h = r.nextInt(2, 8)
            val vol = l * w * h
            val totalS = 2 * (l * w + l * h + w * h)
            q(
                "geo_t25", "cuboid_volume", DifficultyLevel.EASY, "cuboid_v:${listOf(l, w, h).sorted()}",
                "حجم مکعب‌مستطیلی به ابعاد $l cm و $w cm و $h cm کدام است؟",
                "V = $l × $w × $h",
                "$vol cm³",
                listOf("$totalS cm³", "$vol cm²", "${2 * (l + w) * h} cm³", "${l + w + h} cm³"),
                listOf("V = طول × عرض × ارتفاع = $l × $w × $h = $vol cm³"),
                "حجم مکعب‌مستطیل حاصل‌ضرب سه بعد در هم با یکای cm³ است.",
                "حجم مکعب‌مستطیل", r
            )
        },
        // 26. Right prism lateral & volume
        QuestionTemplate("geo_t26", MODULE_KEY, "prism_volume_lat", DifficultyLevel.MEDIUM) { r ->
            val baseArea = r.nextInt(8, 28)
            val height = r.nextInt(4, 15)
            val vol = baseArea * height
            q(
                "geo_t26", "prism_volume_lat", DifficultyLevel.MEDIUM, "prism_v:$baseArea,$height",
                "مساحت قاعده یک منشور مثلثی $baseArea cm² و ارتفاع منشور $height cm است. حجم منشور کدام است؟",
                "V = A_base × H",
                "$vol cm³",
                listOf("${vol / 3} cm³", "${baseArea + height} cm³", "${vol * 2} cm³", "$vol cm²"),
                listOf("حجم هر منشور = مساحت قاعده × ارتفاع منشور = $baseArea × $height = $vol cm³"),
                "برخلاف هرم، در منشور ضریب 1/3 وجود ندارد!",
                "حجم منشور قائم", r
            )
        },
        // 27. Cylinder lateral surface area & volume
        QuestionTemplate("geo_t27", MODULE_KEY, "cylinder_lat_vol", DifficultyLevel.MEDIUM) { r ->
            val rad = r.nextInt(2, 9)
            val h = r.nextInt(4, 14)
            val lat = BigDecimal("6.28").multiply(bd(rad * h))
            val vol = BigDecimal("3.14").multiply(bd(rad * rad * h))
            q(
                "geo_t27", "cylinder_lat_vol", DifficultyLevel.MEDIUM, "cyl_v:$rad,$h",
                "حجم استوانه‌ای به شعاع قاعده $rad cm و ارتفاع $h cm چقدر است؟ (π ≈ 3.14)",
                "V = 3.14 × $rad² × $h",
                "${formatDecimal(vol)} cm³",
                listOf(
                    "${formatDecimal(lat)} cm³",
                    "${formatDecimal(vol.divide(bd(3)))} cm³",
                    "${formatDecimal(vol)} cm²",
                    "${formatDecimal(vol.multiply(bd(2)))} cm³"
                ),
                listOf("مساحت قاعده دایره‌ای = 3.14 × $rad².", "حجم = مساحت قاعده × ارتفاع = ${formatDecimal(vol)} cm³"),
                "برای حجم استوانه شعاع باید به توان ۲ برسد (πr²h)؛ 2πrh مساحت جانبی است.",
                "حجم استوانه", r
            )
        },
        // 28. Cone volume (1/3 cylinder trap) & slant height
        QuestionTemplate("geo_t28", MODULE_KEY, "cone_vol", DifficultyLevel.MEDIUM) { r ->
            val rad = r.nextInt(2, 9)
            val h = r.nextInt(2, 7) * 3
            val vol = BigDecimal("3.14").multiply(bd(rad * rad * h / 3))
            q(
                "geo_t28", "cone_vol", DifficultyLevel.MEDIUM, "cone_v:$rad,$h",
                "حجم مخروطی با شعاع قاعده $rad cm و ارتفاع عمودی $h cm کدام است؟ (π ≈ 3.14)",
                "V = (1/3) × 3.14 × $rad² × $h",
                "${formatDecimal(vol)} cm³",
                listOf(
                    "${formatDecimal(vol.multiply(bd(3)))} cm³",
                    "${formatDecimal(vol.multiply(bd(2)))} cm³",
                    "${formatDecimal(vol)} cm²",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(rad * h)).divide(bd(3)))} cm³"
                ),
                listOf("حجم مخروط یک‌سوم حجم استوانه هم‌قاعده و هم‌ارتفاع است.", "V = (1/3) × 3.14 × ${rad * rad} × $h = ${formatDecimal(vol)} cm³"),
                "ضریب 1/3 را در حجم مخروط و هرم فراموش نکنید.",
                "حجم مخروط", r
            )
        },
        // 29. Sphere & Hemisphere distinction (curved vs total solid hemisphere!)
        QuestionTemplate("geo_t29", MODULE_KEY, "hemisphere_trap", DifficultyLevel.HARD) { r ->
            val rad = r.nextInt(2, 11)
            val totalSolid = BigDecimal("3").multiply(BigDecimal("3.14")).multiply(bd(rad * rad))
            val curved = BigDecimal("2").multiply(BigDecimal("3.14")).multiply(bd(rad * rad))
            val sphereS = BigDecimal("4").multiply(BigDecimal("3.14")).multiply(bd(rad * rad))
            q(
                "geo_t29", "hemisphere_trap", DifficultyLevel.HARD, "hemi_s:$rad",
                "مساحت کل یک نیم‌کره توپر به شعاع $rad cm چقدر است؟ (رویه خمیده + قاعده دایره‌ای، π ≈ 3.14)",
                "S_total = 2πr² + πr² = 3πr²",
                "${formatDecimal(totalSolid)} cm²",
                listOf(
                    "${formatDecimal(curved)} cm²",
                    "${formatDecimal(sphereS)} cm²",
                    "${formatDecimal(BigDecimal("3.14").multiply(bd(rad * rad)))} cm²",
                    "${formatDecimal(totalSolid)} cm³"
                ),
                listOf("رویه خمیده نصف کره = 2πr² = ${formatDecimal(curved)}.", "قاعده تخت پایین = πr².", "جمع کل = 3 × 3.14 × $rad² = ${formatDecimal(totalSolid)} cm²"),
                "در نیم‌کره توپر علاوه بر سطح خمیده (2πr²)، یک دایره کف (πr²) هم وجود دارد، پس کل سطح 3πr² است.",
                "مساحت کل نیم‌کره توپر", r
            )
        },
        // 30. Square Pyramid volume
        QuestionTemplate("geo_t30", MODULE_KEY, "pyramid_vol", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(3, 12)
            val h = r.nextInt(2, 7) * 3
            val vol = (a * a * h) / 3
            q(
                "geo_t30", "pyramid_vol", DifficultyLevel.MEDIUM, "pyr_v:$a,$h",
                "حجم یک هرم با قاعده مربع به ضلع $a cm و ارتفاع عمودی $h cm چقدر است؟",
                "V = (1/3) × $a² × $h",
                "$vol cm³",
                listOf("${a * a * h} cm³", "${(a * h) / 3} cm³", "${vol * 2} cm³", "$vol cm²"),
                listOf("مساحت قاعده مربع = $a² = ${a * a} cm².", "حجم = (${a * a} × $h) ÷ 3 = $vol cm³"),
                "حجم هرم برابر یک‌سوم مساحت قاعده در ارتفاع عمودی است.",
                "حجم هرم مربع‌القاعده", r
            )
        },
        // 31. Composite L-Shape: perimeter invariance + cutout area
        QuestionTemplate("geo_t31", MODULE_KEY, "composite_l", DifficultyLevel.HARD) { r ->
            val wBig = r.nextInt(8, 20)
            val hBig = r.nextInt(7, 18)
            val wCut = r.nextInt(2, wBig - 2)
            val hCut = r.nextInt(2, hBig - 2)
            val perimeter = 2 * (wBig + hBig)
            val area = wBig * hBig - wCut * hCut
            val askPerimeter = r.nextBoolean()
            if (askPerimeter) {
                q(
                    "geo_t31", "composite_l", DifficultyLevel.HARD, "comp_lp:$wBig,$hBig,$wCut,$hCut",
                    "از گوشه مستطیلی به ابعاد $wBig × $hBig cm، مستطیلی به ابعاد $wCut × $hCut cm بریده شده است. محیط شکل L باقی‌مانده چند سانتی‌متر است؟",
                    "P = 2 × ($wBig + $hBig)",
                    "$perimeter cm",
                    listOf("${perimeter - 2 * wCut} cm", "${perimeter + 2 * hCut} cm", "$area cm", "${wBig + hBig} cm"),
                    listOf("اضلاع پله‌ای داخل برش برابر $wCut و $hCut دقیقاً جای بخش بریده‌شده محیط را پر می‌کنند.", "بنابراین محیط همچنان برابر 2 × ($wBig + $hBig) = $perimeter cm است."),
                    "برش گوشه مستطیلی، مساحت را کاهش می‌دهد اما محیط کل را تغییر نمی‌دهد!",
                    "محیط شکل مرکب L", r
                )
            } else {
                q(
                    "geo_t31", "composite_l", DifficultyLevel.HARD, "comp_la:$wBig,$hBig,$wCut,$hCut",
                    "از گوشه مستطیلی به ابعاد $wBig × $hBig cm، مستطیلی به ابعاد $wCut × $hCut cm بریده شده است. مساحت بخش باقی‌مانده کدام است؟",
                    "A = ($wBig × $hBig) − ($wCut × $hCut)",
                    "$area cm²",
                    listOf("${wBig * hBig + wCut * hCut} cm²", "${wBig * hBig} cm²", "${(wBig - wCut) * (hBig - hCut)} cm²", "$perimeter cm²"),
                    listOf("مساحت مستطیل بزرگ = ${wBig * hBig} cm² و بخش بریده = ${wCut * hCut} cm².", "تفاضل = $area cm²"),
                    "برای شکل مرکب دارای برش، مساحت بخش حذف‌شده را از مساحت کل کم می‌کنیم.",
                    "مساحت شکل مرکب با برش", r
                )
            }
        },
        // 32. Composite Rectangle + Semicircle: shared boundary NOT included in perimeter!
        QuestionTemplate("geo_t32", MODULE_KEY, "composite_rect_semi", DifficultyLevel.HARD) { r ->
            val l = r.nextInt(5, 16)
            val rad = r.nextInt(2, 8)
            val w = 2 * rad
            val arc = BigDecimal("3.14").multiply(bd(rad))
            val perimeter = bd(2 * l + w).add(arc)
            val wrongIncludingSeam = bd(2 * l + 2 * w).add(arc)
            q(
                "geo_t32", "composite_rect_semi", DifficultyLevel.HARD, "comp_rs:$l,$w",
                "یک نیم‌دایره به قطر $w cm روی یکی از عرض‌های مستطیلی به طول $l cm و عرض $w cm چسبیده است. محیط بیرونی کل شکل مرکب کدام است؟ (π ≈ 3.14)",
                "P = 2×$l + $w + 3.14×$rad",
                "${formatDecimal(perimeter)} cm",
                listOf(
                    "${formatDecimal(wrongIncludingSeam)} cm",
                    "${formatDecimal(bd(2 * (l + w)).add(arc).add(bd(w)))} cm",
                    "${formatDecimal(bd(2 * l).add(arc))} cm",
                    "${formatDecimal(perimeter)} cm²"
                ),
                listOf("ضلع مشترک بین مستطیل و نیم‌دایره ($w cm) در داخل شکل قرار دارد و جزو محیط نیست!", "فقط ۲ طول ($l) + ۱ عرض ($w) + کمان نیم‌دایره (${formatDecimal(arc)}) جمع می‌شود = ${formatDecimal(perimeter)} cm."),
                "در محاسبه محیط شکل‌های مرکب، مرز مشترک داخلی هیچ‌گاه شمرده نمی‌شود.",
                "محیط شکل مرکب مستطیل و نیم‌دایره", r
            )
        }
    )
}
