package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.DecimalOp
import com.r.m.f.r.domain.math.FractionMath
import com.r.m.f.r.domain.math.FractionOp
import com.r.m.f.r.domain.math.MathResult
import com.r.m.f.r.domain.math.Rational
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.VisualSpec
import java.math.BigDecimal
import java.math.BigInteger
import java.util.UUID
import kotlin.random.Random

/**
 * 60 diverse parametric templates for Phase 4 Modules 17–18:
 * - FRACTIONS (30 templates: EASY, MEDIUM, HARD)
 * - DECIMALS (30 templates: EASY, MEDIUM, HARD)
 */
object Phase4TemplatesPart1 {

    private fun q(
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

    private fun nonZeroCoprimePairs(random: Random, maxDen: Int = 12): Pair<Int, Int> {
        val dens = listOf(2, 3, 4, 5, 6, 7, 8, 9, 10, 12).filter { it <= maxDen }
        val d = dens[random.nextInt(dens.size)]
        val candidates = (1 until d).filter { BigInteger.valueOf(it.toLong()).gcd(BigInteger.valueOf(d.toLong())) == BigInteger.ONE }
        val n = candidates[random.nextInt(candidates.size)]
        return n to d
    }

    // =========================================================================
    // LEVEL 17: FRACTIONS (30 templates)
    // =========================================================================
    val fractionsTemplates: List<QuestionTemplate> = listOf(
        // 1. Visual fraction bar identification
        QuestionTemplate("frac_t1", "fractions", "concept_visual", DifficultyLevel.EASY) { r ->
            val d = listOf(3, 4, 5, 6, 8, 10)[r.nextInt(6)]
            val n = r.nextInt(1, d)
            val rat = Rational.of(n.toLong(), d.toLong())
            q(
                "frac_t1", LearningModuleId.FRACTIONS, "concept_visual", DifficultyLevel.EASY,
                "visual:$n/$d",
                "شکل روبه‌رو چه کسری را نمایش می‌دهد؟",
                null,
                "$n/$d",
                listOf("$d/$n", "${n + 1}/$d", "$n/${d + 1}", "1/$d"),
                listOf("کل قسمت‌های مساوی $d و قسمت‌های رنگی $n است.", "پس کسر برابر $n/$d (ساده‌شده: ${rat.toDisplayString()}) است."),
                "مخرج تعداد کل قسمت‌های مساوی ($d) و صورت تعداد قسمت‌های رنگ‌شده ($n) است.",
                "درک مفهوم کسر",
                r,
                VisualSpec.FractionBarSpec(n, d, "$n از $d قسمت")
            )
        },
        // 2. Numerator vs denominator identification
        QuestionTemplate("frac_t2", "fractions", "terms", DifficultyLevel.EASY) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 12)
            val askNum = r.nextBoolean()
            val ans = if (askNum) n else d
            val other = if (askNum) d else n
            q(
                "frac_t2", LearningModuleId.FRACTIONS, "terms", DifficultyLevel.EASY,
                "term:${if (askNum) "num" else "den"}:$n/$d",
                if (askNum) "در کسر $n/$d، عدد «صورت» کسر کدام است؟" else "در کسر $n/$d، عدد «مخرج» کسر کدام است؟",
                "$n/$d",
                ans.toString(),
                listOf(other.toString(), "${n + d}", "${ans + 1}", "0"),
                listOf("در نوشتار کسر صورت در بالا و مخرج در پایین خط کسری قرار می‌گیرد."),
                if (askNum) "عدد بالایی ($n) صورت و عدد پایینی ($d) مخرج است." else "عدد پایینی ($d) مخرج کسر است که تعداد کل بخش‌های مساوی را نشان می‌دهد.",
                "شناخت صورت و مخرج",
                r
            )
        },
        // 3. Fraction comparison to 1
        QuestionTemplate("frac_t3", "fractions", "proper_improper", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(3, 13)
            val kind = r.nextInt(3)
            val n = when (kind) {
                0 -> r.nextInt(1, d)
                1 -> d
                else -> r.nextInt(d + 1, d * 2 + 3)
            }
            val correct = when (kind) {
                0 -> "کوچک‌تر از ۱"
                1 -> "برابر ۱"
                else -> "بزرگ‌تر از ۱"
            }
            q(
                "frac_t3", LearningModuleId.FRACTIONS, "proper_improper", DifficultyLevel.EASY,
                "cmp1:$n/$d",
                "کسر $n/$d نسبت به عدد ۱ چه وضعیتی دارد؟",
                "$n/$d  ؟  1",
                correct,
                listOf("کوچک‌تر از ۱", "برابر ۱", "بزرگ‌تر از ۱", "منفی است"),
                listOf("صورت ($n) را با مخرج ($d) مقایسه می‌کنیم."),
                "اگر صورت کوچک‌تر از مخرج باشد کسر < 1، اگر برابر باشد = 1 و اگر بزرگ‌تر باشد > 1 است.",
                "مقایسه کسر با واحد",
                r
            )
        },
        // 4. Simplify fraction (small gcd)
        QuestionTemplate("frac_t4", "fractions", "simplify", DifficultyLevel.EASY) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 9)
            val k = r.nextInt(2, 7)
            val rn = n * k
            val rd = d * k
            val res = FractionMath.simplifyWithSteps(Rational.of(rn.toLong(), rd.toLong()))
            q(
                "frac_t4", LearningModuleId.FRACTIONS, "simplify", DifficultyLevel.EASY,
                "simp:$rn/$rd",
                "شکل ساده‌شدهٔ کسر زیر کدام است؟",
                "$rn/$rd",
                res.result.toDisplayString(),
                listOf("$d/$n", "${rn / 2}/${rd}", "${n + 1}/$d", "${n}/${d + 1}"),
                res.steps,
                "با تقسیم صورت و مخرج بر ب.م.م ($k)، کسر ساده ${res.result.toDisplayString()} به‌دست می‌آید.",
                "ساده‌کردن کسر",
                r
            )
        },
        // 5. Simplify larger fraction
        QuestionTemplate("frac_t5", "fractions", "simplify", DifficultyLevel.MEDIUM) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 11)
            val k = r.nextInt(6, 15)
            val rn = n * k
            val rd = d * k
            val res = FractionMath.simplifyWithSteps(Rational.of(rn.toLong(), rd.toLong()))
            q(
                "frac_t5", LearningModuleId.FRACTIONS, "simplify", DifficultyLevel.MEDIUM,
                "simp_big:$rn/$rd",
                "ساده‌ترین صورت کسر $rn/$rd کدام است؟",
                "$rn/$rd",
                res.result.toDisplayString(),
                listOf("$d/$n", "${n * 2}/${d * 2}", "${n + 1}/$d", "${rn / k}/${rd / k + 1}"),
                res.steps,
                "ب.م.م $rn و $rd برابر $k است؛ پس حاصل ساده برابر $n/$d است.",
                "ساده‌کردن کسر",
                r
            )
        },
        // 6. Equivalent fraction identification
        QuestionTemplate("frac_t6", "fractions", "equivalent", DifficultyLevel.EASY) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 8)
            val k = r.nextInt(2, 8)
            val ans = "${n * k}/${d * k}"
            q(
                "frac_t6", LearningModuleId.FRACTIONS, "equivalent", DifficultyLevel.EASY,
                "eq:$n/$d*$k",
                "کدام کسر با کسر $n/$d مساوی است؟",
                "$n/$d = ?",
                ans,
                listOf("${n + k}/${d + k}", "${n * k}/${d + k}", "${n + 1}/$d", "$d/$n"),
                listOf("صورت و مخرج را در $k ضرب می‌کنیم: (${n}×$k)/(${d}×$k) = $ans"),
                "ضرب یا تقسیم صورت و مخرج در یک عدد غیرصفر ($k) کسر هم‌ارز می‌سازد.",
                "کسرهای مساوی",
                r
            )
        },
        // 7. Missing numerator in equivalence
        QuestionTemplate("frac_t7", "fractions", "equivalent", DifficultyLevel.MEDIUM) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 9)
            val k = r.nextInt(3, 11)
            val ans = n * k
            q(
                "frac_t7", LearningModuleId.FRACTIONS, "equivalent", DifficultyLevel.MEDIUM,
                "eq_box:$n/$d=?/${d * k}",
                "در تساوی زیر، جای علامت سؤال چه عددی قرار می‌گیرد؟",
                "$n/$d = ?/${d * k}",
                ans.toString(),
                listOf("${n + k}", "${n * (k + 1)}", "${d * k - n}", "${ans + 1}"),
                listOf("مخرج $d در $k ضرب شده تا ${d * k} شود.", "پس صورت $n هم در $k ضرب می‌شود: $ans."),
                "برای حفظ تساوی کسرها، صورت نیز مانند مخرج $k برابر می‌شود.",
                "کسرهای مساوی",
                r
            )
        },
        // 8. Missing denominator in equivalence
        QuestionTemplate("frac_t8", "fractions", "equivalent", DifficultyLevel.MEDIUM) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 9)
            val k = r.nextInt(2, 10)
            val ans = d * k
            q(
                "frac_t8", LearningModuleId.FRACTIONS, "equivalent", DifficultyLevel.MEDIUM,
                "eq_den:$n/$d=${n * k}/?",
                "مخرج مجهول در تساوی زیر کدام است؟",
                "$n/$d = ${n * k}/?",
                ans.toString(),
                listOf("${d + k}", "${d * (k + 1)}", "${n * k}", "${ans - 2}"),
                listOf("صورت از $n به ${n * k} یعنی $k برابر شده است؛ پس مخرج هم $k برابر می‌شود: $d × $k = $ans."),
                "مخرج باید در همان عدد $k ضرب شود.",
                "کسرهای مساوی",
                r
            )
        },
        // 9. Compare fractions with same denominator
        QuestionTemplate("frac_t9", "fractions", "compare", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(5, 16)
            val n1 = r.nextInt(1, d - 1)
            val n2 = r.nextInt(n1 + 1, d)
            val bigger = Rational.of(n2.toLong(), d.toLong()).toDisplayString()
            val smaller = Rational.of(n1.toLong(), d.toLong()).toDisplayString()
            val swap = r.nextBoolean()
            val left = if (swap) "$n1/$d" else "$n2/$d"
            val right = if (swap) "$n2/$d" else "$n1/$d"
            q(
                "frac_t9", LearningModuleId.FRACTIONS, "compare", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("cmp_like", "$n1/$d", "$n2/$d"),
                "کدام کسر بزرگ‌تر است؟",
                "$left  ؟  $right",
                bigger,
                listOf(smaller, "مساوی‌اند", "${n1 + n2}/${d * 2}", "1/$d"),
                listOf("مخرج‌ها برابر $d هستند؛ کسری که صورت بزرگ‌تری دارد بزرگ‌تر است."),
                "در کسرهای هم‌مخرج، $n2/$d صورت بزرگ‌تری از $n1/$d دارد.",
                "مقایسه کسرها",
                r
            )
        },
        // 10. Compare fractions with different denominators
        QuestionTemplate("frac_t10", "fractions", "compare", DifficultyLevel.MEDIUM) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 9)
            var p2 = nonZeroCoprimePairs(r, 9)
            while (Rational.of(p2.first.toLong(), p2.second.toLong()) == Rational.of(n1.toLong(), d1.toLong()) || p2.second == d1) {
                p2 = nonZeroCoprimePairs(r, 9)
            }
            val (n2, d2) = p2
            val a = Rational.of(n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.COMPARE) as MathResult.Success).value
            val sym = calc.comparisonSymbol!!
            q(
                "frac_t10", LearningModuleId.FRACTIONS, "compare", DifficultyLevel.MEDIUM,
                "cmp_diff:${a.toDisplayString()}_vs_${b.toDisplayString()}",
                "علامت مناسب میان دو کسر زیر کدام است؟",
                "${a.toDisplayString()}  ؟  ${b.toDisplayString()}",
                sym,
                listOf("<", ">", "=", "نامشخص"),
                calc.steps,
                "پس از هم‌مخرج‌کردن دو کسر، رابطهٔ ${a.toDisplayString()} $sym ${b.toDisplayString()} برقرار است.",
                "مقایسه کسرها با مخرج متفاوت",
                r
            )
        },
        // 11. Add fractions with equal denominators
        QuestionTemplate("frac_t11", "fractions", "add", DifficultyLevel.EASY) { r ->
            val d = listOf(4, 5, 6, 7, 8, 9, 10, 12)[r.nextInt(8)]
            val n1 = r.nextInt(1, d)
            val n2 = r.nextInt(1, d)
            val a = Rational.of(n1.toLong(), d.toLong())
            val b = Rational.of(n2.toLong(), d.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.ADD) as MathResult.Success).value
            val ans = calc.result.toDisplayString()
            val wrongDenSum = "${n1 + n2}/${d * 2}"
            q(
                "frac_t11", LearningModuleId.FRACTIONS, "add", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("add_like", "$n1/$d", "$n2/$d"),
                "حاصل جمع دو کسر هم‌مخرج زیر (در صورت نیاز ساده‌شده) کدام است؟",
                "$n1/$d + $n2/$d",
                ans,
                listOf(wrongDenSum, "${n1 + n2 + 1}/$d", "${kotlin.math.abs(n1 - n2) + 1}/$d", "${n1 * n2}/$d"),
                calc.steps,
                "در جمع کسرهای هم‌مخرج فقط صورت‌ها جمع می‌شوند و مخرج $d ثابت می‌ماند.",
                "جمع کسرها",
                r
            )
        },
        // 12. Add fractions with related denominators (one multiple of other)
        QuestionTemplate("frac_t12", "fractions", "add", DifficultyLevel.EASY) { r ->
            val d1 = listOf(2, 3, 4, 5, 6)[r.nextInt(5)]
            val mul = r.nextInt(2, 5)
            val d2 = d1 * mul
            val n1 = r.nextInt(1, d1)
            val n2 = r.nextInt(1, d2)
            val a = Rational.of(n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.ADD) as MathResult.Success).value
            val ans = calc.result.toDisplayString()
            q(
                "frac_t12", LearningModuleId.FRACTIONS, "add", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("add_frac", a.toDisplayString(), b.toDisplayString()),
                "حاصل جمع کسرهای زیر (به‌صورت ساده) کدام است؟",
                "${a.toDisplayString()} + ${b.toDisplayString()}",
                ans,
                listOf("${n1 + n2}/${d1 + d2}", "${n1 + n2}/$d2", "${n1 * mul + n2}/$d1", "1"),
                calc.steps,
                "ابتدا مخرج $d1 را به $d2 تبدیل می‌کنیم، سپس صورت‌ها را جمع و ساده می‌کنیم.",
                "جمع کسرها",
                r
            )
        },
        // 13. Add fractions with coprime denominators
        QuestionTemplate("frac_t13", "fractions", "add", DifficultyLevel.MEDIUM) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 8)
            var p2 = nonZeroCoprimePairs(r, 8)
            while (p2.second == d1) p2 = nonZeroCoprimePairs(r, 8)
            val (n2, d2) = p2
            val a = Rational.of(n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.ADD) as MathResult.Success).value
            val ans = calc.result.toDisplayString()
            q(
                "frac_t13", LearningModuleId.FRACTIONS, "add", DifficultyLevel.MEDIUM,
                PracticeEngine.commutativeFingerprint("add_frac", a.toDisplayString(), b.toDisplayString()),
                "جمع دو کسر زیر را پس از هم‌مخرج‌کردن به‌دست آورید:",
                "${a.toDisplayString()} + ${b.toDisplayString()}",
                ans,
                listOf("${n1 + n2}/${d1 + d2}", "${n1 * d2}/${d1 * d2}", "${n1 + n2}/${d1 * d2}", "${(calc.result.numerator + BigInteger.ONE)}/${calc.result.denominator}"),
                calc.steps,
                "ک.م.م مخرج‌ها را یافته، هم‌مخرج و سپس جمع و ساده می‌کنیم.",
                "جمع کسرهای غیرهم‌مخرج",
                r
            )
        },
        // 14. Subtract fractions same denominator
        QuestionTemplate("frac_t14", "fractions", "subtract", DifficultyLevel.EASY) { r ->
            val d = listOf(4, 5, 6, 7, 8, 9, 10, 12)[r.nextInt(8)]
            val n1 = r.nextInt(2, d + 2)
            val n2 = r.nextInt(1, n1)
            val a = Rational.of(n1.toLong(), d.toLong())
            val b = Rational.of(n2.toLong(), d.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.SUBTRACT) as MathResult.Success).value
            q(
                "frac_t14", LearningModuleId.FRACTIONS, "subtract", DifficultyLevel.EASY,
                "sub_frac:${a.toDisplayString()}-${b.toDisplayString()}",
                "حاصل تفریق زیر کدام است؟",
                "$n1/$d - $n2/$d",
                calc.result.toDisplayString(),
                listOf("${n1 - n2}/${d + 1}", "${n1 + n2}/$d", "${n1 - n2 + 1}/$d", "0"),
                calc.steps,
                "در تفریق کسرهای هم‌مخرج، صورت‌ها از هم کم می‌شوند و در صورت امکان ساده می‌شود.",
                "تفریق کسرها",
                r
            )
        },
        // 15. Subtract unlike fractions
        QuestionTemplate("frac_t15", "fractions", "subtract", DifficultyLevel.MEDIUM) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 9)
            var p2 = nonZeroCoprimePairs(r, 9)
            while (p2.second == d1) p2 = nonZeroCoprimePairs(r, 9)
            val a0 = Rational.of(n1.toLong(), d1.toLong())
            val b0 = Rational.of(p2.first.toLong(), p2.second.toLong())
            val (a, b) = if (a0 >= b0) a0 to b0 else b0 to a0
            val calc = (FractionMath.calculate(a, b, FractionOp.SUBTRACT) as MathResult.Success).value
            q(
                "frac_t15", LearningModuleId.FRACTIONS, "subtract", DifficultyLevel.MEDIUM,
                "sub_frac:${a.toDisplayString()}-${b.toDisplayString()}",
                "حاصل تفریق زیر (به‌صورت ساده) کدام است؟",
                "${a.toDisplayString()} - ${b.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf(
                    Rational(calc.result.numerator + BigInteger.ONE, calc.result.denominator).toDisplayString(),
                    "${(a.numerator - b.numerator).abs()}/${a.denominator + b.denominator}",
                    (FractionMath.calculate(a, b, FractionOp.ADD) as MathResult.Success).value.result.toDisplayString(),
                    "1/${(a.denominator * b.denominator)}"
                ),
                calc.steps,
                "ابتدا مخرج مشترک می‌گیریم و پس از تفریق صورت‌ها، کسر را ساده می‌کنیم.",
                "تفریق کسرهای غیرهم‌مخرج",
                r
            )
        },
        // 16. Whole minus fraction
        QuestionTemplate("frac_t16", "fractions", "subtract", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 6)
            val (n, d) = nonZeroCoprimePairs(r, 10)
            val a = Rational.of(w.toLong(), 1L)
            val b = Rational.of(n.toLong(), d.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.SUBTRACT) as MathResult.Success).value
            q(
                "frac_t16", LearningModuleId.FRACTIONS, "subtract", DifficultyLevel.MEDIUM,
                "whole_sub:$w-${b.toDisplayString()}",
                "حاصل عبارت زیر کدام است؟",
                "$w - ${b.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf("${w - 1}/$d", "${w * d + n}/$d", "${w - n}/$d", "$w/$d"),
                calc.steps,
                "عدد صحیح $w را به‌شکل ${w * d}/$d می‌نویسیم و سپس ${b.toDisplayString()} را از آن کم می‌کنیم.",
                "تفریق کسر از عدد صحیح",
                r
            )
        },
        // 17. Multiply two proper fractions
        QuestionTemplate("frac_t17", "fractions", "multiply", DifficultyLevel.EASY) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 8)
            val (n2, d2) = nonZeroCoprimePairs(r, 8)
            val a = Rational.of(n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.MULTIPLY) as MathResult.Success).value
            q(
                "frac_t17", LearningModuleId.FRACTIONS, "multiply", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("mul_frac", a.toDisplayString(), b.toDisplayString()),
                "حاصل ضرب زیر (ساده‌شده) کدام است؟",
                "${a.toDisplayString()} × ${b.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf("${n1 * d2}/${d1 * n2}", "${n1 + n2}/${d1 + d2}", "${n1 * n2 + 1}/${d1 * d2}", "${d1 * d2}/${(n1 * n2).coerceAtLeast(1)}"),
                calc.steps,
                "صورت در صورت و مخرج در مخرج ضرب می‌شود و سپس کسر ساده می‌گردد.",
                "ضرب کسرها",
                r
            )
        },
        // 18. Fraction times whole number
        QuestionTemplate("frac_t18", "fractions", "multiply", DifficultyLevel.EASY) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 9)
            val k = r.nextInt(2, 13)
            val a = Rational.of(n.toLong(), d.toLong())
            val b = Rational.of(k.toLong(), 1L)
            val calc = (FractionMath.calculate(a, b, FractionOp.MULTIPLY) as MathResult.Success).value
            q(
                "frac_t18", LearningModuleId.FRACTIONS, "multiply", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("mul_whole", a.toDisplayString(), k.toString()),
                "حاصل $n/$d × $k کدام است؟",
                "$n/$d × $k",
                calc.result.toDisplayString(),
                listOf("$n/${d * k}", "${n * k}/${d * k}", "${n + k}/$d", "${(calc.result.numerator + BigInteger.ONE)}/${calc.result.denominator}"),
                calc.steps,
                "عدد $k در صورت ضرب می‌شود: ($n × $k)/$d و سپس ساده می‌شود.",
                "ضرب کسر در عدد صحیح",
                r
            )
        },
        // 19. Multiply three fractions / cross cancel
        QuestionTemplate("frac_t19", "fractions", "multiply", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 8)
            val b = r.nextInt(a + 1, 11)
            val c = b
            val d = r.nextInt(3, 12)
            val r1 = Rational.of(a.toLong(), b.toLong())
            val r2 = Rational.of(c.toLong(), d.toLong())
            val calc = (FractionMath.calculate(r1, r2, FractionOp.MULTIPLY) as MathResult.Success).value
            q(
                "frac_t19", LearningModuleId.FRACTIONS, "multiply", DifficultyLevel.HARD,
                PracticeEngine.commutativeFingerprint("mul_cancel", r1.toDisplayString(), r2.toDisplayString()),
                "با ساده‌کردن متقاطع، حاصل ضرب زیر کدام است؟",
                "${r1.toDisplayString()} × ${r2.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf("$d/$a", "${a + c}/${b + d}", "${a}/${b + 1}", "${c}/${d}"),
                calc.steps,
                "عوامل مشترک صورت و مخرج را پیش از ضرب خط می‌زنیم.",
                "ضرب و ساده‌سازی متقاطع",
                r
            )
        },
        // 20. Divide two fractions
        QuestionTemplate("frac_t20", "fractions", "divide", DifficultyLevel.MEDIUM) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 9)
            val (n2, d2) = nonZeroCoprimePairs(r, 9)
            val a = Rational.of(n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.DIVIDE) as MathResult.Success).value
            q(
                "frac_t20", LearningModuleId.FRACTIONS, "divide", DifficultyLevel.MEDIUM,
                "div_frac:${a.toDisplayString()}/${b.toDisplayString()}",
                "حاصل تقسیم کسرهای زیر کدام است؟",
                "${a.toDisplayString()} ÷ ${b.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf(
                    Rational.of((n1 * n2).toLong(), (d1 * d2).toLong()).toDisplayString(),
                    Rational.of((d1 * n2).toLong(), (n1 * d2).toLong()).toDisplayString(),
                    Rational.of((n1 * d2 + 1).toLong(), (d1 * n2).toLong()).toDisplayString(),
                    "1"
                ),
                calc.steps,
                "در تقسیم کسرها، کسر اول را در معکوس کسر دوم ضرب می‌کنیم.",
                "تقسیم کسرها",
                r
            )
        },
        // 21. Whole number divided by fraction
        QuestionTemplate("frac_t21", "fractions", "divide", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(2, 10)
            val (n, d) = nonZeroCoprimePairs(r, 8)
            val a = Rational.of(w.toLong(), 1L)
            val b = Rational.of(n.toLong(), d.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.DIVIDE) as MathResult.Success).value
            q(
                "frac_t21", LearningModuleId.FRACTIONS, "divide", DifficultyLevel.MEDIUM,
                "div_w:$w/${b.toDisplayString()}",
                "حاصل تقسیم عدد صحیح بر کسر زیر کدام است؟",
                "$w ÷ ${b.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf(
                    Rational.of((w * n).toLong(), d.toLong()).toDisplayString(),
                    Rational.of(n.toLong(), (w * d).toLong()).toDisplayString(),
                    "${w * d + 1}/$n",
                    "$d/$w"
                ),
                calc.steps,
                "عدد $w را در معکوس $n/$d (یعنی $d/$n) ضرب می‌کنیم.",
                "تقسیم عدد بر کسر",
                r
            )
        },
        // 22. Fraction divided by whole number
        QuestionTemplate("frac_t22", "fractions", "divide", DifficultyLevel.MEDIUM) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 8)
            val w = r.nextInt(2, 8)
            val a = Rational.of(n.toLong(), d.toLong())
            val b = Rational.of(w.toLong(), 1L)
            val calc = (FractionMath.calculate(a, b, FractionOp.DIVIDE) as MathResult.Success).value
            q(
                "frac_t22", LearningModuleId.FRACTIONS, "divide", DifficultyLevel.MEDIUM,
                "div_fw:${a.toDisplayString()}/$w",
                "حاصل تقسیم زیر کدام است؟",
                "${a.toDisplayString()} ÷ $w",
                calc.result.toDisplayString(),
                listOf(
                    Rational.of((n * w).toLong(), d.toLong()).toDisplayString(),
                    Rational.of((d * w).toLong(), n.toLong()).toDisplayString(),
                    "${n + 1}/${d * w}",
                    "$n/${d + w}"
                ),
                calc.steps,
                "معکوس عدد $w برابر 1/$w است؛ پس حاصل برابر $n/$d × 1/$w می‌شود.",
                "تقسیم کسر بر عدد صحیح",
                r
            )
        },
        // 23. Reciprocal (معکوس)
        QuestionTemplate("frac_t23", "fractions", "reciprocal", DifficultyLevel.EASY) { r ->
            val (n, d) = nonZeroCoprimePairs(r, 12)
            val ans = "$d/$n"
            q(
                "frac_t23", LearningModuleId.FRACTIONS, "reciprocal", DifficultyLevel.EASY,
                "recip:$n/$d",
                "معکوس کسر $n/$d کدام است؟",
                "($n/$d)⁻¹",
                ans,
                listOf("-$n/$d", "$n/$d", "${d + 1}/$n", "${n + d}/$n"),
                listOf("جای صورت و مخرج را عوض می‌کنیم تا حاصل‌ضربشان ۱ شود: $n/$d × $d/$n = 1."),
                "معکوس هر کسر غیرصفر با جابه‌جایی صورت و مخرج آن به‌دست می‌آید.",
                "شناخت معکوس کسر",
                r
            )
        },
        // 24. Mixed number to improper fraction
        QuestionTemplate("frac_t24", "fractions", "mixed", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 7)
            val (n, d) = nonZeroCoprimePairs(r, 9)
            val res = (FractionMath.fromMixed(BigInteger.valueOf(w.toLong()), BigInteger.valueOf(n.toLong()), BigInteger.valueOf(d.toLong())) as MathResult.Success).value
            val ans = res.toDisplayString()
            q(
                "frac_t24", LearningModuleId.FRACTIONS, "mixed", DifficultyLevel.MEDIUM,
                "mix2imp:${w}_$n/$d",
                "تبدیل عدد مخلوط زیر به کسر بزرگ‌تر از واحد کدام است؟",
                "$w + $n/$d",
                ans,
                listOf("${w * n + d}/$d", "${w + n}/$d", "${w * d + n + 1}/$d", "${w * d - n}/$d"),
                listOf("($w × $d + $n) / $d = ${w * d + n}/$d"),
                "بخش صحیح ($w) را در مخرج ($d) ضرب کرده و با صورت ($n) جمع می‌کنیم.",
                "تبدیل عدد مخلوط به کسر",
                r
            )
        },
        // 25. Improper fraction to mixed number
        QuestionTemplate("frac_t25", "fractions", "mixed", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 7)
            val (n, d) = nonZeroCoprimePairs(r, 9)
            val totalNum = w * d + n
            val mixed = FractionMath.toMixed(Rational.of(totalNum.toLong(), d.toLong()))
            val ans = mixed.toDisplayString()
            q(
                "frac_t25", LearningModuleId.FRACTIONS, "mixed", DifficultyLevel.MEDIUM,
                "imp2mix:$totalNum/$d",
                "نمایش عدد مخلوط کسر $totalNum/$d کدام است؟",
                "$totalNum/$d",
                ans,
                listOf("${w + 1} + $n/$d", "${w} + ${n + 1}/$d", "${(w - 1).coerceAtLeast(0)} + ${n + d}/$d", "$w + $d/${n.coerceAtLeast(1)}"),
                listOf("$totalNum ÷ $d = $w با باقیماندهٔ $n", "پس صورت مخلوط برابر $ans است."),
                "صورت را بر مخرج تقسیم می‌کنیم؛ خارج‌قسمت بخش صحیح و باقیمانده صورت کسر جدید است.",
                "تبدیل کسر به عدد مخلوط",
                r
            )
        },
        // 26. Negative fraction addition
        QuestionTemplate("frac_t26", "fractions", "negative", DifficultyLevel.HARD) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 8)
            val (n2, d2) = nonZeroCoprimePairs(r, 8)
            val a = Rational.of(-n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val calc = (FractionMath.calculate(a, b, FractionOp.ADD) as MathResult.Success).value
            q(
                "frac_t26", LearningModuleId.FRACTIONS, "negative", DifficultyLevel.HARD,
                PracticeEngine.commutativeFingerprint("neg_add", a.toDisplayString(), b.toDisplayString()),
                "حاصل جمع کسر منفی زیر کدام است؟",
                "${a.toDisplayString()} + ${b.toDisplayString()}",
                calc.result.toDisplayString(),
                listOf(
                    Rational(-calc.result.numerator, calc.result.denominator).toDisplayString(),
                    Rational(calc.result.numerator + BigInteger.ONE, calc.result.denominator).toDisplayString(),
                    Rational.of((n2 - n1).toLong(), (d1 + d2).toLong()).toDisplayString(),
                    "0"
                ),
                calc.steps,
                "پس از هم‌مخرج‌کردن، علامت منفی روی صورت اول اعمال و با صورت دوم جمع می‌شود.",
                "جمع کسرهای منفی",
                r
            )
        },
        // 27. Order of operations with fractions: a + b × c
        QuestionTemplate("frac_t27", "fractions", "order_ops", DifficultyLevel.HARD) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 5)
            val (n2, d2) = nonZeroCoprimePairs(r, 5)
            val (n3, d3) = nonZeroCoprimePairs(r, 5)
            val a = Rational.of(n1.toLong(), d1.toLong())
            val b = Rational.of(n2.toLong(), d2.toLong())
            val c = Rational.of(n3.toLong(), d3.toLong())
            val prod = (FractionMath.calculate(b, c, FractionOp.MULTIPLY) as MathResult.Success).value.result
            val sum = (FractionMath.calculate(a, prod, FractionOp.ADD) as MathResult.Success).value.result
            val wrongOrder = (FractionMath.calculate((FractionMath.calculate(a, b, FractionOp.ADD) as MathResult.Success).value.result, c, FractionOp.MULTIPLY) as MathResult.Success).value.result
            q(
                "frac_t27", LearningModuleId.FRACTIONS, "order_ops", DifficultyLevel.HARD,
                "ops_frac:${a.toDisplayString()}+${b.toDisplayString()}*${c.toDisplayString()}",
                "با رعایت ترتیب عملیات، حاصل عبارت زیر کدام است؟",
                "${a.toDisplayString()} + ${b.toDisplayString()} × ${c.toDisplayString()}",
                sum.toDisplayString(),
                listOf(
                    wrongOrder.toDisplayString(),
                    prod.toDisplayString(),
                    Rational(sum.numerator + BigInteger.ONE, sum.denominator).toDisplayString(),
                    "1"
                ),
                listOf(
                    "ابتدا ضرب را انجام می‌دهیم: ${b.toDisplayString()} × ${c.toDisplayString()} = ${prod.toDisplayString()}",
                    "سپس جمع می‌کنیم: ${a.toDisplayString()} + ${prod.toDisplayString()} = ${sum.toDisplayString()}"
                ),
                "در ترتیب عملیات ریاضی، ضرب مقدم بر جمع است.",
                "ترتیب عملیات روی کسرها",
                r
            )
        },
        // 28. Word problem: fraction of a whole quantity
        QuestionTemplate("frac_t28", "fractions", "word", DifficultyLevel.EASY) { r ->
            val d = listOf(3, 4, 5, 6, 8, 10)[r.nextInt(6)]
            val n = r.nextInt(1, d)
            val mult = r.nextInt(2, 12)
            val total = d * mult
            val ans = n * mult
            q(
                "frac_t28", LearningModuleId.FRACTIONS, "word", DifficultyLevel.EASY,
                "word_of:$n/$d*$total",
                "اگر از یک جعبه با $total مداد، $n/$d آن را برداریم، چند مداد برداشته‌ایم؟",
                "$n/$d × $total",
                ans.toString(),
                listOf("${total - ans}", "${mult}", "${ans + d}", "${n + mult}"),
                listOf("ابتدا یک سهم را می‌یابیم: $total ÷ $d = $mult", "سپس در $n ضرب می‌کنیم: $n × $mult = $ans"),
                "$n/$d از $total یعنی ($total ÷ $d) × $n = $ans.",
                "حل مسئله با کسر",
                r
            )
        },
        // 29. Word problem: remaining fraction of cake/ribbon
        QuestionTemplate("frac_t29", "fractions", "word", DifficultyLevel.MEDIUM) { r ->
            val (n1, d1) = nonZeroCoprimePairs(r, 6)
            var p2 = nonZeroCoprimePairs(r, 6)
            val r1 = Rational.of(n1.toLong(), d1.toLong())
            var r2 = Rational.of(p2.first.toLong(), p2.second.toLong())
            while (Rational(r1.numerator * r2.denominator + r2.numerator * r1.denominator, r1.denominator * r2.denominator) >= Rational.of(1, 1)) {
                p2 = nonZeroCoprimePairs(r, 8)
                r2 = Rational.of(p2.first.toLong(), p2.second.toLong())
            }
            val eaten = (FractionMath.calculate(r1, r2, FractionOp.ADD) as MathResult.Success).value.result
            val left = (FractionMath.calculate(Rational.of(1, 1), eaten, FractionOp.SUBTRACT) as MathResult.Success).value.result
            q(
                "frac_t29", LearningModuleId.FRACTIONS, "word", DifficultyLevel.MEDIUM,
                PracticeEngine.commutativeFingerprint("cake_left", r1.toDisplayString(), r2.toDisplayString()),
                "دانش‌آموزی ${r1.toDisplayString()} یک نوار کاغذی را رنگ کرد و سپس ${r2.toDisplayString()} آن را برید. چه کسری از نوار باقی مانده است؟",
                "1 - (${r1.toDisplayString()} + ${r2.toDisplayString()})",
                left.toDisplayString(),
                listOf(eaten.toDisplayString(), Rational(left.numerator + BigInteger.ONE, left.denominator).toDisplayString(), "1/${eaten.denominator}", "1/2"),
                listOf("مجموع مصرف‌شده: ${eaten.toDisplayString()}", "باقیمانده: 1 - ${eaten.toDisplayString()} = ${left.toDisplayString()}"),
                "مقدار کل برابر ۱ است؛ مجموع بخش‌های مصرف‌شده را از ۱ کم می‌کنیم.",
                "حل مسئله جمع و تفریق کسر",
                r
            )
        },
        // 30. Complex division & mixed review
        QuestionTemplate("frac_t30", "fractions", "divide", DifficultyLevel.HARD) { r ->
            val w1 = r.nextInt(1, 5)
            val (n1, d1) = nonZeroCoprimePairs(r, 5)
            val (n2, d2) = nonZeroCoprimePairs(r, 5)
            val imp = (FractionMath.fromMixed(BigInteger.valueOf(w1.toLong()), BigInteger.valueOf(n1.toLong()), BigInteger.valueOf(d1.toLong())) as MathResult.Success).value
            val div = Rational.of(n2.toLong(), d2.toLong())
            val res = (FractionMath.calculate(imp, div, FractionOp.DIVIDE) as MathResult.Success).value
            q(
                "frac_t30", LearningModuleId.FRACTIONS, "divide", DifficultyLevel.HARD,
                "mix_div:${w1}_$n1/$d1/${div.toDisplayString()}",
                "حاصل تقسیم عدد مخلوط بر کسر زیر کدام است؟",
                "($w1 + $n1/$d1) ÷ ${div.toDisplayString()}",
                res.result.toDisplayString(),
                listOf(
                    Rational(res.result.denominator, res.result.numerator.coerceAtLeast(BigInteger.ONE)).toDisplayString(),
                    (FractionMath.calculate(imp, div, FractionOp.MULTIPLY) as MathResult.Success).value.result.toDisplayString(),
                    Rational(res.result.numerator + BigInteger.ONE, res.result.denominator).toDisplayString(),
                    "$w1"
                ),
                listOf("ابتدا عدد مخلوط را به کسر تبدیل می‌کنیم: ${imp.toDisplayString()}") + res.steps,
                "ابتدا عدد مخلوط را به کسر متعارفی تبدیل کرده و سپس تقسیم کسرها را انجام می‌دهیم.",
                "تقسیم اعداد مخلوط",
                r
            )
        }
    )

    // =========================================================================
    // LEVEL 18: DECIMALS (30 templates)
    // =========================================================================
    val decimalsTemplates: List<QuestionTemplate> = listOf(
        // 1. Place value digit identification
        QuestionTemplate("dec_t1", "decimals", "place_value", DifficultyLevel.EASY) { r ->
            val intPart = r.nextInt(1, 50)
            val d1 = r.nextInt(1, 10)
            var d2 = r.nextInt(1, 10)
            while (d2 == d1) d2 = r.nextInt(1, 10)
            var d3 = r.nextInt(1, 10)
            while (d3 == d1 || d3 == d2) d3 = r.nextInt(1, 10)
            val numStr = "$intPart.$d1$d2$d3"
            val places = listOf("دهم" to d1, "صدم" to d2, "هزارم" to d3)
            val (label, digit) = places[r.nextInt(places.size)]
            q(
                "dec_t1", LearningModuleId.DECIMALS, "place_value", DifficultyLevel.EASY,
                "place_digit:$numStr:$label",
                "در عدد $numStr، رقم جایگاه «$label» کدام است؟",
                numStr,
                digit.toString(),
                listOf(d1.toString(), d2.toString(), d3.toString(), (intPart % 10).toString()),
                listOf("بعد از ممیز به‌ترتیب از چپ به راست: دهم ($d1)، صدم ($d2)، هزارم ($d3)."),
                "رقم $digit در جایگاه $label قرار دارد.",
                "شناخت ارزش مکانی اعشار",
                r,
                VisualSpec.DecimalPlaceSpec(numStr)
            )
        },
        // 2. Which place is a given digit
        QuestionTemplate("dec_t2", "decimals", "place_value", DifficultyLevel.EASY) { r ->
            val intPart = r.nextInt(2, 20)
            val d1 = r.nextInt(1, 9)
            var d2 = r.nextInt(1, 9)
            while (d2 == d1) d2 = r.nextInt(1, 9)
            var d3 = r.nextInt(1, 9)
            while (d3 == d1 || d3 == d2) d3 = r.nextInt(1, 9)
            val numStr = "$intPart.$d1$d2$d3"
            val idx = r.nextInt(3)
            val digit = listOf(d1, d2, d3)[idx]
            val correctPlace = listOf("دهم", "صدم", "هزارم")[idx]
            q(
                "dec_t2", LearningModuleId.DECIMALS, "place_value", DifficultyLevel.EASY,
                "which_place:$numStr:$digit",
                "در عدد $numStr، رقم $digit در چه جایگاهی است؟",
                numStr,
                correctPlace,
                listOf("دهم", "صدم", "هزارم", "دهگان"),
                listOf("نخستین رقم بعد از ممیز دهم، دومین صدم و سومین هزارم است."),
                "رقم $digit جایگاه «$correctPlace» را اشغال کرده است.",
                "ارزش مکانی ارقام اعشاری",
                r
            )
        },
        // 3. Trailing zero equivalence
        QuestionTemplate("dec_t3", "decimals", "trailing_zero", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 25)
            val b = r.nextInt(1, 10)
            val base = "$a.$b"
            val ans = "$a.${b}0"
            q(
                "dec_t3", LearningModuleId.DECIMALS, "trailing_zero", DifficultyLevel.EASY,
                "tz:$base",
                "کدام عدد با $base دقیقاً برابر است؟",
                "$base = ?",
                ans,
                listOf("$a.0$b", "${a}0.$b", "$a.${b}1", "${a + 1}.$b"),
                listOf("افزودن صفر در انتهای بخش اعشاری مقدار عدد را تغییر نمی‌دهد."),
                "صفرهای انتهایی سمت راست ممیز تغییری در ارزش عدد ایجاد نمی‌کنند.",
                "درک نقش صفر در اعشار",
                r
            )
        },
        // 4. Compare decimals (different lengths e.g. 0.8 vs 0.75)
        QuestionTemplate("dec_t4", "decimals", "compare", DifficultyLevel.EASY) { r ->
            val whole = r.nextInt(0, 12)
            val tenths = r.nextInt(2, 9)
            val smallerTenths = tenths - 1
            val hundredths = r.nextInt(1, 10)
            val bigStr = "$whole.$tenths"
            val smallStr = "$whole.$smallerTenths$hundredths"
            val orderFirst = r.nextBoolean()
            val expr = if (orderFirst) "$bigStr  ؟  $smallStr" else "$smallStr  ؟  $bigStr"
            q(
                "dec_t4", LearningModuleId.DECIMALS, "compare", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("dec_cmp", bigStr, smallStr),
                "کدام عدد بزرگ‌تر است؟",
                expr,
                bigStr,
                listOf(smallStr, "مساوی هستند", "$whole.0$tenths", "$whole.${tenths - 2}"),
                listOf("با افزودن صفر به انتهای $bigStr آن را به ${bigStr}0 تبدیل می‌کنیم تا هم‌طول شوند.", "مقایسه دهم‌ها: $tenths > $smallerTenths."),
                "$bigStr معادل ${bigStr}0 است که از $smallStr بزرگ‌تر است.",
                "مقایسه اعداد اعشاری",
                r
            )
        },
        // 5. Compare negative or close decimals
        QuestionTemplate("dec_t5", "decimals", "compare", DifficultyLevel.MEDIUM) { r ->
            val whole = r.nextInt(1, 15)
            val t = r.nextInt(0, 9)
            val h1 = r.nextInt(1, 9)
            val h2 = h1 - 1
            val aStr = "$whole.$t$h1"
            val bStr = "$whole.$t$h2${r.nextInt(5, 10)}"
            q(
                "dec_t5", LearningModuleId.DECIMALS, "compare", DifficultyLevel.MEDIUM,
                "cmp_close:$aStr>$bStr",
                "رابطهٔ درست میان دو عدد اعشاری زیر کدام است؟",
                "$aStr  ؟  $bStr",
                ">",
                listOf("<", "=", "قابل مقایسه نیستند"),
                listOf("بخش صحیح و رقم دهم برابرند؛ صدم اول ($h1) بزرگ‌تر از صدم دوم ($h2) است."),
                "${aStr}0 بزرگ‌تر از $bStr است.",
                "مقایسه دقیق جایگاه‌های اعشاری",
                r
            )
        },
        // 6. Add two decimals (tenths + hundredths)
        QuestionTemplate("dec_t6", "decimals", "add", DifficultyLevel.EASY) { r ->
            val a = BigDecimal("${r.nextInt(1, 20)}.${r.nextInt(1, 9)}")
            val b = BigDecimal("${r.nextInt(1, 15)}.${r.nextInt(10, 99)}")
            val res = (DecimalMath.calculate(a, b, DecimalOp.ADD) as MathResult.Success).value
            q(
                "dec_t6", LearningModuleId.DECIMALS, "add", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("dec_add", DecimalMath.formatClean(a), DecimalMath.formatClean(b)),
                "حاصل جمع دو عدد اعشاری زیر کدام است؟",
                "${a.toPlainString()} + ${b.toPlainString()}",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.1"))),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.9"))),
                    DecimalMath.formatClean(res.value.subtract(BigDecimal("0.1")).abs()),
                    DecimalMath.formatClean(res.value.add(BigDecimal.ONE))
                ),
                res.steps,
                "ممیزها را زیر هم قرار داده و جایگاه دهم و صدم را دقیق جمع می‌کنیم.",
                "جمع اعداد اعشاری",
                r
            )
        },
        // 7. Add three decimals / align thousandths
        QuestionTemplate("dec_t7", "decimals", "add", DifficultyLevel.MEDIUM) { r ->
            val a = BigDecimal("${r.nextInt(2, 30)}.${r.nextInt(10, 99)}")
            val b = BigDecimal("0.${r.nextInt(100, 999)}")
            val res = (DecimalMath.calculate(a, b, DecimalOp.ADD) as MathResult.Success).value
            q(
                "dec_t7", LearningModuleId.DECIMALS, "add", DifficultyLevel.MEDIUM,
                PracticeEngine.commutativeFingerprint("dec_add3", DecimalMath.formatClean(a), DecimalMath.formatClean(b)),
                "حاصل جمع دقیق زیر کدام است؟",
                "${DecimalMath.formatClean(a)} + ${DecimalMath.formatClean(b)}",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.01"))),
                    DecimalMath.formatClean(res.value.subtract(BigDecimal("0.01"))),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.1"))),
                    DecimalMath.formatClean(res.value.add(BigDecimal("1")))
                ),
                res.steps,
                "با افزودن صفر به انتهای ${DecimalMath.formatClean(a)} تا سه رقم اعشار، ممیزها هم‌تراز می‌شوند.",
                "جمع اعداد اعشاری",
                r
            )
        },
        // 8. Subtract decimal from whole number (borrowing trap!)
        QuestionTemplate("dec_t8", "decimals", "subtract", DifficultyLevel.MEDIUM) { r ->
            val whole = BigDecimal(r.nextInt(3, 18))
            val sub = BigDecimal("${r.nextInt(1, whole.toInt())}.${r.nextInt(12, 98)}")
            val res = (DecimalMath.calculate(whole, sub, DecimalOp.SUBTRACT) as MathResult.Success).value
            val naiveTrap = "${whole.toInt() - sub.toInt()}.${sub.toPlainString().substringAfter(".")}"
            q(
                "dec_t8", LearningModuleId.DECIMALS, "subtract", DifficultyLevel.MEDIUM,
                "dec_sub_w:${whole.toPlainString()}-${sub.toPlainString()}",
                "حاصل تفریق عدد اعشاری از عدد صحیح زیر کدام است؟",
                "${whole.toPlainString()} - ${sub.toPlainString()}",
                res.display,
                listOf(
                    naiveTrap,
                    DecimalMath.formatClean(res.value.add(BigDecimal("1"))),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.1"))),
                    DecimalMath.formatClean(res.value.subtract(BigDecimal("0.1")).abs())
                ),
                res.steps,
                "عدد ${whole.toPlainString()} را به‌صورت ${whole.toPlainString()}.00 می‌نویسیم و با قرض‌گرفتن تفریق می‌کنیم.",
                "تفریق از عدد صحیح",
                r
            )
        },
        // 9. Subtract two decimals
        QuestionTemplate("dec_t9", "decimals", "subtract", DifficultyLevel.EASY) { r ->
            val a = BigDecimal("${r.nextInt(5, 30)}.${r.nextInt(40, 99)}")
            val b = BigDecimal("${r.nextInt(1, 5)}.${r.nextInt(10, 39)}")
            val res = (DecimalMath.calculate(a, b, DecimalOp.SUBTRACT) as MathResult.Success).value
            q(
                "dec_t9", LearningModuleId.DECIMALS, "subtract", DifficultyLevel.EASY,
                "dec_sub:${DecimalMath.formatClean(a)}-${DecimalMath.formatClean(b)}",
                "حاصل تفریق زیر کدام است؟",
                "${DecimalMath.formatClean(a)} - ${DecimalMath.formatClean(b)}",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.1"))),
                    DecimalMath.formatClean(res.value.subtract(BigDecimal("0.1")).abs()),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.01"))),
                    DecimalMath.formatClean(a.add(b))
                ),
                res.steps,
                "ممیزها را زیر هم می‌گذاریم و جایگاه به جایگاه تفریق می‌کنیم.",
                "تفریق اعداد اعشاری",
                r
            )
        },
        // 10. Multiply decimal by 10/100/1000
        QuestionTemplate("dec_t10", "decimals", "multiply_pow10", DifficultyLevel.EASY) { r ->
            val base = BigDecimal("0.${r.nextInt(1, 9)}${r.nextInt(1, 9)}")
            val pow = listOf(10, 100, 1000)[r.nextInt(3)]
            val res = (DecimalMath.calculate(base, BigDecimal(pow), DecimalOp.MULTIPLY) as MathResult.Success).value
            q(
                "dec_t10", LearningModuleId.DECIMALS, "multiply_pow10", DifficultyLevel.EASY,
                "mul10:${base.toPlainString()}*$pow",
                "حاصل ضرب در توان ده زیر کدام است؟",
                "${base.toPlainString()} × $pow",
                res.display,
                listOf(
                    DecimalMath.formatClean(base.multiply(BigDecimal(pow * 10))),
                    DecimalMath.formatClean(base.multiply(BigDecimal(pow / 10))),
                    DecimalMath.formatClean(base.divide(BigDecimal(pow))),
                    "10"
                ),
                listOf("در ضرب در $pow، ممیز به اندازهٔ تعداد صفرهای $pow به سمت راست حرکت می‌کند."),
                "ضرب در ۱۰، ۱۰۰ یا ۱۰۰۰ ممیز را به راست منتقل می‌کند.",
                "ضرب اعشار در توان‌های ۱۰",
                r
            )
        },
        // 11. Multiply two decimals (decimal place counting)
        QuestionTemplate("dec_t11", "decimals", "multiply", DifficultyLevel.MEDIUM) { r ->
            val a = BigDecimal("${r.nextInt(1, 5)}.${r.nextInt(1, 9)}")
            val b = BigDecimal("0.${r.nextInt(2, 9)}")
            val res = (DecimalMath.calculate(a, b, DecimalOp.MULTIPLY) as MathResult.Success).value
            q(
                "dec_t11", LearningModuleId.DECIMALS, "multiply", DifficultyLevel.MEDIUM,
                PracticeEngine.commutativeFingerprint("dec_mul", DecimalMath.formatClean(a), DecimalMath.formatClean(b)),
                "حاصل ضرب دو عدد اعشاری زیر کدام است؟",
                "${a.toPlainString()} × ${b.toPlainString()}",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.movePointRight(1)),
                    DecimalMath.formatClean(res.value.movePointLeft(1)),
                    DecimalMath.formatClean(a.add(b)),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.1")))
                ),
                res.steps,
                "ابتدا بدون ممیز ضرب می‌کنیم و سپس به‌اندازهٔ مجموع ارقام اعشار از راست جدا می‌کنیم.",
                "ضرب اعداد اعشاری",
                r
            )
        },
        // 12. Multiply two hundredths decimals
        QuestionTemplate("dec_t12", "decimals", "multiply", DifficultyLevel.HARD) { r ->
            val a = BigDecimal("0.${r.nextInt(11, 45)}")
            val b = BigDecimal("0.${r.nextInt(2, 9)}")
            val res = (DecimalMath.calculate(a, b, DecimalOp.MULTIPLY) as MathResult.Success).value
            q(
                "dec_t12", LearningModuleId.DECIMALS, "multiply", DifficultyLevel.HARD,
                PracticeEngine.commutativeFingerprint("dec_mul_h", a.toPlainString(), b.toPlainString()),
                "با شمارش دقیق رقم‌های اعشار، حاصل ضرب زیر کدام است؟",
                "${a.toPlainString()} × ${b.toPlainString()}",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.movePointRight(1)),
                    DecimalMath.formatClean(res.value.movePointRight(2)),
                    DecimalMath.formatClean(res.value.movePointLeft(1)),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.01")))
                ),
                res.steps,
                "مجموع ارقام اعشار دو عدد ${a.scale() + b.scale()} رقم است.",
                "ضرب اعداد اعشاری کوچک",
                r
            )
        },
        // 13. Divide decimal by 10/100
        QuestionTemplate("dec_t13", "decimals", "divide_pow10", DifficultyLevel.EASY) { r ->
            val base = BigDecimal("${r.nextInt(1, 99)}.${r.nextInt(1, 9)}")
            val pow = listOf(10, 100)[r.nextInt(2)]
            val res = (DecimalMath.calculate(base, BigDecimal(pow), DecimalOp.DIVIDE) as MathResult.Success).value
            q(
                "dec_t13", LearningModuleId.DECIMALS, "divide_pow10", DifficultyLevel.EASY,
                "div10:${base.toPlainString()}/$pow",
                "حاصل تقسیم عدد اعشاری بر $pow کدام است؟",
                "${base.toPlainString()} ÷ $pow",
                res.display,
                listOf(
                    DecimalMath.formatClean(base.multiply(BigDecimal(pow))),
                    DecimalMath.formatClean(res.value.movePointRight(1)),
                    DecimalMath.formatClean(res.value.movePointLeft(1)),
                    "0.1"
                ),
                listOf("در تقسیم بر $pow، ممیز به تعداد صفرهای $pow به سمت چپ حرکت می‌کند."),
                "تقسیم بر ۱۰ یا ۱۰۰ ممیز را به چپ جابه‌جا می‌کند.",
                "تقسیم بر توان‌های ۱۰",
                r
            )
        },
        // 14. Exact division of decimal by decimal
        QuestionTemplate("dec_t14", "decimals", "divide", DifficultyLevel.MEDIUM) { r ->
            val quotient = BigDecimal("${r.nextInt(2, 18)}")
            val divisor = BigDecimal("0.${r.nextInt(2, 9)}")
            val dividend = quotient.multiply(divisor)
            val res = (DecimalMath.calculate(dividend, divisor, DecimalOp.DIVIDE) as MathResult.Success).value
            q(
                "dec_t14", LearningModuleId.DECIMALS, "divide", DifficultyLevel.MEDIUM,
                "dec_div:${DecimalMath.formatClean(dividend)}/${divisor.toPlainString()}",
                "حاصل تقسیم اعشاری زیر کدام است؟",
                "${DecimalMath.formatClean(dividend)} ÷ ${divisor.toPlainString()}",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.movePointLeft(1)),
                    DecimalMath.formatClean(res.value.movePointRight(1)),
                    DecimalMath.formatClean(res.value.add(BigDecimal.ONE)),
                    DecimalMath.formatClean(res.value.subtract(BigDecimal.ONE).coerceAtLeast(BigDecimal.ONE))
                ),
                res.steps,
                "مقسوم و مقسوم‌علیه را در ۱۰ ضرب می‌کنیم تا مقسوم‌علیه صحیح شود، سپس تقسیم می‌کنیم.",
                "تقسیم اعداد اعشاری",
                r
            )
        },
        // 15. Divide decimal by integer
        QuestionTemplate("dec_t15", "decimals", "divide", DifficultyLevel.MEDIUM) { r ->
            val divisor = r.nextInt(2, 9)
            val answer = BigDecimal("${r.nextInt(1, 9)}.${r.nextInt(1, 9)}")
            val dividend = answer.multiply(BigDecimal(divisor))
            val res = (DecimalMath.calculate(dividend, BigDecimal(divisor), DecimalOp.DIVIDE) as MathResult.Success).value
            q(
                "dec_t15", LearningModuleId.DECIMALS, "divide", DifficultyLevel.MEDIUM,
                "dec_div_int:${DecimalMath.formatClean(dividend)}/$divisor",
                "حاصل تقسیم زیر کدام است؟",
                "${DecimalMath.formatClean(dividend)} ÷ $divisor",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.movePointRight(1)),
                    DecimalMath.formatClean(res.value.movePointLeft(1)),
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.2"))),
                    "$divisor"
                ),
                res.steps,
                "مقسوم را بر $divisor تقسیم می‌کنیم و ممیز را سر جای خود قرار می‌دهیم.",
                "تقسیم اعشار بر عدد صحیح",
                r
            )
        },
        // 16. Terminating fraction to decimal
        QuestionTemplate("dec_t16", "decimals", "frac_to_dec", DifficultyLevel.MEDIUM) { r ->
            val pairs = listOf(1 to 2, 1 to 4, 3 to 4, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 1 to 8, 3 to 8, 5 to 8, 7 to 8, 3 to 20, 7 to 20, 9 to 25, 11 to 25, 7 to 50)
            val (n, d) = pairs[r.nextInt(pairs.size)]
            val conv = (DecimalMath.fractionToDecimal(BigInteger.valueOf(n.toLong()), BigInteger.valueOf(d.toLong())) as MathResult.Success).value
            q(
                "dec_t16", LearningModuleId.DECIMALS, "frac_to_dec", DifficultyLevel.MEDIUM,
                "f2d:$n/$d",
                "شکل اعشاری کسر $n/$d کدام است؟",
                "$n/$d",
                conv.display,
                listOf("0.$n$d", DecimalMath.formatClean(conv.decimal.add(BigDecimal("0.1"))), DecimalMath.formatClean(conv.decimal.movePointLeft(1)), "${n}.$d"),
                conv.steps,
                "با رساندن مخرج به ۱۰، ۱۰۰ یا ۱۰۰۰ یا تقسیم صورت بر مخرج، عدد اعشاری ${conv.display} به‌دست می‌آید.",
                "تبدیل کسر به اعشار",
                r
            )
        },
        // 17. Decimal to simplified fraction
        QuestionTemplate("dec_t17", "decimals", "dec_to_frac", DifficultyLevel.MEDIUM) { r ->
            val choices = listOf(5, 10, 15, 20, 25, 35, 40, 45, 55, 60, 65, 75, 80, 85, 95)
            val hundredths = choices[r.nextInt(choices.size)]
            val simp = Rational.of(hundredths.toLong(), 100L).simplified()
            val decStr = DecimalMath.formatClean(BigDecimal(hundredths).divide(BigDecimal("100")))
            q(
                "dec_t17", LearningModuleId.DECIMALS, "dec_to_frac", DifficultyLevel.MEDIUM,
                "d2f:$decStr",
                "کسر ساده‌شدهٔ معادل عدد اعشاری $decStr کدام است؟",
                decStr,
                simp.toDisplayString(),
                listOf(
                    "${hundredths}/10",
                    Rational(simp.numerator + BigInteger.ONE, simp.denominator + BigInteger.ONE).simplified().toDisplayString(),
                    "${simp.denominator}/${simp.numerator}",
                    "1/10"
                ),
                listOf("ابتدا عدد را با مخرج مناسب می‌نویسیم ($hundredths/100) و سپس ساده می‌کنیم: ${simp.toDisplayString()}."),
                "عدد $decStr برابر $hundredths/100 است که پس از ساده‌کردن ${simp.toDisplayString()} می‌شود.",
                "تبدیل اعشار به کسر ساده",
                r
            )
        },
        // 18. Round to nearest whole (یکان)
        QuestionTemplate("dec_t18", "decimals", "rounding", DifficultyLevel.EASY) { r ->
            val w = r.nextInt(2, 40)
            val t = r.nextInt(1, 10)
            val h = r.nextInt(1, 10)
            val value = BigDecimal("$w.$t$h")
            val rounded = DecimalMath.roundTo(value, 0)
            q(
                "dec_t18", LearningModuleId.DECIMALS, "rounding", DifficultyLevel.EASY,
                "round0:${value.toPlainString()}",
                "گردشدهٔ عدد ${value.toPlainString()} تا جایگاه «یکان» (نزدیک‌ترین عدد صحیح) کدام است؟",
                "${value.toPlainString()} ≈ ?",
                rounded.display,
                listOf("$w", "${w + 1}", "${w + 2}", "$w.$t").filter { it != rounded.display } + "${w - 1}",
                rounded.steps,
                "چون رقم دهم برابر $t است، حاصل گردشده تا یکان ${rounded.display} می‌شود.",
                "گرد کردن اعداد اعشاری",
                r
            )
        },
        // 19. Round to tenths (دهم)
        QuestionTemplate("dec_t19", "decimals", "rounding", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 25)
            val t = r.nextInt(0, 9)
            val h = r.nextInt(1, 10)
            val th = r.nextInt(1, 10)
            val value = BigDecimal("$w.$t$h$th")
            val rounded = DecimalMath.roundTo(value, 1)
            q(
                "dec_t19", LearningModuleId.DECIMALS, "rounding", DifficultyLevel.MEDIUM,
                "round1:${value.toPlainString()}",
                "حاصل گرد کردن ${value.toPlainString()} تا رقم «دهم» کدام است؟",
                "${value.toPlainString()} ≈ ?",
                rounded.display,
                listOf("$w.$t", "$w.${t + 1}", "$w.$t$h", "${w + 1}.0"),
                rounded.steps,
                "به رقم جایگاه صدم ($h) نگاه می‌کنیم: اگر ۵ یا بیشتر باشد یک واحد به دهم اضافه می‌شود.",
                "تقریب تا رقم دهم",
                r
            )
        },
        // 20. Round to hundredths (صدم)
        QuestionTemplate("dec_t20", "decimals", "rounding", DifficultyLevel.HARD) { r ->
            val w = r.nextInt(1, 20)
            val t = r.nextInt(1, 9)
            val h = r.nextInt(0, 9)
            val th = r.nextInt(1, 10)
            val value = BigDecimal("$w.$t$h$th")
            val rounded = DecimalMath.roundTo(value, 2)
            q(
                "dec_t20", LearningModuleId.DECIMALS, "rounding", DifficultyLevel.HARD,
                "round2:${value.toPlainString()}",
                "حاصل گرد کردن ${value.toPlainString()} تا رقم «صدم» کدام است؟",
                "${value.toPlainString()} ≈ ?",
                rounded.display,
                listOf("$w.$t$h", "$w.$t${h + 1}", "$w.$t", "${w + 1}.$t$h"),
                rounded.steps,
                "رقم هزارم برابر $th است؛ بنابراین نتیجهٔ تقریب تا صدم ${rounded.display} است.",
                "تقریب تا رقم صدم",
                r
            )
        },
        // 21..30 additional decimal concepts (number line, sorting, expanded decimals, shopping word problems, error traps)
        QuestionTemplate("dec_t21", "decimals", "number_line", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(0, 6)
            val step = r.nextInt(1, 10)
            val valD = "$start.$step"
            q(
                "dec_t21", LearningModuleId.DECIMALS, "number_line", DifficultyLevel.EASY,
                "nl:$valD",
                "نقطهٔ علامت‌گذاری‌شده روی محور اعداد چه عددی را نشان می‌دهد؟",
                null,
                valD,
                listOf("${start + 1}.$step", "$start.0$step", "${start}.$((step % 9) + 1)", "${start + 1}"),
                listOf("بین $start و ${start + 1} به ۱۰ قسمت تقسیم شده و نقطه روی علامت $step قرار دارد."),
                "هر فاصلهٔ کوچک معادل 0.1 است؛ پس $step خانه بعد از $start برابر $valD می‌شود.",
                "نمایش اعشار روی محور",
                r,
                VisualSpec.DecimalNumberLineSpec(value = valD.toDouble(), start = start, end = start + 2)
            )
        },
        QuestionTemplate("dec_t22", "decimals", "word", DifficultyLevel.EASY) { r ->
            val a = BigDecimal("${r.nextInt(10, 45)}.${r.nextInt(1, 9)}5")
            val b = BigDecimal("${r.nextInt(5, 25)}.${r.nextInt(1, 9)}5")
            val sum = (DecimalMath.calculate(a, b, DecimalOp.ADD) as MathResult.Success).value
            q(
                "dec_t22", LearningModuleId.DECIMALS, "word", DifficultyLevel.EASY,
                PracticeEngine.commutativeFingerprint("w_buy", DecimalMath.formatClean(a), DecimalMath.formatClean(b)),
                "خریدار یک دفتر ${DecimalMath.formatClean(a)} هزار تومانی و یک خودکار ${DecimalMath.formatClean(b)} هزار تومانی خرید. جمع قیمت چقدر است؟",
                "${DecimalMath.formatClean(a)} + ${DecimalMath.formatClean(b)}",
                sum.display,
                listOf(
                    DecimalMath.formatClean(sum.value.add(BigDecimal("0.1"))),
                    DecimalMath.formatClean(sum.value.subtract(BigDecimal("0.1"))),
                    DecimalMath.formatClean(sum.value.add(BigDecimal.ONE)),
                    DecimalMath.formatClean(a.subtract(b).abs())
                ),
                sum.steps,
                "جمع قیمت دو کالا با هم‌ترازکردن ممیزها برابر ${sum.display} هزار تومان است.",
                "کاربرد جمع اعشار در زندگی",
                r
            )
        },
        QuestionTemplate("dec_t23", "decimals", "expanded_dec", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 9)
            val t = r.nextInt(1, 9)
            val h = r.nextInt(1, 9)
            val ans = "$w.$t$h"
            q(
                "dec_t23", LearningModuleId.DECIMALS, "expanded_dec", DifficultyLevel.MEDIUM,
                "exp_dec:$w.$t$h",
                "حاصل عبارت گستردهٔ زیر به‌صورت یک عدد اعشاری کدام است؟",
                "$w + $t/10 + $h/100",
                ans,
                listOf("$w.${h}$t", "$w.0$t$h", "${w + t}.$h", "$t.$w$h"),
                listOf("$t/10 = 0.$t و $h/100 = 0.0$h", "جمع: $w + 0.$t + 0.0$h = $ans"),
                "جایگاه دهم $t و جایگاه صدم $h است.",
                "رابطه گسترده‌نویسی و اعشار",
                r
            )
        },
        QuestionTemplate("dec_t24", "decimals", "sort", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 10)
            val x = BigDecimal("$w.${r.nextInt(1, 4)}9")
            val y = BigDecimal("$w.${r.nextInt(5, 8)}")
            val z = BigDecimal("$w.${r.nextInt(8, 10)}1")
            val smallest = DecimalMath.formatClean(x)
            val sy = DecimalMath.formatClean(y)
            val sz = DecimalMath.formatClean(z)
            q(
                "dec_t24", LearningModuleId.DECIMALS, "sort", DifficultyLevel.MEDIUM,
                "small:$smallest:$sy:$sz",
                "کوچک‌ترین عدد در مجموعهٔ {$sy , $sz , $smallest} کدام است؟",
                "$sy  ,  $sz  ,  $smallest",
                smallest,
                listOf(sy, sz, "همه مساوی‌اند"),
                listOf("با دو رقمی کردن اعشار: ${sy}0 , $sz , $smallest -> کوچک‌ترین $smallest است."),
                "مقایسه رقم دهم نشان می‌دهد $smallest کوچک‌ترین است.",
                "مرتب‌سازی اعداد اعشاری",
                r
            )
        },
        QuestionTemplate("dec_t25", "decimals", "word", DifficultyLevel.MEDIUM) { r ->
            val unitPrice = BigDecimal("${r.nextInt(2, 9)}.${r.nextInt(1, 9)}")
            val qty = r.nextInt(3, 9)
            val total = (DecimalMath.calculate(unitPrice, BigDecimal(qty), DecimalOp.MULTIPLY) as MathResult.Success).value
            q(
                "dec_t25", LearningModuleId.DECIMALS, "word", DifficultyLevel.MEDIUM,
                "ribbon:${unitPrice.toPlainString()}*$qty",
                "طول هر قطعه روبان ${unitPrice.toPlainString()} متر است. طول $qty قطعه مساوی از آن چند متر می‌شود؟",
                "${unitPrice.toPlainString()} × $qty",
                total.display,
                listOf(
                    DecimalMath.formatClean(total.value.movePointLeft(1)),
                    DecimalMath.formatClean(total.value.add(BigDecimal.ONE)),
                    DecimalMath.formatClean(unitPrice.add(BigDecimal(qty))),
                    DecimalMath.formatClean(total.value.subtract(BigDecimal("0.5")).coerceAtLeast(BigDecimal.ONE))
                ),
                total.steps,
                "طول کل برابر حاصل‌ضرب ${unitPrice.toPlainString()} × $qty = ${total.display} متر است.",
                "مسئله ضرب اعشاری",
                r
            )
        },
        QuestionTemplate("dec_t26", "decimals", "word", DifficultyLevel.HARD) { r ->
            val each = BigDecimal("${r.nextInt(1, 7)}.${r.nextInt(1, 9)}")
            val count = r.nextInt(2, 7)
            val total = each.multiply(BigDecimal(count))
            val res = (DecimalMath.calculate(total, BigDecimal(count), DecimalOp.DIVIDE) as MathResult.Success).value
            q(
                "dec_t26", LearningModuleId.DECIMALS, "word", DifficultyLevel.HARD,
                "split:${DecimalMath.formatClean(total)}/$count",
                "یک طناب به طول ${DecimalMath.formatClean(total)} متر را به $count قسمت کاملاً مساوی بریدیم. طول هر قسمت چند متر است؟",
                "${DecimalMath.formatClean(total)} ÷ $count",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.add(BigDecimal("0.2"))),
                    DecimalMath.formatClean(res.value.movePointRight(1)),
                    DecimalMath.formatClean(res.value.movePointLeft(1)),
                    "$count"
                ),
                res.steps,
                "طول هر تکه از تقسیم ${DecimalMath.formatClean(total)} بر $count به‌دست می‌آید.",
                "مسئله تقسیم اعشاری",
                r
            )
        },
        QuestionTemplate("dec_t27", "decimals", "complement_1", DifficultyLevel.EASY) { r ->
            val hundredths = r.nextInt(11, 89)
            val a = BigDecimal(hundredths).divide(BigDecimal("100"))
            val comp = BigDecimal.ONE.subtract(a)
            q(
                "dec_t27", LearningModuleId.DECIMALS, "complement_1", DifficultyLevel.EASY,
                "comp1:${DecimalMath.formatClean(a)}",
                "به عدد ${DecimalMath.formatClean(a)} چه عددی اضافه کنیم تا دقیقاً برابر ۱ شود؟",
                "${DecimalMath.formatClean(a)} + ? = 1",
                DecimalMath.formatClean(comp),
                listOf(
                    DecimalMath.formatClean(comp.add(BigDecimal("0.1"))),
                    DecimalMath.formatClean(comp.subtract(BigDecimal("0.1")).abs()),
                    DecimalMath.formatClean(a),
                    "1.0"
                ),
                listOf("1.00 - ${a.toPlainString()} = ${comp.toPlainString()}"),
                "مکمل تا ۱ از تفریق 1 - ${DecimalMath.formatClean(a)} به‌دست می‌آید.",
                "تکمیل اعشار تا واحد",
                r
            )
        },
        QuestionTemplate("dec_t28", "decimals", "between", DifficultyLevel.HARD) { r ->
            val w = r.nextInt(1, 10)
            val t = r.nextInt(1, 8)
            val low = "$w.$t"
            val high = "$w.${t + 1}"
            val mid = "$w.${t}5"
            q(
                "dec_t28", LearningModuleId.DECIMALS, "between", DifficultyLevel.HARD,
                "btw:$low-$high",
                "کدام عدد بین $low و $high قرار دارد؟",
                "$low < ? < $high",
                mid,
                listOf("$w.${t + 2}", "${w + 1}.$t", "$w.0$t", "${(w - 1).coerceAtLeast(0)}.${t}5"),
                listOf("$low همان ${low}0 و $high همان ${high}0 است؛ پس $mid دقیقاً بین آن‌هاست."),
                "بین ${low}0 و ${high}0، عدد $mid قرار می‌گیرد.",
                "تراکم اعداد اعشاری",
                r
            )
        },
        QuestionTemplate("dec_t29", "decimals", "mixed_ops", DifficultyLevel.HARD) { r ->
            val a = BigDecimal("${r.nextInt(1, 6)}.${r.nextInt(2, 8)}")
            val b = BigDecimal("${r.nextInt(1, 5)}.${r.nextInt(2, 8)}")
            val k = r.nextInt(2, 5)
            val res = a.add(b.multiply(BigDecimal(k)))
            val trap = a.add(b).multiply(BigDecimal(k))
            q(
                "dec_t29", LearningModuleId.DECIMALS, "mixed_ops", DifficultyLevel.HARD,
                "dec_ops:${DecimalMath.formatClean(a)}+${DecimalMath.formatClean(b)}*$k",
                "با رعایت تقدم عمل ضرب بر جمع، حاصل عبارت زیر کدام است؟",
                "${DecimalMath.formatClean(a)} + ${DecimalMath.formatClean(b)} × $k",
                DecimalMath.formatClean(res),
                listOf(
                    DecimalMath.formatClean(trap),
                    DecimalMath.formatClean(res.add(BigDecimal("0.5"))),
                    DecimalMath.formatClean(b.multiply(BigDecimal(k))),
                    DecimalMath.formatClean(res.movePointLeft(1))
                ),
                listOf(
                    "ابتدا ضرب: ${DecimalMath.formatClean(b)} × $k = ${DecimalMath.formatClean(b.multiply(BigDecimal(k)))}",
                    "سپس جمع با ${DecimalMath.formatClean(a)} = ${DecimalMath.formatClean(res)}"
                ),
                "ابتدا ضرب انجام می‌شود و سپس با عدد اول جمع می‌گردد.",
                "ترتیب عملیات اعشاری",
                r
            )
        },
        QuestionTemplate("dec_t30", "decimals", "error_trap", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(2, 9) * 10
            val d = r.nextInt(1, 9)
            q(
                "dec_t30", LearningModuleId.DECIMALS, "error_trap", DifficultyLevel.HARD,
                "trap:$x.$d",
                "در کدام جفت، حذف صفر انتهایی مقدار عدد را تغییر می‌دهد؟",
                null,
                "$x و ${x / 10}",
                listOf("$d.50 و $d.5", "0.${d}00 و 0.$d", "${x / 10}.20 و ${x / 10}.2", "3.00 و 3"),
                listOf("در اعداد صحیح، صفر سمت راست جایگاه ارقام را عوض می‌کند (مثلاً $x ≠ ${x / 10})."),
                "حذف صفر انتهای بخش اعشاری مجاز است، اما در اعداد صحیح ارزش مکانی را به هم می‌ریزد.",
                "تشخیص خطای رایج اعشار",
                r
            )
        }
    )
}
