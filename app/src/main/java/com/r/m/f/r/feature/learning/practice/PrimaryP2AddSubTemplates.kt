package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object PrimaryP2AddSubTemplates {

    private const val MOD = "primary_add_sub"

    private fun q(
        tId: String,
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
        moduleKey = MOD,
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

    private val names = listOf("سارا", "علی", "مینا", "رضا", "نگار", "امیر")

    val templates: List<QuestionTemplate> = buildList {
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, MOD, skill, diff, gen))
        }

        // ==================== EASY (16) ====================
        addT("p2_t01", "add_basic", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 20)
            val b = r.nextInt(1, 15)
            val ans = a + b
            q("p2_t01", "add_basic", DifficultyLevel.EASY, "ab:$a:$b",
                "حاصل جمع زیر چند است؟", "$a + $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("از $a شروع می‌کنیم و $b واحد جلو می‌رویم: $ans."), "پاسخ برابر $ans است.",
                if (ans <= 25) VisualSpec.FrogHopLineSpec(a, 1, b, ans + 2) else null)
        }
        addT("p2_t02", "sub_basic", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(6, 30)
            val b = r.nextInt(1, a - 1)
            val ans = a - b
            q("p2_t02", "sub_basic", DifficultyLevel.EASY, "sb:$a:$b",
                "حاصل تفریق زیر چند است؟", "$a − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$ans + $b = $a."), "پاسخ برابر $ans است.")
        }
        addT("p2_t03", "friends_10", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 10)
            val b = 10 - a
            val nm = names[r.nextInt(names.size)]
            q("p2_t03", "friends_10", DifficultyLevel.EASY, "f10:$a:$nm",
                "$nm عدد $a را دارد. چه عددی با آن جمع شود تا ۱۰ شود؟", "$a + ؟ = 10",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("۱۰ − $a = $b."), "دوستِ ۱۰ عدد $a برابر $b است.")
        }
        addT("p2_t04", "add_tens", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 8) * 10
            val b = r.nextInt(1, 9) * 10
            val ans = a + b
            q("p2_t04", "add_tens", DifficultyLevel.EASY, "at:$a:$b",
                "حاصل جمع ده‌تایی‌های زیر چیست؟", "$a + $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 20L, -20L), r),
                listOf("${a / 10} + ${b / 10} = ${ans / 10} ده‌تایی یعنی $ans."), "پاسخ برابر $ans است.")
        }
        addT("p2_t05", "sub_tens", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(3, 10) * 10
            val b = r.nextInt(1, a / 10) * 10
            val ans = a - b
            q("p2_t05", "sub_tens", DifficultyLevel.EASY, "st:$a:$b",
                "حاصل تفریق زیر کدام است؟", "$a − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 20L, -20L), r),
                listOf("${a / 10} − ${b / 10} = ${ans / 10} ده‌تایی = $ans."), "پاسخ برابر $ans است.")
        }
        addT("p2_t06", "add_no_carry", DifficultyLevel.EASY) { r ->
            val t1 = r.nextInt(1, 7)
            val o1 = r.nextInt(0, 7)
            val t2 = r.nextInt(1, 9 - t1)
            val o2 = r.nextInt(0, 9 - o1)
            val a = t1 * 10 + o1
            val b = t2 * 10 + o2
            val ans = a + b
            q("p2_t06", "add_no_carry", DifficultyLevel.EASY, "anc:$a:$b",
                "جمع ستونی زیر را حساب کن:", "$a + $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("یکان: $o1+$o2=${o1 + o2}؛ دهگان: $t1+$t2=${t1 + t2}."), "پاسخ = $ans.",
                VisualSpec.ColumnArithmeticSpec(a, b, "+", false))
        }
        addT("p2_t07", "sub_no_borrow", DifficultyLevel.EASY) { r ->
            val t1 = r.nextInt(3, 10)
            val o1 = r.nextInt(3, 10)
            val t2 = r.nextInt(1, t1)
            val o2 = r.nextInt(0, o1)
            val a = t1 * 10 + o1
            val b = t2 * 10 + o2
            val ans = a - b
            q("p2_t07", "sub_no_borrow", DifficultyLevel.EASY, "snb:$a:$b",
                "تفریق ستونی زیر را حساب کن:", "$a − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("یکان: $o1−$o2=${o1 - o2}؛ دهگان: $t1−$t2=${t1 - t2}."), "پاسخ = $ans.",
                VisualSpec.ColumnArithmeticSpec(a, b, "-", false))
        }
        addT("p2_t08", "doubles_add", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 40)
            val ans = a + a
            val nm = names[r.nextInt(names.size)]
            q("p2_t08", "doubles_add", DifficultyLevel.EASY, "dbl:$a:$nm",
                "$nm دو بستهٔ ${a}تایی مهره دارد. جمعاً چند مهره دارد؟", "$a + $a",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, 10L, -1L), r),
                listOf("دوبرابر $a برابر $ans است."), "پاسخ برابر $ans است.")
        }
        addT("p2_t09", "add_zero", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 99)
            val nm = names[r.nextInt(names.size)]
            q("p2_t09", "add_zero", DifficultyLevel.EASY, "az:$a:$nm",
                "حاصل جمع $a + 0 در امتیازهای $nm چیست؟", "$a + 0",
                ChoiceBuilder.buildChoices("$a", listOf("0", "${a + 1}", "${(a - 1).coerceAtLeast(1)}", "${a + 10}"), r),
                listOf("جمع با صفر عدد را تغییر نمی‌دهد."), "پاسخ همان $a است.")
        }
        addT("p2_t10", "make_ten_add", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(6, 10)
            val b = r.nextInt(5, 10)
            val ans = a + b
            val nm = names[r.nextInt(names.size)]
            q("p2_t10", "make_ten_add", DifficultyLevel.EASY, "mta:$a:$b:$nm",
                "با روش ده‌تاسازی، $a + $b را برای $nm حساب کن:", "$a + $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("اول ۱۰ می‌سازیم و باقی را اضافه می‌کنیم."), "پاسخ = $ans.")
        }
        addT("p2_t11", "add_three_small", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 12)
            val b = r.nextInt(2, 12)
            val c = r.nextInt(1, 10)
            val ans = a + b + c
            q("p2_t11", "add_three_small", DifficultyLevel.EASY, "a3:$a:$b:$c",
                "جمع سه عدد زیر چند است؟", "$a + $b + $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$a + $b = ${a + b} و ${a + b} + $c = $ans."), "پاسخ برابر $ans است.")
        }
        addT("p2_t12", "add_one_ten_more", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(10, 89)
            val ans = a + 10
            q("p2_t12", "add_one_ten_more", DifficultyLevel.EASY, "p10:$a",
                "۱۰ تا بیشتر از عدد $a چه عددی است؟", "$a + 10",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(1L, -1L, 20L, -10L), r),
                listOf("فقط دهگان یکی زیاد می‌شود: $ans."), "پاسخ برابر $ans است.")
        }
        addT("p2_t13", "sub_ten_less", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(15, 99)
            val ans = a - 10
            q("p2_t13", "sub_ten_less", DifficultyLevel.EASY, "m10:$a",
                "۱۰ تا کمتر از عدد $a کدام است؟", "$a − 10",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(1L, -1L, -20L, 10L), r),
                listOf("فقط دهگان یکی کم می‌شود: $ans."), "پاسخ برابر $ans است.")
        }
        addT("p2_t14", "word_add_easy", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(5, 35)
            val b = r.nextInt(4, 25)
            val ans = a + b
            val nm = names[r.nextInt(names.size)]
            q("p2_t14", "word_add_easy", DifficultyLevel.EASY, "wae:$a:$b:$nm",
                "$nm $a برچسب داشت و $b برچسب دیگر گرفت. الان چند برچسب دارد؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("$a + $b = $ans."), "او $ans برچسب دارد.")
        }
        addT("p2_t15", "word_sub_easy", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(15, 45)
            val b = r.nextInt(4, 14)
            val ans = a - b
            val nm = names[r.nextInt(names.size)]
            q("p2_t15", "word_sub_easy", DifficultyLevel.EASY, "wse:$a:$b:$nm",
                "$nm $a مهره داشت و $b تا به دوستش داد. چند مهره باقی ماند؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$a − $b = $ans."), "$ans مهره باقی مانده است.")
        }
        addT("p2_t16", "commutative_fill", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(4, 30)
            val b = r.nextInt(5, 30)
            val nm = names[r.nextInt(names.size)]
            q("p2_t16", "commutative_fill", DifficultyLevel.EASY, "cf:$a:$b:$nm",
                "جای خالی را برای $nm پر کن:", "$a + $b = $b + ؟",
                ChoiceBuilder.buildNumericChoices(a.toLong(), listOf(-1L, 1L, 2L, b.toLong() - a), r).let {
                    ChoiceBuilder.buildChoices("$a", listOf("${a + 1}", "${(a - 1).coerceAtLeast(1)}", "$b", "${a + b}"), r)
                },
                listOf("در جمع جابه‌جایی دو عدد حاصل را عوض نمی‌کند."), "عدد گم‌شده $a است.")
        }

        // ==================== MEDIUM (14) ====================
        addT("p2_t17", "add_with_carry", DifficultyLevel.MEDIUM) { r ->
            val t1 = r.nextInt(1, 7)
            val o1 = r.nextInt(4, 10)
            val t2 = r.nextInt(1, 8 - t1)
            val o2 = r.nextInt(10 - o1, 10)
            val a = t1 * 10 + o1
            val b = t2 * 10 + o2
            val ans = a + b
            q("p2_t17", "add_with_carry", DifficultyLevel.MEDIUM, "awc:$a:$b",
                "جمع ستونی با انتقال زیر را حل کن:", "$a + $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("یکان: $o1+$o2=${o1 + o2} (انتقال ۱ به دهگان).", "دهگان: $t1+$t2+1=${t1 + t2 + 1}."), "پاسخ = $ans.",
                VisualSpec.ColumnArithmeticSpec(a, b, "+", true))
        }
        addT("p2_t18", "sub_with_borrow", DifficultyLevel.MEDIUM) { r ->
            val t1 = r.nextInt(3, 10)
            val o1 = r.nextInt(0, 6)
            val t2 = r.nextInt(1, t1)
            val o2 = r.nextInt(o1 + 1, 10)
            val a = t1 * 10 + o1
            val b = t2 * 10 + o2
            val ans = a - b
            q("p2_t18", "sub_with_borrow", DifficultyLevel.MEDIUM, "swb:$a:$b",
                "تفریق ستونی با قرض را حساب کن:", "$a − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 2L, -2L), r),
                listOf("۱ ده‌تایی از $t1 قرض می‌گیریم: ${o1 + 10}−$o2=${o1 + 10 - o2}.", "دهگان: ${t1 - 1}−$t2=${t1 - 1 - t2}."), "پاسخ = $ans.",
                VisualSpec.ColumnArithmeticSpec(a, b, "-", true))
        }
        addT("p2_t19", "trick_plus_9", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(12, 89)
            val ans = a + 9
            q("p2_t19", "trick_plus_9", DifficultyLevel.MEDIUM, "tp9:$a",
                "با ترفند ذهنی (+۱۰ سپس −۱) حاصل زیر چیست؟", "$a + 9",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, 10L), r),
                listOf("$a + 10 = ${a + 10} و ${a + 10} − 1 = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t20", "trick_minus_9", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(20, 99)
            val ans = a - 9
            q("p2_t20", "trick_minus_9", DifficultyLevel.MEDIUM, "tm9:$a",
                "با ترفند ذهنی (−۱۰ سپس +۱) حاصل را بیاب:", "$a − 9",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, -2L, 2L), r),
                listOf("$a − 10 = ${a - 10} و ${a - 10} + 1 = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t21", "missing_addend", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(10, 55)
            val b = r.nextInt(8, 40)
            val sum = a + b
            q("p2_t21", "missing_addend", DifficultyLevel.MEDIUM, "ma:$a:$sum",
                "عدد گم‌شده کدام است؟", "$a + ؟ = $sum",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("از عمل معکوس استفاده می‌کنیم: $sum − $a = $b."), "پاسخ برابر $b است.")
        }
        addT("p2_t22", "missing_subtrahend", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(8, 45)
            val c = r.nextInt(5, 45)
            val a = b + c
            q("p2_t22", "missing_subtrahend", DifficultyLevel.MEDIUM, "msb:$a:$c",
                "جای خالی را پیدا کن:", "$a − ؟ = $c",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("$a − $c = $b."), "پاسخ برابر $b است.")
        }
        addT("p2_t23", "add_3digit_simple", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(120, 480)
            val b = r.nextInt(110, 410)
            val ans = a + b
            q("p2_t23", "add_3digit_simple", DifficultyLevel.MEDIUM, "a3d:$a:$b",
                "حاصل جمع سه‌رقمی زیر چند است؟", "$a + $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 100L, -100L), r),
                listOf("یکان، دهگان و صدگان را به‌ترتیب جمع می‌زنیم: $ans."), "پاسخ = $ans.",
                VisualSpec.ColumnArithmeticSpec(a, b, "+", true))
        }
        addT("p2_t24", "sub_3digit_simple", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(110, 390)
            val ans = r.nextInt(120, 480)
            val a = b + ans
            q("p2_t24", "sub_3digit_simple", DifficultyLevel.MEDIUM, "s3d:$a:$b",
                "حاصل تفریق سه‌رقمی زیر چند است؟", "$a − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 100L, -1L), r),
                listOf("کنترل: $ans + $b = $a."), "پاسخ = $ans.")
        }
        addT("p2_t25", "sub_from_100", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(11, 92)
            val ans = 100 - b
            q("p2_t25", "sub_from_100", DifficultyLevel.MEDIUM, "sf100:$b",
                "حاصل ۱۰۰ − $b چیست؟", "100 − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("$b + $ans = 100."), "پاسخ = $ans.")
        }
        addT("p2_t26", "compare_sums", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(10, 40)
            val b = r.nextInt(10, 40)
            val c = r.nextInt(10, 40)
            val d = r.nextInt(10, 40)
            val s1 = a + b
            val s2 = c + d
            val sign = when { s1 > s2 -> ">"; s1 < s2 -> "<"; else -> "=" }
            q("p2_t26", "compare_sums", DifficultyLevel.MEDIUM, "csum:$a:$b:$c:$d",
                "کدام علامت درست است؟", "$a + $b  ؟  $c + $d",
                ChoiceBuilder.buildChoices(sign, listOf(">", "<", "=", "≠"), r),
                listOf("طرف چپ = $s1 و طرف راست = $s2."), "پس $s1 $sign $s2.")
        }
        addT("p2_t27", "add_three_2digit", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(10, 35)
            val b = r.nextInt(10, 35)
            val c = r.nextInt(5, 25)
            val ans = a + b + c
            q("p2_t27", "add_three_2digit", DifficultyLevel.MEDIUM, "a32:$a:$b:$c",
                "جمع سه عدد زیر را حساب کن:", "$a + $b + $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("$a + $b = ${a + b}، سپس + $c = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t28", "how_many_more", DifficultyLevel.MEDIUM) { r ->
            val big = r.nextInt(30, 88)
            val small = r.nextInt(10, big - 5)
            val ans = big - small
            q("p2_t28", "how_many_more", DifficultyLevel.MEDIUM, "hmm:$big:$small",
                "عدد $big چند تا از عدد $small بزرگ‌تر است؟", "$big − $small",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("تفاوت دو عدد = $big − $small = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t29", "word_difference", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(30, 90)
            val b = r.nextInt(10, a - 4)
            val ans = a - b
            val nm = names[r.nextInt(names.size)]
            q("p2_t29", "word_difference", DifficultyLevel.MEDIUM, "wd:$a:$b:$nm",
                "کتاب $nm $a صفحه دارد. اگر $b صفحه خوانده باشد، چند صفحه مانده است؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("$a − $b = $ans."), "$ans صفحه باقی مانده است.")
        }
        addT("p2_t30", "chain_add_sub", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(25, 65)
            val b = r.nextInt(8, 25)
            val c = r.nextInt(5, 20)
            val ans = a + b - c
            q("p2_t30", "chain_add_sub", DifficultyLevel.MEDIUM, "cas:$a:$b:$c",
                "حاصل عبارت زیر چیست؟", "$a + $b − $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("$a + $b = ${a + b} و ${a + b} − $c = $ans."), "پاسخ = $ans.")
        }

        // ==================== HARD (10) ====================
        addT("p2_t31", "two_step_word", DifficultyLevel.HARD) { r ->
            val start = r.nextInt(30, 70)
            val gave = r.nextInt(8, 24)
            val got = r.nextInt(10, 29)
            val ans = start - gave + got
            val nm = names[r.nextInt(names.size)]
            q("p2_t31", "two_step_word", DifficultyLevel.HARD, "2sw:$start:$gave:$got:$nm",
                "$nm $start تیله داشت. $gave تا به دوستش داد و $got تا جدید خرید. الان چند تیله دارد؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("$start − $gave = ${start - gave}.", "${start - gave} + $got = $ans."), "پاسخ = $ans تیله.")
        }
        addT("p2_t32", "missing_minuend", DifficultyLevel.HARD) { r ->
            val b = r.nextInt(15, 55)
            val c = r.nextInt(15, 55)
            val ans = b + c
            q("p2_t32", "missing_minuend", DifficultyLevel.HARD, "mm:$b:$c",
                "چه عددی در جای خالی باید قرار بگیرد؟", "؟ − $b = $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("عمل معکوس: $c + $b = $ans."), "عدد گم‌شده $ans است.")
        }
        addT("p2_t33", "sub_across_zero", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(2, 9) * 100
            val b = r.nextInt(15, h - 10)
            val ans = h - b
            q("p2_t33", "sub_across_zero", DifficultyLevel.HARD, "saz:$h:$b",
                "تفریق زیر را با دقت به صفرها حساب کن:", "$h − $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -100L), r),
                listOf("کنترل: $ans + $b = $h."), "پاسخ = $ans.")
        }
        addT("p2_t34", "trick_plus_99", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(125, 780)
            val ans = a + 99
            q("p2_t34", "trick_plus_99", DifficultyLevel.HARD, "tp99:$a",
                "با ترفند (+۱۰۰ سپس −۱) حاصل را پیدا کن:", "$a + 99",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("$a + 100 = ${a + 100} و سپس − ۱ = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t35", "balance_equation_add", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(15, 45)
            val b = r.nextInt(15, 45)
            val c = r.nextInt(10, a + b - 5)
            val ans = a + b - c
            q("p2_t35", "balance_equation_add", DifficultyLevel.HARD, "bea:$a:$b:$c",
                "برای برقرار شدن تساوی چه عددی به‌جای ؟ بگذاریم؟", "$a + $b = $c + ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 10L, -10L), r),
                listOf("طرف چپ = ${a + b}.", "${a + b} − $c = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t36", "sum_two_pairs_friendly", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 9) * 10
            val d1 = r.nextInt(1, 9)
            val d2 = 10 - d1
            val b = r.nextInt(1, 6) * 10
            val x = a + d1
            val y = b + d2
            val z = r.nextInt(11, 39)
            val ans = x + y + z
            q("p2_t36", "sum_two_pairs_friendly", DifficultyLevel.HARD, "stpf:$x:$y:$z",
                "از دوست‌های ۱۰ استفاده کن و حاصل را بیاب:", "$x + $y + $z",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("$x + $y = ${x + y}.", "${x + y} + $z = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t37", "missing_digit_ones", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(21, 59)
            val t2 = r.nextInt(1, 3)
            val o2 = r.nextInt(1, 9)
            val b = t2 * 10 + o2
            val sum = a + b
            q("p2_t37", "missing_digit_ones", DifficultyLevel.HARD, "mdo:$a:$b",
                "اگر $a + (${t2 * 10} + ؟) = $sum باشد، مقدار ؟ چند است؟", null,
                ChoiceBuilder.buildNumericChoices(o2.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$sum − $a = $b، پس یکان گم‌شده $o2 است."), "پاسخ = $o2.")
        }
        addT("p2_t38", "money_change_word", DifficultyLevel.HARD) { r ->
            val paid = listOf(100, 200, 500)[r.nextInt(3)]
            val item1 = r.nextInt(20, paid / 2)
            val item2 = r.nextInt(15, paid / 2 - 5)
            val ans = paid - (item1 + item2)
            q("p2_t38", "money_change_word", DifficultyLevel.HARD, "mcw:$paid:$item1:$item2",
                "برای خرید دو کتاب به قیمت $item1 و $item2 تومان، $paid تومان دادیم. چقدر پس می‌گیریم؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 5L, -5L), r),
                listOf("جمع خرید = ${item1 + item2}.", "باقی‌مانده = $paid − ${item1 + item2} = $ans."), "$ans تومان پس می‌گیریم.")
        }
        addT("p2_t39", "parentheses_sub", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(50, 99)
            val b = r.nextInt(10, 25)
            val c = r.nextInt(8, 22)
            val ans = a - (b + c)
            q("p2_t39", "parentheses_sub", DifficultyLevel.HARD, "psub:$a:$b:$c",
                "اول پرانتز را حساب کن و پاسخ را بیاب:", "$a − ($b + $c)",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(2L * c, -10L, 10L, 1L), r),
                listOf("پرانتز: $b + $c = ${b + c}.", "$a − ${b + c} = $ans."), "پاسخ = $ans.")
        }
        addT("p2_t40", "find_both_equal_step", DifficultyLevel.HARD) { r ->
            val total = r.nextInt(10, 48) * 2
            val diff = r.nextInt(2, 10) * 2
            val bigger = (total + diff) / 2
            q("p2_t40", "find_both_equal_step", DifficultyLevel.HARD, "fbes:$total:$diff",
                "جمع دو عدد $total و اختلافشان $diff است. عدد بزرگ‌تر کدام است؟", null,
                ChoiceBuilder.buildNumericChoices(bigger.toLong(), listOf(-diff.toLong(), 1L, -1L, 2L), r),
                listOf("عدد بزرگ‌تر = ($total + $diff) ÷ 2 = $bigger."), "عدد بزرگ‌تر برابر $bigger است.")
        }
    }
}
