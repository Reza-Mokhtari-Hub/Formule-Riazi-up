package com.r.m.f.r.feature.reference.absolutevalue

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.math.abs
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_4 (moduleKey = "level4_absolute_value"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object AbsoluteValuePracticeTemplates {
    const val MODULE_KEY = "level4_absolute_value"

    private fun q(
        id: String, skill: String, diff: DifficultyLevel, fp: String,
        prompt: String, expr: String?, correct: String, distractors: List<String>,
        steps: List<String>, explanation: String, r: Random
    ): GeneratedQuestion {
        val (opts, idx) = ChoiceBuilder.buildChoices(correct, distractors, r)
        return GeneratedQuestion("${id}_${fp.hashCode()}", id, MODULE_KEY, skill, diff, "$MODULE_KEY:$fp",
            prompt, expr, opts, idx, steps, explanation)
    }

    val templates: List<QuestionTemplate> = buildList {
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) =
            add(QuestionTemplate(id, MODULE_KEY, skill, diff, gen))

        // 12 EASY
        addT("av_01", "abs_neg", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(1, 50)
            q("av_01", "abs_neg", DifficultyLevel.EASY, "an:$n",
                "حاصل |−$n| کدام است؟", "{abs:-$n}", "$n", listOf("-$n", "0", "${n + 1}"),
                listOf("فاصله −$n تا صفر برابر $n است."), "قدرمطلق همیشه غیرمنفی است: $n.", r)
        }
        addT("av_02", "abs_pos", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(1, 50)
            q("av_02", "abs_pos", DifficultyLevel.EASY, "ap:$n",
                "مقدار |$n| چند است؟", "{abs:$n}", "$n", listOf("-$n", "0", "${n - 1}"),
                listOf("فاصله عدد مثبت $n تا صفر برابر خودش است."), "پاسخ برابر $n است.", r)
        }
        addT("av_03", "abs_zero", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(1, 10)
            q("av_03", "abs_zero", DifficultyLevel.EASY, "az:$k",
                "حاصل |0| + $k کدام است؟", "{abs:0} + $k", "$k", listOf("0", "-$k", "${k + 1}"),
                listOf("قدرمطلق صفر برابر 0 است: 0 + $k = $k."), "پاسخ: $k.", r)
        }
        addT("av_04", "abs_dec", DifficultyLevel.EASY) { r ->
            val w = r.nextInt(0, 12)
            val d = r.nextInt(1, 10)
            val s = "$w.$d"
            q("av_04", "abs_dec", DifficultyLevel.EASY, "ad:$s",
                "حاصل |−$s| چیست؟", "{abs:-$s}", s, listOf("-$s", "${w + 1}.$d", "0"),
                listOf("علامت منفی حذف می‌شود تا فاصله تا صفر به دست آید."), "|−$s| = $s.", r)
        }
        addT("av_05", "abs_add", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 15)
            val b = r.nextInt(2, 15)
            val ans = a + b
            q("av_05", "abs_add", DifficultyLevel.EASY, "aa:$a:$b",
                "مقدار |−$a| + |−$b| چند است؟", "{abs:-$a} + {abs:-$b}", "$ans",
                listOf("-$ans", "${abs(a - b)}", "${ans + 1}"),
                listOf("|−$a| = $a و |−$b| = $b.", "$a + $b = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_06", "abs_sub", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(8, 25)
            val b = r.nextInt(1, a - 1)
            val ans = a - b
            q("av_06", "abs_sub", DifficultyLevel.EASY, "as:$a:$b",
                "حاصل |−$a| − |$b| کدام است؟", "{abs:-$a} − {abs:$b}", "$ans",
                listOf("-$ans", "${a + b}", "${ans + 2}"),
                listOf("$a − $b = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_07", "abs_dist_zero", DifficultyLevel.EASY) { r ->
            val n = -r.nextInt(3, 40)
            q("av_07", "abs_dist_zero", DifficultyLevel.EASY, "dz:$n",
                "فاصله عدد $n تا مبدأ محور (عدد 0) چند واحد است؟", "{abs:$n}", "${-n}",
                listOf("$n", "${-n + 1}", "0"),
                listOf("فاصله همواره برابر قدرمطلق است: |$n| = ${-n}."), "پاسخ: ${-n} واحد.", r)
        }
        addT("av_08", "abs_concept", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(2, 18)
            q("av_08", "abs_concept", DifficultyLevel.EASY, "ac:$n",
                "کدام دو عدد روی محور دقیقاً فاصله $n واحد از صفر دارند؟", "{abs:x} = $n",
                "$n و −$n", listOf("$n و 0", "−$n و 0", "فقط $n"),
                listOf("هر عدد مثبت و قرینه منفی آن فاصله یکسانی تا صفر دارند."), "پاسخ: $n و −$n.", r)
        }
        addT("av_09", "abs_outer_neg", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(2, 30)
            q("av_09", "abs_outer_neg", DifficultyLevel.EASY, "aon:$n",
                "مقدار −|−$n| کدام است؟", "−{abs:-$n}", "-$n",
                listOf("$n", "0", "${n + 1}"),
                listOf("ابتدا |−$n| = $n.", "سپس منفی بیرون اعمال می‌شود: −$n."), "پاسخ: −$n.", r)
        }
        addT("av_10", "abs_mul", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            val ans = a * b
            q("av_10", "abs_mul", DifficultyLevel.EASY, "am:$a:$b",
                "حاصل |−$a| × |−$b| چند است؟", "{abs:-$a} × {abs:-$b}", "$ans",
                listOf("-$ans", "${a + b}", "${ans + a}"),
                listOf("$a × $b = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_11", "abs_eq_simple", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 20)
            q("av_11", "abs_eq_simple", DifficultyLevel.EASY, "aes:$a",
                "معادله |x| = $a چند جواب حقیقی دارد؟", "{abs:x} = $a", "2",
                listOf("1", "0", "3"),
                listOf("جواب‌ها x = $a و x = −$a هستند."), "دو جواب دارد.", r)
        }
        addT("av_12", "abs_impossible", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 20)
            q("av_12", "abs_impossible", DifficultyLevel.EASY, "ai:$a",
                "معادله |x| = −$a چند جواب دارد؟", "{abs:x} = −$a", "0 (جواب ندارد)",
                listOf("1", "2", "بی‌شمار"),
                listOf("قدرمطلق هیچ عددی نمی‌تواند منفی باشد."), "هیچ جوابی ندارد.", r)
        }

        // 10 MEDIUM
        addT("av_13", "abs_inside_sub", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 15)
            val b = r.nextInt(a + 2, a + 20)
            val ans = abs(a - b)
            q("av_13", "abs_inside_sub", DifficultyLevel.MEDIUM, "ais:$a:$b",
                "مقدار |$a − $b| چند است؟", "{abs:$a − $b}", "$ans",
                listOf("-$ans", "${a + b}", "${ans + 1}"),
                listOf("$a − $b = ${a - b}.", "|${a - b}| = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_14", "abs_dist_two", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(2, 12)
            val b = r.nextInt(2, 15)
            val dist = abs(b - a)
            q("av_14", "abs_dist_two", DifficultyLevel.MEDIUM, "adt:$a:$b",
                "فاصله دو عدد $a و $b روی محور اعداد چند واحد است؟", "{abs:$b − ($a)}", "$dist",
                listOf("${b + a}", "${dist - 1}", "${dist + 2}"),
                listOf("فاصله = |$b − ($a)| = |${b - a}| = $dist."), "فاصله برابر $dist واحد است.", r)
        }
        addT("av_15", "abs_compare", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 15)
            val b = a + r.nextInt(2, 10)
            q("av_15", "abs_compare", DifficultyLevel.MEDIUM, "acmp:$a:$b",
                "بین دو عبارت |−$b| و |−$a| کدام بزرگ‌تر است؟", "{abs:-$b}  ?  {abs:-$a}",
                "|−$b|", listOf("|−$a|", "هر دو برابرند", "قابل مقایسه نیست"),
                listOf("|−$b| = $b و |−$a| = $a؛ چون $b > $a پس |−$b| بزرگ‌تر است."), "پاسخ: |−$b|.", r)
        }
        addT("av_16", "abs_compare_trap", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 12)
            val b = a + r.nextInt(2, 8)
            q("av_16", "abs_compare_trap", DifficultyLevel.MEDIUM, "act:$a:$b",
                "کدام مقایسه درست است؟", null,
                "−$b < −$a  اما  |−$b| > |−$a|",
                listOf("−$b > −$a  و  |−$b| > |−$a|", "−$b < −$a  و  |−$b| < |−$a|", "−$b = −$a"),
                listOf("عدد منفی دورتر از صفر کوچک‌تر است، ولی قدرمطلق آن بزرگ‌تر است."), "پاسخ درست مشخص شد.", r)
        }
        addT("av_17", "abs_order", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            val ans = abs(-a - b) - abs(a - b)
            q("av_17", "abs_order", DifficultyLevel.MEDIUM, "ao:$a:$b",
                "حاصل |−$a − $b| − |$a − $b| چند است؟", "{abs:-$a − $b} − {abs:$a − $b}", "$ans",
                listOf("${ans + 2}", "${-ans}", "${a + b}"),
                listOf("|−$a − $b| = ${a + b}.", "|$a − $b| = ${abs(a - b)}.", "اختلاف = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_18", "abs_frac", DifficultyLevel.MEDIUM) { r ->
            val d = listOf(2, 3, 4, 5, 7, 8).random(r)
            val n = r.nextInt(1, d)
            q("av_18", "abs_frac", DifficultyLevel.MEDIUM, "af:$n:$d",
                "حاصل |{frac:-$n|$d}| کدام است؟", "{abs:-$n/$d}", "{frac:$n|$d}",
                listOf("{frac:-$n|$d}", "{frac:$d|$n}", "0"),
                listOf("علامت منفی کسر داخل قدرمطلق حذف می‌شود."), "پاسخ: {frac:$n|$d}.", r)
        }
        addT("av_19", "abs_nested", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(3, 12)
            val b = r.nextInt(a + 2, a + 10)
            val inner = abs(a - b)
            val ans = abs(-inner)
            q("av_19", "abs_nested", DifficultyLevel.MEDIUM, "anest:$a:$b",
                "حاصل |−|$a − $b|| چند است؟", null, "$ans",
                listOf("-$ans", "${a + b}", "${ans + 1}"),
                listOf("ابتدا داخلی: |$a − $b| = $inner.", "سپس خارجی: |−$inner| = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_20", "abs_eq_count", DifficultyLevel.MEDIUM) { r ->
            val c = listOf(-5, -1, 0, 3, 8).random(r)
            val cnt = when { c < 0 -> "0"; c == 0 -> "1"; else -> "2" }
            q("av_20", "abs_eq_count", DifficultyLevel.MEDIUM, "aec:$c",
                "معادله |x| = $c چند جواب دارد؟", "{abs:x} = $c", cnt,
                listOf("0", "1", "2", "3"),
                listOf("برای منفی 0 جواب، برای صفر 1 جواب و برای مثبت 2 جواب داریم."), "پاسخ: $cnt جواب.", r)
        }
        addT("av_21", "abs_div", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 9)
            val qVal = r.nextInt(2, 12)
            val a = b * qVal
            q("av_21", "abs_div", DifficultyLevel.MEDIUM, "adv:$a:$b",
                "حاصل |−$a| ÷ |−$b| کدام است؟", "{frac:{abs:-$a}|{abs:-$b}}", "$qVal",
                listOf("-$qVal", "${qVal + 1}", "${qVal - 1}"),
                listOf("$a ÷ $b = $qVal."), "پاسخ: $qVal.", r)
        }
        addT("av_22", "abs_eval_var", DifficultyLevel.MEDIUM) { r ->
            val x = -r.nextInt(2, 10)
            val k = r.nextInt(2, 8)
            val ans = abs(x) + k
            q("av_22", "abs_eval_var", DifficultyLevel.MEDIUM, "aev:$x:$k",
                "اگر x = $x باشد، مقدار |x| + $k چند است؟", null, "$ans",
                listOf("${x + k}", "${abs(x + k)}", "${ans + 2}"),
                listOf("ابتدا |x| = |$x| = ${-x}.", "سپس ${-x} + $k = $ans."), "پاسخ: $ans.", r)
        }

        // 8 HARD
        addT("av_23", "abs_eq_shift", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(1, 9)
            val k = r.nextInt(2, 10)
            val x1 = h + k
            val x2 = h - k
            q("av_23", "abs_eq_shift", DifficultyLevel.HARD, "aesf:$h:$k",
                "بزرگ‌ترین جواب معادله |x − $h| = $k کدام است؟", "{abs:x − $h} = $k", "$x1",
                listOf("$x2", "$k", "${h + k + 1}"),
                listOf("x − $h = $k ← x = $x1.", "x − $h = −$k ← x = $x2."), "بزرگ‌ترین جواب برابر $x1 است.", r)
        }
        addT("av_24", "abs_eq_sum", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(2, 9)
            val k = r.nextInt(1, 8)
            val sumRoots = 2 * h
            q("av_24", "abs_eq_sum", DifficultyLevel.HARD, "aesm:$h:$k",
                "مجموع دو جواب معادله |x − $h| = $k چند است؟", "{abs:x − $h} = $k", "$sumRoots",
                listOf("${2 * k}", "$h", "0"),
                listOf("جواب‌ها ${h + k} و ${h - k} هستند.", "مجموع = ${h + k} + (${h - k}) = $sumRoots."), "پاسخ: $sumRoots.", r)
        }
        addT("av_25", "abs_min_val", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(1, 10)
            val c = r.nextInt(2, 12)
            q("av_25", "abs_min_val", DifficultyLevel.HARD, "amv:$h:$c",
                "کمترین مقدار ممکن عبارت |x − $h| + $c کدام است؟", "{abs:x − $h} + $c", "$c",
                listOf("0", "$h", "${h + c}"),
                listOf("کمترین مقدار |x − $h| برابر 0 است (در x = $h).", "پس کمترین مقدار عبارت برابر $c است."), "پاسخ: $c.", r)
        }
        addT("av_26", "abs_signed_var", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 9)
            q("av_26", "abs_signed_var", DifficultyLevel.HARD, "asv:$k",
                "اگر x عددی منفی باشد، حاصل |x| − x (با x = −$k) چند است؟", "{abs:x} − x", "${2 * k}",
                listOf("0", "$k", "-${2 * k}"),
                listOf("|−$k| = $k.", "$k − (−$k) = $k + $k = ${2 * k}."), "پاسخ: ${2 * k}.", r)
        }
        addT("av_27", "abs_sum_zero", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 8)
            val b = r.nextInt(1, 8)
            val ans = a + b
            q("av_27", "abs_sum_zero", DifficultyLevel.HARD, "asz:$a:$b",
                "اگر |x − $a| + |y − $b| = 0 باشد، مقدار x + y چند است؟", null, "$ans",
                listOf("0", "${abs(a - b)}", "${2 * ans}"),
                listOf("چون هر قدرمطلق نامنفی است، هر دو باید صفر شوند.", "x = $a و y = $b ← x + y = $ans."), "پاسخ: $ans.", r)
        }
        addT("av_28", "abs_ineq_count", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(1, 6)
            val cnt = 2 * k + 1
            q("av_28", "abs_ineq_count", DifficultyLevel.HARD, "aic:$k",
                "چند عدد صحیح در نامعادله |x| ≤ $k صدق می‌کنند؟", "{abs:x} ≤ $k", "$cnt",
                listOf("${2 * k}", "$k", "${k + 1}"),
                listOf("اعداد از −$k تا +$k شامل صفر هستند.", "تعداد = 2 × $k + 1 = $cnt."), "دقیقاً $cnt عدد صحیح.", r)
        }
        addT("av_29", "abs_neg_two_dist", DifficultyLevel.HARD) { r ->
            val a = -r.nextInt(3, 15)
            val b = -r.nextInt(16, 30)
            val dist = abs(a - b)
            q("av_29", "abs_neg_two_dist", DifficultyLevel.HARD, "an2d:$a:$b",
                "فاصله دو نقطه $a و $b روی محور اعداد چند واحد است؟", "{abs:$a − ($b)}", "$dist",
                listOf("${abs(a + b)}", "-$dist", "${dist - 2}"),
                listOf("|$a − ($b)| = |${a - b}| = $dist."), "فاصله برابر $dist واحد است.", r)
        }
        addT("av_30", "abs_combo", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 8)
            val b = r.nextInt(2, 8)
            val ans = abs(-a) * abs(b - a - 3)
            q("av_30", "abs_combo", DifficultyLevel.HARD, "acmb:$a:$b",
                "مقدار عبارت |−$a| × |$b − ${a + 3}| را بیابید.", null, "$ans",
                listOf("-$ans", "${ans + a}", "${abs(ans - 2)}"),
                listOf("|−$a| = $a و |$b − ${a + 3}| = ${abs(b - a - 3)}.", "ضرب = $ans."), "پاسخ: $ans.", r)
        }
    }
}
