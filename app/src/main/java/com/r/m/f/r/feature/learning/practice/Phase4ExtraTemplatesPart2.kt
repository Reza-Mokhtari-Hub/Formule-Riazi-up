package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.VisualSpec
import java.math.BigDecimal
import java.math.BigInteger
import java.util.UUID
import kotlin.random.Random

/**
 * Additional 20 parametric templates (10 Ratio + 10 Percentage) bringing both
 * RATIO and PERCENTAGE modules to 40 templates with exact 16 EASY / 14 MEDIUM / 10 HARD balance.
 */
object Phase4ExtraTemplatesPart2 {

    private fun makeQ(
        templateId: String,
        moduleId: LearningModuleId,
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
        random: Random,
        visual: VisualSpec? = null
    ): GeneratedQuestion {
        val (opts, idx) = ChoiceBuilder.buildChoices(correct, distractors, random)
        return GeneratedQuestion(
            id = "${templateId}_${UUID.randomUUID().toString().take(8)}",
            templateId = templateId,
            moduleKey = moduleId.wireId,
            skillTag = skillTag,
            difficulty = difficulty,
            semanticFingerprint = "${moduleId.wireId}:$fingerprint",
            prompt = prompt,
            mathExpression = mathExpression,
            options = opts,
            correctOptionIndex = idx,
            steps = steps,
            explanation = explanation,
            visual = visual,
            learningObjective = objective
        )
    }

    private fun coprimePair(r: Random, maxVal: Int = 7): Pair<Int, Int> {
        var a = r.nextInt(1, maxVal)
        var b = r.nextInt(2, maxVal + 1)
        while (a == b || BigInteger.valueOf(a.toLong()).gcd(BigInteger.valueOf(b.toLong())) != BigInteger.ONE) {
            a = r.nextInt(1, maxVal)
            b = r.nextInt(2, maxVal + 1)
        }
        return a to b
    }

