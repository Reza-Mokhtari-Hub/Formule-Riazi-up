package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object PrimaryP1CountingTemplates {

    private const val MOD = "primary_counting_100"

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

    private val items = listOf("ستاره", "سیب", "مداد", "تیله", "مهره", "برچسب")

    val templates: List<QuestionTemplate> = buildList {
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, MOD, skill, diff, gen))
        }

        // ==================== EASY (16) ====================
        addT("p1_t01", "count_groups", DifficultyLevel.EASY) { r ->
            val tens = r.nextInt(1, 9)
            val ones = r.nextInt(1, 10)
            val total = tens * 10 + ones
            val obj = items[r.nextInt(items.size)]
            q("p1_t01", "count_groups", DifficultyLevel.EASY, "cg:$tens:$ones:$obj",
                "اگر $tens بستهٔ ۱۰تایی $obj و $ones $obj آزاد داشته باشیم، جمعاً چند تا می‌شود؟", null,
                ChoiceBuilder.buildChoices("$total", listOf("${ones * 10 + tens}", "${total + 1}", "${total - 1}", "${tens + ones}"), r),
                listOf("$tens بستهٔ ده‌تایی = ${tens * 10}.", "${tens * 10} + $ones = $total."),
                "تعداد کل برابر $total است.",
                VisualSpec.ObjectGroupCountSpec(total, 10, "star"))
        }
        addT("p1_t02", "tens_only", DifficultyLevel.EASY) { r ->
            val tens = r.nextInt(1, 10)
            val total = tens * 10
            val obj = items[r.nextInt(items.size)]
            val alt = listOf("$tens", "${total + 10}", "${(total - 10).coerceAtLeast(5)}", "${tens + 10}")
            q("p1_t02", "tens_only", DifficultyLevel.EASY, "to:$tens:$obj",
                "$tens بستهٔ ده‌تایی $obj چند دانه است؟", null,
                ChoiceBuilder.buildChoices("$total", alt, r),
                listOf("هر بسته ۱۰ تا دارد: $tens × 10 = $total."),
                "$tens دستهٔ ده‌تایی برابر $total است.")
        }
        addT("p1_t03", "ones_digit", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(10, 100)
            val ones = n % 10
            val tens = n / 10
            val obj = items[r.nextInt(items.size)]
            q("p1_t03", "ones_digit", DifficultyLevel.EASY, "od:$n:$obj",
                "در عدد $n، رقم یکان کدام است؟", "$n",
                ChoiceBuilder.buildNumericChoices(ones.toLong(), listOf(1L, 2L, 3L, -1L, -2L, 4L, tens.toLong() - ones), r).let { (o, i) ->
                    o.map { it.toIntOrNull()?.coerceAtLeast(0)?.toString() ?: it } to i
                }.let { ChoiceBuilder.buildChoices("$ones", listOf("$tens", "${(ones + 1) % 10}", "${(ones + 2) % 10}", "${(ones + 3) % 10}"), r) },
                listOf("رقم سمت راست همیشه یکان است."),
                "در عدد $n، رقم یکان $ones است.")
        }
        addT("p1_t04", "tens_digit", DifficultyLevel.EASY) { r ->
            val tens = r.nextInt(1, 10)
            val ones = r.nextInt(0, 10)
            val n = tens * 10 + ones
            val obj = items[r.nextInt(items.size)]
            q("p1_t04", "tens_digit", DifficultyLevel.EASY, "td:$n:$obj",
                "در عدد $n، رقم دهگان کدام است؟", "$n",
                ChoiceBuilder.buildChoices("$tens", listOf("$ones", "${(tens % 9) + 1}", "${((tens + 1) % 9) + 1}", "${tens * 10}"), r),
                listOf("رقم سمت چپ در عدد دورقمی دهگان است."),
                "در عدد $n، رقم دهگان $tens است.")
        }
        addT("p1_t05", "next_number", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(1, 99)
            val ans = n + 1
            val obj = items[r.nextInt(items.size)]
            q("p1_t05", "next_number", DifficultyLevel.EASY, "nn:$n:$obj",
                "عدد بلافاصله بعد از $n کدام است؟", "$n , ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 1L, 2L, 10L), r),
                listOf("$n + 1 = $ans."),
                "عدد بعد از $n برابر $ans است.")
        }
        addT("p1_t06", "prev_number", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(2, 100)
            val ans = n - 1
            val obj = items[r.nextInt(items.size)]
            q("p1_t06", "prev_number", DifficultyLevel.EASY, "pn:$n:$obj",
                "عدد بلافاصله قبل از $n کدام است؟", "؟ , $n",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(2L, -1L, -2L, 1L), r),
                listOf("$n − 1 = $ans."),
                "عدد قبل از $n برابر $ans است.")
        }
        addT("p1_t07", "skip_2", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(0, 75)
            val s2 = start + 2
            val s3 = start + 4
            val ans = start + 6
            q("p1_t07", "skip_2", DifficultyLevel.EASY, "sk2:$start",
                "عدد بعدی در شمارش ۲تایی زیر کدام است؟", "$start , $s2 , $s3 , ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, 3L), r),
                listOf("هر بار ۲ واحد اضافه می‌شود: $s3 + 2 = $ans."),
                "عدد بعدی برابر $ans است.")
        }
        addT("p1_t08", "skip_5", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(0, 80)
            val ans = start + 15
            q("p1_t08", "skip_5", DifficultyLevel.EASY, "sk5:$start",
                "در شمارش ۵تایی، عدد بعدی چیست؟", "$start , ${start + 5} , ${start + 10} , ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-5L, 5L, 1L, -1L, 10L), r),
                listOf("هر بار ۵ واحد اضافه می‌شود: ${start + 10} + 5 = $ans."),
                "عدد بعدی برابر $ans است.")
        }
        addT("p1_t09", "skip_10", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(1, 69)
            val ans = start + 30
            q("p1_t09", "skip_10", DifficultyLevel.EASY, "sk10:$start",
                "در شمارش ۱۰تایی، جای خالی کدام عدد است؟", "$start , ${start + 10} , ${start + 20} , ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L, 2L), r),
                listOf("فقط دهگان یکی بیشتر می‌شود: ${start + 20} + 10 = $ans."),
                "عدد بعدی برابر $ans است.")
        }
        addT("p1_t10", "even_check", DifficultyLevel.EASY) { r ->
            val even = r.nextInt(1, 50) * 2
            val odds = listOf(even + 1, even + 3, (even - 1).coerceAtLeast(1), even + 5, even + 7).filter { it % 2 == 1 && it < 100 }
            val d = odds.shuffled(r).take(3).map { "$it" }
            q("p1_t10", "even_check", DifficultyLevel.EASY, "ev:$even:${d.sorted()}",
                "کدام عدد زوج است؟", null,
                ChoiceBuilder.buildChoices("$even", d, r),
                listOf("یکان عدد $even برابر ${even % 10} است که زوج است."),
                "عدد $even زوج است.")
        }
        addT("p1_t11", "odd_check", DifficultyLevel.EASY) { r ->
            val odd = r.nextInt(1, 49) * 2 + 1
            val evens = listOf(odd + 1, odd + 3, (odd - 1).coerceAtLeast(2), odd + 5, odd + 7).filter { it % 2 == 0 && it < 100 }
            val d = evens.shuffled(r).take(3).map { "$it" }
            q("p1_t11", "odd_check", DifficultyLevel.EASY, "odc:$odd:${d.sorted()}",
                "کدام عدد فرد است؟", null,
                ChoiceBuilder.buildChoices("$odd", d, r),
                listOf("یکان عدد $odd برابر ${odd % 10} است که فرد است."),
                "عدد $odd فرد است.")
        }
        addT("p1_t12", "compare_sign", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(10, 95)
            val b = r.nextInt(10, 95)
            val sign = when { a > b -> ">"; a < b -> "<"; else -> "=" }
            q("p1_t12", "compare_sign", DifficultyLevel.EASY, "cmp:$a:$b",
                "بین دو عدد $a و $b کدام علامت درست است؟", "$a  ؟  $b",
                ChoiceBuilder.buildChoices(sign, listOf(">", "<", "=", "≠"), r),
                listOf("دهگان $a برابر ${a / 10} و دهگان $b برابر ${b / 10} است."),
                "پاسخ درست: $a $sign $b.")
        }
        addT("p1_t13", "expanded_to_num", DifficultyLevel.EASY) { r ->
            val tens = r.nextInt(1, 10)
            val ones = r.nextInt(0, 10)
            val n = tens * 10 + ones
            val obj = items[r.nextInt(items.size)]
            q("p1_t13", "expanded_to_num", DifficultyLevel.EASY, "etn:$n:$obj",
                "عدد ${tens * 10} + $ones کدام عدد است؟", "${tens * 10} + $ones",
                ChoiceBuilder.buildChoices("$n", listOf("${ones * 10 + tens}", "${n + 10}", "${(n - 10).coerceAtLeast(1)}", "${tens + ones}"), r),
                listOf("$tens دهگان و $ones یکان عدد $n را می‌سازد."),
                "پاسخ برابر $n است.")
        }
        addT("p1_t14", "num_to_expanded", DifficultyLevel.EASY) { r ->
            val tens = r.nextInt(1, 10)
            val ones = r.nextInt(1, 10)
            val n = tens * 10 + ones
            val ans = "${tens * 10} + $ones"
            q("p1_t14", "num_to_expanded", DifficultyLevel.EASY, "nte:$n",
                "شکل گستردهٔ عدد $n کدام است؟", "$n",
                ChoiceBuilder.buildChoices(ans, listOf("$tens + $ones", "${ones * 10} + $tens", "${tens * 10} + ${ones * 10}"), r),
                listOf("ارزش $tens در دهگان ${tens * 10} و ارزش $ones در یکان $ones است."),
                "شکل گسترده برابر $ans است.")
        }
        addT("p1_t15", "between_num", DifficultyLevel.EASY) { r ->
            val mid = r.nextInt(5, 95)
            val a = mid - 1
            val b = mid + 1
            val obj = items[r.nextInt(items.size)]
            q("p1_t15", "between_num", DifficultyLevel.EASY, "btw:$mid:$obj",
                "چه عددی دقیقاً بین $a و $b قرار دارد؟", "$a , ؟ , $b",
                ChoiceBuilder.buildNumericChoices(mid.toLong(), listOf(-2L, 2L, -3L, 3L), r),
                listOf("$a + 1 = $mid و $mid + 1 = $b."),
                "عدد وسط برابر $mid است.")
        }
        addT("p1_t16", "place_value_of", DifficultyLevel.EASY) { r ->
            val tens = r.nextInt(1, 10)
            val ones = r.nextInt(0, 10)
            val n = tens * 10 + ones
            val ans = tens * 10
            q("p1_t16", "place_value_of", DifficultyLevel.EASY, "pv:$n",
                "ارزش مکانی رقم دهگان در عدد $n چند است؟", "$n",
                ChoiceBuilder.buildChoices("$ans", listOf("$tens", "$ones", "${ones * 10}", "${ans + 10}"), r),
                listOf("رقم دهگان در $n برابر $tens است پس ارزش آن $ans است."),
                "ارزش مکانی دهگان برابر $ans است.")
        }

        // ==================== MEDIUM (14) ====================
        addT("p1_t17", "largest_of_four", DifficultyLevel.MEDIUM) { r ->
            val set = mutableSetOf<Int>()
            while (set.size < 4) set.add(r.nextInt(11, 99))
            val list = set.toList()
            val max = list.max()
            q("p1_t17", "largest_of_four", DifficultyLevel.MEDIUM, "mx4:${list.sorted()}",
                "بزرگ‌ترین عدد در این مجموعه کدام است؟", list.joinToString(" , "),
                ChoiceBuilder.buildChoices("$max", list.filter { it != max }.map { "$it" }, r),
                listOf("اول دهگان همه را مقایسه می‌کنیم؛ بزرگ‌ترین عدد $max است."),
                "بزرگ‌ترین عدد برابر $max است.")
        }
        addT("p1_t18", "smallest_of_four", DifficultyLevel.MEDIUM) { r ->
            val set = mutableSetOf<Int>()
            while (set.size < 4) set.add(r.nextInt(11, 99))
            val list = set.toList()
            val min = list.min()
            q("p1_t18", "smallest_of_four", DifficultyLevel.MEDIUM, "mn4:${list.sorted()}",
                "کوچک‌ترین عدد در این مجموعه کدام است؟", list.joinToString(" , "),
                ChoiceBuilder.buildChoices("$min", list.filter { it != min }.map { "$it" }, r),
                listOf("اول کوچک‌ترین دهگان را می‌یابیم؛ کوچک‌ترین عدد $min است."),
                "کوچک‌ترین عدد برابر $min است.")
        }
        addT("p1_t19", "hundred_chart_down", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(1, 80)
            val rows = r.nextInt(1, 3)
            val ans = n + rows * 10
            q("p1_t19", "hundred_chart_down", DifficultyLevel.MEDIUM, "hcd:$n:$rows",
                "در جدول صدتایی، $rows خانه پایین‌تر از عدد $n چه عددی است؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 1L, -1L, 10L, rows.toLong()), r),
                listOf("هر خانه به پایین +۱۰ اضافه می‌کند: $n + ${rows * 10} = $ans."),
                "پاسخ برابر $ans است.")
        }
        addT("p1_t20", "hundred_chart_up", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(21, 100)
            val rows = r.nextInt(1, 3)
            val ans = n - rows * 10
            q("p1_t20", "hundred_chart_up", DifficultyLevel.MEDIUM, "hcu:$n:$rows",
                "در جدول صدتایی، $rows خانه بالاتر از عدد $n چه عددی است؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(10L, 1L, -1L, -10L, 2L), r),
                listOf("هر خانه به بالا ۱۰ واحد کم می‌کند: $n − ${rows * 10} = $ans."),
                "پاسخ برابر $ans است.")
        }
        addT("p1_t21", "hundred_chart_diag", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(11, 85)
            val right = r.nextInt(1, 4)
            val ans = n + 10 + right
            q("p1_t21", "hundred_chart_diag", DifficultyLevel.MEDIUM, "hcdg:$n:$right",
                "در جدول صدتایی، از $n یک خانه پایین و $right خانه به راست برویم، به کدام عدد می‌رسیم؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, -10L, 10L), r),
                listOf("$n + 10 = ${n + 10} و سپس + $right = $ans."),
                "پاسخ برابر $ans است.")
        }
        addT("p1_t22", "make_largest_two_digit", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            var b = r.nextInt(a + 1, 10)
            val ans = b * 10 + a
            val obj = items[r.nextInt(items.size)]
            q("p1_t22", "make_largest_two_digit", DifficultyLevel.MEDIUM, "ml2:$a:$b:$obj",
                "بزرگ‌ترین عدد دورقمی که با رقم‌های $a و $b ساخته می‌شود چیست؟", "$a , $b",
                ChoiceBuilder.buildChoices("$ans", listOf("${a * 10 + b}", "${b * 10 + b}", "${a * 10 + a}"), r),
                listOf("رقم بزرگ‌تر ($b) در دهگان و رقم کوچک‌تر ($a) در یکان می‌نشیند."),
                "پاسخ برابر $ans است.")
        }
        addT("p1_t23", "make_smallest_two_digit", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 8)
            val b = r.nextInt(a + 1, 10)
            val ans = a * 10 + b
            val obj = items[r.nextInt(items.size)]
            q("p1_t23", "make_smallest_two_digit", DifficultyLevel.MEDIUM, "ms2:$a:$b:$obj",
                "کوچک‌ترین عدد دورقمی با رقم‌های $b و $a کدام است؟", "$b , $a",
                ChoiceBuilder.buildChoices("$ans", listOf("${b * 10 + a}", "${a * 10 + a}", "${b * 10 + b}"), r),
                listOf("رقم کوچک‌تر ($a) را در دهگان می‌گذاریم."),
                "پاسخ برابر $ans است.")
        }
        addT("p1_t24", "skip_backward_2", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(12, 99)
            val ans = start - 6
            q("p1_t24", "skip_backward_2", DifficultyLevel.MEDIUM, "sb2:$start",
                "شمارش برعکس ۲تایی را ادامه بده:", "$start , ${start - 2} , ${start - 4} , ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("هر بار ۲ تا کم می‌شود: ${start - 4} − 2 = $ans."),
                "عدد بعدی برابر $ans است.")
        }
        addT("p1_t25", "skip_backward_5", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(20, 99)
            val ans = start - 15
            q("p1_t25", "skip_backward_5", DifficultyLevel.MEDIUM, "sb5:$start",
                "عدد بعدی در شمارش برعکس ۵تایی کدام است؟", "$start , ${start - 5} , ${start - 10} , ؟",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-5L, 5L, -1L, 1L), r),
                listOf("هر بار ۵ تا کم می‌شود: ${start - 10} − 5 = $ans."),
                "عدد بعدی برابر $ans است.")
        }
        addT("p1_t26", "count_regroup", DifficultyLevel.MEDIUM) { r ->
            val tens = r.nextInt(1, 7)
            val ones = r.nextInt(11, 19)
            val total = tens * 10 + ones
            q("p1_t26", "count_regroup", DifficultyLevel.MEDIUM, "crg:$tens:$ones",
                "اگر $tens دستهٔ ده‌تایی و $ones یکی داشته باشیم، چه عددی می‌شود؟", null,
                ChoiceBuilder.buildNumericChoices(total.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("$ones یکی یعنی ۱ ده‌تایی و ${ones - 10} یکی.", "جمع کل: ${tens + 1} ده‌تایی و ${ones - 10} یکی = $total."),
                "عدد برابر $total است.")
        }
        addT("p1_t27", "frog_land", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(1, 40)
            val step = listOf(2, 3, 5, 10)[r.nextInt(4)]
            val hops = r.nextInt(2, 5)
            val ans = start + step * hops
            q("p1_t27", "frog_land", DifficultyLevel.MEDIUM, "fl:$start:$step:$hops",
                "قورباغه از عدد $start شروع می‌کند و $hops پرش ${step}تایی به جلو می‌زند. روی چه عددی می‌نشیند؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(step.toLong(), -step.toLong(), 1L, -1L), r),
                listOf("مجموع پرش‌ها = $hops × $step = ${hops * step}.", "$start + ${hops * step} = $ans."),
                "روی عدد $ans می‌نشیند.",
                VisualSpec.FrogHopLineSpec(start, step, hops, ans + 5))
        }
        addT("p1_t28", "order_three", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(12, 40)
            val b = r.nextInt(a + 2, 70)
            val c = r.nextInt(b + 2, 98)
            val correct = "$a ، $b ، $c"
            val d1 = "$c ، $b ، $a"
            val d2 = "$b ، $a ، $c"
            val d3 = "$a ، $c ، $b"
            q("p1_t28", "order_three", DifficultyLevel.MEDIUM, "o3:$a:$b:$c",
                "کدام گزینه از کوچک به بزرگ مرتب شده است؟", null,
                ChoiceBuilder.buildChoices(correct, listOf(d1, d2, d3), r),
                listOf("$a از $b کوچک‌تر و $b از $c کوچک‌تر است."),
                "ترتیب درست: $correct.")
        }
        addT("p1_t29", "digit_sum", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(12, 99)
            val ans = (n / 10) + (n % 10)
            val obj = items[r.nextInt(items.size)]
            q("p1_t29", "digit_sum", DifficultyLevel.MEDIUM, "ds:$n:$obj",
                "جمع رقم‌های عدد $n چند است؟", "$n",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, 3L), r),
                listOf("${n / 10} + ${n % 10} = $ans."),
                "جمع رقم‌ها برابر $ans است.")
        }
        addT("p1_t30", "how_many_tens_in", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(10, 100)
            val ans = n / 10
            val obj = items[r.nextInt(items.size)]
            q("p1_t30", "how_many_tens_in", DifficultyLevel.MEDIUM, "hmt:$n:$obj",
                "در $n تا $obj حداکثر چند بستهٔ ۱۰تایی کامل می‌توان ساخت؟", "$n",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(1L, -1L, 2L, (n % 10).toLong() - ans), r).let {
                    ChoiceBuilder.buildChoices("$ans", listOf("${ans + 1}", "${(ans - 1).coerceAtLeast(0)}", "${n % 10}", "${ans + 2}"), r)
                },
                listOf("$n = $ans × 10 + ${n % 10}."),
                "$ans بستهٔ ۱۰تایی کامل ساخته می‌شود.")
        }

        // ==================== HARD (10) ====================
        addT("p1_t31", "compliment_to_100", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(11, 95)
            val ans = 100 - n
            q("p1_t31", "compliment_to_100", DifficultyLevel.HARD, "c100:$n",
                "عدد $n چند تا کم دارد تا به ۱۰۰ برسد؟", "$n + ؟ = 100",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, 1L, -1L), r),
                listOf("۱۰۰ − $n = $ans."),
                "$ans واحد دیگر نیاز است.")
        }
        addT("p1_t32", "count_even_between", DifficultyLevel.HARD) { r ->
            val start = r.nextInt(4, 60)
            val span = r.nextInt(6, 16)
            val end = start + span
            val ans = (start..end).count { it % 2 == 0 }
            q("p1_t32", "count_even_between", DifficultyLevel.HARD, "ceb:$start:$end",
                "از عدد $start تا عدد $end (شامل خودشان) چند عدد زوج وجود دارد؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("اعداد زوج بین $start و $end برابر $ans عدد است."),
                "تعداد اعداد زوج $ans است.")
        }
        addT("p1_t33", "skip_missing_mid", DifficultyLevel.HARD) { r ->
            val start = r.nextInt(2, 60)
            val step = listOf(3, 4, 5, 6, 7)[r.nextInt(5)]
            val missing = start + 2 * step
            q("p1_t33", "skip_missing_mid", DifficultyLevel.HARD, "smm:$start:$step",
                "عدد گم‌شده در الگوی زیر کدام است؟", "$start , ${start + step} , ؟ , ${start + 3 * step}",
                ChoiceBuilder.buildNumericChoices(missing.toLong(), listOf(-step.toLong(), step.toLong(), 1L, -1L), r),
                listOf("اختلاف هر دو عدد پشت‌سرهم برابر $step است.", "${start + step} + $step = $missing."),
                "عدد گم‌شده برابر $missing است.")
        }
        addT("p1_t34", "riddle_tens_ones", DifficultyLevel.HARD) { r ->
            val ones = r.nextInt(1, 7)
            val diff = r.nextInt(1, 9 - ones)
            val tens = ones + diff
            val ans = tens * 10 + ones
            q("p1_t34", "riddle_tens_ones", DifficultyLevel.HARD, "rto:$tens:$ones",
                "من عددی دورقمی هستم. یکان من $ones و دهگان من $diff تا بیشتر از یکانم است. من چه عددی هستم؟", null,
                ChoiceBuilder.buildChoices("$ans", listOf("${ones * 10 + tens}", "${ans + 10}", "${ans - 10}", "${diff * 10 + ones}"), r),
                listOf("دهگان = $ones + $diff = $tens.", "پس عدد $ans است."),
                "پاسخ برابر $ans است.")
        }
        addT("p1_t35", "riddle_sum_diff", DifficultyLevel.HARD) { r ->
            val tens = r.nextInt(1, 9)
            val ones = r.nextInt(0, 10)
            val ans = tens * 10 + ones
            val sum = tens + ones
            q("p1_t35", "riddle_sum_diff", DifficultyLevel.HARD, "rsd:$ans",
                "کدام عدد دورقمی دهگانش $tens است و جمع دو رقمش برابر $sum می‌شود؟", null,
                ChoiceBuilder.buildChoices("$ans", listOf("${ans + 1}", "${(ans - 1).coerceAtLeast(10)}", "${ones * 10 + tens}", "${tens * 10 + (ones + 2) % 10}"), r),
                listOf("یکان = $sum − $tens = $ones.", "پس عدد برابر $ans است."),
                "عدد موردنظر $ans است.")
        }
        addT("p1_t36", "frog_hops_needed", DifficultyLevel.HARD) { r ->
            val start = r.nextInt(2, 30)
            val step = listOf(2, 3, 4, 5, 10)[r.nextInt(5)]
            val hops = r.nextInt(2, 7)
            val end = start + step * hops
            q("p1_t36", "frog_hops_needed", DifficultyLevel.HARD, "fhn:$start:$step:$hops",
                "قورباغه با پرش‌های ${step}تایی از $start به $end رسید. چند بار پریده است؟", null,
                ChoiceBuilder.buildNumericChoices(hops.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("فاصله = $end − $start = ${end - start}.", "${end - start} ÷ $step = $hops پرش."),
                "او $hops بار پریده است.")
        }
        addT("p1_t37", "round_nearest_ten", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(11, 95).let { if (it % 10 == 5) it + 1 else it }
            val rem = n % 10
            val ans = if (rem >= 5) ((n / 10) + 1) * 10 else (n / 10) * 10
            val other = if (rem >= 5) (n / 10) * 10 else ((n / 10) + 1) * 10
            q("p1_t37", "round_nearest_ten", DifficultyLevel.HARD, "rnt:$n",
                "عدد $n به کدام ده‌تایی نزدیک‌تر است؟", "$n",
                ChoiceBuilder.buildChoices("$ans", listOf("$other", "${ans + 10}", "${(ans - 10).coerceAtLeast(0)}"), r),
                listOf("یکان $n برابر $rem است، پس به $ans نزدیک‌تر است."),
                "نزدیک‌ترین ده‌تایی برابر $ans است.")
        }
        addT("p1_t38", "compare_expanded", DifficultyLevel.HARD) { r ->
            val t1 = r.nextInt(2, 9)
            val o1 = r.nextInt(1, 9)
            val t2 = r.nextInt(2, 9)
            val o2 = r.nextInt(1, 9)
            val v1 = t1 * 10 + o1
            val v2 = t2 * 10 + o2
            val sign = when { v1 > v2 -> ">"; v1 < v2 -> "<"; else -> "=" }
            q("p1_t38", "compare_expanded", DifficultyLevel.HARD, "cexp:$v1:$v2",
                "کدام علامت درست است؟", "$t1 ده‌تایی و $o1 یکی  ؟  ${t2 * 10} + $o2",
                ChoiceBuilder.buildChoices(sign, listOf(">", "<", "=", "≠"), r),
                listOf("طرف چپ = $v1 و طرف راست = $v2."),
                "$v1 $sign $v2.")
        }
        addT("p1_t39", "next_even_after", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(10, 95)
            val ans = if (n % 2 == 0) n + 2 else n + 1
            q("p1_t39", "next_even_after", DifficultyLevel.HARD, "nea:$n",
                "اولین عدد زوج بعد از $n کدام است؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("عدد باید از $n بزرگ‌تر و یکانش زوج باشد."),
                "اولین عدد زوج بعد از $n برابر $ans است.")
        }
        addT("p1_t40", "largest_from_three", DifficultyLevel.HARD) { r ->
            val digits = (1..9).shuffled(r).take(3).sortedDescending()
            val ans = digits[0] * 10 + digits[1]
            val d = listOf(digits[1] * 10 + digits[0], digits[0] * 10 + digits[2], digits[1] * 10 + digits[2]).map { "$it" }
            q("p1_t40", "largest_from_three", DifficultyLevel.HARD, "l3:${digits}",
                "با دو رقم از بین ${digits.shuffled(r).joinToString(" ، ")} بزرگ‌ترین عدد دورقمی چیست؟", null,
                ChoiceBuilder.buildChoices("$ans", d, r),
                listOf("دو رقم بزرگ‌تر را برمی‌داریم: ${digits[0]} در دهگان و ${digits[1]} در یکان."),
                "بزرگ‌ترین عدد برابر $ans است.")
        }
    }
}
