package com.r.m.f.r.feature.reference.comparison

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import java.math.BigDecimal
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_13 (moduleKey = "level13_number_comparison"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object NumberComparisonPracticeTemplates {
    const val MODULE_KEY = "level13_number_comparison"

    private fun sym(a: BigDecimal, b: BigDecimal): String = when (a.compareTo(b)) {
        1 -> ">"
        -1 -> "<"
        else -> "="
    }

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
        addT("nc_01", "cmp_pos_int", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(10, 200)
            val b = r.nextInt(10, 200)
            val s = sym(BigDecimal(a), BigDecimal(b))
            q("nc_01", "cmp_pos_int", DifficultyLevel.EASY, "cpi:$a:$b",
                "کدام علامت مقایسه در جای خالی درست است؟", "$a  ?  $b",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("مقایسه دو عدد صحیح: $a $s $b."), "پاسخ: $s.", r)
        }
        addT("nc_02", "cmp_pos_neg", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 30)
            val b = -r.nextInt(1, 50)
            val swap = r.nextBoolean()
            val x = if (swap) b else a
            val y = if (swap) a else b
            val s = sym(BigDecimal(x), BigDecimal(y))
            q("nc_02", "cmp_pos_neg", DifficultyLevel.EASY, "cpn:$x:$y",
                "کدام علامت درست است؟", "$x  ?  $y",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("هر عدد مثبت از هر عدد منفی بزرگ‌تر است."), "$x $s $y.", r)
        }
        addT("nc_03", "cmp_two_neg", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(1, 20)
            val b = -r.nextInt(1, 20)
            val s = sym(BigDecimal(a), BigDecimal(b))
            q("nc_03", "cmp_two_neg", DifficultyLevel.EASY, "ctn:$a:$b",
                "مقایسه دو عدد منفی: کدام علامت درست است؟", "$a  ?  $b",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("در اعداد منفی، عددی که به صفر نزدیک‌تر است بزرگ‌تر است."), "$a $s $b.", r)
        }
        addT("nc_04", "cmp_zero_neg", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(1, 40)
            val swap = r.nextBoolean()
            val x = if (swap) a else 0
            val y = if (swap) 0 else a
            val s = sym(BigDecimal(x), BigDecimal(y))
            q("nc_04", "cmp_zero_neg", DifficultyLevel.EASY, "czn:$x:$y",
                "کدام علامت مقایسه صحیح است؟", "$x  ?  $y",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("صفر از تمام اعداد منفی بزرگ‌تر است."), "$x $s $y.", r)
        }
        addT("nc_05", "pick_largest_int", DifficultyLevel.EASY) { r ->
            val vals = (1..4).map { r.nextInt(-25, 25) }.distinct()
            val list = if (vals.size == 4) vals else listOf(-12, -3, 0, 8)
            val mx = list.max()
            q("nc_05", "pick_largest_int", DifficultyLevel.EASY, "pli:${list.sorted()}",
                "بزرگ‌ترین عدد در مجموعه زیر کدام است؟", "{${list.joinToString(", ")}}",
                "$mx", list.filter { it != mx }.map { "$it" },
                listOf("در محور اعداد، سمت راست‌ترین عدد بزرگ‌تر است."), "پاسخ: $mx.", r)
        }
        addT("nc_06", "pick_smallest_int", DifficultyLevel.EASY) { r ->
            val vals = (1..4).map { r.nextInt(-30, 15) }.distinct()
            val list = if (vals.size == 4) vals else listOf(-15, -7, 2, 10)
            val mn = list.min()
            q("nc_06", "pick_smallest_int", DifficultyLevel.EASY, "psi:${list.sorted()}",
                "کوچک‌ترین عدد در مجموعه زیر کدام است؟", "{${list.joinToString(", ")}}",
                "$mn", list.filter { it != mn }.map { "$it" },
                listOf("در محور اعداد، سمت چپ‌ترین عدد کوچک‌تر است."), "پاسخ: $mn.", r)
        }
        addT("nc_07", "trailing_zero_equal", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 20)
            val d = r.nextInt(1, 9)
            val s1 = "$a.$d"
            val s2 = "$a.${d}0"
            q("nc_07", "trailing_zero_equal", DifficultyLevel.EASY, "tze:$s1",
                "رابطه صحیح بین دو عدد اعشاری زیر چیست؟", "$s1  ?  $s2",
                "=", listOf(">", "<", "نامشخص"),
                listOf("صفر انتهایی بعد از ممیز ارزش عدد را تغییر نمی‌دهد."), "$s1 = $s2.", r)
        }
        addT("nc_08", "diff_two_ints", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(10, 60)
            val b = r.nextInt(10, 60)
            val d = kotlin.math.abs(a - b)
            q("nc_08", "diff_two_ints", DifficultyLevel.EASY, "dti:$a:$b",
                "اختلاف (فاصله) دو عدد $a و $b چقدر است؟", "|$a − $b|",
                "$d", listOf("${d + 1}", "${d + 2}", "${a + b}"),
                listOf("فاصله همیشه غیرمنفی است: |$a − $b| = $d."), "پاسخ: $d.", r)
        }
        addT("nc_09", "cmp_digit_length", DifficultyLevel.EASY) { r ->
            val big = r.nextInt(1000, 9999)
            val small = r.nextInt(100, 999)
            val swap = r.nextBoolean()
            val x = if (swap) small else big
            val y = if (swap) big else small
            val s = sym(BigDecimal(x), BigDecimal(y))
            q("nc_09", "cmp_digit_length", DifficultyLevel.EASY, "cdl:$x:$y",
                "کدام علامت درست است؟", "$x  ?  $y",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("عدد مثبت با رقم‌های بیشتر، بزرگ‌تر است."), "$x $s $y.", r)
        }
        addT("nc_10", "cmp_simple_dec", DifficultyLevel.EASY) { r ->
            val w = r.nextInt(1, 20)
            val d1 = r.nextInt(1, 9)
            val d2 = r.nextInt(1, 9)
            val s = sym(BigDecimal("$w.$d1"), BigDecimal("$w.$d2"))
            q("nc_10", "cmp_simple_dec", DifficultyLevel.EASY, "csd:$w:$d1:$d2",
                "کدام علامت درست است؟", "$w.$d1  ?  $w.$d2",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("بخش صحیح مساوی است؛ رقم دهم را مقایسه می‌کنیم."), "پاسخ: $s.", r)
        }
        addT("nc_11", "coldest_temp", DifficultyLevel.EASY) { r ->
            val t1 = -r.nextInt(2, 15)
            val t2 = -r.nextInt(2, 15)
            val t3 = r.nextInt(0, 10)
            val list = listOf(t1, t2, t3, t1 - 3).distinct().take(4)
            val finalList = if (list.size == 4) list else listOf(-12, -5, 0, 4)
            val cold = finalList.min()
            q("nc_11", "coldest_temp", DifficultyLevel.EASY, "ct:${finalList.sorted()}",
                "کدام دما سردتر از بقیه است؟", finalList.joinToString(" , ") { "$it°" },
                "$cold°", finalList.filter { it != cold }.map { "$it°" },
                listOf("دمای سردتر همان عدد کوچک‌تر روی محور دما است."), "سردترین دما: $cold°.", r)
        }
        addT("nc_12", "right_of_on_line", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(-15, 10)
            val b = a + r.nextInt(2, 12)
            q("nc_12", "right_of_on_line", DifficultyLevel.EASY, "rol:$a:$b",
                "روی محور اعداد، کدام عدد در سمت راست عدد $a قرار دارد؟", "$a  <  ?",
                "$b", listOf("${a - 1}", "${a - 4}", "$a"),
                listOf("اعداد بزرگ‌تر در سمت راست قرار دارند."), "$b > $a.", r)
        }

        // 10 MEDIUM
        addT("nc_13", "cmp_dec_trap", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(0, 10)
            val a = "$w.5"
            val b = "$w.05"
            val mode = r.nextInt(0, 3)
            val pair = when (mode) {
                0 -> a to b
                1 -> "$w.1" to "$w.09"
                else -> "$w.2" to "$w.18"
            }
            val swap = r.nextBoolean()
            val x = if (swap) pair.second else pair.first
            val y = if (swap) pair.first else pair.second
            val s = sym(BigDecimal(x), BigDecimal(y))
            q("nc_13", "cmp_dec_trap", DifficultyLevel.MEDIUM, "cdt:$x:$y",
                "مقایسه دو عدد اعشاری (دام رایج): کدام علامت درست است؟", "$x  ?  $y",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("تعداد ارقام اعشار را با صفر برابر می‌کنیم سپس مقایسه می‌کنیم."), "$x $s $y.", r)
        }
        addT("nc_14", "cmp_neg_dec", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(1, 9) - r.nextInt(1, 9) * 0.1
            val b = -r.nextInt(1, 9) - r.nextInt(1, 9) * 0.1
            val sa = BigDecimal(String.format("%.1f", a).replace(',', '.')).stripTrailingZeros().toPlainString()
            val sb = BigDecimal(String.format("%.1f", b).replace(',', '.')).stripTrailingZeros().toPlainString()
            val s = sym(BigDecimal(sa), BigDecimal(sb))
            q("nc_14", "cmp_neg_dec", DifficultyLevel.MEDIUM, "cnd:$sa:$sb",
                "کدام علامت مقایسه درست است؟", "$sa  ?  $sb",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("در اعداد منفی، قدر مطلق کوچک‌تر یعنی عدد بزرگ‌تر."), "$sa $s $sb.", r)
        }
        addT("nc_15", "diff_pos_neg", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 20)
            val b = -r.nextInt(2, 20)
            val d = a - b
            q("nc_15", "diff_pos_neg", DifficultyLevel.MEDIUM, "dpn:$a:$b",
                "فاصله دو عدد $a و $b روی محور اعداد چقدر است؟", "|$a − ($b)|",
                "$d", listOf("${kotlin.math.abs(a + b)}", "${d - 2}", "${d + 2}"),
                listOf("$a − ($b) = $a + ${-b} = $d."), "پاسخ: $d.", r)
        }
        addT("nc_16", "between_dec", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 9)
            val d = r.nextInt(1, 8)
            val low = "$w.$d"
            val high = "$w.${d + 1}"
            val mid = "$w.${d}5"
            q("nc_16", "between_dec", DifficultyLevel.MEDIUM, "bd:$low",
                "کدام عدد بین $low و $high قرار دارد؟", "$low < ? < $high",
                mid, listOf("$w.${d + 2}", "${w + 1}.$d", "$w.${maxOf(0, d - 1)}5"),
                listOf("$low = $w.${d}0 و $high = $w.${d + 1}0؛ عدد $mid بین آن‌هاست."), "پاسخ: $mid.", r)
        }
        addT("nc_17", "cmp_frac_dec_simple", DifficultyLevel.MEDIUM) { r ->
            val pairs = listOf(
                Triple("{frac:1|2}", "0.5", "="),
                Triple("{frac:3|4}", "0.7", ">"),
                Triple("{frac:1|4}", "0.3", "<"),
                Triple("{frac:2|5}", "0.4", "="),
                Triple("{frac:3|5}", "0.55", ">"),
                Triple("{frac:1|5}", "0.25", "<")
            )
            val (f, dec, s) = pairs.random(r)
            q("nc_17", "cmp_frac_dec_simple", DifficultyLevel.MEDIUM, "cfd:$f:$dec",
                "کدام علامت مقایسه درست است؟", "$f  ?  $dec",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("کسر را به اعشار تبدیل کرده و با $dec مقایسه می‌کنیم."), "پاسخ: $s.", r)
        }
        addT("nc_18", "sort_three_neg", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(1, 6)
            val b = -r.nextInt(7, 13)
            val c = -r.nextInt(14, 22)
            val ans = "$c < $b < $a"
            q("nc_18", "sort_three_neg", DifficultyLevel.MEDIUM, "s3n:$a:$b:$c",
                "کدام ترتیب صعودی (از کوچک به بزرگ) صحیح است؟", "$a , $b , $c",
                ans,
                listOf("$a < $b < $c", "$b < $c < $a", "$c < $a < $b"),
                listOf("هرچه عدد منفی دورتر از صفر باشد کوچک‌تر است."), "پاسخ: $ans.", r)
        }
        addT("nc_19", "cmp_same_unit_diff_zero", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val x = "$a.0$b"
            val y = "$a.${b}0"
            val swap = r.nextBoolean()
            val p1 = if (swap) y else x
            val p2 = if (swap) x else y
            val s = sym(BigDecimal(p1), BigDecimal(p2))
            q("nc_19", "cmp_same_unit_diff_zero", DifficultyLevel.MEDIUM, "csdz:$p1:$p2",
                "کدام علامت درست است؟", "$p1  ?  $p2",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("$a.0$b صدم است اما $a.${b}0 دهم است."), "$p1 $s $p2.", r)
        }
        addT("nc_20", "cmp_abs_vs_signed", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(2, 15)
            val b = r.nextInt(1, 15)
            val absA = -a
            val s = sym(BigDecimal(absA), BigDecimal(b))
            q("nc_20", "cmp_abs_vs_signed", DifficultyLevel.MEDIUM, "cavs:$a:$b",
                "کدام علامت مقایسه درست است؟", "|$a|  ?  $b",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("|$a| = $absA؛ پس $absA $s $b."), "پاسخ: $s.", r)
        }
        addT("nc_21", "diff_two_neg", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(2, 15)
            val b = -r.nextInt(16, 35)
            val d = a - b
            q("nc_21", "diff_two_neg", DifficultyLevel.MEDIUM, "dtn:$a:$b",
                "اختلاف دو عدد منفی $a و $b چقدر است؟", "|$a − ($b)|",
                "$d", listOf("${-(a + b)}", "${d + 2}", "${maxOf(1, d - 2)}"),
                listOf("|$a + ${-b}| = $d."), "پاسخ: $d.", r)
        }
        addT("nc_22", "cmp_large_int", DifficultyLevel.MEDIUM) { r ->
            val base = r.nextInt(10, 99)
            val d1 = r.nextInt(1, 9)
            val d2 = r.nextInt(1, 9)
            val a = base * 1000 + d1 * 100 + 50
            val b = base * 1000 + d2 * 100 + 50
            val s = sym(BigDecimal(a), BigDecimal(b))
            q("nc_22", "cmp_large_int", DifficultyLevel.MEDIUM, "cli:$a:$b",
                "کدام علامت درست است؟", "$a  ?  $b",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("از چپ‌ترین رقم متفاوت مقایسه می‌کنیم."), "$a $s $b.", r)
        }

        // 8 HARD
        addT("nc_23", "cmp_three_decimals", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(1, 6)
            val a = "0.$d"
            val b = "0.${d}05"
            val c = "0.${d}5"
            val ans = "$a < $b < $c"
            q("nc_23", "cmp_three_decimals", DifficultyLevel.HARD, "c3d:$d",
                "ترتیب صعودی سه عدد اعشاری زیر کدام است؟", "$c , $a , $b",
                ans,
                listOf("$b < $a < $c", "$a < $c < $b", "$c < $b < $a"),
                listOf("همه را 3 رقم اعشار می‌نویسیم: 0.${d}00 < 0.${d}05 < 0.${d}50."), "پاسخ: $ans.", r)
        }
        addT("nc_24", "cmp_neg_frac", DifficultyLevel.HARD) { r ->
            val d = listOf(3, 4, 5, 6, 7).random(r)
            val s = "<" // -1/(d-1) < -1/d because 1/(d-1) > 1/d
            val a = "-{frac:1|${d - 1}}"
            val b = "-{frac:1|$d}"
            q("nc_24", "cmp_neg_frac", DifficultyLevel.HARD, "cnf:$d",
                "کدام علامت مقایسه صحیح است؟", "$a  ?  $b",
                s, listOf(">", "=", "نامشخص"),
                listOf("{frac:1|${d - 1}} > {frac:1|$d}؛ پس با علامت منفی جهت برعکس می‌شود."), "پاسخ: <.", r)
        }
        addT("nc_25", "cmp_dec_diff_exact", DifficultyLevel.HARD) { r ->
            val a = BigDecimal("${r.nextInt(2, 9)}.${r.nextInt(1, 9)}")
            val b = BigDecimal("${r.nextInt(1, 8)}.${r.nextInt(1, 9)}${r.nextInt(1, 9)}")
            val diff = a.subtract(b).abs().stripTrailingZeros().toPlainString()
            val w1 = a.subtract(b).abs().add(BigDecimal("0.1")).stripTrailingZeros().toPlainString()
            val w2 = a.subtract(b).abs().add(BigDecimal("0.01")).stripTrailingZeros().toPlainString()
            val w3 = a.subtract(b).abs().subtract(BigDecimal("0.05")).abs().stripTrailingZeros().toPlainString()
            q("nc_25", "cmp_dec_diff_exact", DifficultyLevel.HARD, "cdd:$a:$b",
                "اختلاف دقیق دو عدد اعشاری زیر چقدر است؟", "|$a − $b|",
                diff, listOf(w1, w2, w3).distinct().filter { it != diff },
                listOf("ممیزها را زیر هم می‌گذاریم و تفریق می‌کنیم."), "اختلاف برابر $diff است.", r)
        }
        addT("nc_26", "midpoint_neg_pos", DifficultyLevel.HARD) { r ->
            val a = -r.nextInt(2, 16)
            val b = a + r.nextInt(2, 10) * 2
            val mid = (a + b) / 2
            q("nc_26", "midpoint_neg_pos", DifficultyLevel.HARD, "mnp:$a:$b",
                "کدام عدد دقیقاً در وسط فاصله $a و $b قرار دارد؟", "($a + $b) ÷ 2",
                "$mid", listOf("${mid + 1}", "${mid - 1}", "${mid + 2}"),
                listOf("میانگین دو عدد برابر ($a + $b) ÷ 2 = $mid است."), "پاسخ: $mid.", r)
        }
        addT("nc_27", "cmp_powers_basic", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 5)
            val b = r.nextInt(2, 4)
            var p1 = 1L; repeat(b) { p1 *= a }
            var p2 = 1L; repeat(a) { p2 *= b }
            val s = sym(BigDecimal(p1), BigDecimal(p2))
            q("nc_27", "cmp_powers_basic", DifficultyLevel.HARD, "cpb:$a:$b",
                "کدام علامت مقایسه درست است؟", "{pow:$a|$b}  ?  {pow:$b|$a}",
                s, listOf(">", "<", "=", "نامشخص").filter { it != s },
                listOf("{pow:$a|$b} = $p1 و {pow:$b|$a} = $p2."), "$p1 $s $p2.", r)
        }
        addT("nc_28", "between_neg_frac", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(1, 7)
            val low = "-$k.5"
            val high = "-$k"
            val mid = "-$k.25"
            q("nc_28", "between_neg_frac", DifficultyLevel.HARD, "bnf:$k",
                "کدام عدد بین $low و $high قرار دارد؟", "$low < ? < $high",
                mid, listOf("-$k.75", "-${k + 1}.2", "${k}.25"),
                listOf("باید عددی منفی و از $low بزرگ‌تر و از $high کوچک‌تر باشد."), "پاسخ: $mid.", r)
        }
        addT("nc_29", "cmp_scientific_simple", DifficultyLevel.HARD) { r ->
            val e1 = r.nextInt(2, 6)
            val e2 = e1 + 1
            val a1 = r.nextInt(4, 9)
            val a2 = r.nextInt(1, 3)
            q("nc_29", "cmp_scientific_simple", DifficultyLevel.HARD, "css:$a1:$e1:$a2:$e2",
                "کدام علامت مقایسه صحیح است؟", "$a1×{pow:10|$e1}  ?  $a2×{pow:10|$e2}",
                "<", listOf(">", "=", "نامشخص"),
                listOf("ابتدا توان 10 را مقایسه می‌کنیم: $e1 < $e2."), "پاسخ: <.", r)
        }
        addT("nc_30", "count_ints_between", DifficultyLevel.HARD) { r ->
            val a = -r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            val cnt = b - a - 1
            q("nc_30", "count_ints_between", DifficultyLevel.HARD, "cib:$a:$b",
                "چند عدد صحیح دقیقاً بین $a و $b قرار دارند؟", "$a < x < $b",
                "$cnt", listOf("${cnt + 1}", "${cnt + 2}", "${cnt - 1}"),
                listOf("تعداد = ($b − $a) − 1 = $cnt."), "پاسخ: $cnt عدد صحیح.", r)
        }
    }
}
