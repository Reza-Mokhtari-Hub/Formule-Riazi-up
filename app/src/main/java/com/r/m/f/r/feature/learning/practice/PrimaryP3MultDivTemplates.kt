package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object PrimaryP3MultDivTemplates {

    private const val MOD = "primary_mult_div"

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

    private val contexts = listOf("جعبه", "سبد", "کیسه", "ردیف", "بسته", "سینی")

    val templates: List<QuestionTemplate> = buildList {
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, MOD, skill, diff, gen))
        }

        // ==================== EASY (16) ====================
        addT("p3_t01", "mult_table_basic", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            val ans = a * b
            q("p3_t01", "mult_table_basic", DifficultyLevel.EASY, "mtb:$a:$b",
                "حاصل ضرب زیر چند است؟", "$a × $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(a.toLong(), -a.toLong(), b.toLong(), 1L), r),
                listOf("$a دستهٔ ${b}تایی = $ans."), "پاسخ برابر $ans است.",
                if (a <= 6 && b <= 7) VisualSpec.DotArraySpec(a, b, true) else null)
        }
        addT("p3_t02", "mult_by_2", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 35)
            val ans = a * 2
            q("p3_t02", "mult_by_2", DifficultyLevel.EASY, "m2:$a",
                "دو برابر عدد $a چند است؟", "$a × 2",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, 1L, -1L), r),
                listOf("$a + $a = $ans."), "پاسخ برابر $ans است.")
        }
        addT("p3_t03", "mult_by_5", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 20)
            val ans = a * 5
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t03", "mult_by_5", DifficultyLevel.EASY, "m5:$a:$ctx",
                "در $a $ctx پنج‌تایی چند دانه هست؟", "$a × 5",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-5L, 5L, 10L, -1L), r),
                listOf("$a × 5 = $ans."), "پاسخ برابر $ans است.")
        }
        addT("p3_t04", "mult_by_10", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 95)
            val ans = a * 10
            q("p3_t04", "mult_by_10", DifficultyLevel.EASY, "m10:$a",
                "حاصل ضرب $a × 10 چیست؟", "$a × 10",
                ChoiceBuilder.buildChoices("$ans", listOf("${a + 10}", "${a * 100}", "${ans + 10}", "${(ans - 10).coerceAtLeast(10)}"), r),
                listOf("یک صفر به سمت راست $a اضافه می‌شود: $ans."), "پاسخ برابر $ans است.")
        }
        addT("p3_t05", "mult_by_0", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 99)
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t05", "mult_by_0", DifficultyLevel.EASY, "m0:$a:$ctx",
                "حاصل $a × 0 در مسئلهٔ $ctx چیست؟", "$a × 0",
                ChoiceBuilder.buildChoices("0", listOf("$a", "1", "${a * 10}"), r),
                listOf("هر عددی ضرب در صفر برابر صفر است."), "پاسخ = 0.")
        }
        addT("p3_t06", "mult_by_1", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 99)
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t06", "mult_by_1", DifficultyLevel.EASY, "m1:$a:$ctx",
                "حاصل ضرب $a × 1 برای ۱ $ctx چند است؟", "$a × 1",
                ChoiceBuilder.buildChoices("$a", listOf("1", "0", "${a + 1}", "${a * 2}"), r),
                listOf("ضرب در ۱ خود عدد را می‌دهد."), "پاسخ همان $a است.")
        }
        addT("p3_t07", "mult_by_9", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 11)
            val ans = a * 9
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t07", "mult_by_9", DifficultyLevel.EASY, "m9:$a:$ctx",
                "با ترفند جدول ضرب ۹، حاصل $a × 9 را پیدا کن:", "$a × 9",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-9L, 9L, -1L, 1L), r),
                listOf("$a × 10 − $a = ${a * 10} − $a = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t08", "repeated_add_to_mult", DifficultyLevel.EASY) { r ->
            val times = r.nextInt(3, 8)
            val valNum = r.nextInt(2, 12)
            val ans = times * valNum
            val expr = List(times) { "$valNum" }.joinToString(" + ")
            q("p3_t08", "repeated_add_to_mult", DifficultyLevel.EASY, "ratm:$times:$valNum",
                "حاصل جمع تکراری زیر کدام است؟", expr,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(valNum.toLong(), -valNum.toLong(), 1L, -1L), r),
                listOf("$times بار تکرار $valNum برابر $times × $valNum = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t09", "div_exact_basic", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 10)
            val ans = r.nextInt(2, 10)
            val a = b * ans
            q("p3_t09", "div_exact_basic", DifficultyLevel.EASY, "deb:$a:$b",
                "حاصل تقسیم زیر چند است؟", "$a ÷ $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("چون $ans × $b = $a، پس $a ÷ $b = $ans."), "پاسخ = $ans.",
                if (a <= 28 && b <= 6) VisualSpec.EqualSharingSpec(a, b) else null)
        }
        addT("p3_t10", "equal_share_word", DifficultyLevel.EASY) { r ->
            val groups = r.nextInt(2, 9)
            val each = r.nextInt(2, 10)
            val total = groups * each
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t10", "equal_share_word", DifficultyLevel.EASY, "esw:$total:$groups:$ctx",
                "$total مهره را به‌طور مساوی در $groups $ctx می‌گذاریم. در هر $ctx چند مهره است؟", null,
                ChoiceBuilder.buildNumericChoices(each.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$total ÷ $groups = $each."), "در هر $ctx $each مهره قرار می‌گیرد.")
        }
        addT("p3_t11", "mult_by_100", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 95)
            val ans = a * 100
            q("p3_t11", "mult_by_100", DifficultyLevel.EASY, "m100:$a",
                "حاصل $a × 100 چیست؟", "$a × 100",
                ChoiceBuilder.buildChoices("$ans", listOf("${a * 10}", "${a * 1000}", "${a + 100}", "${ans + 100}"), r),
                listOf("دو صفر به سمت راست $a می‌گذاریم: $ans."), "پاسخ = $ans.")
        }
        addT("p3_t12", "mult_by_tens", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10) * 10
            val ans = a * b
            q("p3_t12", "mult_by_tens", DifficultyLevel.EASY, "mbt:$a:$b",
                "حاصل ضرب زیر چند است؟", "$a × $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-10L, 10L, -b.toLong(), b.toLong()), r),
                listOf("$a × ${b / 10} = ${a * (b / 10)} و یک صفر اضافه می‌کنیم → $ans."), "پاسخ = $ans.")
        }
        addT("p3_t13", "commute_mult", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(3, 12)
            val b = r.nextInt(3, 12)
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t13", "commute_mult", DifficultyLevel.EASY, "cm:$a:$b:$ctx",
                "عدد جای خالی را در تساوی زیر بیاب:", "$a × $b = $b × ؟",
                ChoiceBuilder.buildChoices("$a", listOf("$b", "${a + 1}", "${(a - 1).coerceAtLeast(1)}", "${a * b}"), r),
                listOf("در ضرب، جای دو عدد عوض شود حاصل تغییر نمی‌کند."), "پاسخ = $a.")
        }
        addT("p3_t14", "div_by_1", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 99)
            val ctx = contexts[r.nextInt(contexts.size)]
            q("p3_t14", "div_by_1", DifficultyLevel.EASY, "db1:$a:$ctx",
                "حاصل $a ÷ 1 برای تقسیم در $ctx چند است؟", "$a ÷ 1",
                ChoiceBuilder.buildChoices("$a", listOf("1", "0", "${a + 1}", "${a * 2}"), r),
                listOf("هر عددی تقسیم بر ۱ برابر خودش است."), "پاسخ = $a.")
        }
        addT("p3_t15", "fact_family_missing", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            val p = a * b
            q("p3_t15", "fact_family_missing", DifficultyLevel.EASY, "ffm:$a:$b",
                "اگر $a × $b = $p باشد، حاصل $p ÷ $a چند است؟", "$p ÷ $a",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("از خانوادهٔ حقایق $a، $b و $p پاسخ $b است."), "پاسخ = $b.")
        }
        addT("p3_t16", "array_count_word", DifficultyLevel.EASY) { r ->
            val rows = r.nextInt(2, 10)
            val cols = r.nextInt(2, 10)
            val ans = rows * cols
            q("p3_t16", "array_count_word", DifficultyLevel.EASY, "acw:$rows:$cols",
                "در یک سالن $rows ردیف و در هر ردیف $cols صندلی است. کل صندلی‌ها چند تاست؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(rows.toLong(), -rows.toLong(), cols.toLong(), 1L), r),
                listOf("$rows × $cols = $ans."), "پاسخ = $ans صندلی.")
        }

        // ==================== MEDIUM (14) ====================
        addT("p3_t17", "mult_2x1", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(12, 49)
            val b = r.nextInt(2, 9)
            val ans = a * b
            q("p3_t17", "mult_2x1", DifficultyLevel.MEDIUM, "m21:$a:$b",
                "ضرب دورقمی در یک‌رقمی زیر را حساب کن:", "$a × $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-b.toLong(), b.toLong(), -10L, 10L), r),
                listOf("(${(a / 10) * 10} × $b) + (${a % 10} × $b) = ${((a / 10) * 10) * b} + ${(a % 10) * b} = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t18", "div_remainder", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(3, 10)
            val qVal = r.nextInt(2, 9)
            val rem = r.nextInt(1, d)
            val total = d * qVal + rem
            q("p3_t18", "div_remainder", DifficultyLevel.MEDIUM, "dr:$total:$d",
                "باقیماندهٔ تقسیم $total بر $d چند است؟", "$total ÷ $d",
                ChoiceBuilder.buildChoices("$rem", (0 until d).filter { it != rem }.shuffled(r).take(3).map { "$it" }, r),
                listOf("$d × $qVal = ${d * qVal}.", "$total − ${d * qVal} = $rem."), "باقیمانده برابر $rem است.",
                if (total <= 30 && d <= 6) VisualSpec.EqualSharingSpec(total, d) else null)
        }
        addT("p3_t19", "div_quotient_with_rem", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(3, 10)
            val qVal = r.nextInt(2, 12)
            val rem = r.nextInt(1, d)
            val total = d * qVal + rem
            q("p3_t19", "div_quotient_with_rem", DifficultyLevel.MEDIUM, "dqr:$total:$d",
                "خارج‌قسمت تقسیم $total بر $d چیست؟", "$total ÷ $d",
                ChoiceBuilder.buildNumericChoices(qVal.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$d × $qVal = ${d * qVal} و باقیمانده $rem است."), "خارج‌قسمت برابر $qVal است.")
        }
        addT("p3_t20", "div_2digit_exact", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(2, 9)
            val qVal = r.nextInt(11, 29)
            val total = d * qVal
            q("p3_t20", "div_2digit_exact", DifficultyLevel.MEDIUM, "d2e:$total:$d",
                "حاصل تقسیم چکشی زیر را پیدا کن:", "$total ÷ $d",
                ChoiceBuilder.buildNumericChoices(qVal.toLong(), listOf(-1L, 1L, -10L, 10L), r),
                listOf("کنترل: $d × $qVal = $total."), "پاسخ = $qVal.")
        }
        addT("p3_t21", "missing_factor", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(3, 12)
            val b = r.nextInt(3, 12)
            val prod = a * b
            q("p3_t21", "missing_factor", DifficultyLevel.MEDIUM, "mf:$a:$prod",
                "عدد گم‌شده کدام است؟", "$a × ؟ = $prod",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$prod ÷ $a = $b."), "پاسخ = $b.")
        }
        addT("p3_t22", "oop_add_mult", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 18)
            val b = r.nextInt(2, 9)
            val c = r.nextInt(2, 9)
            val ans = a + b * c
            q("p3_t22", "oop_add_mult", DifficultyLevel.MEDIUM, "oam:$a:$b:$c",
                "با رعایت ترتیب عملیات، حاصل را بیاب:", "$a + $b × $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(((a + b) * c - ans).toLong(), 1L, -1L, b.toLong()), r),
                listOf("اول ضرب: $b × $c = ${b * c}.", "بعد جمع: $a + ${b * c} = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t23", "oop_sub_mult", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 8)
            val c = r.nextInt(2, 8)
            val a = b * c + r.nextInt(3, 25)
            val ans = a - b * c
            q("p3_t23", "oop_sub_mult", DifficultyLevel.MEDIUM, "osm:$a:$b:$c",
                "با رعایت ترتیب عملیات، حاصل چیست؟", "$a − $b × $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, b.toLong(), -b.toLong()), r),
                listOf("اول ضرب: $b × $c = ${b * c}.", "بعد تفریق: $a − ${b * c} = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t24", "oop_paren_mult", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            val c = r.nextInt(2, 9)
            val ans = (a + b) * c
            q("p3_t24", "oop_paren_mult", DifficultyLevel.MEDIUM, "opm:$a:$b:$c",
                "حاصل عبارت زیر چیست؟", "($a + $b) × $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((a + b * c - ans).toLong(), -c.toLong(), c.toLong(), 1L), r),
                listOf("اول پرانتز: $a + $b = ${a + b}.", "بعد ضرب: ${a + b} × $c = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t25", "mult_tens_by_tens", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 10) * 10
            val b = r.nextInt(2, 10) * 10
            val ans = a * b
            q("p3_t25", "mult_tens_by_tens", DifficultyLevel.MEDIUM, "mtbt:$a:$b",
                "حاصل ضرب دو مضرب ده را بیاب:", "$a × $b",
                ChoiceBuilder.buildChoices("$ans", listOf("${ans / 10}", "${ans + 100}", "${(ans - 100).coerceAtLeast(10)}", "${ans * 10}"), r),
                listOf("${a / 10} × ${b / 10} = ${(a / 10) * (b / 10)} و دو صفر می‌گذاریم: $ans."), "پاسخ = $ans.")
        }
        addT("p3_t26", "verify_dividend", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(3, 10)
            val qVal = r.nextInt(3, 15)
            val rem = r.nextInt(1, d)
            val ans = d * qVal + rem
            q("p3_t26", "verify_dividend", DifficultyLevel.MEDIUM, "vd:$d:$qVal:$rem",
                "در تقسیمی مقسوم‌علیه $d، خارج‌قسمت $qVal و باقیمانده $rem است. مقسوم چند است؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-rem.toLong(), rem.toLong(), -d.toLong(), d.toLong()), r),
                listOf("($d × $qVal) + $rem = ${d * qVal} + $rem = $ans."), "مقسوم برابر $ans است.")
        }
        addT("p3_t27", "oop_add_div", DifficultyLevel.MEDIUM) { r ->
            val c = r.nextInt(2, 9)
            val k = r.nextInt(2, 10)
            val b = c * k
            val a = r.nextInt(3, 25)
            val ans = a + k
            q("p3_t27", "oop_add_div", DifficultyLevel.MEDIUM, "oad:$a:$b:$c",
                "حاصل عبارت زیر چیست؟", "$a + $b ÷ $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("اول تقسیم: $b ÷ $c = $k.", "بعد جمع: $a + $k = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t28", "mult_3_small", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(2, 6)
            val c = r.nextInt(2, 6)
            val ans = a * b * c
            q("p3_t28", "mult_3_small", DifficultyLevel.MEDIUM, "m3s:$a:$b:$c",
                "حاصل ضرب سه عدد زیر را حساب کن:", "$a × $b × $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-a.toLong(), a.toLong(), -1L, 1L), r),
                listOf("$a × $b = ${a * b} و ${a * b} × $c = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t29", "max_possible_remainder", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(3, 95)
            val ans = d - 1
            q("p3_t29", "max_possible_remainder", DifficultyLevel.MEDIUM, "mpr:$d",
                "بزرگ‌ترین باقیماندهٔ ممکن هنگام تقسیم یک عدد بر $d چند است؟", null,
                ChoiceBuilder.buildChoices("$ans", listOf("$d", "${d + 1}", "${ans - 1}", "0"), r),
                listOf("باقیمانده همیشه باید از مقسوم‌علیه ($d) کوچک‌تر باشد."), "پاسخ = $ans.")
        }
        addT("p3_t30", "boxes_needed_ceil", DifficultyLevel.MEDIUM) { r ->
            val perBox = r.nextInt(3, 9)
            val full = r.nextInt(2, 9)
            val extra = r.nextInt(1, perBox)
            val total = full * perBox + extra
            val ans = full + 1
            q("p3_t30", "boxes_needed_ceil", DifficultyLevel.MEDIUM, "bnc:$total:$perBox",
                "اگر در هر جعبه $perBox توپ جا شود، برای گذاشتن همهٔ $total توپ حداقل چند جعبه لازم است؟", null,
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$full جعبه پر می‌شود و $extra توپ اضافه می‌ماند؛ پس ۱ جعبهٔ دیگر لازم است."), "پاسخ = $ans جعبه.")
        }

        // ==================== HARD (10) ====================
        addT("p3_t31", "mult_then_div_word", DifficultyLevel.HARD) { r ->
            val groups = r.nextInt(2, 9)
            val each = r.nextInt(3, 9)
            val total = groups * each
            val kids = listOf(2, 3, 4, 5, 6).filter { total % it == 0 && it != groups }.firstOrNull() ?: 2
            val finalTotal = if (total % kids == 0) total else total * kids
            val finalEach = finalTotal / kids
            val realGroups = if (total % kids == 0) groups else groups * kids
            q("p3_t31", "mult_then_div_word", DifficultyLevel.HARD, "mtd:$realGroups:$each:$kids",
                "$realGroups بستهٔ ${each}تایی شکلات داریم. اگر بین $kids نفر مساوی پخش شود، سهم هر نفر چند تاست؟", null,
                ChoiceBuilder.buildNumericChoices(finalEach.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("کل = $realGroups × $each = $finalTotal.", "$finalTotal ÷ $kids = $finalEach."), "سهم هر نفر $finalEach تاست.")
        }
        addT("p3_t32", "oop_full_expr", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 8)
            val b = r.nextInt(2, 8)
            val c = r.nextInt(2, 7)
            val d = r.nextInt(1, 15)
            val ans = (a + b) * c - d
            q("p3_t32", "oop_full_expr", DifficultyLevel.HARD, "ofe:$a:$b:$c:$d",
                "حاصل عبارت ترکیبی زیر را پیدا کن:", "($a + $b) × $c − $d",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-c.toLong(), c.toLong(), 1L, -1L), r),
                listOf("پرانتز: ${a + b}. ضرب: ${(a + b) * c}. تفریق: $ans."), "پاسخ = $ans.")
        }
        addT("p3_t33", "mult_2x2_friendly", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(11, 25)
            val b = r.nextInt(11, 19)
            val ans = a * b
            q("p3_t33", "mult_2x2_friendly", DifficultyLevel.HARD, "m22:$a:$b",
                "حاصل ضرب دورقمی در دورقمی زیر چیست؟", "$a × $b",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-a.toLong(), a.toLong(), -10L, 10L), r),
                listOf("$a × 10 = ${a * 10} و $a × ${b - 10} = ${a * (b - 10)}.", "جمع = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t34", "div_3digit_by_1digit", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 9)
            val qVal = r.nextInt(15, 65)
            val total = d * qVal
            q("p3_t34", "div_3digit_by_1digit", DifficultyLevel.HARD, "d31:$total:$d",
                "حاصل تقسیم زیر را بیاب:", "$total ÷ $d",
                ChoiceBuilder.buildNumericChoices(qVal.toLong(), listOf(-1L, 1L, -10L, 10L), r),
                listOf("کنترل: $d × $qVal = $total."), "پاسخ = $qVal.")
        }
        addT("p3_t35", "distributive_fill", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(3, 12)
            val b = r.nextInt(10, 30)
            val c = r.nextInt(2, 9)
            val total = a * (b + c)
            q("p3_t35", "distributive_fill", DifficultyLevel.HARD, "df:$a:$b:$c",
                "اگر $a × $b = ${a * b} و $a × $c = ${a * c} باشد، حاصل $a × ${b + c} چیست؟", null,
                ChoiceBuilder.buildNumericChoices(total.toLong(), listOf(-a.toLong(), a.toLong(), -10L, 10L), r),
                listOf("خاصیت توزیع‌پذیری: ${a * b} + ${a * c} = $total."), "پاسخ = $total.")
        }
        addT("p3_t36", "missing_divisor", DifficultyLevel.HARD) { r ->
            val qVal = r.nextInt(3, 12)
            val d = r.nextInt(3, 12)
            val total = d * qVal
            q("p3_t36", "missing_divisor", DifficultyLevel.HARD, "mdiv:$total:$qVal",
                "در تساوی زیر مقسوم‌علیه چند است؟", "$total ÷ ؟ = $qVal",
                ChoiceBuilder.buildNumericChoices(d.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$total ÷ $qVal = $d."), "پاسخ = $d.")
        }
        addT("p3_t37", "div_with_zero_in_quotient", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 8)
            val h = r.nextInt(1, 5)
            val o = r.nextInt(1, 9)
            val qVal = h * 100 + o
            val total = d * qVal
            q("p3_t37", "div_with_zero_in_quotient", DifficultyLevel.HARD, "dzq:$total:$d",
                "حاصل تقسیم زیر را با دقت حساب کن:", "$total ÷ $d",
                ChoiceBuilder.buildChoices("$qVal", listOf("${h * 10 + o}", "${qVal + 10}", "${qVal - 1}"), r),
                listOf("در جایگاه دهگان صفر قرار می‌گیرد: $qVal."), "پاسخ = $qVal.")
        }
        addT("p3_t38", "compare_mult_expr", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(3, 12)
            val b = r.nextInt(3, 12)
            val c = r.nextInt(3, 12)
            val d = r.nextInt(3, 12)
            val v1 = a * b
            val v2 = c * d
            val sign = when { v1 > v2 -> ">"; v1 < v2 -> "<"; else -> "=" }
            q("p3_t38", "compare_mult_expr", DifficultyLevel.HARD, "cme:$a:$b:$c:$d",
                "کدام علامت درست است؟", "$a × $b  ؟  $c × $d",
                ChoiceBuilder.buildChoices(sign, listOf(">", "<", "=", "≠"), r),
                listOf("طرف چپ = $v1 و طرف راست = $v2."), "$v1 $sign $v2.")
        }
        addT("p3_t39", "oop_div_then_mult", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 9)
            val k = r.nextInt(2, 10)
            val a = d * k
            val c = r.nextInt(2, 9)
            val ans = k * c
            q("p3_t39", "oop_div_then_mult", DifficultyLevel.HARD, "odm:$a:$d:$c",
                "عملیات را از چپ به راست انجام بده:", "$a ÷ $d × $c",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-c.toLong(), c.toLong(), 1L, -1L), r),
                listOf("اول $a ÷ $d = $k، سپس $k × $c = $ans."), "پاسخ = $ans.")
        }
        addT("p3_t40", "reverse_mystery_mult", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(3, 16)
            val m = r.nextInt(2, 8)
            val add = r.nextInt(2, 15)
            val res = x * m + add
            q("p3_t40", "reverse_mystery_mult", DifficultyLevel.HARD, "rmm:$x:$m:$add",
                "عددی را در $m ضرب کردیم و با $add جمع زدیم و $res شد. آن عدد چند است؟", null,
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("$res − $add = ${res - add}.", "${res - add} ÷ $m = $x."), "آن عدد برابر $x است.")
        }
    }
}
