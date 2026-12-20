package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.NumberSystem
import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object Phase8TemplatesM27M28 {

    private fun q(
        tId: String,
        mod: String,
        skill: String,
        diff: DifficultyLevel,
        fp: String,
        prompt: String,
        expr: String?,
        choices: Pair<List<String>, Int>,
        steps: List<String>,
        explanation: String,
        visual: VisualSpec? = null
    ) = GeneratedQuestion(
        id = "${tId}_${fp.hashCode()}",
        templateId = tId,
        moduleKey = mod,
        skillTag = skill,
        difficulty = diff,
        semanticFingerprint = fp,
        prompt = prompt,
        mathExpression = expr,
        options = choices.first,
        correctOptionIndex = choices.second,
        steps = steps,
        explanation = explanation,
        visual = visual
    )

    // =========================================================================
    // LEVEL_27: STATISTICS_PROBABILITY — 30 parametric templates
    // =========================================================================
    val statisticsProbabilityTemplates: List<QuestionTemplate> = buildList {
        val m = "statistics_probability"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        addT("sp_01", "mean", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 12)
            val b = r.nextInt(2, 12)
            val c = (3 - (a + b) % 3) % 3 + r.nextInt(1, 4) * 3
            val list = listOf(a, b, c)
            val mean = list.sum() / 3
            q("sp_01", m, "mean", DifficultyLevel.EASY, "mn3:${list.sorted()}",
                "میانگین این ۳ داده چیست؟", list.joinToString(" , "),
                ChoiceBuilder.buildNumericChoices(mean.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("مجموع = ${list.sum()}. میانگین = ${list.sum()} ÷ 3 = $mean."), "میانگین برابر $mean است.")
        }
        addT("sp_02", "mean", DifficultyLevel.MEDIUM) { r ->
            val base = r.nextInt(5, 18)
            val d = r.nextInt(1, 4)
            val list = listOf(base - d, base, base + d, base + 2 * d)
            val summary = Phase8GeometryStatsSetsMath.summarizeData(list)!!
            q("sp_02", m, "mean", DifficultyLevel.MEDIUM, "mn4:${summary.sortedValues}",
                "میانگین ۴ دادهٔ زیر کدام است؟", list.shuffled(r).joinToString(" , "),
                ChoiceBuilder.buildChoices(summary.mean.toDecimalString(),
                    listOf(Rational.of(summary.mean.numerator.toLong() + 1, summary.mean.denominator.toLong()).toDecimalString(),
                        "${base + d}", "${base - d}"), r),
                listOf("مجموع = ${summary.sum} و تعداد = 4."), "میانگین = ${summary.mean.toDecimalString()}.")
        }
        addT("sp_03", "mean_inv", DifficultyLevel.HARD) { r ->
            val mean = r.nextInt(8, 18)
            val a = r.nextInt(5, mean)
            val b = r.nextInt(5, mean)
            val missing = (3 * mean - a - b).toLong()
            q("sp_03", m, "mean_inv", DifficultyLevel.HARD, "mn_inv:$mean:$a:$b",
                "میانگین ۳ عدد برابر $mean است. اگر دوتا $a و $b باشند، سومی چند است؟", null,
                ChoiceBuilder.buildNumericChoices(missing, listOf(-2L, 2L, 1L, -1L), r),
                listOf("مجموع کل = 3 × $mean = ${3 * mean}.", "عدد سوم = ${3 * mean} − ${a + b} = $missing."),
                "عدد سوم برابر $missing است.")
        }
        addT("sp_04", "median", DifficultyLevel.EASY) { r ->
            val list = List(5) { r.nextInt(1, 20) }.sorted()
            val med = list[2].toLong()
            q("sp_04", m, "median", DifficultyLevel.EASY, "med5:$list",
                "میانه داده‌های زیر کدام است؟", list.shuffled(r).joinToString(" , "),
                ChoiceBuilder.buildNumericChoices(med, listOf(-1L, 1L, 2L, -2L), r),
                listOf("مرتب‌شده: ${list.joinToString(" , ")}.", "عدد وسط برابر $med است."), "میانه = $med.")
        }
        addT("sp_05", "median", DifficultyLevel.MEDIUM) { r ->
            val list = List(4) { r.nextInt(2, 20) }.sorted()
            val med = Rational.of(list[1] + list[2], 2)
            q("sp_05", m, "median", DifficultyLevel.MEDIUM, "med4:$list",
                "میانه این ۴ داده (پس از مرتب‌سازی) کدام است؟", list.shuffled(r).joinToString(" , "),
                ChoiceBuilder.buildChoices(med.toDecimalString(),
                    listOf("${list[1]}", "${list[2]}", "${list[0] + 1}"), r),
                listOf("مرتب‌شده: ${list.joinToString(" , ")}.", "میانگین دو عدد وسط (${list[1]} و ${list[2]}) = ${med.toDecimalString()}."),
                "میانه برابر ${med.toDecimalString()} است.")
        }
        addT("sp_06", "mode", DifficultyLevel.EASY) { r ->
            val mode = r.nextInt(2, 15)
            val others = listOf(mode + 2, mode - 1, mode + 4).filter { it > 0 }
            val list = (listOf(mode, mode, mode) + others.take(3)).shuffled(r)
            q("sp_06", m, "mode", DifficultyLevel.EASY, "mod:$mode:$others",
                "نما (مد) داده‌های زیر کدام است؟", list.joinToString(" , "),
                ChoiceBuilder.buildNumericChoices(mode.toLong(), listOf(1L, -1L, 2L, 4L), r),
                listOf("عدد $mode بیشتر از بقیه تکرار شده است (۳ بار)."), "نما برابر $mode است.")
        }
        addT("sp_07", "range", DifficultyLevel.EASY) { r ->
            val minV = r.nextInt(2, 15)
            val maxV = minV + r.nextInt(8, 25)
            val list = listOf(minV, minV + 3, minV + 5, maxV - 2, maxV).shuffled(r)
            val rng = (maxV - minV).toLong()
            q("sp_07", m, "range", DifficultyLevel.EASY, "rng:$minV:$maxV",
                "دامنه تغییرات داده‌های زیر چند است؟", list.joinToString(" , "),
                ChoiceBuilder.buildNumericChoices(rng, listOf(-2L, 2L, 1L, -1L), r),
                listOf("بیشترین داده ($maxV) − کمترین داده ($minV) = $rng."), "دامنه تغییرات برابر $rng است.")
        }
        addT("sp_08", "freq", DifficultyLevel.EASY) { r ->
            val v1 = r.nextInt(1, 5)
            val v2 = r.nextInt(1, 5)
            val v3 = r.nextInt(1, 5)
            val total = (v1 + v2 + v3).toLong()
            q("sp_08", m, "freq", DifficultyLevel.EASY, "frq:$v1:$v2:$v3",
                "در نمودار ستونی زیر، مجموع فراوانی همه دسته‌ها چند است؟", null,
                ChoiceBuilder.buildNumericChoices(total, listOf(-1L, 1L, 2L, -2L), r),
                listOf("$v1 + $v2 + $v3 = $total."), "مجموع کل داده‌ها برابر $total است.",
                VisualSpec.BarChartSpec(listOf("الف" to v1, "ب" to v2, "پ" to v3), "فراوانی سه دسته"))
        }
        addT("sp_09", "freq", DifficultyLevel.MEDIUM) { r ->
            val f1 = r.nextInt(1, 4)
            val f2 = r.nextInt(5, 8)
            val f3 = r.nextInt(1, 4)
            q("sp_09", m, "freq", DifficultyLevel.MEDIUM, "frq_max:$f1:$f2:$f3",
                "کدام دسته در نمودار زیر بیشترین فراوانی را دارد؟", null,
                ChoiceBuilder.buildChoices("دسته ب", listOf("دسته الف", "دسته پ", "همه برابرند"), r),
                listOf("ستون ب با ارتفاع $f2 بلندترین است."), "پاسخ: دسته ب.",
                VisualSpec.BarChartSpec(listOf("الف" to f1, "ب" to f2, "پ" to f3), "مقایسه فراوانی"))
        }
        addT("sp_10", "prob_die", DifficultyLevel.EASY) { r ->
            val target = r.nextInt(1, 7)
            q("sp_10", m, "prob_die", DifficultyLevel.EASY, "die:$target",
                "در پرتاب یک تاس استاندارد ۶وجهی، احتمال آمدن عدد $target چیست؟", null,
                ChoiceBuilder.buildChoices("1/6", listOf("1/3", "1/2", "$target/6".let { if (it == "1/6") "2/6" else it }), r),
                listOf("فضای نمونه ۶ حالت دارد و فقط ۱ حالت مطلوب است."), "P = 1/6.")
        }
        addT("sp_11", "prob_die", DifficultyLevel.EASY) { r ->
            val isEven = r.nextBoolean()
            val label = if (isEven) "زوج" else "فرد"
            q("sp_11", m, "prob_die", DifficultyLevel.EASY, "die_par:$label",
                "در پرتاب یک تاس، احتمال آمدن عدد $label کدام است؟", null,
                ChoiceBuilder.buildChoices("1/2", listOf("1/3", "1/6", "2/3"), r),
                listOf("۳ حالت مطلوب از ۶ حالت ممکن داریم: 3/6 = 1/2."), "احتمال برابر 1/2 است.")
        }
        addT("sp_12", "prob_die", DifficultyLevel.MEDIUM) { r ->
            val thresh = r.nextInt(2, 5)
            val fav = 6 - thresh
            val p = Rational.of(fav, 6)
            q("sp_12", m, "prob_die", DifficultyLevel.MEDIUM, "die_gt:$thresh",
                "در پرتاب تاس، احتمال آمدن عددی بزرگ‌تر از $thresh چیست؟", null,
                ChoiceBuilder.buildChoices(p.toDisplayString(),
                    listOf(Rational.of(thresh, 6).toDisplayString(), "1/6", "5/6"), r),
                listOf("حالت‌های مطلوب: $fav از 6."), "ساده‌شده: ${p.toDisplayString()}.")
        }
        addT("sp_13", "prob_bag", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(2, 6)
            val p = Rational.of(a, a + b)
            q("sp_13", m, "prob_bag", DifficultyLevel.EASY, "bag:$a:$b",
                "کیسه‌ای $a مهره آبی و $b مهره صورتی دارد. احتمال انتخاب مهره آبی چیست؟", null,
                ChoiceBuilder.buildChoices(p.toDisplayString(),
                    listOf(Rational.of(b, a + b).toDisplayString(), Rational.of(a, b).toDisplayString(), "1/${a + b}"), r),
                listOf("کل مهره‌ها = ${a + b}. مطلوب = $a."), "P = ${p.toDisplayString()}.")
        }
        addT("sp_14", "prob_bag", DifficultyLevel.MEDIUM) { r ->
            val red = r.nextInt(1, 5)
            val blue = r.nextInt(1, 5)
            val green = r.nextInt(1, 5)
            val tot = red + blue + green
            val p = Rational.of(red + blue, tot)
            q("sp_14", m, "prob_bag", DifficultyLevel.MEDIUM, "bag3:$red:$blue:$green",
                "در جعبه‌ای $red مهره قرمز، $blue آبی و $green سبز است. احتمال اینکه مهره سبز نباشد چیست؟", null,
                ChoiceBuilder.buildChoices(p.toDisplayString(),
                    listOf(Rational.of(green, tot).toDisplayString(), Rational.of(red, tot).toDisplayString(), "1"), r),
                listOf("غیرسبزها = $red + $blue = ${red + blue} از $tot."), "P = ${p.toDisplayString()}.")
        }
        addT("sp_15", "prob_cert", DifficultyLevel.EASY) { r ->
            val sides = r.nextInt(4, 12)
            q("sp_15", m, "prob_cert", DifficultyLevel.EASY, "imp:$sides",
                "روی کارتی اعداد 1 تا $sides است. احتمال انتخاب عدد ${sides + 1} چیست؟", null,
                ChoiceBuilder.buildChoices("0", listOf("1", "1/$sides", "1/2"), r),
                listOf("این پیشامد ناممکن است."), "احتمال پیشامد ناممکن برابر 0 است.")
        }
        addT("sp_16", "prob_cert", DifficultyLevel.EASY) { r ->
            val sides = r.nextInt(4, 12)
            q("sp_16", m, "prob_cert", DifficultyLevel.EASY, "crt:$sides",
                "از بین اعداد 1 تا $sides، احتمال انتخاب عددی کمتر از ${sides + 5} چیست؟", null,
                ChoiceBuilder.buildChoices("1", listOf("0", "1/2", "$sides/${sides + 5}"), r),
                listOf("همه حالت‌ها مطلوب هستند (پیشامد حتمی)."), "احتمال پیشامد حتمی برابر 1 است.")
        }
        addT("sp_17", "sample_space", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(1, 5)
            val ans = (2 * n).let { if (n == 2) 4 else if (n == 1) 2 else if (n == 3) 8 else 16 }.toLong()
            q("sp_17", m, "sample_space", DifficultyLevel.MEDIUM, "coin:$n",
                "در پرتاب $n سکه سالم، فضای نمونه چند عضو دارد؟", "2${if (n > 1) "^$n" else ""}",
                ChoiceBuilder.buildChoices("$ans", listOf("${n * 2}", "${ans + 2}", "${maxOf(1L, ans - 1)}"), r),
                listOf("هر سکه 2 حالت دارد؛ پس 2^$n = $ans."), "تعداد حالت‌ها برابر $ans است.")
        }
        addT("sp_18", "sample_space", DifficultyLevel.EASY) { r ->
            val c1 = r.nextInt(2, 5)
            val c2 = r.nextInt(2, 5)
            val ans = (c1 * c2).toLong()
            q("sp_18", m, "sample_space", DifficultyLevel.EASY, "ss_p:$c1:$c2",
                "با $c1 پیراهن و $c2 شلوار، چند ترکیب لباس متفاوت می‌توان ساخت؟", "$c1 × $c2",
                ChoiceBuilder.buildNumericChoices(ans, listOf((c1 + c2 - ans).toLong(), 1L, -1L, 2L), r),
                listOf("اصل ضرب: $c1 × $c2 = $ans."), "پاسخ برابر $ans ترکیب است.")
        }
        addT("sp_19", "prob_compare", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(4, 8)
            val c = r.nextInt(1, 3)
            val d = r.nextInt(6, 10)
            val r1 = Rational.of(a, b)
            val r2 = Rational.of(c, d)
            val ans = when {
                r1 > r2 -> "پیشامد اول ($r1)"
                r2 > r1 -> "پیشامد دوم ($r2)"
                else -> "هر دو برابرند"
            }
            q("sp_19", m, "prob_compare", DifficultyLevel.MEDIUM, "pcmp:$a:$b:$c:$d",
                "کدام پیشامد احتمال بیشتری دارد؟", "$r1  یا  $r2",
                ChoiceBuilder.buildChoices(ans, listOf("پیشامد اول ($r1)", "پیشامد دوم ($r2)", "هر دو برابرند", "قابل مقایسه نیست"), r),
                listOf("مقایسه دو کسر $r1 و $r2."), "پاسخ: $ans.")
        }
        addT("sp_20", "prob_comp", DifficultyLevel.HARD) { r ->
            val den = r.nextInt(4, 10)
            val num = r.nextInt(1, den - 1)
            val p = Rational.of(num, den)
            val comp = Rational.ONE - p
            q("sp_20", m, "prob_comp", DifficultyLevel.HARD, "pcomp:${p.toCanonicalKey()}",
                "اگر احتمال وقوع پیشامد A برابر $p باشد، احتمال عدم وقوع آن چیست؟", "1 − $p",
                ChoiceBuilder.buildChoices(comp.toDisplayString(), listOf(p.toDisplayString(), "1", "0"), r),
                listOf("احتمال متمم = 1 − $p = ${comp.toDisplayString()}."), "پاسخ ${comp.toDisplayString()} است.")
        }
        addT("sp_21", "range", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(2, 8)
            val b = r.nextInt(3, 12)
            val rng = (b - a).toLong()
            q("sp_21", m, "range", DifficultyLevel.MEDIUM, "rngn:$a:$b",
                "دامنه تغییرات دماهای $a، 0، 4 و $b درجه چند است؟", "$b − ($a)",
                ChoiceBuilder.buildNumericChoices(rng, listOf(-2L, 2L, (b + a - rng).toLong(), 1L), r),
                listOf("بیشترین − کمترین = $b − ($a) = $rng."), "دامنه تغییرات $rng درجه است.")
        }
        addT("sp_22", "mean", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 10)
            val list = listOf(k, k + 2, k + 4, k + 6, k + 8)
            val mean = (k + 4).toLong()
            q("sp_22", m, "mean", DifficultyLevel.EASY, "mn_sym:$k",
                "میانگین این دنباله منظم چند است؟", list.joinToString(" , "),
                ChoiceBuilder.buildNumericChoices(mean, listOf(-2L, 2L, 1L, -1L), r),
                listOf("در داده‌های متقارن میانگین برابر داده وسط است."), "میانگین برابر $mean است.")
        }
        addT("sp_23", "rel_freq", DifficultyLevel.HARD) { r ->
            val total = listOf(10, 20, 25, 50).random(r)
            val fav = r.nextInt(2, total / 2)
            val pct = (fav * 100) / total
            q("sp_23", m, "rel_freq", DifficultyLevel.HARD, "rf:$fav:$total",
                "در یک آزمایش $total بار تکرار شده، رویداد A دقیقاً $fav بار رخ داده است. فراوانی نسبی آن چند درصد است؟", null,
                ChoiceBuilder.buildNumericChoices(pct.toLong(), listOf(-5L, 5L, 10L, -10L), r) { "$it٪" },
                listOf("($fav ÷ $total) × 100 = $pct٪."), "فراوانی نسبی برابر $pct٪ است.")
        }
        addT("sp_24", "median", DifficultyLevel.MEDIUM) { r ->
            val list = List(7) { r.nextInt(1, 25) }.sorted()
            val med = list[3].toLong()
            q("sp_24", m, "median", DifficultyLevel.MEDIUM, "med7:$list",
                "میانهٔ ۷ داده زیر کدام است؟", list.shuffled(r).joinToString(" , "),
                ChoiceBuilder.buildNumericChoices(med, listOf(-1L, 1L, 2L, -2L), r),
                listOf("پس از مرتب‌سازی، عدد چهارم میانه است: $med."), "میانه برابر $med است.")
        }
        addT("sp_25", "mode", DifficultyLevel.MEDIUM) { r ->
            val base = r.nextInt(2, 10)
            val list = listOf(base, base + 1, base + 2, base + 3, base + 4).shuffled(r)
            q("sp_25", m, "mode", DifficultyLevel.MEDIUM, "nomod:$base",
                "در داده‌های زیر که هر کدام یک بار آمده‌اند، وضعیت «نما» چیست؟", list.joinToString(" , "),
                ChoiceBuilder.buildChoices("نما ندارد", listOf("$base", "${base + 2}", "${base + 4}"), r),
                listOf("هیچ عددی بیش از یک بار تکرار نشده است."), "وقتی همه فراوانی‌ها برابر ۱ باشد داده نما ندارد.")
        }
        addT("sp_26", "prob_die", DifficultyLevel.HARD) { r ->
            q("sp_26", m, "prob_die", DifficultyLevel.HARD, "die_prime:${r.nextInt(1, 50)}",
                "در پرتاب یک تاس استاندارد، احتمال آمدن عدد اول کدام است؟", "S = {1,2,3,4,5,6}",
                ChoiceBuilder.buildChoices("1/2", listOf("2/3", "1/3", "1/6"), r),
                listOf("اعداد اول تاس: {2, 3, 5} (عدد 1 اول نیست!). پس 3/6 = 1/2."), "احتمال برابر 1/2 است.")
        }
        addT("sp_27", "freq", DifficultyLevel.MEDIUM) { r ->
            val v = r.nextInt(2, 10)
            val rep = r.nextInt(2, 6)
            q("sp_27", m, "freq", DifficultyLevel.MEDIUM, "frq_v:$v:$rep",
                "اگر عدد $v در مجموعه‌ای $rep بار تکرار شود، «فراوانی» عدد $v چند است؟", null,
                ChoiceBuilder.buildNumericChoices(rep.toLong(), listOf(-1L, 1L, (v - rep).let { if (it == 0) 2 else it }.toLong(), 2L), r),
                listOf("فراوانی یعنی تعداد دفعات تکرار هر داده."), "فراوانی عدد $v برابر $rep است.")
        }
        addT("sp_28", "mean", DifficultyLevel.HARD) { r ->
            val avg = r.nextInt(10, 20)
            val k = r.nextInt(2, 6)
            val newAvg = (avg + k).toLong()
            q("sp_28", m, "mean", DifficultyLevel.HARD, "mn_sh:$avg:$k",
                "میانگین چند داده $avg است. اگر به همهٔ آن‌ها $k واحد اضافه شود، میانگین جدید چیست؟", null,
                ChoiceBuilder.buildNumericChoices(newAvg, listOf(-1L, 1L, -k.toLong(), k.toLong()), r),
                listOf("افزایش ثابت به تمام داده‌ها، میانگین را دقیقاً همان مقدار زیاد می‌کند."), "میانگین جدید $newAvg است.")
        }
        addT("sp_29", "prob_bag", DifficultyLevel.MEDIUM) { r ->
            val red = r.nextInt(2, 6)
            val other = red * r.nextInt(2, 3)
            val p = Rational.of(red, red + other)
            q("sp_29", m, "prob_bag", DifficultyLevel.MEDIUM, "bag_r:$red:$other",
                "در کیسه $red مهره قرمز و $other مهره سفید است. احتمال قرمز به‌صورت کسر ساده‌شده کدام است؟", null,
                ChoiceBuilder.buildChoices(p.toDisplayString(),
                    listOf(Rational.of(other, red + other).toDisplayString(), "1/${red + other}", "1/2"), r),
                listOf("$red ÷ ${red + other} = ${p.toDisplayString()}."), "پاسخ: ${p.toDisplayString()}.")
        }
        addT("sp_30", "prob_range", DifficultyLevel.EASY) { r ->
            val bad = listOf("1.5", "-0.2", "4/3", "120٪").random(r)
            q("sp_30", m, "prob_range", DifficultyLevel.EASY, "prng:$bad",
                "کدام عدد نمی‌تواند مقدار احتمال یک پیشامد باشد؟", null,
                ChoiceBuilder.buildChoices(bad, listOf("0", "0.5", "1"), r),
                listOf("احتمال همیشه بین 0 و 1 است."), "مقدار $bad خارج از بازه [0, 1] است.")
        }
    }

    // =========================================================================
    // LEVEL_28: SETS_NUMBER_SYSTEMS — 30 parametric templates
    // =========================================================================
    val setsNumberSystemsTemplates: List<QuestionTemplate> = buildList {
        val m = "sets_number_systems"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }
        fun fmtSet(s: Set<Int>) = if (s.isEmpty()) "∅" else "{${s.sorted().joinToString(", ")}}"

        addT("sn_01", "membership", DifficultyLevel.EASY) { r ->
            val items = (1..12).shuffled(r).take(4).toSet()
            val inside = items.first()
            val outside = (1..12).first { it !in items }
            q("sn_01", m, "membership", DifficultyLevel.EASY, "mem:$items",
                "برای مجموعه A = ${fmtSet(items)} کدام گزاره درست است؟", null,
                ChoiceBuilder.buildChoices("$inside ∈ A", listOf("$outside ∈ A", "$inside ∉ A", "A = ∅"), r),
                listOf("$inside در مجموعه A وجود دارد."), "پس $inside ∈ A درست است.")
        }
        addT("sn_02", "membership", DifficultyLevel.EASY) { r ->
            val items = (1..12).shuffled(r).take(4).toSet()
            val outside = (1..12).first { it !in items }
            q("sn_02", m, "membership", DifficultyLevel.EASY, "nmem:$items",
                "در مجموعه A = ${fmtSet(items)} کدام عضو به مجموعه تعلق ندارد؟", null,
                ChoiceBuilder.buildChoices("$outside", items.take(3).map { "$it" }, r),
                listOf("عدد $outside در فهرست عضوهای A نیست."), "$outside ∉ A.")
        }
        addT("sn_03", "union", DifficultyLevel.EASY) { r ->
            val a = (1..8).shuffled(r).take(3).toSet()
            val b = (1..8).shuffled(r).take(3).toSet()
            val u = Phase8GeometryStatsSetsMath.union(a, b)
            val inter = Phase8GeometryStatsSetsMath.intersection(a, b)
            val diff = Phase8GeometryStatsSetsMath.difference(a, b)
            q("sn_03", m, "union", DifficultyLevel.EASY, "uni:${a.sorted()}:${b.sorted()}",
                "اجتماع دو مجموعه A = ${fmtSet(a)} و B = ${fmtSet(b)} چیست؟", "A ∪ B",
                ChoiceBuilder.buildChoices(fmtSet(u), listOf(fmtSet(inter), fmtSet(diff), fmtSet(a)), r),
                listOf("اجتماع یعنی تمام عضوهای A و B بدون تکرار."), "A ∪ B = ${fmtSet(u)}.",
                VisualSpec.VennDiagramSpec(diff.sorted().map { "$it" }, inter.sorted().map { "$it" },
                    Phase8GeometryStatsSetsMath.difference(b, a).sorted().map { "$it" }, "نمودار ون"))
        }
        addT("sn_04", "intersection", DifficultyLevel.EASY) { r ->
            val shared = (1..9).shuffled(r).take(2).toSet()
            val onlyA = ((1..9) - shared).shuffled(r).take(2).toSet()
            val onlyB = ((1..9) - shared - onlyA).shuffled(r).take(2).toSet()
            val a = shared + onlyA
            val b = shared + onlyB
            q("sn_04", m, "intersection", DifficultyLevel.EASY, "int:${a.sorted()}:${b.sorted()}",
                "اشتراک دو مجموعه A = ${fmtSet(a)} و B = ${fmtSet(b)} کدام است؟", "A ∩ B",
                ChoiceBuilder.buildChoices(fmtSet(shared), listOf(fmtSet(a + b), fmtSet(onlyA), fmtSet(onlyB)), r),
                listOf("فقط عضوهای مشترک در اشتراک قرار می‌گیرند."), "A ∩ B = ${fmtSet(shared)}.")
        }
        addT("sn_05", "difference", DifficultyLevel.MEDIUM) { r ->
            val shared = (1..9).shuffled(r).take(2).toSet()
            val onlyA = ((1..9) - shared).shuffled(r).take(2).toSet()
            val onlyB = ((1..9) - shared - onlyA).shuffled(r).take(2).toSet()
            val a = shared + onlyA
            val b = shared + onlyB
            q("sn_05", m, "difference", DifficultyLevel.MEDIUM, "dif:${a.sorted()}:${b.sorted()}",
                "تفاضل A − B برای A = ${fmtSet(a)} و B = ${fmtSet(b)} چیست؟", "A − B",
                ChoiceBuilder.buildChoices(fmtSet(onlyA), listOf(fmtSet(onlyB), fmtSet(shared), fmtSet(a + b)), r),
                listOf("عضوهایی که در A هستند اما در B نیستند."), "A − B = ${fmtSet(onlyA)}.")
        }
        addT("sn_06", "difference", DifficultyLevel.MEDIUM) { r ->
            val shared = (1..9).shuffled(r).take(1).toSet()
            val onlyA = ((1..9) - shared).shuffled(r).take(2).toSet()
            val onlyB = ((1..9) - shared - onlyA).shuffled(r).take(2).toSet()
            val a = shared + onlyA
            val b = shared + onlyB
            q("sn_06", m, "difference", DifficultyLevel.MEDIUM, "difb:${a.sorted()}:${b.sorted()}",
                "تفاضل B − A برای A = ${fmtSet(a)} و B = ${fmtSet(b)} چیست؟", "B − A",
                ChoiceBuilder.buildChoices(fmtSet(onlyB), listOf(fmtSet(onlyA), fmtSet(shared), fmtSet(a + b)), r),
                listOf("عضوهایی که فقط در B هستند."), "B − A = ${fmtSet(onlyB)}.")
        }
        addT("sn_07", "subset", DifficultyLevel.EASY) { r ->
            val sup = (1..9).shuffled(r).take(4).toSet()
            val sub = sup.shuffled(r).take(2).toSet()
            val out = (1..9).first { it !in sup }
            q("sn_07", m, "subset", DifficultyLevel.EASY, "sub:${sup.sorted()}:${sub.sorted()}",
                "کدام مجموعه زیرمجموعهٔ B = ${fmtSet(sup)} است؟", "A ⊆ B",
                ChoiceBuilder.buildChoices(fmtSet(sub), listOf(fmtSet(setOf(out)), fmtSet(sub + out), fmtSet(sup + out)), r),
                listOf("همه عضوهای ${fmtSet(sub)} داخل B هستند."), "${fmtSet(sub)} ⊆ B.")
        }
        addT("sn_08", "subset", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(1, 5)
            val ans = (1L shl n)
            q("sn_08", m, "subset", DifficultyLevel.MEDIUM, "subcnt:$n",
                "یک مجموعهٔ ${n}عضوی دقیقاً چند زیرمجموعه دارد؟", "2^$n",
                ChoiceBuilder.buildChoices("$ans", listOf("${n * 2}", "${ans - 1}", "${ans + 1}"), r),
                listOf("تعداد زیرمجموعه‌های مجموعه nعضوی برابر 2ⁿ است."), "2^$n = $ans زیرمجموعه.")
        }
        addT("sn_09", "cardinality", DifficultyLevel.EASY) { r ->
            val a = (1..10).shuffled(r).take(r.nextInt(3, 6)).toSet()
            val cnt = a.size.toLong()
            q("sn_09", m, "cardinality", DifficultyLevel.EASY, "crd:${a.sorted()}",
                "تعداد عضوهای مجموعه A = ${fmtSet(a)} چند است؟", "n(A)",
                ChoiceBuilder.buildNumericChoices(cnt, listOf(-1L, 1L, 2L, -2L), r),
                listOf("عضوها را بدون تکرار می‌شماریم: $cnt."), "n(A) = $cnt.")
        }
        addT("sn_10", "cardinality", DifficultyLevel.HARD) { r ->
            val nA = r.nextInt(4, 10)
            val nB = r.nextInt(4, 10)
            val nInt = r.nextInt(1, minOf(nA, nB))
            val nUni = (nA + nB - nInt).toLong()
            q("sn_10", m, "cardinality", DifficultyLevel.HARD, "pie:$nA:$nB:$nInt",
                "اگر n(A) = $nA، n(B) = $nB و n(A ∩ B) = $nInt باشد، n(A ∪ B) چند است؟",
                "n(A) + n(B) − n(A ∩ B)", ChoiceBuilder.buildNumericChoices(nUni, listOf(-1L, 1L, nInt.toLong(), -nInt.toLong()), r),
                listOf("$nA + $nB − $nInt = $nUni."), "n(A ∪ B) = $nUni.")
        }
        addT("sn_11", "number_system", DifficultyLevel.EASY) { r ->
            val variant = r.nextInt(0, 3)
            q("sn_11", m, "number_system", DifficultyLevel.EASY, "zero_set:$variant",
                "طبق قرارداد کتاب درسی ایران، کوچک‌ترین مجموعه عددی شامل عدد 0 کدام است؟", "0 ∈ ?",
                ChoiceBuilder.buildChoices("اعداد حسابی (W)", listOf("اعداد طبیعی (N)", "اعداد گنگ (I)", "اعداد منفی"), r),
                listOf("N = {1, 2, 3, …} و W = {0, 1, 2, …}."), "صفر عضو N نیست و کوچک‌ترین مجموعهٔ شامل آن W است.")
        }
        addT("sn_12", "number_system", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(1, 50)
            val s = Phase8GeometryStatsSetsMath.smallestSetForInteger(n)
            q("sn_12", m, "number_system", DifficultyLevel.EASY, "cls_n:$n",
                "کوچک‌ترین مجموعه عددی شامل عدد $n کدام است؟", "$n",
                ChoiceBuilder.buildChoices("${s.labelFa} (${s.symbol})",
                    listOf("اعداد حسابی (W)", "اعداد صحیح (Z)", "اعداد گویا (Q)", "اعداد گنگ (I)"), r),
                listOf(s.descriptionFa), "$n ∈ ${s.symbol}.")
        }
        addT("sn_13", "number_system", DifficultyLevel.EASY) { r ->
            val n = -r.nextInt(1, 50)
            q("sn_13", m, "number_system", DifficultyLevel.EASY, "cls_neg:$n",
                "کوچک‌ترین مجموعه عددی شامل عدد $n کدام است؟", "$n",
                ChoiceBuilder.buildChoices("اعداد صحیح (Z)", listOf("اعداد طبیعی (N)", "اعداد حسابی (W)", "اعداد گنگ (I)"), r),
                listOf("اعداد منفی صحیح در Z قرار می‌گیرند."), "$n ∈ Z.")
        }
        addT("sn_14", "number_system", DifficultyLevel.MEDIUM) { r ->
            val d = listOf(2, 4, 5, 8).random(r)
            val n = r.nextInt(1, d)
            q("sn_14", m, "number_system", DifficultyLevel.MEDIUM, "cls_q:$n:$d",
                "عدد $n/$d عضو کدام مجموعه عددی است؟", "$n/$d",
                ChoiceBuilder.buildChoices("اعداد گویا (Q)", listOf("اعداد طبیعی (N)", "اعداد صحیح (Z)", "اعداد گنگ (I)"), r),
                listOf("هر کسری از دو عدد صحیح (مخرج غیرصفر) گویا است."), "$n/$d ∈ Q.")
        }
        addT("sn_15", "number_system", DifficultyLevel.MEDIUM) { r ->
            val irr = listOf("√2", "√3", "√5", "√7", "π").random(r)
            q("sn_15", m, "number_system", DifficultyLevel.MEDIUM, "cls_i:$irr",
                "عدد $irr در کدام دسته از اعداد قرار می‌گیرد؟", irr,
                ChoiceBuilder.buildChoices("اعداد گنگ (I)", listOf("اعداد طبیعی (N)", "اعداد صحیح (Z)", "اعداد گویا (Q)"), r),
                listOf("نمایش اعشاری $irr نامختوم و غیرمتناوب است."), "$irr یک عدد گنگ (اصم) است.")
        }
        addT("sn_16", "hierarchy", DifficultyLevel.EASY) { r ->
            val pairs = listOf("N ⊂ W" to "W ⊂ N", "W ⊂ Z" to "Z ⊂ W", "Z ⊂ Q" to "Q ⊂ Z", "Q ⊂ R" to "R ⊂ Q")
            val (good, bad) = pairs.random(r)
            q("sn_16", m, "hierarchy", DifficultyLevel.EASY, "hier:$good",
                "کدام رابطهٔ زیرمجموعه بین مجموعه‌های عددی درست است؟", null,
                ChoiceBuilder.buildChoices(good, listOf(bad, "R ⊂ N", "I ⊂ Q"), r),
                listOf("سلسله‌مراتب درست: N ⊂ W ⊂ Z ⊂ Q ⊂ R."), "رابطهٔ $good صحیح است.")
        }
        addT("sn_17", "empty", DifficultyLevel.EASY) { r ->
            val idx = r.nextInt(1, 5)
            q("sn_17", m, "empty", DifficultyLevel.EASY, "emp:$idx",
                "کدام یک از مجموعه‌های زیر تهی (∅) است؟", null,
                ChoiceBuilder.buildChoices("اعداد طبیعی بین $idx و ${idx + 1}",
                    listOf("مجموعه {0}", "اعداد زوج کمتر از 5", "مجموعه {∅}"), r),
                listOf("بین دو عدد طبیعی متوالی هیچ عدد طبیعی وجود ندارد."), "مجموعهٔ تهی هیچ عضوی ندارد.")
        }
        addT("sn_18", "disjoint", DifficultyLevel.MEDIUM) { r ->
            val a = setOf(1, 3, 5)
            val b = setOf(2, 4, 6)
            val offset = r.nextInt(0, 5)
            val a2 = a.map { it + offset }.toSet()
            val b2 = b.map { it + offset }.toSet()
            q("sn_18", m, "disjoint", DifficultyLevel.MEDIUM, "disj:$offset",
                "اشتراک دو مجموعه ${fmtSet(a2)} و ${fmtSet(b2)} چیست؟", "A ∩ B",
                ChoiceBuilder.buildChoices("∅", listOf(fmtSet(a2), fmtSet(b2), "{${offset + 1}}"), r),
                listOf("هیچ عضو مشترکی وجود ندارد (مجموعه‌های جدا از هم)."), "A ∩ B = ∅.")
        }
        addT("sn_19", "venn", DifficultyLevel.MEDIUM) { r ->
            val onlyA = listOf(r.nextInt(1, 4).toString())
            val both = listOf(r.nextInt(5, 7).toString())
            val onlyB = listOf(r.nextInt(8, 10).toString())
            q("sn_19", m, "venn", DifficultyLevel.MEDIUM, "vn_b:$onlyA:$both:$onlyB",
                "با توجه به نمودار ون، اشتراک A ∩ B کدام عضو است؟", null,
                ChoiceBuilder.buildChoices("{${both[0]}}", listOf("{${onlyA[0]}}", "{${onlyB[0]}}", "∅"), r),
                listOf("ناحیهٔ مشترک وسط دو دایره، اشتراک است."), "پاسخ: {${both[0]}}.",
                VisualSpec.VennDiagramSpec(onlyA, both, onlyB, "نمودار ون"))
        }
        addT("sn_20", "venn", DifficultyLevel.MEDIUM) { r ->
            val onlyA = listOf(r.nextInt(1, 4).toString())
            val both = listOf(r.nextInt(5, 7).toString())
            val onlyB = listOf(r.nextInt(8, 10).toString())
            q("sn_20", m, "venn", DifficultyLevel.MEDIUM, "vn_da:$onlyA:$both:$onlyB",
                "طبق نمودار ون، A − B کدام گزینه است؟", "A − B",
                ChoiceBuilder.buildChoices("{${onlyA[0]}}", listOf("{${both[0]}}", "{${onlyB[0]}}", "∅"), r),
                listOf("بخش سمت چپ که فقط متعلق به A است."), "پاسخ: {${onlyA[0]}}.",
                VisualSpec.VennDiagramSpec(onlyA, both, onlyB, "نمودار ون"))
        }
        addT("sn_21", "finite", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 6)
            q("sn_21", m, "finite", DifficultyLevel.EASY, "fin:$k",
                "مجموعهٔ «مضرب‌های طبیعی عدد $k» متناهی است یا نامتناهی؟", null,
                ChoiceBuilder.buildChoices("نامتناهی", listOf("متناهی", "تهی", "تک‌عضوی"), r),
                listOf("مضرب‌های $k بی‌پایان‌اند: $k, ${2 * k}, ${3 * k}, …"), "این مجموعه نامتناهی است.")
        }
        addT("sn_22", "finite", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(5, 20)
            q("sn_22", m, "finite", DifficultyLevel.EASY, "fin2:$k",
                "مجموعهٔ «شمارنده‌های طبیعی عدد $k» متناهی است یا نامتناهی؟", null,
                ChoiceBuilder.buildChoices("متناهی", listOf("نامتناهی", "تهی", "گنگ"), r),
                listOf("تعداد شمارنده‌های هر عدد طبیعی محدود است."), "این مجموعه متناهی است.")
        }
        addT("sn_23", "no_repeat", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(1, 5)
            val y = x + r.nextInt(1, 4)
            q("sn_23", m, "no_repeat", DifficultyLevel.EASY, "nrp:$x:$y",
                "مجموعه {$x, $y, $x, $y, $x} چند عضو واقعی دارد؟", null,
                ChoiceBuilder.buildChoices("2", listOf("5", "3", "4"), r),
                listOf("در مجموعه تکرار عضوها شمرده نمی‌شود."), "مجموعه برابر {$x, $y} با ۲ عضو است.")
        }
        addT("sn_24", "number_system", DifficultyLevel.HARD) { r ->
            val root = r.nextInt(2, 10)
            val sq = root * root
            q("sn_24", m, "number_system", DifficultyLevel.HARD, "rsq:$sq",
                "عدد √$sq در کدام دسته از اعداد قرار می‌گیرد؟", "√$sq = $root",
                ChoiceBuilder.buildChoices("اعداد طبیعی (N)", listOf("فقط گنگ (I)", "تهی (∅)", "نامعین"), r),
                listOf("√$sq دقیقاً برابر $root است که یک عدد طبیعی است."), "√$sq = $root ∈ N.")
        }
        addT("sn_25", "number_system", DifficultyLevel.HARD) { r ->
            q("sn_25", m, "number_system", DifficultyLevel.HARD, "r_def:${NumberSystem.REALS.symbol}:${r.nextInt(1, 20)}",
                "اجتماع اعداد گویا (Q) و اعداد گنگ (I) کدام مجموعه را می‌سازد؟", "Q ∪ I = ?",
                ChoiceBuilder.buildChoices("اعداد حقیقی (R)", listOf("اعداد طبیعی (N)", "اعداد صحیح (Z)", "مجموعه تهی (∅)"), r),
                listOf("هر عدد حقیقی یا گویا است یا گنگ."), "Q ∪ I = R.")
        }
        addT("sn_26", "number_system", DifficultyLevel.MEDIUM) { r ->
            q("sn_26", m, "number_system", DifficultyLevel.MEDIUM, "qi_int:${r.nextInt(1, 20)}",
                "اشتراک اعداد گویا (Q) و اعداد گنگ (I) چیست؟", "Q ∩ I = ?",
                ChoiceBuilder.buildChoices("∅", listOf("R", "Z", "{0}"), r),
                listOf("هیچ عددی هم‌زمان گویا و گنگ نیست."), "Q ∩ I = ∅.")
        }
        addT("sn_27", "union", DifficultyLevel.MEDIUM) { r ->
            val a = (1..8).shuffled(r).take(3).toSet()
            q("sn_27", m, "union", DifficultyLevel.MEDIUM, "ue:$a",
                "اجتماع هر مجموعه A با مجموعه تهی (∅) کدام است؟", "A ∪ ∅ = ?",
                ChoiceBuilder.buildChoices("A", listOf("∅", "{0}", "A ∩ ∅"), r),
                listOf("افزودن هیچ عضوی مجموعه را تغییر نمی‌دهد."), "A ∪ ∅ = A.")
        }
        addT("sn_28", "intersection", DifficultyLevel.MEDIUM) { r ->
            val a = (1..8).shuffled(r).take(3).toSet()
            q("sn_28", m, "intersection", DifficultyLevel.MEDIUM, "ie:$a",
                "اشتراک هر مجموعه A با مجموعه تهی (∅) چیست؟", "A ∩ ∅ = ?",
                ChoiceBuilder.buildChoices("∅", listOf("A", "{0}", "نامعین"), r),
                listOf("تهی هیچ عضو مشترکی با A ندارد."), "A ∩ ∅ = ∅.")
        }
        addT("sn_29", "subset", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(1, 9)
            q("sn_29", m, "subset", DifficultyLevel.MEDIUM, "esub:$k",
                "کدام گزاره درباره مجموعه تهی (∅) همواره درست است؟", null,
                ChoiceBuilder.buildChoices("∅ زیرمجموعه هر مجموعه‌ای است",
                    listOf("∅ عضو 0 را دارد", "∅ همیشه نامتناهی است", "∅ هیچ زیرمجموعه‌ای ندارد"), r),
                listOf("مجموعه تهی زیرمجموعهٔ تمام مجموعه‌ها است."), "∅ ⊆ A برای هر مجموعه A.")
        }
        addT("sn_30", "difference", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 6)
            val a = setOf(k, k + 1, k + 2)
            q("sn_30", m, "difference", DifficultyLevel.HARD, "da:$a",
                "حاصل تفاضل هر مجموعه از خودش (A − A) کدام است؟", "A − A = ?",
                ChoiceBuilder.buildChoices("∅", listOf("A", "{0}", "1"), r),
                listOf("با حذف تمام عضوهای A هیچ عضوی باقی نمی‌ماند."), "A − A = ∅.")
        }
    }
}