    // =========================================================================
    // RATIO EXTRA: +5 EASY, +4 MEDIUM, +1 HARD => Total 40 (16E / 14M / 10H)
    // =========================================================================
    val extraRatioTemplates: List<QuestionTemplate> = listOf(
        // 31. Simple ratio from counts (EASY)
        QuestionTemplate("rat_t31", "ratio", "concept", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimePair(r, 8)
            val ans = "$a : $b"
            makeQ(
                "rat_t31", LearningModuleId.RATIO, "concept", DifficultyLevel.EASY,
                "r_cnt:$a:$b",
                "در یک سبد $a سیب و $b پرتقال هست. نسبت «سیب به پرتقال» کدام است؟",
                null,
                ans,
                listOf("$b : $a", "$a : ${a + b}", "${b} : ${a + b}", "${a + 1} : $b"),
                listOf("اول تعداد سیب ($a) و سپس تعداد پرتقال ($b) را می‌نویسیم: $ans."),
                "ترتیب نوشتن نسبت با ترتیب ذکر در صورت سؤال یکی است.",
                "نوشتن نسبت از شمارش",
                r,
                VisualSpec.RatioBarSpec(a, b, "سیب", "پرتقال")
            )
        },
        // 32. Simple direct table scaling (EASY)
        QuestionTemplate("rat_t32", "ratio", "table", DifficultyLevel.EASY) { r ->
            val unit = r.nextInt(4, 15)
            val targetQty = listOf(4, 5, 6)[r.nextInt(3)]
            val ans = unit * targetQty
            makeQ(
                "rat_t32", LearningModuleId.RATIO, "table", DifficultyLevel.EASY,
                "r_tbl:$unit:$targetQty",
                "طبق جدول تناسب زیر، قیمت $targetQty عدد خودکار چند هزار تومان است؟",
                "1 × $targetQty → $unit × $targetQty",
                ans.toString(),
                listOf("${ans + unit}", "${ans - unit}", "${unit + targetQty}", "${ans + 2}"),
                listOf("هر خودکار $unit هزار تومان است.", "پس قیمت $targetQty خودکار = $targetQty × $unit = $ans."),
                "در جدول تناسب مستقیم، هر دو ردیف در یک عدد ثابت ضرب می‌شوند.",
                "تکمیل جدول تناسب",
                r,
                VisualSpec.ProportionTableSpec(
                    topHeader = "تعداد",
                    bottomHeader = "قیمت",
                    columns = listOf("1" to "$unit", "2" to "${unit * 2}", "$targetQty" to "?")
                )
            )
        },
        // 33. Equivalent ratio missing second term (EASY)
        QuestionTemplate("rat_t33", "ratio", "equivalent", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimePair(r, 7)
            val k = r.nextInt(2, 8)
            val ans = b * k
            makeQ(
                "rat_t33", LearningModuleId.RATIO, "equivalent", DifficultyLevel.EASY,
                "r_eqm:$a:$b:$k",
                "عدد مناسب برای جای خالی در دو نسبت مساوی زیر کدام است؟",
                "$a : $b = ${a * k} : ?",
                ans.toString(),
                listOf("${b + k}", "${ans + a}", "${(ans - b).coerceAtLeast(1)}", "${a * k}"),
                listOf("عدد اول $k برابر شده است ($a × $k = ${a * k}).", "پس عدد دوم نیز $k برابر می‌شود: $b × $k = $ans."),
                "برای حفظ تساوی دو نسبت، هر دو جمله در یک عامل مشترک ضرب می‌شوند.",
                "یافتن جملهٔ مجهول در نسبت مساوی",
                r
            )
        },
        // 34. Map scale simple multiplication (EASY)
        QuestionTemplate("rat_t34", "ratio", "scale", DifficultyLevel.EASY) { r ->
            val perCm = listOf(10, 20, 25, 50, 100)[r.nextInt(5)]
            val cm = r.nextInt(2, 9)
            val realM = perCm * cm
            makeQ(
                "rat_t34", LearningModuleId.RATIO, "scale", DifficultyLevel.EASY,
                "r_sc_e:$perCm:$cm",
                "روی نقشه‌ای هر ۱ سانتی‌متر برابر $perCm متر است. فاصلهٔ $cm سانتی‌متری روی نقشه چند متر واقعی است؟",
                "$cm × $perCm",
                realM.toString(),
                listOf("${realM + perCm}", "${(realM - perCm).coerceAtLeast(1)}", "${cm + perCm}", "${realM * 2}"),
                listOf("هر سانتی‌متر برابر $perCm متر است.", "پس $cm سانتی‌متر = $cm × $perCm = $realM متر."),
                "فاصلهٔ واقعی برابر حاصل‌ضرب فاصلهٔ روی نقشه در مقدار واقعی هر سانتی‌متر است.",
                "مقیاس و نقشه",
                r,
                VisualSpec.ScaleMapDiagramSpec(cm, realM, perCm)
            )
        },
        // 35. Constant speed distance (EASY)
        QuestionTemplate("rat_t35", "ratio", "speed", DifficultyLevel.EASY) { r ->
            val speed = listOf(40, 50, 60, 70, 80, 90)[r.nextInt(6)]
            val hours = r.nextInt(2, 6)
            val dist = speed * hours
            makeQ(
                "rat_t35", LearningModuleId.RATIO, "speed", DifficultyLevel.EASY,
                "r_spd_e:$speed:$hours",
                "اتوبوسی با سرعت ثابت $speed کیلومتر بر ساعت حرکت می‌کند. در $hours ساعت چند کیلومتر طی می‌کند؟",
                "$speed × $hours",
                dist.toString(),
                listOf("${dist + speed}", "${dist - speed}", "${speed + hours}", "${dist + 10}"),
                listOf("مسافت = سرعت × زمان = $speed × $hours = $dist کیلومتر."),
                "در حرکت با سرعت ثابت، مسافت متناسب با زمان افزایش می‌یابد.",
                "رابطه سرعت و مسافت",
                r
            )
        },
        // 36. Inverse proportion — workers and days (MEDIUM)
        QuestionTemplate("rat_t36", "ratio", "inverse", DifficultyLevel.MEDIUM) { r ->
            val choices = listOf(
                Triple(2, 6, 3), Triple(2, 9, 3), Triple(3, 8, 4),
                Triple(4, 6, 3), Triple(4, 9, 6), Triple(6, 4, 8),
                Triple(3, 10, 5), Triple(5, 6, 3), Triple(4, 10, 8)
            )
            val (w1, d1, w2) = choices[r.nextInt(choices.size)]
            val d2 = (w1 * d1) / w2
            makeQ(
                "rat_t36", LearningModuleId.RATIO, "inverse", DifficultyLevel.MEDIUM,
                "r_inv:$w1:$d1:$w2",
                "اگر $w1 کارگر یک کار را در $d1 روز تمام کنند، $w2 کارگر با همان سرعت در چند روز آن کار را تمام می‌کنند؟",
                "$w1 × $d1 = $w2 × x",
                d2.toString(),
                listOf("${d2 + 2}", "${(d2 - 1).coerceAtLeast(1)}", "${(w2 * d1) / w1}", "${w1 + d1}"),
                listOf("این رابطه معکوس است؛ حجم کل کار = $w1 × $d1 = ${w1 * d1}.", "زمان جدید = ${w1 * d1} ÷ $w2 = $d2 روز."),
                "در تناسب معکوس حاصل‌ضرب دو کمیت ثابت می‌ماند.",
                "تناسب معکوس",
                r,
                VisualSpec.InverseProportionBarSpec(w1, d1, w2, d2)
            )
        },
        // 37. Inverse proportion — speed and time (MEDIUM)
        QuestionTemplate("rat_t37", "ratio", "inverse", DifficultyLevel.MEDIUM) { r ->
            val cases = listOf(
                Triple(60, 4, 80), Triple(50, 6, 75), Triple(40, 6, 80),
                Triple(60, 3, 90), Triple(80, 3, 60), Triple(100, 2, 50)
            )
            val (v1, t1, v2) = cases[r.nextInt(cases.size)]
            val dist = v1 * t1
            val t2 = dist / v2
            makeQ(
                "rat_t37", LearningModuleId.RATIO, "inverse", DifficultyLevel.MEDIUM,
                "r_inv_vt:$v1:$t1:$v2",
                "خودرویی با سرعت $v1 کیلومتر بر ساعت مسافتی را در $t1 ساعت می‌پیماید. با سرعت $v2 کیلومتر بر ساعت در چند ساعت به مقصد می‌رسد؟",
                "$v1 × $t1 = $v2 × t",
                t2.toString(),
                listOf("${t2 + 1}", "${(t2 - 1).coerceAtLeast(1)}", "${t1 + 2}", "${t1 * 2}"),
                listOf("مسافت کل ثابت است: $v1 × $t1 = $dist کیلومتر.", "زمان جدید = $dist ÷ $v2 = $t2 ساعت."),
                "برای مسافت ثابت، سرعت و زمان تناسب معکوس دارند.",
                "تناسب معکوس سرعت و زمان",
                r
            )
        },
        // 38. Unit rate comparison — better buy (MEDIUM)
        QuestionTemplate("rat_t38", "ratio", "unit_rate", DifficultyLevel.MEDIUM) { r ->
            val qtyA = listOf(2, 3, 4)[r.nextInt(3)]
            val rateA = r.nextInt(12, 22)
            val rateB = rateA + r.nextInt(2, 6)
            val qtyB = qtyA + 2
            val costA = qtyA * rateA
            val costB = qtyB * rateB
            makeQ(
                "rat_t38", LearningModuleId.RATIO, "unit_rate", DifficultyLevel.MEDIUM,
                "r_best:$qtyA:$costA:$qtyB:$costB",
                "بستهٔ اول ($qtyA عدد) $costA هزار تومان و بستهٔ دوم ($qtyB عدد) $costB هزار تومان است. قیمت واحد بستهٔ به‌صرفه‌تر چند هزار تومان است؟",
                "مقایسه {frac:$costA|$qtyA} و {frac:$costB|$qtyB}",
                rateA.toString(),
                listOf(rateB.toString(), "${rateA + 1}", "${costA}", "${costB}"),
                listOf("قیمت واحد بستهٔ اول: $costA ÷ $qtyA = $rateA.", "قیمت واحد بستهٔ دوم: $costB ÷ $qtyB = $rateB.", "بستهٔ اول ارزان‌تر است ($rateA < $rateB)."),
                "برای مقایسهٔ دو بسته با تعداد متفاوت، همیشه قیمت هر ۱ عدد را حساب می‌کنیم.",
                "مقایسه نرخ واحد",
                r
            )
        },
        // 39. Reverse map scale — find map length (MEDIUM)
        QuestionTemplate("rat_t39", "ratio", "scale", DifficultyLevel.MEDIUM) { r ->
            val perCm = listOf(20, 25, 40, 50, 100)[r.nextInt(5)]
            val mapCm = r.nextInt(3, 12)
            val realM = perCm * mapCm
            makeQ(
                "rat_t39", LearningModuleId.RATIO, "scale", DifficultyLevel.MEDIUM,
                "r_sc_inv:$perCm:$realM",
                "در نقشه‌ای هر ۱ سانتی‌متر نمایانگر $perCm متر است. فاصلهٔ واقعی $realM متر روی نقشه چند سانتی‌متر است؟",
                "{frac:$realM|$perCm}",
                mapCm.toString(),
                listOf("${mapCm + 2}", "${(mapCm - 1).coerceAtLeast(1)}", "${mapCm * 2}", "$perCm"),
                listOf("طول روی نقشه = فاصلهٔ واقعی ÷ مقیاس = $realM ÷ $perCm = $mapCm سانتی‌متر."),
                "برای تبدیل فاصلهٔ واقعی به فاصلهٔ روی نقشه، بر مقیاس هر سانتی‌متر تقسیم می‌کنیم.",
                "یافتن طول روی نقشه از مقیاس",
                r,
                VisualSpec.ScaleMapDiagramSpec(mapCm, realM, perCm)
            )
        },
        // 40. Two-step inverse proportion word problem (HARD)
        QuestionTemplate("rat_t40", "ratio", "inverse_hard", DifficultyLevel.HARD) { r ->
            val pairs = listOf(
                Triple(6, 10, 4), Triple(4, 15, 6), Triple(5, 12, 10),
                Triple(8, 9, 4), Triple(6, 8, 2), Triple(10, 6, 5)
            )
            val (w1, d1, addW) = pairs[r.nextInt(pairs.size)]
            val totalW = w1 + addW
            val work = w1 * d1
            if (work % totalW != 0) {
                val safeW1 = 6; val safeD1 = 10; val safeAdd = 4; val safeW2 = 10; val safeAns = 6
                makeQ(
                    "rat_t40", LearningModuleId.RATIO, "inverse_hard", DifficultyLevel.HARD,
                    "r_inv_add:$safeW1:$safeD1:$safeAdd",
                    "اگر $safeW1 کارگر ساختمانی را در $safeD1 روز بسازند و $safeAdd کارگر دیگر به آن‌ها اضافه شود، کل کار در چند روز تمام می‌شود؟",
                    "$safeW1 × $safeD1 = ($safeW1 + $safeAdd) × x",
                    safeAns.toString(),
                    listOf("10", "8", "5", "4"),
                    listOf("تعداد کل کارگران: ۶ + ۴ = ۱۰ نفر.", "زمان جدید: (۶ × ۱۰) ÷ ۱۰ = ۶ روز."),
                    "ابتدا تعداد جدید کارگران را با اضافه‌کردن نفرهای تازه حساب می‌کنیم.",
                    "مسئله ترکیبی تناسب معکوس",
                    r,
                    VisualSpec.InverseProportionBarSpec(safeW1, safeD1, safeW2, safeAns)
                )
            } else {
                val d2 = work / totalW
                makeQ(
                    "rat_t40", LearningModuleId.RATIO, "inverse_hard", DifficultyLevel.HARD,
                    "r_inv_add:$w1:$d1:$addW",
                    "اگر $w1 کارگر کاری را در $d1 روز انجام دهند و $addW کارگر دیگر اضافه شود، کار در چند روز تمام می‌شود؟",
                    "$w1 × $d1 = ($w1 + $addW) × x",
                    d2.toString(),
                    listOf("${d1}", "${d2 + 2}", "${(d2 - 1).coerceAtLeast(1)}", "${work / addW}"),
                    listOf("تعداد جدید کارگران: $w1 + $addW = $totalW نفر.", "حجم کل کار: $w1 × $d1 = $work.", "زمان جدید: $work ÷ $totalW = $d2 روز."),
                    "با اضافه‌شدن کارگران، زمان انجام همان کار به‌صورت معکوس کاهش می‌یابد.",
                    "مسئله ترکیبی تناسب معکوس",
                    r,
                    VisualSpec.InverseProportionBarSpec(w1, d1, totalW, d2)
                )
            }
        }
    )

