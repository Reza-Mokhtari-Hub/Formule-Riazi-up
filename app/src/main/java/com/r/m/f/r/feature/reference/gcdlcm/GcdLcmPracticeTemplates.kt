package com.r.m.f.r.feature.reference.gcdlcm

import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_8 (moduleKey = "level8_gcd_lcm"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object GcdLcmPracticeTemplates {
    const val MODULE_KEY = "level8_gcd_lcm"

    private fun gcd(a: Long, b: Long): Long =
        java.math.BigInteger.valueOf(a).gcd(java.math.BigInteger.valueOf(b)).toLong()
    private fun lcm(a: Long, b: Long): Long = if (a == 0L || b == 0L) 0L else (a / gcd(a, b)) * b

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
        addT("gl_01", "gcd_small", DifficultyLevel.EASY) { r ->
            val g = r.nextInt(2, 7).toLong()
            val a = g * r.nextInt(2, 6)
            val b = g * r.nextInt(2, 6)
            val ans = gcd(a, b)
            q("gl_01", "gcd_small", DifficultyLevel.EASY, "gs:$a:$b",
                "ب.م.م دو عدد $a و $b کدام است؟", "ب.م.م($a, $b)", "$ans",
                listOf("${ans + 1}", "${ans * 2}", "${maxOf(1L, ans - 1)}"),
                listOf("بزرگ‌ترین شمارنده مشترک $a و $b برابر $ans است."), "ب.م.م = $ans.", r)
        }
        addT("gl_02", "lcm_small", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 10).toLong()
            val b = r.nextInt(2, 10).toLong()
            val ans = lcm(a, b)
            q("gl_02", "lcm_small", DifficultyLevel.EASY, "ls:$a:$b",
                "ک.م.م دو عدد $a و $b چند است؟", "ک.م.م($a, $b)", "$ans",
                listOf("${ans + a}", "${a + b}", "${maxOf(1L, ans - 1)}"),
                listOf("کوچک‌ترین مضرب مشترک $a و $b برابر $ans است."), "ک.م.م = $ans.", r)
        }
        addT("gl_03", "gcd_multiple", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 12).toLong()
            val b = a * r.nextInt(2, 6)
            q("gl_03", "gcd_multiple", DifficultyLevel.EASY, "gm:$a:$b",
                "عدد $b مضرب $a است. ب.م.م($a, $b) چند است؟", null, "$a",
                listOf("$b", "1", "${a * 2}"),
                listOf("وقتی یکی بر دیگری بخش‌پذیر است، ب.م.م عدد کوچک‌تر است."), "پاسخ: $a.", r)
        }
        addT("gl_04", "lcm_multiple", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 12).toLong()
            val b = a * r.nextInt(2, 6)
            q("gl_04", "lcm_multiple", DifficultyLevel.EASY, "lm:$a:$b",
                "عدد $b مضرب $a است. ک.م.م($a, $b) چند است؟", null, "$b",
                listOf("$a", "${a * b}", "${b * 2}"),
                listOf("وقتی یکی بر دیگری بخش‌پذیر است، ک.م.م عدد بزرگ‌تر است."), "پاسخ: $b.", r)
        }
        addT("gl_05", "gcd_coprime", DifficultyLevel.EASY) { r ->
            val pairs = listOf(4L to 9L, 5L to 8L, 7L to 10L, 8L to 15L, 9L to 14L, 11L to 13L)
            val (a, b) = pairs.random(r)
            q("gl_05", "gcd_coprime", DifficultyLevel.EASY, "gc:$a:$b",
                "ب.م.م دو عدد نسبت به هم اول $a و $b کدام است؟", "ب.م.م($a, $b)", "1",
                listOf("0", "$a", "${a * b}"),
                listOf("تنها مقسوم‌علیه مشترک دو عدد متباین (نسبت به هم اول) عدد 1 است."), "پاسخ: 1.", r)
        }
        addT("gl_06", "lcm_coprime", DifficultyLevel.EASY) { r ->
            val pairs = listOf(3L to 5L, 4L to 7L, 5L to 6L, 4L to 9L, 5L to 8L, 7L to 9L)
            val (a, b) = pairs.random(r)
            q("gl_06", "lcm_coprime", DifficultyLevel.EASY, "lc:$a:$b",
                "ک.م.م دو عدد نسبت به هم اول $a و $b چند است؟", "ک.م.م($a, $b)", "${a * b}",
                listOf("1", "${a + b}", "${a * b + 1}"),
                listOf("ک.م.م دو عدد نسبت به هم اول برابر حاصل‌ضرب آن‌ها است."), "پاسخ: ${a * b}.", r)
        }
        addT("gl_07", "gcd_same", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(3, 50)
            q("gl_07", "gcd_same", DifficultyLevel.EASY, "gsm:$a",
                "ب.م.م($a, $a) کدام است؟", null, "$a", listOf("1", "${a * 2}", "0"),
                listOf("ب.م.م هر عدد با خودش برابر خودش است."), "پاسخ: $a.", r)
        }
        addT("gl_08", "lcm_same", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(3, 50)
            q("gl_08", "lcm_same", DifficultyLevel.EASY, "lsm:$a",
                "ک.م.م($a, $a) کدام است؟", null, "$a", listOf("1", "${a * a}", "${a * 2}"),
                listOf("ک.م.م هر عدد با خودش برابر خودش است."), "پاسخ: $a.", r)
        }
        addT("gl_09", "gcd_with_1", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 40)
            q("gl_09", "gcd_with_1", DifficultyLevel.EASY, "g1:$a",
                "حاصل ب.م.م(1, $a) چیست؟", null, "1", listOf("$a", "0", "${a + 1}"),
                listOf("ب.م.م عدد 1 با هر عدد طبیعی برابر 1 است."), "پاسخ: 1.", r)
        }
        addT("gl_10", "lcm_with_1", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 40)
            q("gl_10", "lcm_with_1", DifficultyLevel.EASY, "l1:$a",
                "حاصل ک.م.م(1, $a) چیست؟", null, "$a", listOf("1", "0", "${a * 2}"),
                listOf("ک.م.م عدد 1 با هر عدد طبیعی برابر همان عدد است."), "پاسخ: $a.", r)
        }
        addT("gl_11", "gcd_zero", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 40)
            q("gl_11", "gcd_zero", DifficultyLevel.EASY, "g0:$a",
                "طبق تعریف ریاضی، ب.م.م(0, $a) کدام است؟", null, "$a", listOf("0", "1", "${a * 2}"),
                listOf("هر عدد صفر را می‌شمارد؛ پس بزرگ‌ترین شمارنده مشترک با $a خود $a است."), "پاسخ: $a.", r)
        }
        addT("gl_12", "lcm_zero", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 40)
            q("gl_12", "lcm_zero", DifficultyLevel.EASY, "l0:$a",
                "ک.م.م(0, $a) برابر چند است؟", null, "0", listOf("$a", "1", "${a * 2}"),
                listOf("طبق قرارداد، ک.م.م هر عدد با صفر برابر 0 است."), "پاسخ: 0.", r)
        }

        // 10 MEDIUM
        addT("gl_13", "gcd_med", DifficultyLevel.MEDIUM) { r ->
            val g = r.nextInt(3, 12).toLong()
            val a = g * r.nextInt(2, 7)
            val b = g * r.nextInt(3, 9)
            val ans = gcd(a, b)
            q("gl_13", "gcd_med", DifficultyLevel.MEDIUM, "gmd:$a:$b",
                "ب.م.م دو عدد $a و $b را بیابید.", "ب.م.م($a, $b)", "$ans",
                listOf("${ans * 2}", "${maxOf(1L, ans - 1)}", "${ans + 2}"),
                listOf("با الگوریتم اقلیدس یا تجزیه به عوامل اول: ب.م.م = $ans."), "ب.م.م = $ans.", r)
        }
        addT("gl_14", "lcm_med", DifficultyLevel.MEDIUM) { r ->
            val g = r.nextInt(2, 6).toLong()
            val a = g * r.nextInt(2, 6)
            val b = g * r.nextInt(2, 7)
            val ans = lcm(a, b)
            q("gl_14", "lcm_med", DifficultyLevel.MEDIUM, "lmd:$a:$b",
                "ک.م.م دو عدد $a و $b کدام است؟", "ک.م.م($a, $b)", "$ans",
                listOf("${ans / 2}", "${ans * 2}", "${a * b}").distinct().filter { it != "$ans" },
                listOf("ک.م.م = ($a × $b) ÷ ب.م.م($a, $b) = $ans."), "ک.م.م = $ans.", r)
        }
        addT("gl_15", "product_rule", DifficultyLevel.MEDIUM) { r ->
            val g = r.nextInt(2, 8).toLong()
            val x = listOf(2L to 3L, 3L to 5L, 2L to 5L, 3L to 4L).random(r)
            val a = g * x.first
            val b = g * x.second
            val l = lcm(a, b)
            val prod = a * b
            q("gl_15", "product_rule", DifficultyLevel.MEDIUM, "pr:$a:$b",
                "اگر ب.م.م دو عدد برابر $g و ک.م.م آن‌ها $l باشد، حاصل‌ضرب دو عدد چیست؟", "$g × $l",
                "$prod", listOf("${g + l}", "${l - g}", "${prod / 2}"),
                listOf("فرمول طلایی: a × b = ب.م.م × ک.م.م = $g × $l = $prod."), "پاسخ: $prod.", r)
        }
        addT("gl_16", "gcd_consecutive", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(5, 80)
            q("gl_16", "gcd_consecutive", DifficultyLevel.MEDIUM, "gcon:$n",
                "ب.م.م دو عدد طبیعی متوالی $n و ${n + 1} چند است؟", null, "1",
                listOf("2", "$n", "${n + 1}"),
                listOf("هر دو عدد طبیعی متوالی نسبت به هم اول‌اند."), "پاسخ: 1.", r)
        }
        addT("gl_17", "lcm_consecutive", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(4, 15).toLong()
            val ans = n * (n + 1)
            q("gl_17", "lcm_consecutive", DifficultyLevel.MEDIUM, "lcon:$n",
                "ک.م.م دو عدد متوالی $n و ${n + 1} کدام است؟", "$n × ${n + 1}", "$ans",
                listOf("${2 * n + 1}", "1", "${ans - n}"),
                listOf("چون ب.م.م دو عدد متوالی 1 است، ک.م.م برابر حاصل‌ضرب آن‌هاست."), "پاسخ: $ans.", r)
        }
        addT("gl_18", "word_bell", DifficultyLevel.MEDIUM) { r ->
            val pairs = listOf(4L to 6L, 6L to 8L, 6L to 9L, 8L to 12L, 10L to 15L)
            val (a, b) = pairs.random(r)
            val ans = lcm(a, b)
            q("gl_18", "word_bell", DifficultyLevel.MEDIUM, "wb:$a:$b",
                "دو زنگ هر $a دقیقه و هر $b دقیقه یک بار به صدا در می‌آیند. پس از چند دقیقه دوباره هم‌زمان زنگ می‌زنند؟",
                "ک.م.م($a, $b)", "$ans دقیقه", listOf("${a + b} دقیقه", "${a * b} دقیقه", "${gcd(a, b)} دقیقه").distinct().filter { it != "$ans دقیقه" },
                listOf("زمان هم‌زمانی بعدی برابر ک.م.م($a, $b) = $ans است."), "پاسخ: $ans دقیقه.", r)
        }
        addT("gl_19", "word_tile", DifficultyLevel.MEDIUM) { r ->
            val g = r.nextInt(4, 10).toLong()
            val a = g * listOf(2, 3, 5).random(r)
            val b = g * listOf(3, 4, 5, 7).random(r)
            val ans = gcd(a, b)
            q("gl_19", "word_tile", DifficultyLevel.MEDIUM, "wt:$a:$b",
                "دو روبان به طول‌های $a و $b متر داریم. بیشترین طول قطعات مساوی بدون اضافه‌آمدن چند متر است؟",
                "ب.م.م($a, $b)", "$ans متر", listOf("${lcm(a, b)} متر", "${ans + 2} متر", "${maxOf(1L, ans - 1)} متر"),
                listOf("بیشترین طول مساوی برابر ب.م.م($a, $b) = $ans است."), "پاسخ: $ans متر.", r)
        }
        addT("gl_20", "gcd_three", DifficultyLevel.MEDIUM) { r ->
            val g = r.nextInt(2, 8).toLong()
            val a = g * 2
            val b = g * 3
            val c = g * 4
            val ans = gcd(gcd(a, b), c)
            q("gl_20", "gcd_three", DifficultyLevel.MEDIUM, "g3:$a:$b:$c",
                "ب.م.م سه عدد $a، $b و $c کدام است؟", null, "$ans",
                listOf("${ans * 2}", "${maxOf(1L, ans - 1)}", "${ans + 2}"),
                listOf("ب.م.م($a, $b) = $g و ب.م.م($g, $c) = $ans."), "پاسخ: $ans.", r)
        }
        addT("gl_21", "simplify_via_gcd", DifficultyLevel.MEDIUM) { r ->
            val g = r.nextInt(3, 10).toLong()
            val num = g * 3
            val den = g * 5
            q("gl_21", "simplify_via_gcd", DifficultyLevel.MEDIUM, "sg:$num:$den",
                "برای ساده کردن کسر {frac:$num|$den} در یک مرحله، صورت و مخرج را بر کدام عدد تقسیم می‌کنیم؟",
                "ب.م.م($num, $den)", "$g", listOf("${g * 2}", "${g + 1}", "3"),
                listOf("ب.م.م($num, $den) = $g."), "تقسیم بر $g کسر را به {frac:3|5} ساده می‌کند.", r)
        }
        addT("gl_22", "gcd_from_factors", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 4)
            val a2 = r.nextInt(a1 + 1, a1 + 3)
            val b1 = r.nextInt(2, 4)
            val b2 = r.nextInt(1, b1)
            q("gl_22", "gcd_from_factors", DifficultyLevel.MEDIUM, "gff:$a1:$a2:$b1:$b2",
                "ب.م.م دو عدد {pow:2|$a1}×{pow:3|$b1} و {pow:2|$a2}×{pow:3|$b2} کدام است؟", null,
                "{pow:2|$a1}×{pow:3|$b2}", listOf("{pow:2|$a2}×{pow:3|$b1}", "{pow:2|$a1}×{pow:3|$b1}", "{pow:2|$a2}×{pow:3|$b2}"),
                listOf("در ب.م.م از عوامل مشترک با کمترین توان استفاده می‌کنیم."), "پاسخ: {pow:2|$a1}×{pow:3|$b2}.", r)
        }

        // 8 HARD
        addT("gl_23", "find_lcm_from_gcd", DifficultyLevel.HARD) { r ->
            val g = r.nextInt(3, 9).toLong()
            val p = listOf(2L to 5L, 3L to 4L, 2L to 7L, 3L to 5L).random(r)
            val a = g * p.first
            val b = g * p.second
            val l = lcm(a, b)
            q("gl_23", "find_lcm_from_gcd", DifficultyLevel.HARD, "flg:$a:$b",
                "حاصل‌ضرب دو عدد ${a * b} و ب.م.م آن‌ها $g است. ک.م.م آن‌ها کدام است؟", "${a * b} ÷ $g",
                "$l", listOf("${l + g}", "${l / 2}", "${l * 2}"),
                listOf("ک.م.م = (a × b) ÷ ب.م.م = ${a * b} ÷ $g = $l."), "پاسخ: $l.", r)
        }
        addT("gl_24", "find_other_num", DifficultyLevel.HARD) { r ->
            val g = r.nextInt(2, 7).toLong()
            val p = listOf(2L to 3L, 3L to 5L, 2L to 5L, 4L to 5L).random(r)
            val a = g * p.first
            val b = g * p.second
            val l = lcm(a, b)
            q("gl_24", "find_other_num", DifficultyLevel.HARD, "fon:$a:$b",
                "ب.م.م دو عدد $g و ک.م.م آن‌ها $l است. اگر یکی از اعداد $a باشد، عدد دیگر چیست؟", "($g × $l) ÷ $a",
                "$b", listOf("${b + g}", "${maxOf(1L, b - g)}", "${b * 2}"),
                listOf("عدد دوم = ($g × $l) ÷ $a = $b."), "پاسخ: $b.", r)
        }
        addT("gl_25", "lcm_from_factors", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(1, 3)
            val a2 = r.nextInt(a1 + 1, a1 + 3)
            val b1 = r.nextInt(2, 4)
            val b2 = r.nextInt(1, b1)
            q("gl_25", "lcm_from_factors", DifficultyLevel.HARD, "lff:$a1:$a2:$b1:$b2",
                "ک.م.م دو عدد {pow:2|$a1}×{pow:3|$b1} و {pow:2|$a2}×{pow:3|$b2} کدام است؟", null,
                "{pow:2|$a2}×{pow:3|$b1}", listOf("{pow:2|$a1}×{pow:3|$b2}", "{pow:2|$a1}×{pow:3|$b1}", "{pow:2|$a2}×{pow:3|$b2}"),
                listOf("در ک.م.م همه عوامل را با بیشترین توان ضرب می‌کنیم."), "پاسخ: {pow:2|$a2}×{pow:3|$b1}.", r)
        }
        addT("gl_26", "euclid_step", DifficultyLevel.HARD) { r ->
            val b = r.nextInt(12, 35)
            val qVal = r.nextInt(2, 5)
            val rem = r.nextInt(1, b - 1)
            val a = b * qVal + rem
            q("gl_26", "euclid_step", DifficultyLevel.HARD, "es:$a:$b",
                "در الگوریتم اقلیدس، $a = $b × $qVal + $rem. پس ب.م.م($a, $b) برابر ب.م.م کدام جفت است؟", null,
                "($b, $rem)", listOf("($a, $rem)", "($b, $qVal)", "($qVal, $rem)"),
                listOf("در هر گام اقلیدس، ب.م.م(a, b) = ب.م.م(b, r)."), "پاسخ: ($b, $rem).", r)
        }
        addT("gl_27", "gcd_big", DifficultyLevel.HARD) { r ->
            val g = r.nextInt(6, 16).toLong()
            val a = g * 5
            val b = g * 7
            q("gl_27", "gcd_big", DifficultyLevel.HARD, "gb:$a:$b",
                "با روش اقلیدس ب.م.م دو عدد $a و $b را بیابید.", "ب.م.م($a, $b)", "$g",
                listOf("${g * 2}", "${g - 1}", "${g + 2}"),
                listOf("$b = $a × 1 + ${b - a}.", "ادامه اقلیدس به باقی‌مانده صفر و مقسوم‌علیه $g می‌رسد."), "پاسخ: $g.", r)
        }
        addT("gl_28", "lcm_three", DifficultyLevel.HARD) { r ->
            val sets = listOf(Triple(4L, 6L, 8L), Triple(3L, 4L, 6L), Triple(4L, 5L, 10L), Triple(6L, 8L, 12L), Triple(4L, 6L, 9L))
            val (a, b, c) = sets.random(r)
            val ans = lcm(lcm(a, b), c)
            q("gl_28", "lcm_three", DifficultyLevel.HARD, "l3:$a:$b:$c",
                "ک.م.م سه عدد $a، $b و $c چند است؟", null, "$ans",
                listOf("${ans / 2}", "${ans * 2}", "${a + b + c}").distinct().filter { it != "$ans" },
                listOf("ک.م.م($a, $b) = ${lcm(a, b)} ← ک.م.م(${lcm(a, b)}, $c) = $ans."), "پاسخ: $ans.", r)
        }
        addT("gl_29", "gcd_even_consec", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(2, 40) * 2
            q("gl_29", "gcd_even_consec", DifficultyLevel.HARD, "gec:$n",
                "ب.م.م دو عدد زوج متوالی $n و ${n + 2} همواره چند است؟", null, "2",
                listOf("1", "4", "$n"),
                listOf("اختلاف آن‌ها 2 است و هر دو زوج‌اند؛ پس ب.م.م = 2."), "پاسخ: 2.", r)
        }
        addT("gl_30", "common_div_max_rem", DifficultyLevel.HARD) { r ->
            val g = r.nextInt(5, 14).toLong()
            val rem = r.nextInt(1, 4).toLong()
            val a = g * 3 + rem
            val b = g * 5 + rem
            q("gl_30", "common_div_max_rem", DifficultyLevel.HARD, "cdmr:$a:$b:$rem",
                "بزرگ‌ترین عددی که اگر $a و $b را بر آن تقسیم کنیم هر دو باقی‌مانده $rem بدهند کدام است؟",
                "ب.م.م(${a - rem}, ${b - rem})", "$g",
                listOf("${g + 1}", "${g * 2}", "${maxOf(1L, g - 1)}"),
                listOf("باقی‌مانده $rem را کم می‌کنیم: ب.م.م(${a - rem}, ${b - rem}) = $g."), "پاسخ: $g.", r)
        }
    }
}
