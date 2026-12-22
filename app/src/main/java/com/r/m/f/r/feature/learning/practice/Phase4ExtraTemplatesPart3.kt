package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.Phase8AlgebraAndNumbersMath
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object Phase4ExtraTemplatesPart3 {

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
    // ALGEBRA_EQUATIONS extra 10 templates: +3 EASY, +3 MEDIUM, +4 HARD -> 16/14/10 = 40
    // =========================================================================
    val extraAlgebraTemplates: List<QuestionTemplate> = buildList {
        val m = "algebra_equations"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }
        fun fmt(coeff: Int, constant: Int, variable: String = "x") =
            Phase8AlgebraAndNumbersMath.formatLinear(coeff, constant, variable)

        // +3 EASY (total EASY = 13 + 3 = 16)
        addT("ae_31", "terms", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 16)
            val b = r.nextInt(2, 16)
            val c = r.nextInt(1, 15)
            val expr = "${a}x + ${b}y + $c"
            q(
                "ae_31", m, "terms", DifficultyLevel.EASY, "coeff_y:$a:$b:$c",
                "در عبارت جبری زیر، ضریب متغیر y کدام است؟",
                expr,
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf((a - b).toLong(), (c - b).toLong(), 1L, -1L, 2L), r),
                listOf("عددی که مستقیماً در متغیر y ضرب شده، ضریب آن است."),
                "ضریب y برابر $b است."
            )
        }

        addT("ae_32", "simplify", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(6, 20)
            val b = r.nextInt(2, a)
            val ans = "${a - b}x"
            q(
                "ae_32", m, "simplify", DifficultyLevel.EASY, "sub_lt:$a:$b",
                "حاصل تفریق جمله‌های متشابه زیر کدام است؟",
                "${a}x − ${b}x",
                ChoiceBuilder.buildChoices(
                    ans,
                    listOf("${a + b}x", "${a - b}", "${a - b + 1}x"),
                    r
                ),
                listOf("ضرایب را کم می‌کنیم: ($a − $b)x = $ans."),
                "پاسخ برابر $ans است.",
                VisualSpec.AlgebraTilesSpec(xCount = (a - b).coerceAtMost(8), unitCount = 0, label = "حاصل ساده: $ans")
            )
        }

        addT("ae_33", "substitute", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 9)
            val x = r.nextInt(2, 14)
            val ans = (k * x).toLong()
            q(
                "ae_33", m, "substitute", DifficultyLevel.EASY, "sub_mul:$k:$x",
                "اگر x = $x باشد، مقدار عبارت زیر چند است؟",
                "${k}x",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-k.toLong(), k.toLong(), -x.toLong(), x.toLong(), 2L, -2L), r),
                listOf("$k × $x = $ans."),
                "با جایگذاری x = $x حاصل برابر $ans است."
            )
        }

        // +3 MEDIUM (total MEDIUM = 11 + 3 = 14)
        addT("ae_34", "simplify_multi", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            val c = r.nextInt(1, a + 5)
            val d = r.nextInt(1, 8)
            val xRes = a + c
            val yRes = b + d
            val ans = "${xRes}x + ${yRes}y"
            q(
                "ae_34", m, "simplify_multi", DifficultyLevel.MEDIUM, "sm2:$a:$b:$c:$d",
                "عبارت دومَتغیره زیر را ساده کنید:",
                "${a}x + ${b}y + ${c}x + ${d}y",
                ChoiceBuilder.buildChoices(
                    ans,
                    listOf("${a + b}x + ${c + d}y", "${xRes + 1}x + ${yRes}y", "${yRes}x + ${xRes}y"),
                    r
                ),
                listOf("جمع ضرایب x: $a + $c = $xRes و جمع ضرایب y: $b + $d = $yRes."),
                "پاسخ نهایی: $ans."
            )
        }

        addT("ae_35", "distributive_neg", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 8)
            val a = r.nextInt(2, 7)
            val b = r.nextInt(1, 9)
            val ans = "${a * k}x − ${b * k}"
            q(
                "ae_35", m, "distributive_neg", DifficultyLevel.MEDIUM, "dn:$k:$a:$b",
                "حاصل بسط عبارت زیر با خاصیت توزیع‌پذیری چیست؟",
                "$k(${a}x − $b)",
                ChoiceBuilder.buildChoices(
                    ans,
                    listOf("${a * k}x + ${b * k}", "${a * k}x − $b", "${a + k}x − ${b * k}"),
                    r
                ),
                listOf("$k × ${a}x = ${a * k}x و $k × (−$b) = −${b * k}."),
                "پاسخ برابر $ans است."
            )
        }

        addT("ae_36", "frac_eq", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(2, 9)
            val b = r.nextInt(1, 12)
            val qVal = r.nextInt(2, 12)
            val rhs = qVal + b
            val x = (d * qVal).toLong()
            q(
                "ae_36", m, "frac_eq", DifficultyLevel.MEDIUM, "feq:$d:$b:$qVal",
                "جواب معادلهٔ کسری زیر کدام است؟",
                "{frac:x|$d} + $b = $rhs",
                ChoiceBuilder.buildNumericChoices(x, listOf(-d.toLong(), d.toLong(), 2L, -2L, (qVal - x)), r),
                listOf("کم کردن $b: {frac:x|$d} = $qVal.", "ضرب در $d: x = $x."),
                "مقدار x برابر $x است."
            )
        }

        // +4 HARD (total HARD = 6 + 4 = 10)
        addT("ae_37", "distributive_sub", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(5, 13)
            val k = r.nextInt(2, 5)
            val b = r.nextInt(1, 8)
            val xCoeff = a - k
            val constant = k * b
            val ans = fmt(xCoeff, constant)
            q(
                "ae_37", m, "distributive_sub", DifficultyLevel.HARD, "dsub:$a:$k:$b",
                "پس از بسط و ساده‌سازی، عبارت زیر برابر کدام است؟",
                "${a}x − $k(x − $b)",
                ChoiceBuilder.buildChoices(
                    ans,
                    listOf(fmt(xCoeff, -constant), fmt(xCoeff, -b), fmt(a + k, constant)),
                    r
                ),
                listOf("توزیع −$k داخل پرانتز: −${k}x + $constant.", "جمع با ${a}x: $ans."),
                "مراقب ضرب (−$k) × (−$b) = +$constant باشید. پاسخ: $ans."
            )
        }

        addT("ae_38", "both_sides_neg", DifficultyLevel.HARD) { r ->
            val c = r.nextInt(2, 7)
            val a = c + r.nextInt(2, 6)
            val x = r.nextInt(2, 11)
            val b = r.nextInt(1, 10)
            val d = a * x - b - c * x
            q(
                "ae_38", m, "both_sides_neg", DifficultyLevel.HARD, "bsn:$a:$b:$c:$x",
                "معادلهٔ زیر (مجهول در دو طرف) را حل کنید:",
                "${a}x − $b = ${fmt(c, d)}",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                Phase8AlgebraAndNumbersMath.solveLinearEquation(a, -b, c, d).stepsFa,
                "با انتقال مجهول به چپ و عدد به راست، x = $x."
            )
        }

        addT("ae_39", "age_word", DifficultyLevel.HARD) { r ->
            val child = r.nextInt(4, 15)
            val diff = r.nextInt(20, 35)
            val total = 2 * child + diff
            q(
                "ae_39", m, "age_word", DifficultyLevel.HARD, "age:$child:$diff",
                "پدر $diff سال از فرزندش بزرگ‌تر است و مجموع سن آن‌ها $total سال است. سن فرزند چند سال است؟",
                "x + (x + $diff) = $total",
                ChoiceBuilder.buildNumericChoices(child.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("2x + $diff = $total ⇒ 2x = ${2 * child}.", "تقسیم بر 2: x = $child."),
                "سن فرزند $child سال و سن پدر ${child + diff} سال است."
            )
        }

        addT("ae_40", "classify_eq", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 12)
            val b = r.nextInt(1, 15)
            val kind = r.nextInt(3) // 0=no solution, 1=infinite, 2=unique
            val (rhsConst, ansText, expText) = when (kind) {
                0 -> {
                    val d = b + r.nextInt(1, 9)
                    Triple(d, "هیچ جوابی ندارد", "پس از حذف ${a}x، تساوی نادرست $b = $d باقی می‌ماند.")
                }
                1 -> Triple(b, "بی‌نهایت جواب دارد", "دو طرف کاملاً یکسان‌اند؛ هر عددی جایگزین x شود تساوی برقرار است.")
                else -> {
                    val x = r.nextInt(1, 8)
                    Triple(b + 2 * x, "دقیقاً یک جواب دارد", "ضریب x در دو طرف متفاوت است، پس معادله یک جواب یکتا دارد.")
                }
            }
            val rightCoeff = if (kind == 2) a + 2 else a
            val expr = "${a}x + $b = ${rightCoeff}x + $rhsConst"
            q(
                "ae_40", m, "classify_eq", DifficultyLevel.HARD, "cls:$kind:$a:$b:$rhsConst",
                "معادلهٔ زیر چند جواب حقیقی دارد؟",
                expr,
                ChoiceBuilder.buildChoices(
                    ansText,
                    listOf("هیچ جوابی ندارد", "بی‌نهایت جواب دارد", "دقیقاً یک جواب دارد", "دقیقاً دو جواب دارد"),
                    r
                ),
                listOf("جمله‌های دارای x را از دو طرف مقایسه می‌کنیم."),
                expText
            )
        }
    }

    // =========================================================================
    // PATTERNS_SEQUENCES extra 10 templates: +6 EASY, +1 MEDIUM, +3 HARD -> 16/14/10 = 40
    // =========================================================================
    val extraPatternsTemplates: List<QuestionTemplate> = buildList {
        val m = "patterns_sequences"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        // +6 EASY (total EASY = 10 + 6 = 16)
        addT("ps_31", "figural_L", DifficultyLevel.EASY) { r ->
            val offset = r.nextInt(1, 6)
            val counts = (1..4).map { 2 * it - 1 + offset }
            val ans = (2 * 5 - 1 + offset).toLong()
            q(
                "ps_31", m, "figural_L", DifficultyLevel.EASY, "fl:$offset",
                "در الگوی شکلی زیر، تعداد کاشی‌های مرحلهٔ پنجم چند است؟",
                counts.joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-2L, 2L, -1L, 1L, 3L), r),
                listOf("هر مرحله 2 کاشی اضافه می‌شود: ${counts.last()} + 2 = $ans."),
                "مرحلهٔ پنجم شامل $ans کاشی است.",
                VisualSpec.FiguralPatternSpec(counts, "L", "الگوی شکلی L")
            )
        }

        addT("ps_32", "next_sub_easy", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(3, 12)
            val start = r.nextInt(55, 110)
            val terms = (0..3).map { start - it * d }
            val ans = (start - 4 * d).toLong()
            q(
                "ps_32", m, "next_sub_easy", DifficultyLevel.EASY, "nse:$start:$d",
                "جملهٔ بعدی در دنبالهٔ کاهشی زیر کدام است؟",
                terms.joinToString(", ") + ", ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("هر مرحله $d واحد کم می‌شود: ${terms.last()} − $d = $ans."),
                "پاسخ برابر $ans است.",
                VisualSpec.SequenceDifferenceSpec(terms, List(3) { -d }, label = "کاهش ثابت −$d")
            )
        }

        addT("ps_33", "skip_count", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(2, 20)
            val step = r.nextInt(2, 11)
            val terms = (0..4).map { start + it * step }
            val ans = (start + 2 * step).toLong()
            q(
                "ps_33", m, "skip_count", DifficultyLevel.EASY, "skp:$start:$step",
                "عدد گمشده در شمارش منظم زیر چیست؟",
                "${terms[0]}, ${terms[1]}, __, ${terms[3]}, ${terms[4]}",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-step.toLong(), step.toLong(), 1L, -1L, 2L), r),
                listOf("اختلاف دو جملهٔ متوالی برابر $step است."),
                "${terms[1]} + $step = $ans."
            )
        }

        addT("ps_34", "rule_table", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(2, 8)
            val c = r.nextInt(1, 9)
            val terms = (1..4).map { d * it + c }
            val ans = (d * 5 + c).toLong()
            q(
                "ps_34", m, "rule_table", DifficultyLevel.EASY, "rtb:$d:$c",
                "با توجه به جدول شمارهٔ شکل و تعداد مهره، شکل پنجم چند مهره دارد؟",
                "1→${terms[0]} | 2→${terms[1]} | 3→${terms[2]} | 4→${terms[3]}",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("هر شکل $d مهره بیشتر دارد: ${terms[3]} + $d = $ans."),
                "شکل پنجم دارای $ans مهره است.",
                VisualSpec.ProportionTableSpec(
                    "شماره",
                    "تعداد",
                    (1..4).map { "$it" to "${terms[it - 1]}" }
                )
            )
        }

        addT("ps_35", "seating_word", DifficultyLevel.EASY) { r ->
            val base = r.nextInt(4, 14)
            val step = r.nextInt(2, 7)
            val row = r.nextInt(4, 9)
            val ans = (base + (row - 1) * step).toLong()
            q(
                "ps_35", m, "seating_word", DifficultyLevel.EASY, "seat:$base:$step:$row",
                "در یک سالن، ردیف اول $base صندلی دارد و هر ردیف $step صندلی بیشتر از ردیف قبل است. ردیف ${row}ام چند صندلی دارد؟",
                "$base + (${row - 1} × $step)",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-step.toLong(), step.toLong(), 1L, -1L, 2L), r),
                listOf("ردیف اول = $base و (${row - 1}) ردیف بعدی هر کدام +$step صندلی."),
                "ردیف ${row}ام دارای $ans صندلی است."
            )
        }

        addT("ps_36", "const_diff_arc", DifficultyLevel.EASY) { r ->
            val a1 = r.nextInt(3, 18)
            val d = r.nextInt(2, 10)
            val terms = (0..3).map { a1 + it * d }
            q(
                "ps_36", m, "const_diff_arc", DifficultyLevel.EASY, "cda:$a1:$d",
                "اختلاف ثابت میان جمله‌های متوالی دنبالهٔ زیر چقدر است؟",
                terms.joinToString(", "),
                ChoiceBuilder.buildNumericChoices(d.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r) { "+$it" },
                listOf("${terms[1]} − ${terms[0]} = $d."),
                "اختلاف ثابت برابر +$d است.",
                VisualSpec.SequenceDifferenceSpec(terms, List(3) { d }, label = "یافتن اختلاف ثابت")
            )
        }

        // +1 MEDIUM (total MEDIUM = 13 + 1 = 14)
        addT("ps_37", "find_error_geo", DifficultyLevel.MEDIUM) { r ->
            val a1 = r.nextInt(2, 7)
            val ratio = r.nextInt(2, 4)
            val base = mutableListOf(a1, a1 * ratio, a1 * ratio * ratio, a1 * ratio * ratio * ratio)
            val wrongIdx = r.nextInt(2, 4)
            val expected = base[wrongIdx]
            val wrongVal = expected + ratio + 1
            base[wrongIdx] = wrongVal
            q(
                "ps_37", m, "find_error_geo", DifficultyLevel.MEDIUM, "feg:$a1:$ratio:$wrongIdx",
                "در الگوی ضربی (×$ratio) زیر، کدام عدد اشتباه است؟",
                base.joinToString(", "),
                ChoiceBuilder.buildChoices(
                    "$wrongVal",
                    listOf("${base[0]}", "${base[1]}", "${base[if (wrongIdx == 2) 3 else 2]}"),
                    r
                ),
                listOf("هر جمله باید در $ratio ضرب شود؛ به جای $wrongVal باید $expected باشد."),
                "عدد نادرست $wrongVal است."
            )
        }

        // +3 HARD (total HARD = 7 + 3 = 10)
        addT("ps_38", "nth_neg_step", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(40, 90)
            val d = r.nextInt(3, 9)
            val n = r.nextInt(7, 14)
            val ans = (a1 - (n - 1) * d).toLong()
            val preview = (0..3).map { a1 - it * d }.joinToString(", ") + ", …"
            q(
                "ps_38", m, "nth_neg_step", DifficultyLevel.HARD, "nns:$a1:$d:$n",
                "جملهٔ ${n}ام دنبالهٔ کاهشی زیر کدام است؟",
                preview,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-d.toLong(), d.toLong(), 1L, -1L, 2L), r),
                listOf("{sub:a|$n} = $a1 − ($n − 1) × $d = $ans."),
                "پاسخ برابر $ans است."
            )
        }

        addT("ps_39", "match_neg_rule", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 7)
            val c = r.nextInt(1, 9)
            val seq = (1..4).map { d * it - c }
            val ans = "${d}n − $c"
            q(
                "ps_39", m, "match_neg_rule", DifficultyLevel.HARD, "mnr:$d:$c",
                "کدام فرمول جملهٔ nام دنبالهٔ زیر است؟",
                seq.joinToString(", ") + ", …",
                ChoiceBuilder.buildChoices(
                    ans,
                    listOf("${d}n + $c", "${d + 1}n − $c", "${d}n − ${c + 1}"),
                    r
                ),
                listOf("اختلاف ثابت $d است پس ضریب n برابر $d. برای n=1 داریم $d − $c = ${seq[0]}."),
                "فرمول درست $ans است."
            )
        }

        addT("ps_40", "second_diff_2", DifficultyLevel.HARD) { r ->
            val a0 = r.nextInt(1, 10)
            val firstDiff = r.nextInt(1, 5)
            val s0 = a0
            val s1 = s0 + firstDiff
            val s2 = s1 + firstDiff + 2
            val s3 = s2 + firstDiff + 4
            val s4 = s3 + firstDiff + 6
            val ans = (s4 + firstDiff + 8).toLong()
            q(
                "ps_40", m, "second_diff_2", DifficultyLevel.HARD, "sd2:$a0:$firstDiff",
                "اختلاف جمله‌های متوالی هر بار 2 واحد افزایش می‌یابد. جملهٔ بعدی کدام است؟",
                "$s0, $s1, $s2, $s3, $s4, ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-2L, 2L, -1L, 1L, 4L), r),
                listOf("اختلاف قبلی ${firstDiff + 6} بود؛ اختلاف بعدی ${firstDiff + 8} است."),
                "$s4 + ${firstDiff + 8} = $ans."
            )
        }
    }
}
