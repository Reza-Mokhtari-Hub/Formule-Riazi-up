package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.Phase8AlgebraAndNumbersMath
import com.r.m.f.r.core.math.SequenceKind
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object Phase8TemplatesM23M24 {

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
    // LEVEL_23: ALGEBRA_EQUATIONS — 30 parametric templates
    // =========================================================================
    val algebraEquationsTemplates: List<QuestionTemplate> = buildList {
        val m = "algebra_equations"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }
        fun fmt(coeff: Int, constant: Int, variable: String = "x") =
            Phase8AlgebraAndNumbersMath.formatLinear(coeff, constant, variable)

        addT("ae_01", "terms", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 12)
            val b = r.nextInt(1, 15)
            q("ae_01", m, "terms", DifficultyLevel.EASY, "coeff:$a:$b", "در عبارت زیر، ضریب متغیر x کدام است؟",
                fmt(a, b), ChoiceBuilder.buildChoices("$a", listOf("$b", "${a + b}", "${a - 1}"), r),
                listOf("عددی که در x ضرب شده ضریب است."), "ضریب x برابر $a است.")
        }
        addT("ae_02", "terms", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 12)
            val b = r.nextInt(1, 15)
            q("ae_02", m, "terms", DifficultyLevel.EASY, "const:$a:$b", "در عبارت زیر، جملهٔ ثابت کدام است؟",
                fmt(a, b), ChoiceBuilder.buildChoices("$b", listOf("$a", "${a + b}", "${-b}"), r),
                listOf("جملهٔ ثابت متغیر ندارد."), "جملهٔ ثابت برابر $b است.")
        }
        addT("ae_03", "like_terms", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            q("ae_03", m, "like_terms", DifficultyLevel.EASY, "lt_pair:$a:$b",
                "کدام جفت جمله با یکدیگر «متشابه» هستند؟", null,
                ChoiceBuilder.buildChoices("${a}x و ${b}x",
                    listOf("${a}x و ${b}y", "${a}x و $b", "${a}x² و ${b}x"), r),
                listOf("جمله‌های متشابه بخش حرفی و توان دقیقاً یکسان دارند."), "فقط ${a}x و ${b}x متشابه‌اند.")
        }
        addT("ae_04", "simplify", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            val ans = "${a + b}x"
            q("ae_04", m, "simplify", DifficultyLevel.EASY, "simp1:${minOf(a, b)}:${maxOf(a, b)}",
                "عبارت جبری زیر را ساده کنید:", "${a}x + ${b}x",
                ChoiceBuilder.buildChoices(ans, listOf("${a * b}x", "${a + b}x²", "${kotlin.math.abs(a - b) + 1}x"), r),
                listOf("ضرایب را جمع می‌کنیم: $a + $b = ${a + b}."), "پاسخ برابر $ans است.")
        }
        addT("ae_05", "simplify", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            val c = r.nextInt(1, 9)
            val d = r.nextInt(1, 9)
            val ans = fmt(a + b, c + d)
            q("ae_05", m, "simplify", DifficultyLevel.EASY, "simp2:$a:$b:$c:$d",
                "شکل ساده‌شدهٔ عبارت زیر کدام است؟", "${a}x + $c + ${b}x + $d",
                ChoiceBuilder.buildChoices(ans, listOf(fmt(a + b, c - d), fmt(a + c, b + d), fmt(a + b + 1, c + d)), r),
                listOf("جمع ضرایب x: ${a + b}. جمع اعداد ثابت: ${c + d}."), "پاسخ: $ans.")
        }
        addT("ae_06", "simplify", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(5, 14)
            val b = r.nextInt(1, a)
            val c = r.nextInt(2, 10)
            val d = r.nextInt(1, 9)
            val ans = fmt(a - b, c - d)
            q("ae_06", m, "simplify", DifficultyLevel.MEDIUM, "simp3:$a:$b:$c:$d",
                "عبارت زیر را ساده کنید:", "${a}x + $c − ${b}x − $d",
                ChoiceBuilder.buildChoices(ans, listOf(fmt(a + b, c - d), fmt(a - b, c + d), fmt(a - b + 1, c - d)), r),
                listOf("($a − $b)x + ($c − $d) = $ans."), "پاسخ برابر $ans است.")
        }
        addT("ae_07", "distributive", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 7)
            val a = r.nextInt(1, 6)
            val b = r.nextInt(1, 9)
            val ans = fmt(k * a, k * b)
            q("ae_07", m, "distributive", DifficultyLevel.MEDIUM, "dist:$k:$a:$b",
                "با خاصیت توزیع‌پذیری، عبارت زیر را باز کنید:", "$k(${fmt(a, b)})",
                ChoiceBuilder.buildChoices(ans, listOf(fmt(k * a, b), fmt(a + k, k * b), fmt(k * a, k * b + k)), r),
                listOf("$k در تک‌تک جمله‌های داخل پرانتز ضرب می‌شود."), "$k×${a}x + $k×$b = $ans.")
        }
        addT("ae_08", "distributive", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 7)
            val a = r.nextInt(1, 5)
            val b = r.nextInt(1, 8)
            val ans = fmt(k * a, -k * b)
            q("ae_08", m, "distributive", DifficultyLevel.MEDIUM, "distn:$k:$a:$b",
                "حاصل بسط عبارت زیر کدام است؟", "$k(${fmt(a, -b)})",
                ChoiceBuilder.buildChoices(ans, listOf(fmt(k * a, k * b), fmt(k * a, -b), fmt(k * a + 1, -k * b)), r),
                listOf("$k×${a}x − $k×$b = $ans."), "پاسخ: $ans.")
        }
        addT("ae_09", "distributive", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 5)
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 6)
            val c = r.nextInt(1, 6)
            val ans = fmt(k * a + c, k * b)
            q("ae_09", m, "distributive", DifficultyLevel.HARD, "dist_comb:$k:$a:$b:$c",
                "عبارت زیر را بسط و ساده کنید:", "$k(${fmt(a, b)}) + ${c}x",
                ChoiceBuilder.buildChoices(ans, listOf(fmt(k * a + c, b), fmt(k * a, k * b + c), fmt(a + c, k * b)), r),
                listOf("بسط: ${fmt(k * a, k * b)}. جمع با ${c}x: $ans."), "پاسخ نهایی: $ans.")
        }
        addT("ae_10", "substitute", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 8)
            val b = r.nextInt(-6, 9)
            val x = r.nextInt(2, 9)
            val ans = a * x + b
            q("ae_10", m, "substitute", DifficultyLevel.EASY, "sub:$a:$b:$x",
                "اگر x = $x باشد، مقدار عبارت زیر چند است؟", fmt(a, b),
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, -a.toLong(), a.toLong(), 1L, -1L), r),
                listOf("$a×($x) + ($b) = ${a * x} + ($b) = $ans."), "با جایگذاری $x مقدار $ans به دست می‌آید.")
        }
        addT("ae_11", "substitute", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(1, 8)
            val x = -r.nextInt(1, 6)
            val ans = a * x + b
            q("ae_11", m, "substitute", DifficultyLevel.MEDIUM, "subn:$a:$b:$x",
                "به ازای x = $x مقدار عبارت زیر چیست؟", fmt(a, b),
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((-2 * a * x).toLong(), 2L, -2L, 1L, -1L), r),
                listOf("$a×($x) = ${a * x}. سپس +$b = $ans."), "پاسخ برابر $ans است.")
        }
        addT("ae_12", "one_step", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 18)
            val x = r.nextInt(2, 20)
            val rhs = x + b
            q("ae_12", m, "one_step", DifficultyLevel.EASY, "eq_add:$b:$x",
                "جواب معادلهٔ زیر کدام است؟", "x + $b = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, (rhs + b - x).toLong()), r),
                listOf("کم کردن $b از دو طرف: x = $rhs − $b = $x."), "x = $x.",
                VisualSpec.BalanceEquationSpec("x + $b", "$rhs"))
        }
        addT("ae_13", "one_step", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 15)
            val x = r.nextInt(5, 25)
            val rhs = x - b
            q("ae_13", m, "one_step", DifficultyLevel.EASY, "eq_sub:$b:$x",
                "مقدار مجهول در معادلهٔ زیر چیست؟", "x − $b = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, -b.toLong()), r),
                listOf("افزودن $b به دو طرف: x = $rhs + $b = $x."), "x = $x.")
        }
        addT("ae_14", "one_step", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 10)
            val x = r.nextInt(2, 12)
            val rhs = a * x
            q("ae_14", m, "one_step", DifficultyLevel.EASY, "eq_mul:$a:$x",
                "معادلهٔ ضربی زیر را حل کنید:", "${a}x = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, 3L), r),
                listOf("تقسیم دو طرف بر $a: x = $rhs ÷ $a = $x."), "x = $x.")
        }
        addT("ae_15", "one_step", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(2, 8)
            val rhs = r.nextInt(2, 12)
            val x = d * rhs
            q("ae_15", m, "one_step", DifficultyLevel.MEDIUM, "eq_div:$d:$rhs",
                "مقدار x را در معادلهٔ زیر بیابید:", "x ÷ $d = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-d.toLong(), d.toLong(), 2L, -2L, 1L), r),
                listOf("ضرب دو طرف در $d: x = $rhs × $d = $x."), "x = $x.")
        }
        addT("ae_16", "two_step", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 7)
            val b = r.nextInt(1, 12)
            val x = r.nextInt(2, 10)
            val rhs = a * x + b
            q("ae_16", m, "two_step", DifficultyLevel.MEDIUM, "eq2p:$a:$b:$x",
                "معادله دومرحله‌ای زیر را حل کنید:", "${a}x + $b = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, 3L), r),
                listOf("کم کردن $b: ${a}x = ${a * x}.", "تقسیم بر $a: x = $x."),
                "x = $x.", VisualSpec.BalanceEquationSpec("${a}x + $b", "$rhs"))
        }
        addT("ae_17", "two_step", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 7)
            val b = r.nextInt(1, 12)
            val x = r.nextInt(2, 10)
            val rhs = a * x - b
            q("ae_17", m, "two_step", DifficultyLevel.MEDIUM, "eq2m:$a:$b:$x",
                "جواب معادلهٔ زیر چند است؟", "${a}x − $b = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, 3L), r),
                listOf("افزودن $b: ${a}x = ${a * x}.", "تقسیم بر $a: x = $x."), "x = $x.")
        }
        addT("ae_18", "two_step", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(1, 10)
            val x = -r.nextInt(1, 7)
            val rhs = a * x + b
            q("ae_18", m, "two_step", DifficultyLevel.HARD, "eq2neg:$a:$b:$x",
                "مقدار x در معادلهٔ زیر کدام است؟", "${a}x + $b = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf((-2 * x).toLong(), 1L, -1L, 2L, -2L), r),
                listOf("کم کردن $b: ${a}x = ${a * x}.", "تقسیم بر $a: x = $x."), "جواب منفی x = $x است.")
        }
        addT("ae_19", "both_sides", DifficultyLevel.HARD) { r ->
            val c = r.nextInt(1, 4)
            val a = c + r.nextInt(1, 5)
            val x = r.nextInt(2, 9)
            val b = r.nextInt(1, 9)
            val d = a * x + b - c * x
            q("ae_19", m, "both_sides", DifficultyLevel.HARD, "eqbs:$a:$b:$c:$d",
                "معادله زیر (مجهول در دو طرف) را حل کنید:", "${fmt(a, b)} = ${fmt(c, d)}",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, 3L), r),
                Phase8AlgebraAndNumbersMath.solveLinearEquation(a, b, c, d).stepsFa, "x = $x.")
        }
        addT("ae_20", "parens_eq", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 5)
            val b = r.nextInt(1, 7)
            val x = r.nextInt(2, 9)
            val rhs = k * (x + b)
            q("ae_20", m, "parens_eq", DifficultyLevel.HARD, "eqpar:$k:$b:$x",
                "جواب معادله پرانتزدار زیر چیست؟", "$k(x + $b) = $rhs",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, 3L), r),
                listOf("تقسیم دو طرف بر $k: x + $b = ${x + b}.", "کم کردن $b: x = $x."), "x = $x.")
        }
        addT("ae_21", "verify", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(1, 9)
            val x = r.nextInt(2, 8)
            val rhs = a * x + b
            q("ae_21", m, "verify", DifficultyLevel.EASY, "ver:$a:$b:$x",
                "کدام عدد جواب معادلهٔ ${a}x + $b = $rhs است؟", "بررسی جواب",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("با جایگذاری x = $x داریم: $a($x) + $b = $rhs ✓."), "عدد $x تساوی را برقرار می‌کند.")
        }
        addT("ae_22", "verify", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(1, 9)
            val x = r.nextInt(2, 8)
            val rhs = a * x + b
            val isRight = r.nextBoolean()
            val candidate = if (isRight) x else x + 1
            q("ae_22", m, "verify", DifficultyLevel.MEDIUM, "ver_yn:$a:$b:$x:$candidate",
                "آیا x = $candidate جواب معادلهٔ ${a}x + $b = $rhs است؟", null,
                ChoiceBuilder.buildChoices(if (isRight) "بله، درست است" else "خیر، نادرست است",
                    listOf(if (isRight) "خیر، نادرست است" else "بله، درست است", "قابل بررسی نیست", "بی‌نهایت جواب دارد"), r),
                listOf("$a($candidate) + $b = ${a * candidate + b} در مقایسه با $rhs."),
                if (isRight) "بله، چون دو طرف مساوی شدند." else "خیر، زیرا ${a * candidate + b} ≠ $rhs.")
        }
        addT("ae_23", "word", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(3, 18)
            val add = r.nextInt(2, 12)
            val res = x + add
            q("ae_23", m, "word", DifficultyLevel.EASY, "w_add:$x:$add",
                "عددی را با $add جمع کردیم و حاصل $res شد. آن عدد چیست؟", "x + $add = $res",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("x = $res − $add = $x."), "عدد مجهول $x است.")
        }
        addT("ae_24", "word", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(3, 15)
            val add = r.nextInt(2, 10)
            val res = 2 * x + add
            q("ae_24", m, "word", DifficultyLevel.MEDIUM, "w_2x:$x:$add",
                "دو برابر عددی به اضافهٔ $add برابر $res است. آن عدد چند است؟", "2x + $add = $res",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("2x = ${2 * x}.", "x = $x."), "آن عدد $x است.")
        }
        addT("ae_25", "word", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(4, 15)
            val sub = r.nextInt(2, 9)
            val res = 3 * x - sub
            q("ae_25", m, "word", DifficultyLevel.MEDIUM, "w_3x:$x:$sub",
                "از سه برابر عددی $sub تا کم کردیم و $res به دست آمد. عدد چیست؟", "3x − $sub = $res",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("3x = ${3 * x}.", "x = $x."), "پاسخ برابر $x است.")
        }
        addT("ae_26", "word", DifficultyLevel.HARD) { r ->
            val w = r.nextInt(3, 12)
            val l = w + r.nextInt(2, 6)
            val p = 2 * (w + l)
            val diff = l - w
            q("ae_26", m, "word", DifficultyLevel.HARD, "w_rect:$w:$diff",
                "طول مستطیلی $diff سانتی‌متر از عرض آن بیشتر است و محیطش $p است. عرض آن چند است؟",
                "2(x + x + $diff) = $p",
                ChoiceBuilder.buildNumericChoices(w.toLong(), listOf(-1L, 1L, 2L, -2L, (l - w).toLong()), r),
                listOf("نصف محیط = ${w + l}. پس 2x + $diff = ${w + l}.", "x = $w."), "عرض مستطیل $w است.")
        }
        addT("ae_27", "word_eq", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 6)
            val b = r.nextInt(1, 9)
            val c = r.nextInt(15, 40)
            q("ae_27", m, "word_eq", DifficultyLevel.EASY, "weq:$k:$b:$c",
                "معادلهٔ جملهٔ «$k برابر عددی منهای $b برابر $c است» کدام است؟", null,
                ChoiceBuilder.buildChoices("${k}x − $b = $c",
                    listOf("${k}x + $b = $c", "${b}x − $k = $c", "$k(x − $b) = $c"), r),
                listOf("$k برابر x می‌شود ${k}x و منهای $b می‌شود ${k}x − $b."), "معادله درست: ${k}x − $b = $c.")
        }
        addT("ae_28", "simplify", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 7)
            val b = r.nextInt(2, 7)
            val ans = "${a + b}x + 1"
            q("ae_28", m, "simplify", DifficultyLevel.HARD, "simp_par:$a:$b",
                "حاصل ساده‌شدهٔ عبارت زیر کدام است؟", "$a(x + 1) + $b(x − 1) + ${kotlin.math.abs(b - a) + 1}".let {
                    "${a}x + 3 + ${b}x − 2"
                },
                ChoiceBuilder.buildChoices(ans, listOf("${a + b}x + 5", "${a + b}x − 1", "${a * b}x + 1"), r),
                listOf("($a + $b)x + (3 − 2) = $ans."), "پاسخ: $ans.")
        }
        addT("ae_29", "balance", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 9)
            q("ae_29", m, "balance", DifficultyLevel.EASY, "bal:$k",
                "در معادله x + $k = 20، برای حفظ تعادل ترازو چه کاری روی دو طرف انجام دهیم؟",
                "x + $k = 20",
                ChoiceBuilder.buildChoices("کم کردن $k از دو طرف",
                    listOf("اضافه کردن $k به دو طرف", "کم کردن $k فقط از چپ", "ضرب دو طرف در $k"), r),
                listOf("برای حذف +$k از عمل معکوس یعنی کم کردن $k از هر دو طرف استفاده می‌کنیم."),
                "هر تغییری باید به شکل مساوی در دو طرف انجام شود.",
                VisualSpec.BalanceEquationSpec("x + $k", "20"))
        }
        addT("ae_30", "terms", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 8)
            val b = r.nextInt(1, 9)
            val c = r.nextInt(1, 9)
            q("ae_30", m, "terms", DifficultyLevel.MEDIUM, "cnt_t:$a:$b:$c",
                "عبارت ${a}x + ${b}y + $c چند جمله دارد؟", "${a}x + ${b}y + $c",
                ChoiceBuilder.buildChoices("3", listOf("2", "4", "1"), r),
                listOf("جمله‌ها با علامت‌های + و − جدا می‌شوند: ${a}x ، ${b}y ، $c."),
                "این عبارت ۳ جمله دارد.")
        }
    }

    // =========================================================================
    // LEVEL_24: PATTERNS_SEQUENCES — 30 parametric templates
    // =========================================================================
    val patternsSequencesTemplates: List<QuestionTemplate> = buildList {
        val m = "patterns_sequences"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        addT("ps_01", "next_add", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(1, 15)
            val d = r.nextInt(2, 9)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.ARITHMETIC, a1.toLong(), d.toLong(), 5)
            val ans = seq.terms[4].toLong()
            q("ps_01", m, "next_add", DifficultyLevel.EASY, "na:$a1:$d", "جملهٔ بعدی الگو چیست؟",
                seq.terms.take(4).joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L, -2L), r),
                listOf("هر جمله $d واحد زیاد می‌شود.", "${seq.terms[3]} + $d = $ans."), "پاسخ برابر $ans است.")
        }
        addT("ps_02", "next_sub", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(2, 8)
            val a1 = r.nextInt(35, 70)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.ARITHMETIC, a1.toLong(), -d.toLong(), 5)
            val ans = seq.terms[4].toLong()
            q("ps_02", m, "next_sub", DifficultyLevel.EASY, "ns:$a1:$d", "جملهٔ بعدی الگوی کاهشی کدام است؟",
                seq.terms.take(4).joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("در هر مرحله $d واحد کم می‌شود."), "${seq.terms[3]} − $d = $ans.")
        }
        addT("ps_03", "next_mul", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 5)
            val ratio = r.nextInt(2, 4)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.GEOMETRIC, a1.toLong(), ratio.toLong(), 5)
            val ans = seq.terms[4].toLong()
            q("ps_03", m, "next_mul", DifficultyLevel.MEDIUM, "nm:$a1:$ratio", "عدد بعدی الگوی ضربی چیست؟",
                seq.terms.take(4).joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-ratio.toLong(), ratio.toLong(), 2L, -2L, ans / ratio - ans), r),
                listOf("هر جمله در $ratio ضرب می‌شود."), "${seq.terms[3]} × $ratio = $ans.")
        }
        addT("ps_04", "missing", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(1, 12)
            val d = r.nextInt(2, 8)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.ARITHMETIC, a1.toLong(), d.toLong(), 5)
            val ans = seq.terms[2].toLong()
            val expr = "${seq.terms[0]}, ${seq.terms[1]}, __, ${seq.terms[3]}, ${seq.terms[4]}"
            q("ps_04", m, "missing", DifficultyLevel.EASY, "ms1:$a1:$d", "جملهٔ گمشده را پیدا کنید:", expr,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-1L, 1L, 2L, -2L, d.toLong()), r),
                listOf("اختلاف ثابت برابر $d است."), "${seq.terms[1]} + $d = $ans.")
        }
        addT("ps_05", "missing", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 5)
            val ratio = r.nextInt(2, 4)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.GEOMETRIC, a1.toLong(), ratio.toLong(), 5)
            val ans = seq.terms[2].toLong()
            val expr = "${seq.terms[0]}, ${seq.terms[1]}, __, ${seq.terms[3]}, ${seq.terms[4]}"
            q("ps_05", m, "missing", DifficultyLevel.MEDIUM, "ms2:$a1:$ratio", "عدد جای خالی در دنباله ضربی کدام است؟", expr,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-2L, 2L, 1L, -1L, ratio.toLong()), r),
                listOf("نسبت هر جمله به قبل برابر $ratio است."), "${seq.terms[1]} × $ratio = $ans.")
        }
        addT("ps_06", "rule", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(1, 10)
            val d = r.nextInt(2, 11)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.ARITHMETIC, a1.toLong(), d.toLong(), 4)
            q("ps_06", m, "rule", DifficultyLevel.EASY, "rl_a:$a1:$d", "قانون این دنباله چیست؟",
                seq.terms.joinToString(", "),
                ChoiceBuilder.buildChoices("افزایش $d تایی", listOf("افزایش ${d + 1} تایی", "کاهش $d تایی", "ضرب در $d"), r),
                listOf("اختلاف هر دو جمله متوالی برابر +$d است."), "هر مرحله $d واحد اضافه می‌شود.")
        }
        addT("ps_07", "rule", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 5)
            val ratio = r.nextInt(2, 5)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.GEOMETRIC, a1.toLong(), ratio.toLong(), 4)
            q("ps_07", m, "rule", DifficultyLevel.MEDIUM, "rl_g:$a1:$ratio", "قانون الگوی زیر کدام است؟",
                seq.terms.joinToString(", "),
                ChoiceBuilder.buildChoices("ضرب در $ratio", listOf("افزایش $ratio تایی", "ضرب در ${ratio + 1}", "جمع با ${a1 * ratio}"), r),
                listOf("نسبت دو جمله متوالی همواره $ratio است."), "هر جمله از ضرب جمله قبل در $ratio ساخته می‌شود.")
        }
        addT("ps_08", "nth_term", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 10)
            val d = r.nextInt(2, 7)
            val n = r.nextInt(6, 12)
            val ans = (a1 + (n - 1) * d).toLong()
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.ARITHMETIC, a1.toLong(), d.toLong(), 4)
            q("ps_08", m, "nth_term", DifficultyLevel.MEDIUM, "nth:$a1:$d:$n",
                "جملهٔ ${n}ام دنبالهٔ زیر کدام است؟", seq.terms.joinToString(", ") + ", …",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("aₙ = $a1 + ($n − 1) × $d = $ans."), "جملهٔ ${n}ام برابر $ans است.")
        }
        addT("ps_09", "nth_term", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 6)
            val c = r.nextInt(-3, 7)
            val n = r.nextInt(7, 15)
            val ans = (d * n + c).toLong()
            val rule = Phase8AlgebraAndNumbersMath.formatLinear(d, c, "n")
            q("ps_09", m, "nth_term", DifficultyLevel.HARD, "gen_nth:$d:$c:$n",
                "در الگویی با رابطهٔ $rule، مقدار جملهٔ ${n}ام چیست؟", "n = $n",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("جایگذاری n=$n: $d($n) + ($c) = $ans."), "پاسخ برابر $ans است.")
        }
        addT("ps_10", "find_error", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 10)
            val d = r.nextInt(2, 6)
            val base = (0..4).map { a1 + it * d }.toMutableList()
            val wrongIdx = r.nextInt(2, 5)
            val wrongVal = base[wrongIdx] + (if (r.nextBoolean()) 1 else 2)
            val original = base[wrongIdx]
            base[wrongIdx] = wrongVal
            q("ps_10", m, "find_error", DifficultyLevel.MEDIUM, "err:$a1:$d:$wrongIdx",
                "کدام عدد در الگوی افزایشی زیر اشتباه است؟", base.joinToString(", "),
                ChoiceBuilder.buildChoices("$wrongVal", listOf("${base[0]}", "${base[1]}", "${base[(wrongIdx + 1) % 5]}"), r),
                listOf("اختلاف ثابت $d است؛ در این جایگاه باید $original می‌بود."), "عدد نادرست $wrongVal است.")
        }
        addT("ps_11", "visual", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(1, 4)
            val step = r.nextInt(1, 4)
            val counts = (0..3).map { start + it * step }
            val next = (start + 4 * step).toLong()
            q("ps_11", m, "visual", DifficultyLevel.EASY, "vis:$start:$step",
                "با توجه به الگوی شکلی، در مرحله ۵ چند مهره نیاز است؟", null,
                ChoiceBuilder.buildNumericChoices(next, listOf(-step.toLong(), step.toLong(), 1L, -1L), r),
                listOf("هر مرحله $step مهره اضافه می‌شود: ${counts.last()} + $step = $next."),
                "مرحله پنجم شامل $next مهره است.",
                VisualSpec.PatternSequenceSpec(counts, "۴ مرحله اول الگو"))
        }
        addT("ps_12", "visual", DifficultyLevel.MEDIUM) { r ->
            val step = r.nextInt(2, 4)
            val counts = (1..4).map { it * step }
            val ans = (step * 10).toLong()
            q("ps_12", m, "visual", DifficultyLevel.MEDIUM, "vis10:$step",
                "اگر الگوی زیر به همین صورت ادامه یابد، شکل دهم چند مهره دارد؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-step.toLong(), step.toLong(), 2L, -2L), r),
                listOf("قانون: ${step}n. برای n=10 داریم $step×10 = $ans."),
                "شکل دهم دارای $ans مهره است.",
                VisualSpec.PatternSequenceSpec(counts, "شکل‌های ۱ تا ۴"))
        }
        addT("ps_13", "formula_match", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 6)
            val c = r.nextInt(1, 6)
            val seq = (1..4).map { d * it + c }
            val rule = "${d}n + $c"
            q("ps_13", m, "formula_match", DifficultyLevel.HARD, "fm:$d:$c",
                "کدام رابطه جملهٔ nام دنباله زیر است؟", seq.joinToString(", ") + ", …",
                ChoiceBuilder.buildChoices(rule, listOf("${d}n + ${c + 1}", "${c}n + $d", "${d + 1}n + $c"), r),
                listOf("اختلاف ثابت برابر $d است؛ با امتحان n=1 داریم $d(1)+$c = ${seq[0]}."),
                "رابطهٔ درست $rule است.")
        }
        addT("ps_14", "compare_seq", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(1, 5)
            val d = r.nextInt(2, 5)
            val n = 5
            val arith5 = a1 + (n - 1) * d
            val geo5 = a1 * 2 * 2 * 2 * 2
            val winner = if (geo5 > arith5) "دنباله ضربی (×2)" else if (arith5 > geo5) "دنباله افزایشی (+$d)" else "هر دو برابرند"
            q("ps_14", m, "compare_seq", DifficultyLevel.MEDIUM, "cmp_s:$a1:$d",
                "هر دو دنباله از $a1 شروع می‌شوند. جمله پنجم کدام بزرگ‌تر است؟",
                "افزایشی (+$d) یا ضربی (×2)",
                ChoiceBuilder.buildChoices(winner, listOf("دنباله ضربی (×2)", "دنباله افزایشی (+$d)", "هر دو برابرند", "قابل مقایسه نیست"), r),
                listOf("جمله پنجم افزایشی = $arith5 | ضربی = $geo5."), "پاسخ: $winner.")
        }
        addT("ps_15", "special", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(2, 9)
            val sqs = (start until start + 4).map { it * it }
            val next = ((start + 4) * (start + 4)).toLong()
            q("ps_15", m, "special", DifficultyLevel.EASY, "sq_seq:$start",
                "جمله بعدی در الگوی مربع‌های کامل کدام است؟", sqs.joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(next, listOf(-2L, 2L, 1L, -1L, (start + 4).toLong()), r),
                listOf("پایه عددها ${start + 4} می‌شود، پس ${(start + 4)}² = $next."), "عدد بعدی $next است.")
        }
        addT("ps_16", "special", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(3, 10)
            val triSeq = (k until k + 3).map { it * (it + 1) / 2 }
            val ans = ((k + 3) * (k + 4) / 2).toLong()
            q("ps_16", m, "special", DifficultyLevel.MEDIUM, "tri_seq:$k",
                "در الگوی اعداد مثلثی، عدد بعدی کدام است؟", triSeq.joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-2L, 2L, 1L, -1L, 3L), r),
                listOf("اختلاف جمله آخر برابر ${k + 3} است: ${triSeq.last()} + ${k + 3} = $ans."), "پاسخ $ans است.")
        }
        addT("ps_17", "next_add", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(10, 30)
            val d = r.nextInt(3, 12)
            val seq = (0..4).map { a1 + it * d }
            val ans = seq[4].toLong()
            q("ps_17", m, "next_add", DifficultyLevel.EASY, "na2:$a1:$d", "ادامهٔ الگوی افزایشی زیر چیست؟",
                seq.take(4).joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 2L, -2L), r),
                listOf("هر مرحله +$d اضافه می‌شود."), "جمله پنجم برابر $ans است.")
        }
        addT("ps_18", "next_sub", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(4, 9)
            val a1 = r.nextInt(15, 25)
            val seq = (0..4).map { a1 - it * d }
            val ans = seq[4].toLong()
            q("ps_18", m, "next_sub", DifficultyLevel.MEDIUM, "ns_neg:$a1:$d",
                "این الگوی کاهشی می‌تواند به اعداد منفی برسد. جمله پنجم چیست؟",
                seq.take(4).joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("${seq[3]} − $d = $ans."), "جمله پنجم برابر $ans است.")
        }
        addT("ps_19", "nth_term", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(2, 10)
            val d = r.nextInt(2, 6)
            val targetN = r.nextInt(5, 11)
            val targetVal = a1 + (targetN - 1) * d
            q("ps_19", m, "nth_term", DifficultyLevel.HARD, "which_n:$a1:$d:$targetN",
                "عدد $targetVal چندمین جملهٔ دنبالهٔ $a1, ${a1 + d}, ${a1 + 2 * d}, … است؟", null,
                ChoiceBuilder.buildNumericChoices(targetN.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r) { "جمله $it ام" },
                listOf("($targetVal − $a1) ÷ $d + 1 = $targetN."), "$targetVal جملهٔ ${targetN}ام است.")
        }
        addT("ps_20", "rule", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(2, 8)
            val d = r.nextInt(2, 6)
            val seq = (0..3).map { a1 + it * d }
            q("ps_20", m, "rule", DifficultyLevel.HARD, "diff_kind:$a1:$d",
                "دنبالهٔ زیر از چه نوعی است؟", seq.joinToString(", "),
                ChoiceBuilder.buildChoices("افزایشی با اختلاف ثابت (+$d)",
                    listOf("کاهشی با اختلاف ثابت", "الگوی ضربی", "الگوی مربع‌های کامل"), r),
                listOf("اختلاف هر دو جمله متوالی همواره +$d است."), "این یک دنبالهٔ افزایشی ثابت است.")
        }
        addT("ps_21", "missing", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(2, 15)
            val d = r.nextInt(3, 8)
            val seq = (0..4).map { a1 + it * d }
            q("ps_21", m, "missing", DifficultyLevel.MEDIUM, "ms_first:$a1:$d",
                "جملهٔ اول این الگو چه عددی بوده است؟", "__, ${seq[1]}, ${seq[2]}, ${seq[3]}",
                ChoiceBuilder.buildNumericChoices(a1.toLong(), listOf(-1L, 1L, 2L, -2L, d.toLong()), r),
                listOf("اختلاف ثابت $d است؛ پس ${seq[1]} − $d = $a1."), "جمله اول $a1 است.")
        }
        addT("ps_22", "missing", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(2, 10)
            val d = r.nextInt(2, 7)
            val seq = (0..4).map { a1 + it * d }
            q("ps_22", m, "missing", DifficultyLevel.MEDIUM, "ms_fourth:$a1:$d",
                "عدد جاافتاده را پیدا کنید:", "${seq[0]}, ${seq[1]}, ${seq[2]}, __, ${seq[4]}",
                ChoiceBuilder.buildNumericChoices(seq[3].toLong(), listOf(-1L, 1L, 2L, -2L, d.toLong()), r),
                listOf("${seq[2]} + $d = ${seq[3]}."), "پاسخ برابر ${seq[3]} است.")
        }
        addT("ps_23", "next_mul", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(1, 3)
            val ratio = r.nextInt(2, 4)
            val seq = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.GEOMETRIC, a1.toLong(), ratio.toLong(), 6)
            val ans = seq.terms[5].toLong()
            q("ps_23", m, "next_mul", DifficultyLevel.HARD, "nm6:$a1:$ratio", "جملهٔ ششم الگوی ضربی چیست؟",
                seq.terms.take(4).joinToString(", ") + ", …",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-ratio.toLong(), ratio.toLong(), 2L, -2L, ans / ratio - ans), r),
                listOf("جمله پنجم = ${seq.terms[4]} و جمله ششم = ${seq.terms[4]} × $ratio = $ans."), "پاسخ $ans است.")
        }
        addT("ps_24", "double_step", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 8)
            val step = r.nextInt(1, 4)
            val s0 = a
            val s1 = s0 + step
            val s2 = s1 + step + 1
            val s3 = s2 + step + 2
            val s4 = s3 + step + 3
            val ans = (s4 + step + 4).toLong()
            q("ps_24", m, "double_step", DifficultyLevel.HARD, "ds:$a:$step",
                "اختلاف جمله‌ها هر بار 1 واحد بیشتر می‌شود. جملهٔ بعدی کدام است؟",
                "$s0, $s1, $s2, $s3, $s4, ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("اختلاف قبلی ${step + 3} بود؛ اختلاف بعدی ${step + 4} است."), "$s4 + ${step + 4} = $ans.")
        }
        addT("ps_25", "word", DifficultyLevel.EASY) { r ->
            val save0 = r.nextInt(10, 30) * 1000
            val add = r.nextInt(5, 15) * 1000
            val weeks = r.nextInt(3, 6)
            val ans = (save0 + (weeks - 1) * add).toLong()
            q("ps_25", m, "word", DifficultyLevel.EASY, "save:$save0:$add:$weeks",
                "علی هفتهٔ اول $save0 تومان پس‌انداز کرد و هر هفته $add تومان اضافه می‌کند. هفتهٔ ${weeks}ام چقدر پس‌انداز دارد؟",
                null, ChoiceBuilder.buildNumericChoices(ans, listOf(-add.toLong(), add.toLong(), 1000L, -1000L), r) { "$it تومان" },
                listOf("$save0 + (${weeks - 1} × $add) = $ans."), "پس‌انداز هفته ${weeks}ام برابر $ans تومان است.")
        }
        addT("ps_26", "sum_seq", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(1, 6)
            val d = r.nextInt(1, 5)
            val seq = (0..3).map { a1 + it * d }
            val ans = seq.sum().toLong()
            q("ps_26", m, "sum_seq", DifficultyLevel.HARD, "sum4:$a1:$d",
                "مجموع ۴ جملهٔ اول دنباله زیر چند است؟", seq.joinToString(", "),
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("${seq.joinToString(" + ")} = $ans."), "مجموع برابر $ans است.")
        }
        addT("ps_27", "visual", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(2, 6)
            val d = r.nextInt(2, 5)
            val counts = (0..3).map { a1 + it * d }
            q("ps_27", m, "visual", DifficultyLevel.EASY, "vis_diff:$a1:$d",
                "در این الگوی شکلی، در هر مرحله چند مهره اضافه می‌شود؟", null,
                ChoiceBuilder.buildNumericChoices(d.toLong(), listOf(-1L, 1L, 2L, -2L), r) { "$it مهره" },
                listOf("${counts[1]} − ${counts[0]} = $d."), "هر مرحله $d مهره اضافه می‌شود.",
                VisualSpec.PatternSequenceSpec(counts, "رشد منظم مهره‌ها"))
        }
        addT("ps_28", "special", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(1, 7)
            val cubes = (start until start + 3).map { it * it * it }
            val next = ((start + 3) * (start + 3) * (start + 3)).toLong()
            q("ps_28", m, "special", DifficultyLevel.MEDIUM, "cube_seq:$start",
                "جمله بعدی در الگوی مکعب‌های کامل چیست؟", cubes.joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(next, listOf(-3L, 3L, 9L, -9L, 6L), r),
                listOf("عدد بعدی (${start + 3})³ = $next است."), "پاسخ برابر $next است.")
        }
        addT("ps_29", "rule", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(3, 10)
            val seq = listOf(a1, a1 * 2, a1 * 4, a1 * 8)
            q("ps_29", m, "rule", DifficultyLevel.EASY, "dbl:$a1",
                "قانون ساخت الگوی زیر کدام است؟", seq.joinToString(", "),
                ChoiceBuilder.buildChoices("هر عدد دو برابر قبلی است",
                    listOf("هر عدد سه برابر قبلی است", "هر عدد $a1 واحد بیشتر است", "هر عدد نصف قبلی است"), r),
                listOf("نسبت هر دو جمله متوالی برابر 2 است."), "این الگوی دو برابر شدن است.")
        }
        addT("ps_30", "nth_term", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(2, 12)
            val d = r.nextInt(2, 7)
            val ans = (a1 + 4 * d).toLong()
            q("ps_30", m, "nth_term", DifficultyLevel.MEDIUM, "fifth:$a1:$d",
                "جملهٔ پنجم الگویی با شروع $a1 و افزایش $d تایی چیست؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("a₅ = $a1 + 4 × $d = $ans."), "جمله پنجم برابر $ans است.")
        }
    }
}