    // =========================================================================
    // PERCENTAGE EXTRA: +2 EASY, +3 MEDIUM, +5 HARD => Total 40 (16E / 14M / 10H)
    // =========================================================================
    val extraPercentageTemplates: List<QuestionTemplate> = listOf(
        // 31. Simple 50% shortcut (EASY)
        QuestionTemplate("pct_t31", "percentage", "shortcut", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(10, 95) * 2
            val ans = n / 2
            makeQ(
                "pct_t31", LearningModuleId.PERCENTAGE, "shortcut", DifficultyLevel.EASY,
                "p_50:$n",
                "۵۰٪ از عدد $n برابر چند است؟",
                "50% × $n",
                ans.toString(),
                listOf("${ans + 5}", "${(ans - 5).coerceAtLeast(1)}", "${n - 50}", "$n"),
                listOf("۵۰٪ یعنی دقیقاً نصف عدد: $n ÷ 2 = $ans."),
                "برای محاسبهٔ ذهنی ۵۰ درصد، عدد را نصف می‌کنیم.",
                "محاسبه ذهنی ۵۰ درصد",
                r,
                VisualSpec.PercentageGridSpec(50, "۵۰٪ = نصف کل")
            )
        },
        // 32. Simple pie chart degree (EASY)
        QuestionTemplate("pct_t32", "percentage", "pie_chart", DifficultyLevel.EASY) { r ->
            val options = listOf(10 to 36, 20 to 72, 25 to 90, 30 to 108, 40 to 144, 50 to 180, 75 to 270)
            val (p, deg) = options[r.nextInt(options.size)]
            makeQ(
                "pct_t32", LearningModuleId.PERCENTAGE, "pie_chart", DifficultyLevel.EASY,
                "p_pie_e:$p",
                "در نمودار دایره‌ای، قطاع مربوط به $p٪ چند درجه است؟",
                "$p% × 360°",
                "${deg}°",
                listOf("${p}°", "${(deg + 36).coerceAtMost(350)}°", "${(deg - 18).coerceAtLeast(10)}°", "${360 - deg}°"),
                listOf("هر ۱٪ برابر ۳/۶ درجه است.", "$p × 3.6 = ${deg}°."),
                "برای تبدیل درصد به زاویه مرکزی، آن را در ۳/۶ ضرب می‌کنیم.",
                "زاویه مرکزی در نمودار دایره‌ای",
                r,
                VisualSpec.PercentPieChartSpec(listOf("بخش مورد نظر" to p, "باقیمانده" to (100 - p)))
            )
        },
        // 33. Profit selling price (MEDIUM)
        QuestionTemplate("pct_t33", "percentage", "profit", DifficultyLevel.MEDIUM) { r ->
            val cost = listOf(40, 60, 80, 100, 120, 160, 200, 400)[r.nextInt(8)]
            val p = listOf(10, 20, 25, 30, 40, 50)[r.nextInt(6)]
            val profit = (cost * p) / 100
            val sell = cost + profit
            makeQ(
                "pct_t33", LearningModuleId.PERCENTAGE, "profit", DifficultyLevel.MEDIUM,
                "p_prof:$cost:$p",
                "فروشنده‌ای کالایی را $cost هزار تومان می‌خرد و با $p٪ سود می‌فروشد. قیمت فروش چند هزار تومان است؟",
                "$cost + ($p% × $cost)",
                sell.toString(),
                listOf("$profit", "${cost - profit}", "${sell + 10}", "${cost + p}"),
                listOf("سود: $p٪ از $cost = $profit هزار تومان.", "قیمت فروش: $cost + $profit = $sell هزار تومان."),
                "قیمت فروش برابر جمع قیمت خرید و مقدار سود است.",
                "محاسبه قیمت فروش با سود",
                r,
                VisualSpec.PercentChangeBarSpec(cost, sell, "سود $p٪ روی $cost")
            )
        },
        // 34. Pie chart degree to percent (MEDIUM)
        QuestionTemplate("pct_t34", "percentage", "pie_chart", DifficultyLevel.MEDIUM) { r ->
            val pairs = listOf(36 to 10, 54 to 15, 72 to 20, 90 to 25, 108 to 30, 126 to 35, 144 to 40, 180 to 50, 216 to 60)
            val (deg, p) = pairs[r.nextInt(pairs.size)]
            makeQ(
                "pct_t34", LearningModuleId.PERCENTAGE, "pie_chart", DifficultyLevel.MEDIUM,
                "p_pie_inv:$deg",
                "اگر زاویه مرکزی یک بخش در نمودار دایره‌ای ${deg}° باشد، این بخش چند درصد کل است؟",
                "{frac:$deg|360} × 100%",
                "$p%",
                listOf("${deg}%", "${p + 10}%", "${(p - 5).coerceAtLeast(1)}%", "${100 - p}%"),
                listOf("نسبت به کل دایره: $deg ÷ 360.", "با ضرب در ۱۰۰٪ برابر $p٪ می‌شود."),
                "در نمودار دایره‌ای، تقسیم زاویه بر ۳/۶ درصد مربوطه را می‌دهد.",
                "تبدیل زاویه نمودار دایره‌ای به درصد",
                r,
                VisualSpec.PercentPieChartSpec(listOf("بخش معلوم" to p, "سایر" to (100 - p)))
            )
        },
        // 35. Percentage decrease rate (MEDIUM)
        QuestionTemplate("pct_t35", "percentage", "percent_change_rate", DifficultyLevel.MEDIUM) { r ->
            val oldV = listOf(40, 60, 80, 100, 120, 200, 400)[r.nextInt(7)]
            val p = listOf(10, 20, 25, 30, 50)[r.nextInt(5)]
            val delta = (oldV * p) / 100
            val newV = oldV - delta
            makeQ(
                "pct_t35", LearningModuleId.PERCENTAGE, "percent_change_rate", DifficultyLevel.MEDIUM,
                "p_dec_r:$oldV->$newV",
                "قیمت کالایی از $oldV هزار تومان به $newV هزار تومان کاهش یافته است. چند درصد تخفیف داشته است؟",
                "{frac:$oldV − $newV|$oldV} × 100%",
                "$p%",
                listOf("$delta%", "${p + 10}%", "${(p - 5).coerceAtLeast(1)}%", "${100 - p}%"),
                listOf("میزان کاهش: $oldV − $newV = $delta.", "درصد کاهش: ($delta ÷ $oldV) × 100٪ = $p٪."),
                "درصد کاهش همواره نسبت به قیمت اولیه ($oldV) محاسبه می‌شود.",
                "محاسبه درصد کاهش",
                r,
                VisualSpec.PercentChangeBarSpec(oldV, newV)
            )
        },
        // 36. Successive discounts (HARD)
        QuestionTemplate("pct_t36", "percentage", "successive", DifficultyLevel.HARD) { r ->
            val cases = listOf(
                Triple(100, 10, 10), Triple(100, 20, 10), Triple(100, 20, 20), Triple(100, 10, 20),
                Triple(200, 10, 20), Triple(200, 20, 20), Triple(200, 25, 20), Triple(200, 25, 10),
                Triple(400, 25, 10), Triple(400, 25, 20), Triple(400, 20, 10), Triple(400, 10, 20)
            )
            val (base, d1, d2) = cases[r.nextInt(cases.size)]
            val after1 = base - (base * d1) / 100
            val finalV = after1 - (after1 * d2) / 100
            val naive = base - (base * (d1 + d2)) / 100
            makeQ(
                "pct_t36", LearningModuleId.PERCENTAGE, "successive", DifficultyLevel.HARD,
                "p_sdisc:$base:$d1:$d2",
                "کالایی به قیمت $base هزار تومان ابتدا $d1٪ تخفیف و سپس روی قیمت جدید $d2٪ تخفیف دوباره می‌خورد. قیمت نهایی چقدر است؟",
                "$base × ${100 - d1}% × ${100 - d2}%",
                finalV.toString(),
                listOf(naive.toString(), after1.toString(), "${finalV + 10}", "${(finalV - 5).coerceAtLeast(1)}"),
                listOf("بعد از تخفیف اول: $after1 هزار تومان.", "تخفیف دوم روی $after1 اعمال می‌شود: $finalV هزار تومان."),
                "تخفیف دوباره برابر جمع دو درصد تخفیف نیست؛ تخفیف دوم روی قیمت کاهش‌یافته محاسبه می‌شود.",
                "تخفیف متوالی (درصد دوباره)",
                r,
                VisualSpec.PercentChangeBarSpec(base, finalV, "تخفیف متوالی $d1٪ و سپس $d2٪")
            )
        },
        // 37. Net percent change of +P% then -P% (HARD)
        QuestionTemplate("pct_t37", "percentage", "successive", DifficultyLevel.HARD) { r ->
            val p = listOf(10, 20, 30, 40, 50)[r.nextInt(5)]
            val netLoss = (p * p) / 100
            val ans = "$netLoss٪ کاهش"
            makeQ(
                "pct_t37", LearningModuleId.PERCENTAGE, "successive", DifficultyLevel.HARD,
                "p_sym_chg:$p",
                "اگر قیمتی ابتدا $p٪ افزایش یابد و سپس قیمت جدید $p٪ کاهش پیدا کند، تغییر خالص نسبت به قیمت اولیه کدام است؟",
                "+$p% → −$p%",
                ans,
                listOf("بدون تغییر (۰٪)", "$netLoss٪ افزایش", "${p}٪ کاهش", "${netLoss * 2}٪ کاهش"),
                listOf("فرض کن قیمت اولیه ۱۰۰ است.", "بعد از +$p٪: ${100 + p}.", "بعد از −$p٪: ${100 - netLoss}، یعنی $netLoss٪ کاهش."),
                "افزایش و کاهش هم‌درصد متوالی همیشه باعث کاهش خالص برابر (P² ÷ 100) درصد می‌شود.",
                "تحلیل درصد دوباره متقارن",
                r,
                VisualSpec.PercentChangeBarSpec(100, 100 - netLoss)
            )
        },
        // 38. Discount then tax (HARD)
        QuestionTemplate("pct_t38", "percentage", "tax_discount", DifficultyLevel.HARD) { r ->
            val base = listOf(100, 200, 400, 500)[r.nextInt(4)]
            val disc = listOf(10, 20)[r.nextInt(2)]
            val tax = 10
            val afterDisc = base - (base * disc) / 100
            val finalV = afterDisc + (afterDisc * tax) / 100
            val naive = base - (base * (disc - tax)) / 100
            makeQ(
                "pct_t38", LearningModuleId.PERCENTAGE, "tax_discount", DifficultyLevel.HARD,
                "p_dt:$base:$disc:$tax",
                "کالایی به قیمت $base هزار تومان ابتدا $disc٪ تخفیف می‌خورد و سپس $tax٪ مالیات به مبلغ جدید اضافه می‌شود. مبلغ نهایی چند است؟",
                "$base → −$disc% → +$tax%",
                finalV.toString(),
                listOf(naive.toString(), afterDisc.toString(), "${finalV + 10}", "${base + (base * tax / 100)}"),
                listOf("قیمت پس از تخفیف: $afterDisc هزار تومان.", "مالیات روی $afterDisc: ${(afterDisc * tax) / 100}.", "مبلغ نهایی: $finalV هزار تومان."),
                "ابتدا تخفیف و سپس مالیات روی قیمت پس از تخفیف اعمال می‌شود.",
                "ترکیب تخفیف و مالیات",
                r
            )
        },
        // 39. Find original price before increase (HARD)
        QuestionTemplate("pct_t39", "percentage", "find_orig_increase", DifficultyLevel.HARD) { r ->
            val p = listOf(10, 20, 25, 50)[r.nextInt(4)]
            val orig = r.nextInt(2, 12) * 20
            val newVal = (orig * (100 + p)) / 100
            makeQ(
                "pct_t39", LearningModuleId.PERCENTAGE, "find_orig_increase", DifficultyLevel.HARD,
                "p_oin:$orig:$p",
                "قیمت کتابی پس از $p٪ افزایش به $newVal هزار تومان رسیده است. قیمت اولیهٔ کتاب چند هزار تومان بوده است؟",
                "x × ${100 + p}% = $newVal",
                orig.toString(),
                listOf("${newVal - (newVal * p / 100)}", "${newVal - p}", "${orig + 20}", "${(orig - 10).coerceAtLeast(10)}"),
                listOf("قیمت جدید برابر ${100 + p}٪ قیمت اولیه است.", "قیمت اولیه = ($newVal × 100) ÷ ${100 + p} = $orig."),
                "برای بازگشت به قیمت پیش از افزایش، نباید P٪ را از قیمت جدید کم کرد.",
                "یافتن قیمت اولیه پیش از افزایش",
                r,
                VisualSpec.PercentChangeBarSpec(orig, newVal)
            )
        },
        // 40. Reverse whole with decimal/non-trivial percent (HARD)
        QuestionTemplate("pct_t40", "percentage", "find_whole", DifficultyLevel.HARD) { r ->
            val p = listOf(15, 30, 40, 60, 75, 80)[r.nextInt(6)]
            val k = r.nextInt(2, 12)
            val whole = 20 * k
            val part = (whole * p) / 100
            if (part * 100 != whole * p) {
                val sw = 200; val sp = 30; val sPart = 60
                makeQ(
                    "pct_t40", LearningModuleId.PERCENTAGE, "find_whole", DifficultyLevel.HARD,
                    "p_wh_h:$sp:$sPart",
                    "اگر $sp٪ ظرفیت یک سالن برابر $sPart صندلی باشد، کل ظرفیت سالن چند صندلی است؟",
                    "{frac:$sPart × 100|$sp}",
                    sw.toString(),
                    listOf("180", "220", "140", "120"),
                    listOf("کل = (۶۰ × ۱۰۰) ÷ ۳۰ = ۲۰۰ صندلی."),
                    "کل همیشه از تقسیم مقدار جزء بر نسبت درصدی به دست می‌آید.",
                    "یافتن کل از روی درصد",
                    r
                )
            } else {
                val ansBd = DecimalMath.formatClean(BigDecimal(whole))
                makeQ(
                    "pct_t40", LearningModuleId.PERCENTAGE, "find_whole", DifficultyLevel.HARD,
                    "p_wh_h:$p:$part",
                    "اگر $p٪ از کل دانش‌آموزان یک مدرسه ($part نفر) عضو تیم ورزش باشند، کل دانش‌آموزان چند نفرند؟",
                    "{frac:$part × 100|$p}",
                    ansBd,
                    listOf("${part + p}", "${whole + 20}", "${(whole - 20).coerceAtLeast(10)}", "${part * 2}"),
                    listOf("کل = ($part × 100) ÷ $p = $whole نفر."),
                    "با حل تناسب $p/100 = $part/x مقدار کل پیدا می‌شود.",
                    "مسئله معکوس درصد",
                    r
                )
            }
        }
    )
}
