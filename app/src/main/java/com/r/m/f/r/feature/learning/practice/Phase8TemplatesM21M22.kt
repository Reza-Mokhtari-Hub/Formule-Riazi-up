package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.Phase8AlgebraAndNumbersMath
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import java.math.BigInteger
import kotlin.random.Random

object Phase8TemplatesM21M22 {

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
    // LEVEL_21: POWERS_ROOTS — 30 parametric templates
    // =========================================================================
    val powersRootsTemplates: List<QuestionTemplate> = buildList {
        val m = "powers_roots"

        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        // 1-4: Compute powers (squares, cubes, general, zero/one rules)
        addT("pr_01", "compute", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 16)
            val ans = (b * b).toLong()
            q("pr_01", m, "compute", DifficultyLevel.EASY, "sq:$b", "مربع عدد $b چند است؟", "$b² = ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-b.toLong(), b.toLong(), 2L, -2L, 1L, -1L, 4L), r),
                listOf("$b × $b = $ans"), "مربع هر عدد یعنی توان دوم آن: $b² = $ans.")
        }
        addT("pr_02", "compute", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 9)
            val ans = (b * b * b).toLong()
            q("pr_02", m, "compute", DifficultyLevel.EASY, "cube:$b", "مکعب عدد $b برابر چند است؟", "$b³ = ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-(b * b).toLong(), (b * b).toLong(), 3L, -3L, 6L, -6L, 2L), r),
                listOf("$b × $b × $b = $ans"), "مکعب عدد $b یعنی سه بار ضرب $b در خودش که برابر $ans است.")
        }
        addT("pr_03", "compute", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 6)
            val e = r.nextInt(3, 6)
            val ans = BigInteger.valueOf(b.toLong()).pow(e).toLong()
            q("pr_03", m, "compute", DifficultyLevel.MEDIUM, "pow:$b^$e", "حاصل عبارت توان‌دار زیر کدام است؟",
                "$b${NumberTheoryEngine.toSuperscript(e)} = ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-b.toLong(), b.toLong(), ans / b - ans, (b * e).toLong() - ans, 2L, -2L), r),
                listOf("عدد $b را $e بار در خودش ضرب می‌کنیم: $ans"),
                "$b${NumberTheoryEngine.toSuperscript(e)} = $ans.")
        }
        addT("pr_04", "zero_one", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 99)
            q("pr_04", m, "zero_one", DifficultyLevel.EASY, "pow0:$b", "حاصل این توان صفر کدام است؟", "$b⁰ = ?",
                ChoiceBuilder.buildChoices("1", listOf("0", "$b", "-1", "${b + 1}"), r),
                listOf("هر عدد غیرصفر به توان صفر برابر 1 است."), "$b⁰ = 1.")
        }
        addT("pr_05", "zero_one", DifficultyLevel.EASY) { r ->
            val e = r.nextInt(5, 80)
            q("pr_05", m, "zero_one", DifficultyLevel.EASY, "one_pow:$e", "حاصل 1 به توان $e چند است؟",
                "1${NumberTheoryEngine.toSuperscript(e)} = ?",
                ChoiceBuilder.buildChoices("1", listOf("$e", "0", "${e + 1}", "2"), r),
                listOf("ضرب عدد 1 به هر تعداد بار برابر 1 است."), "1 به هر توانی برابر 1 می‌شود.")
        }
        addT("pr_06", "zero_one", DifficultyLevel.EASY) { r ->
            val e = r.nextInt(2, 40)
            q("pr_06", m, "zero_one", DifficultyLevel.EASY, "zero_pow:$e", "حاصل 0 به توان $e کدام است؟",
                "0${NumberTheoryEngine.toSuperscript(e)} = ?",
                ChoiceBuilder.buildChoices("0", listOf("1", "$e", "-1"), r),
                listOf("صفر به هر توان مثبت برابر صفر است."), "0 به هر توان طبیعی برابر 0 است.")
        }
        addT("pr_07", "base_exp", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 19)
            val e = r.nextInt(2, 9)
            val target = if (b == e) e + 1 else e
            q("pr_07", m, "base_exp", DifficultyLevel.EASY, "base:$b^$target", "در عدد توان‌دار زیر، «پایه» کدام عدد است؟",
                "$b${NumberTheoryEngine.toSuperscript(target)}",
                ChoiceBuilder.buildChoices("$b", listOf("$target", "${b * target}", "${b + target}", "1"), r),
                listOf("عدد پایینی پایه است: $b"), "در $b${NumberTheoryEngine.toSuperscript(target)} عدد $b پایه و $target نما است.")
        }
        addT("pr_08", "base_exp", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(3, 18)
            val e = r.nextInt(2, 9).let { if (it == b) it + 1 else it }
            q("pr_08", m, "base_exp", DifficultyLevel.EASY, "exp:$b^$e", "در عدد توان‌دار زیر، «نما» کدام عدد است؟",
                "$b${NumberTheoryEngine.toSuperscript(e)}",
                ChoiceBuilder.buildChoices("$e", listOf("$b", "${b * e}", "${b - 1}", "2"), r),
                listOf("عدد کوچک بالایی نما است: $e"), "در $b${NumberTheoryEngine.toSuperscript(e)}، نما برابر $e است.")
        }
        addT("pr_09", "base_exp", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 12)
            val e = r.nextInt(3, 7)
            val repeated = List(e) { "$b" }.joinToString(" × ")
            q("pr_09", m, "base_exp", DifficultyLevel.EASY, "rep:$b^$e", "شکل توان‌دار حاصل‌ضرب زیر کدام است؟", repeated,
                ChoiceBuilder.buildChoices("$b${NumberTheoryEngine.toSuperscript(e)}",
                    listOf("$e${NumberTheoryEngine.toSuperscript(b)}", "$b${NumberTheoryEngine.toSuperscript(e - 1)}",
                        "$b${NumberTheoryEngine.toSuperscript(e + 1)}", "${b * e}"), r),
                listOf("عدد $b دقیقاً $e بار تکرار شده است."), "تعداد تکرار پایه برابر نمای عدد توان‌دار است.")
        }
        addT("pr_10", "missing_exp", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 6)
            val e = r.nextInt(2, 6)
            val v = BigInteger.valueOf(b.toLong()).pow(e).toLong()
            q("pr_10", m, "missing_exp", DifficultyLevel.MEDIUM, "miss_e:$b^$e", "جای خالی (نما) را پیدا کنید:",
                "$b□ = $v",
                ChoiceBuilder.buildNumericChoices(e.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("توان‌های متوالی $b را بررسی می‌کنیم تا به $v برسیم: $e."),
                "چون $b${NumberTheoryEngine.toSuperscript(e)} = $v، عدد مجهول برابر $e است.")
        }
        addT("pr_11", "missing_base", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 12)
            val e = if (b <= 6) r.nextInt(2, 4) else 2
            val v = BigInteger.valueOf(b.toLong()).pow(e).toLong()
            q("pr_11", m, "missing_base", DifficultyLevel.MEDIUM, "miss_b:$b^$e", "کدام پایهٔ مثبت در تساوی زیر صدق می‌کند؟",
                "□${NumberTheoryEngine.toSuperscript(e)} = $v",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("عددی را پیدا می‌کنیم که به توان $e برابر $v شود: $b."),
                "زیرا $b${NumberTheoryEngine.toSuperscript(e)} = $v.")
        }
        addT("pr_12", "law_mul", DifficultyLevel.EASY) { r ->
            val b = r.nextInt(2, 10)
            val m1 = r.nextInt(2, 7)
            val m2 = r.nextInt(2, 7)
            val sum = m1 + m2
            val ans = "$b${NumberTheoryEngine.toSuperscript(sum)}"
            q("pr_12", m, "law_mul", DifficultyLevel.EASY, "mul:$b:${minOf(m1, m2)}:${maxOf(m1, m2)}",
                "حاصل ضرب توان‌های هم‌پایه کدام است؟",
                "$b${NumberTheoryEngine.toSuperscript(m1)} × $b${NumberTheoryEngine.toSuperscript(m2)}",
                ChoiceBuilder.buildChoices(ans, listOf("$b${NumberTheoryEngine.toSuperscript(m1 * m2)}",
                    "${b * b}${NumberTheoryEngine.toSuperscript(sum)}", "$b${NumberTheoryEngine.toSuperscript(sum + 1)}",
                    "$b${NumberTheoryEngine.toSuperscript(kotlin.math.abs(m1 - m2) + 1)}"), r),
                listOf("پایه ثابت ($b) و نماها جمع می‌شوند: $m1 + $m2 = $sum."),
                "در ضرب هم‌پایه، نماها با هم جمع می‌شوند: $ans.")
        }
        addT("pr_13", "law_mul", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 9)
            val m1 = r.nextInt(2, 6)
            val m2 = r.nextInt(2, 6)
            val ans = m1 + m2
            q("pr_13", m, "law_mul", DifficultyLevel.MEDIUM, "mul_miss:$b:$m1:$m2",
                "نمای مجهول در تساوی زیر چند است؟",
                "$b${NumberTheoryEngine.toSuperscript(m1)} × $b${NumberTheoryEngine.toSuperscript(m2)} = $b□",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((m1 * m2 - ans).toLong(), 1L, -1L, 2L, -2L), r),
                listOf("در ضرب هم‌پایه نماها جمع می‌شوند: $m1 + $m2 = $ans."),
                "بنابراین نمای مجهول $ans است.")
        }
        addT("pr_14", "law_div", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 10)
            val m2 = r.nextInt(1, 5)
            val m1 = m2 + r.nextInt(2, 7)
            val diff = m1 - m2
            val ans = "$b${NumberTheoryEngine.toSuperscript(diff)}"
            q("pr_14", m, "law_div", DifficultyLevel.MEDIUM, "div:$b:$m1:$m2",
                "حاصل تقسیم توان‌های هم‌پایه را به‌صورت توان‌دار بیابید:",
                "$b${NumberTheoryEngine.toSuperscript(m1)} ÷ $b${NumberTheoryEngine.toSuperscript(m2)}",
                ChoiceBuilder.buildChoices(ans, listOf("$b${NumberTheoryEngine.toSuperscript(m1 + m2)}",
                    "$b${NumberTheoryEngine.toSuperscript(diff + 1)}", "1${NumberTheoryEngine.toSuperscript(diff)}",
                    "$b${NumberTheoryEngine.toSuperscript(maxOf(1, diff - 1))}"), r),
                listOf("پایه ثابت ($b) و نماها کم می‌شوند: $m1 − $m2 = $diff."),
                "در تقسیم هم‌پایه، نمای مخرج از نمای صورت کم می‌شود: $ans.")
        }
        addT("pr_15", "law_div", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 10)
            val m1 = r.nextInt(3, 9)
            q("pr_15", m, "law_div", DifficultyLevel.MEDIUM, "div_eq:$b:$m1",
                "حاصل تقسیم زیر چند است؟",
                "$b${NumberTheoryEngine.toSuperscript(m1)} ÷ $b${NumberTheoryEngine.toSuperscript(m1)}",
                ChoiceBuilder.buildChoices("1", listOf("0", "$b", "$b${NumberTheoryEngine.toSuperscript(m1)}"), r),
                listOf("تقسیم هر عدد غیرصفر بر خودش برابر 1 است (و نمای آن 0 می‌شود: $b⁰ = 1)."),
                "$b${NumberTheoryEngine.toSuperscript(m1 - m1)} = $b⁰ = 1.")
        }
        addT("pr_16", "law_pow", DifficultyLevel.MEDIUM) { r ->
            val b = r.nextInt(2, 9)
            val m1 = r.nextInt(2, 6)
            val m2 = r.nextInt(2, 5)
            val prod = m1 * m2
            val ans = "$b${NumberTheoryEngine.toSuperscript(prod)}"
            q("pr_16", m, "law_pow", DifficultyLevel.MEDIUM, "pp:$b:$m1:$m2",
                "حاصل توانِ یک توان را به‌صورت عدد توان‌دار بنویسید:",
                "($b${NumberTheoryEngine.toSuperscript(m1)})${NumberTheoryEngine.toSuperscript(m2)}",
                ChoiceBuilder.buildChoices(ans, listOf("$b${NumberTheoryEngine.toSuperscript(m1 + m2)}",
                    "$b${NumberTheoryEngine.toSuperscript(prod + 1)}", "$b${NumberTheoryEngine.toSuperscript(prod - 1)}",
                    "${b * m2}${NumberTheoryEngine.toSuperscript(m1)}"), r),
                listOf("نماها در هم ضرب می‌شوند: $m1 × $m2 = $prod."),
                "بنابراین پاسخ $ans است.")
        }
        addT("pr_17", "law_combo", DifficultyLevel.HARD) { r ->
            val b = r.nextInt(2, 6)
            val a = r.nextInt(2, 5)
            val c = r.nextInt(2, 5)
            val d = r.nextInt(1, a + c - 1)
            val resExp = a + c - d
            val ans = "$b${NumberTheoryEngine.toSuperscript(resExp)}"
            q("pr_17", m, "law_combo", DifficultyLevel.HARD, "combo:$b:$a:$c:$d",
                "عبارت زیر را به صورت یک عدد توان‌دار ساده کنید:",
                "($b${NumberTheoryEngine.toSuperscript(a)} × $b${NumberTheoryEngine.toSuperscript(c)}) ÷ $b${NumberTheoryEngine.toSuperscript(d)}",
                ChoiceBuilder.buildChoices(ans, listOf("$b${NumberTheoryEngine.toSuperscript(resExp + 1)}",
                    "$b${NumberTheoryEngine.toSuperscript(maxOf(1, resExp - 1))}",
                    "$b${NumberTheoryEngine.toSuperscript(a + c + d)}", "$b${NumberTheoryEngine.toSuperscript(a * c)}"), r),
                listOf("جمع نماها در صورت: $a + $c = ${a + c}.", "کم کردن نمای مخرج: ${a + c} − $d = $resExp."),
                "پاسخ برابر $ans است.")
        }
        addT("pr_18", "law_combo", DifficultyLevel.HARD) { r ->
            val b = r.nextInt(2, 5)
            val a = r.nextInt(2, 4)
            val c = r.nextInt(2, 3)
            val d = r.nextInt(1, 3)
            val resExp = a * c + d
            val ans = "$b${NumberTheoryEngine.toSuperscript(resExp)}"
            q("pr_18", m, "law_combo", DifficultyLevel.HARD, "combo2:$b:$a:$c:$d",
                "ساده‌شدهٔ عبارت زیر کدام است؟",
                "($b${NumberTheoryEngine.toSuperscript(a)})${NumberTheoryEngine.toSuperscript(c)} × $b${NumberTheoryEngine.toSuperscript(d)}",
                ChoiceBuilder.buildChoices(ans, listOf("$b${NumberTheoryEngine.toSuperscript(a + c + d)}",
                    "$b${NumberTheoryEngine.toSuperscript(resExp + 1)}", "$b${NumberTheoryEngine.toSuperscript(a * c * d)}",
                    "$b${NumberTheoryEngine.toSuperscript(a * c)}"), r),
                listOf("توان یک توان: $a × $c = ${a * c}.", "ضرب هم‌پایه: ${a * c} + $d = $resExp."),
                "پاسخ $ans است.")
        }
        addT("pr_19", "same_exp", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(2, 6).let { if (it == a) it + 1 else it }
            val e = r.nextInt(2, 7)
            val ans = "${a * b}${NumberTheoryEngine.toSuperscript(e)}"
            q("pr_19", m, "same_exp", DifficultyLevel.HARD, "sexp:${minOf(a, b)}:${maxOf(a, b)}:$e",
                "در ضرب دو عدد توان‌دار هم‌نما، حاصل کدام است؟",
                "$a${NumberTheoryEngine.toSuperscript(e)} × $b${NumberTheoryEngine.toSuperscript(e)}",
                ChoiceBuilder.buildChoices(ans, listOf("${a * b}${NumberTheoryEngine.toSuperscript(e * 2)}",
                    "${a + b}${NumberTheoryEngine.toSuperscript(e)}", "${a * b}${NumberTheoryEngine.toSuperscript(e + 1)}",
                    "${a * b}"), r),
                listOf("در ضرب هم‌نما، پایه‌ها ضرب می‌شوند و نما ثابت می‌ماند: ($a×$b)${NumberTheoryEngine.toSuperscript(e)} = $ans."),
                "($a × $b)${NumberTheoryEngine.toSuperscript(e)} = $ans.")
        }
        addT("pr_20", "sqrt_exact", DifficultyLevel.EASY) { r ->
            val root = r.nextInt(2, 20)
            val rad = root * root
            q("pr_20", m, "sqrt_exact", DifficultyLevel.EASY, "sqrt:$rad", "ریشه دوم (جذر) عدد زیر کدام است؟", "√$rad = ?",
                ChoiceBuilder.buildNumericChoices(root.toLong(), listOf(-1L, 1L, 2L, -2L, 3L, 4L), r),
                listOf("چون $root × $root = $rad است، √$rad = $root."),
                "ریشه دوم $rad برابر $root است.",
                VisualSpec.SquareRootBracketSpec(rad.toLong(), root.toLong(), root.toLong()))
        }
        addT("pr_21", "perfect_sq", DifficultyLevel.EASY) { r ->
            val root = r.nextInt(3, 15)
            val sq = root * root
            val d1 = sq + 2
            val d2 = sq - 2
            val d3 = sq + 3
            q("pr_21", m, "perfect_sq", DifficultyLevel.EASY, "psq_pick:$root", "کدام یک از اعداد زیر «مربع کامل» است؟", null,
                ChoiceBuilder.buildChoices("$sq", listOf("$d1", "$d2", "$d3"), r),
                listOf("$sq = $root × $root است؛ بقیه جذر صحیح ندارند."),
                "عدد $sq چون حاصل $root² است مربع کامل می‌باشد.")
        }
        addT("pr_22", "perfect_sq", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(10, 120)
            val est = Phase8AlgebraAndNumbersMath.estimateSquareRoot(n.toLong())
            val ans = if (est.isPerfectSquare) "بله، مربع کامل است" else "خیر، مربع کامل نیست"
            q("pr_22", m, "perfect_sq", DifficultyLevel.MEDIUM, "is_psq:$n", "آیا عدد $n یک مربع کامل است؟", "√$n",
                ChoiceBuilder.buildChoices(ans,
                    listOf(if (est.isPerfectSquare) "خیر، مربع کامل نیست" else "بله، مربع کامل است",
                        "عدد اول است", "قابل تعیین نیست"), r),
                listOf(if (est.isPerfectSquare) "${est.lowerRoot}² = $n" else "${est.lowerSquare} < $n < ${est.upperSquare}"),
                if (est.isPerfectSquare) "بله، زیرا ${est.lowerRoot} × ${est.lowerRoot} = $n."
                else "خیر، زیرا $n بین دو مربع کامل ${est.lowerSquare} و ${est.upperSquare} قرار دارد.")
        }
        addT("pr_23", "sqrt_estimate", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(3, 14)
            val rad = k * k + r.nextInt(1, 2 * k)
            val ans = "بین $k و ${k + 1}"
            q("pr_23", m, "sqrt_estimate", DifficultyLevel.MEDIUM, "est:$rad",
                "ریشه دوم عدد $rad بین کدام دو عدد صحیح متوالی است؟", "√$rad",
                ChoiceBuilder.buildChoices(ans, listOf("بین ${k - 1} و $k", "بین ${k + 1} و ${k + 2}", "بین ${k + 2} و ${k + 3}"), r),
                listOf("${k * k} < $rad < ${(k + 1) * (k + 1)}", "پس $k < √$rad < ${k + 1}."),
                "چون $rad بین ${k * k} و ${(k + 1) * (k + 1)} است، جذر آن بین $k و ${k + 1} قرار دارد.",
                VisualSpec.SquareRootBracketSpec(rad.toLong(), k.toLong(), (k + 1).toLong()))
        }
        addT("pr_24", "sqrt_estimate", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(3, 14)
            val offset = if (r.nextBoolean()) r.nextInt(1, k) else r.nextInt(k + 1, 2 * k)
            val rad = k * k + offset
            val est = Phase8AlgebraAndNumbersMath.estimateSquareRoot(rad.toLong())
            val closer = est.closerRoot
            q("pr_24", m, "sqrt_estimate", DifficultyLevel.HARD, "est_close:$rad",
                "√$rad به کدام عدد صحیح نزدیک‌تر است؟", "√$rad ≈ ?",
                ChoiceBuilder.buildNumericChoices(closer, listOf(-2L, -1L, 1L, 2L, 3L), r),
                listOf("فاصله تا ${est.lowerSquare} برابر ${rad - est.lowerSquare} و تا ${est.upperSquare} برابر ${est.upperSquare - rad} است."),
                "بنابراین √$rad به عدد $closer نزدیک‌تر است.",
                VisualSpec.SquareRootBracketSpec(rad.toLong(), est.lowerRoot, est.upperRoot))
        }
        addT("pr_25", "compare", DifficultyLevel.MEDIUM) { r ->
            val b1 = r.nextInt(2, 6)
            val e1 = r.nextInt(2, 5)
            val b2 = r.nextInt(2, 6)
            val e2 = r.nextInt(2, 5)
            val v1 = BigInteger.valueOf(b1.toLong()).pow(e1)
            val v2 = BigInteger.valueOf(b2.toLong()).pow(e2)
            val op = when {
                v1 > v2 -> ">"
                v1 < v2 -> "<"
                else -> "="
            }
            val expr = "$b1${NumberTheoryEngine.toSuperscript(e1)}  ؟  $b2${NumberTheoryEngine.toSuperscript(e2)}"
            q("pr_25", m, "compare", DifficultyLevel.MEDIUM, "cmp:$b1^$e1:$b2^$e2",
                "علامت مناسب بین دو عدد توان‌دار کدام است؟", expr,
                ChoiceBuilder.buildChoices(op, listOf(">", "<", "=", "نامعین"), r),
                listOf("$b1${NumberTheoryEngine.toSuperscript(e1)} = $v1 و $b2${NumberTheoryEngine.toSuperscript(e2)} = $v2"),
                "با مقایسهٔ $v1 و $v2 علامت درست «$op» است.")
        }
        addT("pr_26", "compare", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(3, 12)
            val rad = k * k + r.nextInt(1, 2 * k)
            val cmp = k + (if (r.nextBoolean()) 0 else 1)
            val op = if (cmp == k) ">" else "<"
            q("pr_26", m, "compare", DifficultyLevel.HARD, "cmp_rt:$rad:$cmp",
                "کدام علامت بین √$rad و $cmp درست است؟", "√$rad  ؟  $cmp",
                ChoiceBuilder.buildChoices(op, listOf(">", "<", "=", "نامعین"), r),
                listOf("مربع $cmp برابر ${cmp * cmp} است.", "مقایسهٔ $rad با ${cmp * cmp} نتیجه را نشان می‌دهد."),
                "چون $rad ${if (op == ">") "بزرگ‌تر" else "کوچک‌تر"} از ${cmp * cmp} است، پاسخ «$op» است.")
        }
        addT("pr_27", "word", DifficultyLevel.MEDIUM) { r ->
            val side = r.nextInt(4, 16)
            val area = side * side
            q("pr_27", m, "word", DifficultyLevel.MEDIUM, "sq_side:$area",
                "مساحت یک باغچهٔ مربعی $area متر مربع است. ضلع آن چند متر است؟", "√$area = ?",
                ChoiceBuilder.buildNumericChoices(side.toLong(), listOf(-2L, -1L, 1L, 2L, 3L), r) { "$it متر" },
                listOf("ضلع مربع برابر ریشه دوم مساحت است: √$area = $side."),
                "هر ضلع باغچه $side متر است.")
        }
        addT("pr_28", "word", DifficultyLevel.HARD) { r ->
            val edge = r.nextInt(2, 8)
            val vol = edge * edge * edge
            q("pr_28", m, "word", DifficultyLevel.HARD, "cube_vol:$edge",
                "حجم مکعبی با یال $edge سانتی‌متر چند سانتی‌متر مکعب است؟", "$edge³ = ?",
                ChoiceBuilder.buildNumericChoices(vol.toLong(), listOf(-edge.toLong(), edge.toLong(), 4L, -4L, 6L), r),
                listOf("حجم مکعب = یال³ = $edge × $edge × $edge = $vol."),
                "حجم مکعب برابر $vol سانتی‌متر مکعب است.")
        }
        addT("pr_29", "compute", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            val ans = (a * a + b * b).toLong()
            q("pr_29", m, "compute", DifficultyLevel.MEDIUM, PracticeEngine.commutativeFingerprint("sum_sq", "$a", "$b"),
                "حاصل جمع دو مربع زیر چند است؟", "$a² + $b² = ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-2L, 2L, 4L, -4L, (a + b).toLong() * (a + b) - ans), r),
                listOf("$a² = ${a * a} و $b² = ${b * b}.", "${a * a} + ${b * b} = $ans."),
                "ابتدا هر توان محاسبه می‌شود و سپس جمع انجام می‌گیرد: $ans.")
        }
        addT("pr_30", "sqrt_exact", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 10)
            val b = r.nextInt(2, 10)
            val ans = (a + b).toLong()
            q("pr_30", m, "sqrt_exact", DifficultyLevel.HARD, PracticeEngine.commutativeFingerprint("sum_rt", "$a", "$b"),
                "حاصل جمع دو ریشه دوم زیر چند است؟", "√${a * a} + √${b * b} = ?",
                ChoiceBuilder.buildNumericChoices(ans, listOf(-1L, 1L, 2L, -2L, 3L), r),
                listOf("√${a * a} = $a و √${b * b} = $b.", "$a + $b = $ans."),
                "ابتدا جذرها محاسبه و سپس جمع می‌شوند: $ans.")
        }
    }

    // =========================================================================
    // LEVEL_22: INTEGERS_RATIONALS — 30 parametric templates
    // =========================================================================
    val integersRationalsTemplates: List<QuestionTemplate> = buildList {
        val m = "integers_rationals"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }
        fun fmt(n: Int) = if (n > 0) "+$n" else "$n"

        addT("ir_01", "opposite", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(1, 30) * if (r.nextBoolean()) -1 else 1
            val opp = -n
            q("ir_01", m, "opposite", DifficultyLevel.EASY, "opp:$n", "قرینهٔ عدد $n کدام است؟", "−($n) = ?",
                ChoiceBuilder.buildChoices("$opp", listOf("$n", "${opp + 1}", "${opp - 1}", "0"), r),
                listOf("قرینهٔ یک عدد، عدد هم‌فاصله از صفر در سمت مقابل محور است."),
                "قرینهٔ $n برابر $opp است.", VisualSpec.IntegerNumberLineSpec(n.coerceIn(-10, 10), true))
        }
        addT("ir_02", "opposite", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(2, 25)
            q("ir_02", m, "opposite", DifficultyLevel.EASY, "dopp:$n", "قرینهٔ قرینهٔ عدد $n کدام است؟", "−(−$n) = ?",
                ChoiceBuilder.buildChoices("$n", listOf("${-n}", "0", "${n * 2}", "${n - 1}"), r),
                listOf("قرینه کردن دوباره، عدد را به جای اول برمی‌گرداند."), "−(−$n) = +$n.")
        }
        addT("ir_03", "opposite", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(1, 20)
            q("ir_03", m, "opposite", DifficultyLevel.EASY, "sum_opp:$n", "حاصل جمع $n با قرینه‌اش چند است؟", "$n + (−$n) = ?",
                ChoiceBuilder.buildChoices("0", listOf("$n", "${-n}", "${2 * n}"), r),
                listOf("جمع هر عدد با قرینه‌اش همیشه صفر است."), "$n + (−$n) = 0.")
        }
        addT("ir_04", "sign", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(2, 15)
            val b = -r.nextInt(2, 15)
            q("ir_04", m, "sign", DifficultyLevel.EASY, "sgn_mul_nn:$a:$b", "علامت حاصل‌ضرب زیر چیست؟", "($a) × ($b)",
                ChoiceBuilder.buildChoices("مثبت (+)", listOf("منفی (−)", "صفر (0)", "نامشخص"), r),
                listOf("دو عدد منفی هم‌علامت هستند."), "حاصل‌ضرب دو عدد هم‌علامت همیشه مثبت است.")
        }
        addT("ir_05", "sign", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 15)
            val b = -r.nextInt(2, 15)
            q("ir_05", m, "sign", DifficultyLevel.EASY, "sgn_mul_pn:$a:$b", "علامت حاصل‌ضرب زیر چیست؟", "(+$a) × ($b)",
                ChoiceBuilder.buildChoices("منفی (−)", listOf("مثبت (+)", "صفر (0)", "نامشخص"), r),
                listOf("یک عدد مثبت و یک عدد منفی ناهمعلامت هستند."), "حاصل‌ضرب دو عدد ناهمعلامت همیشه منفی است.")
        }
        addT("ir_06", "sign", DifficultyLevel.EASY) { r ->
            val qn = r.nextInt(2, 12)
            val d = r.nextInt(2, 12)
            q("ir_06", m, "sign", DifficultyLevel.EASY, "sgn_div:${-qn * d}:${-d}", "علامت حاصل تقسیم زیر چیست؟",
                "(${-qn * d}) ÷ (${-d})",
                ChoiceBuilder.buildChoices("مثبت (+)", listOf("منفی (−)", "صفر (0)", "تعریف‌نشده"), r),
                listOf("مقسوم و مقسوم‌علیه هر دو منفی (هم‌علامت) هستند."), "تقسیم دو عدد هم‌علامت مثبت می‌شود.")
        }
        addT("ir_07", "compare", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(1, 20)
            val b = -r.nextInt(1, 20).let { if (it == -a) it + 1 else it }
            val op = if (a > b) ">" else "<"
            q("ir_07", m, "compare", DifficultyLevel.EASY, "cmp_nn:$a:$b", "کدام علامت بین دو عدد منفی درست است؟",
                "$a  ؟  $b", ChoiceBuilder.buildChoices(op, listOf(">", "<", "=", "نامعین"), r),
                listOf("روی محور، عددی که به صفر نزدیک‌تر است بزرگ‌تر است."), "بنابراین $a $op $b.")
        }
        addT("ir_08", "compare", DifficultyLevel.EASY) { r ->
            val n = -r.nextInt(1, 30)
            q("ir_08", m, "compare", DifficultyLevel.EASY, "cmp_z:$n", "کدام مقایسه بین $n و صفر درست است؟", "$n  ؟  0",
                ChoiceBuilder.buildChoices("<", listOf(">", "=", "نامعین"), r),
                listOf("تمام اعداد منفی در سمت چپ صفر قرار دارند."), "پس $n < 0.")
        }
        addT("ir_09", "order", DifficultyLevel.MEDIUM) { r ->
            val vals = listOf(-r.nextInt(5, 12), -r.nextInt(1, 4), 0, r.nextInt(1, 9))
            val sorted = vals.sorted().joinToString(" < ")
            val w1 = vals.sortedDescending().joinToString(" < ")
            val w2 = listOf(vals[1], vals[0], vals[2], vals[3]).joinToString(" < ")
            val w3 = listOf(vals[2], vals[1], vals[0], vals[3]).joinToString(" < ")
            q("ir_09", m, "order", DifficultyLevel.MEDIUM, "ord:${vals.sorted()}",
                "کدام گزینه ترتیب صحیح از کوچک به بزرگ است؟", vals.shuffled(r).joinToString(" , "),
                ChoiceBuilder.buildChoices(sorted, listOf(w1, w2, w3), r),
                listOf("منفی‌ها از همه کوچک‌ترند، سپس صفر و بعد اعداد مثبت."), "ترتیب درست: $sorted.")
        }
        addT("ir_10", "add", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(2, 18)
            val b = -r.nextInt(2, 18)
            val ans = a + b
            q("ir_10", m, "add", DifficultyLevel.EASY, PracticeEngine.commutativeFingerprint("add", "$a", "$b"),
                "حاصل جمع دو عدد منفی کدام است؟", "($a) + ($b) = ?",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, 1L, -1L, -ans.toLong() * 2, 4L), r),
                listOf("هم‌علامت‌اند: اندازه‌ها جمع می‌شوند و علامت مشترک (−) می‌ماند."), "($a) + ($b) = $ans.")
        }
        addT("ir_11", "add", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(2, 20)
            val b = r.nextInt(2, 20)
            val ans = a + b
            q("ir_11", m, "add", DifficultyLevel.EASY, PracticeEngine.commutativeFingerprint("add", "$a", "$b"),
                "حاصل جمع زیر چند است؟", "($a) + (${fmt(b)}) = ?",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, 1L, -1L, 4L, -4L), r),
                listOf("ناهمعلامت‌اند: تفاضل اندازه‌ها با علامت عدد بزرگ‌تر گرفته می‌شود."), "پاسخ برابر $ans است.")
        }
        addT("ir_12", "sub", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(-15, 15)
            val b = -r.nextInt(2, 15)
            val ans = a - b
            q("ir_12", m, "sub", DifficultyLevel.MEDIUM, "sub:$a:$b",
                "حاصل تفریق زیر کدام است؟", "($a) − ($b) = ?",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, (a + b - ans).toLong(), 1L, -1L), r),
                listOf("تفریق به جمع با قرینه تبدیل می‌شود: ($a) + (${-b}) = $ans."), "($a) − ($b) = $ans.")
        }
        addT("ir_13", "sub", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(2, 15)
            val b = r.nextInt(2, 15)
            val ans = a - b
            q("ir_13", m, "sub", DifficultyLevel.MEDIUM, "sub2:$a:$b",
                "حاصل عبارت زیر را محاسبه کنید:", "($a) − ($b) = ?",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(2L, -2L, (a + b - ans).toLong(), -1L, 1L), r),
                listOf("($a) + (−$b) = $ans."), "هر دو منفی می‌شوند و اندازه‌ها جمع می‌شوند: $ans.")
        }
        addT("ir_14", "mul", DifficultyLevel.EASY) { r ->
            val a = -r.nextInt(2, 12)
            val b = r.nextInt(2, 12)
            val ans = a * b
            q("ir_14", m, "mul", DifficultyLevel.EASY, PracticeEngine.commutativeFingerprint("mul", "$a", "$b"),
                "حاصل‌ضرب زیر کدام است؟", "($a) × ($b) = ?",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((-2 * ans).toLong(), a.toLong(), b.toLong(), -2L, 2L), r),
                listOf("ناهمعلامت ← علامت منفی. اندازه: ${-a} × $b = ${-ans}."), "پاسخ برابر $ans است.")
        }
        addT("ir_15", "mul", DifficultyLevel.MEDIUM) { r ->
            val a = -r.nextInt(2, 11)
            val b = -r.nextInt(2, 11)
            val ans = a * b
            q("ir_15", m, "mul", DifficultyLevel.MEDIUM, PracticeEngine.commutativeFingerprint("mul", "$a", "$b"),
                "حاصل‌ضرب دو عدد منفی کدام است؟", "($a) × ($b) = ?",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((-2 * ans).toLong(), 2L, -2L, 4L, -4L), r),
                listOf("هم‌علامت منفی × منفی ← مثبت."), "($a) × ($b) = +$ans.")
        }
        addT("ir_16", "div", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(2, 10)
            val res = -r.nextInt(2, 12)
            val n = d * res
            q("ir_16", m, "div", DifficultyLevel.MEDIUM, "div:$n:$d", "حاصل تقسیم زیر چند است؟", "($n) ÷ ($d) = ?",
                ChoiceBuilder.buildNumericChoices(res.toLong(), listOf((-2 * res).toLong(), 1L, -1L, 2L, -2L), r),
                listOf("ناهمعلامت ← منفی. اندازه: ${-n} ÷ $d = ${-res}."), "پاسخ برابر $res است.")
        }
        addT("ir_17", "div", DifficultyLevel.MEDIUM) { r ->
            val d = -r.nextInt(2, 10)
            val res = r.nextInt(2, 12)
            val n = d * res
            q("ir_17", m, "div", DifficultyLevel.MEDIUM, "div_nn:$n:$d", "حاصل تقسیم زیر کدام است؟", "($n) ÷ ($d) = ?",
                ChoiceBuilder.buildNumericChoices(res.toLong(), listOf((-2 * res).toLong(), 1L, -1L, 2L, -2L), r),
                listOf("دو عدد منفی هم‌علامت ← پاسخ مثبت است."), "($n) ÷ ($d) = +$res.")
        }
        addT("ir_18", "missing", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(-10, 10)
            val x = r.nextInt(-10, 10)
            val sum = a + x
            q("ir_18", m, "missing", DifficultyLevel.MEDIUM, "miss_add:$a:$x", "عدد گمشده کدام است؟", "($a) + □ = $sum",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-2L, 2L, 1L, -1L, 3L, -3L), r),
                listOf("□ = $sum − ($a) = $x."), "قرار دادن $x تساوی را برقرار می‌کند.")
        }
        addT("ir_19", "missing", DifficultyLevel.HARD) { r ->
            val a = -r.nextInt(2, 9)
            val x = r.nextInt(-8, 8).let { if (it == 0) 3 else it }
            val prod = a * x
            q("ir_19", m, "missing", DifficultyLevel.HARD, "miss_mul:$a:$x", "کدام عدد در جای خالی قرار می‌گیرد؟",
                "($a) × □ = $prod",
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf((-2 * x).toLong(), 1L, -1L, 2L, -2L), r),
                listOf("□ = $prod ÷ ($a) = $x."), "پاسخ برابر $x است.")
        }
        addT("ir_20", "combo", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(-8, 8)
            val b = -r.nextInt(2, 6)
            val c = r.nextInt(2, 6)
            val ans = a + b * c
            q("ir_20", m, "combo", DifficultyLevel.HARD, "cmb:$a:$b:$c", "حاصل عبارت زیر را با رعایت اولویت بیابید:",
                "($a) + ($b) × ($c)",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, ((a + b) * c - ans).toLong(), 1L, -1L), r),
                listOf("ابتدا ضرب: ($b) × ($c) = ${b * c}.", "سپس جمع: ($a) + (${b * c}) = $ans."),
                "پاسخ نهایی برابر $ans است.")
        }
        addT("ir_21", "combo", DifficultyLevel.HARD) { r ->
            val a = -r.nextInt(2, 8)
            val b = r.nextInt(2, 8)
            val c = -r.nextInt(2, 5)
            val ans = (a + b) * c
            q("ir_21", m, "combo", DifficultyLevel.HARD, "cmb2:$a:$b:$c", "حاصل عبارت زیر چند است؟",
                "(($a) + ($b)) × ($c)",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((-2 * ans).toLong(), 2L, -2L, 3L, -3L), r),
                listOf("داخل پرانتز: $a + $b = ${a + b}.", "ضرب: ${a + b} × ($c) = $ans."),
                "پاسخ برابر $ans است.")
        }
        addT("ir_22", "rational", DifficultyLevel.MEDIUM) { r ->
            val d1 = r.nextInt(2, 7)
            val n1 = -r.nextInt(1, d1)
            val d2 = r.nextInt(2, 7)
            val n2 = -r.nextInt(1, d2)
            val r1 = Rational.of(n1, d1)
            val r2 = Rational.of(n2, d2)
            val op = when {
                r1 > r2 -> ">"
                r1 < r2 -> "<"
                else -> "="
            }
            q("ir_22", m, "rational", DifficultyLevel.MEDIUM, "rcmp:${r1.toCanonicalKey()}:${r2.toCanonicalKey()}",
                "کدام علامت بین دو عدد گویای منفی درست است؟", "$r1  ؟  $r2",
                ChoiceBuilder.buildChoices(op, listOf(">", "<", "=", "نامعین"), r),
                listOf("با مخرج مشترک مثبت مقایسه می‌کنیم: $r1 $op $r2."), "علامت صحیح «$op» است.")
        }
        addT("ir_23", "rational", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(2, 8)
            val n1 = -r.nextInt(1, d)
            val n2 = r.nextInt(1, d)
            val ans = Rational.of(n1 + n2, d)
            q("ir_23", m, "rational", DifficultyLevel.MEDIUM, "radd:$n1:$n2:$d",
                "حاصل جمع دو عدد گویای هم‌مخرج کدام است؟", "($n1/$d) + ($n2/$d)",
                ChoiceBuilder.buildChoices(ans.toDisplayString(),
                    listOf(Rational.of(n1 - n2, d).toDisplayString(),
                        Rational.of(kotlin.math.abs(n1) + n2, d).toDisplayString(),
                        Rational.of(n1 + n2 + 1, d).toDisplayString()), r),
                listOf("مخرج $d ثابت است و صورت‌ها جمع می‌شوند: $n1 + $n2 = ${n1 + n2}."),
                "پاسخ ساده‌شده: ${ans.toDisplayString()}.")
        }
        addT("ir_24", "rational", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(2, 7)
            val n = r.nextInt(1, d * 2) * if (r.nextBoolean()) -1 else 1
            val rat = Rational.of(n, d)
            val opp = -rat
            q("ir_24", m, "rational", DifficultyLevel.HARD, "ropp:${rat.toCanonicalKey()}",
                "قرینهٔ عدد گویای زیر کدام است؟", "$rat",
                ChoiceBuilder.buildChoices(opp.toDisplayString(),
                    listOf(rat.toDisplayString(), Rational.of(d, n).toDisplayString(), "0"), r),
                listOf("برای یافتن قرینه، علامت عدد گویا عوض می‌شود."), "قرینهٔ $rat برابر $opp است.")
        }
        addT("ir_25", "rational", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(-6, 7)
            val b = r.nextInt(2, 7)
            val rat = Rational.of(a, b)
            q("ir_25", m, "rational", DifficultyLevel.MEDIUM, "rzero:${rat.toCanonicalKey()}",
                "کدام عدد گویا بزرگ‌تر است؟", "$rat  یا  ${Rational.of(a + 1, b)}",
                ChoiceBuilder.buildChoices(Rational.of(a + 1, b).toDisplayString(),
                    listOf(rat.toDisplayString(), "برابر هستند", "قابل مقایسه نیستند"), r),
                listOf("در مخرج مشترک مثبت، صورت بزرگ‌تر مقدار بزرگ‌تری دارد."), "زیرا ${a + 1} > $a است.")
        }
        addT("ir_26", "number_line", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(-6, 3)
            val move = r.nextInt(2, 7)
            val ans = start + move
            q("ir_26", m, "number_line", DifficultyLevel.EASY, "nl_r:$start:$move",
                "اگر روی محور اعداد از $start به اندازهٔ $move واحد به سمت راست برویم به کدام عدد می‌رسیم؟",
                "$start + $move", ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, -1L, 1L, -2L * move), r),
                listOf("حرکت به راست یعنی جمع: $start + $move = $ans."), "پاسخ برابر $ans است.",
                VisualSpec.IntegerNumberLineSpec(start, false))
        }
        addT("ir_27", "number_line", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(-3, 7)
            val move = r.nextInt(2, 7)
            val ans = start - move
            q("ir_27", m, "number_line", DifficultyLevel.EASY, "nl_l:$start:$move",
                "اگر روی محور اعداد از $start به اندازهٔ $move واحد به سمت چپ برویم به کدام عدد می‌رسیم؟",
                "$start − $move", ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-2L, 2L, -1L, 1L, 2L * move), r),
                listOf("حرکت به چپ یعنی تفریق: $start − $move = $ans."), "پاسخ برابر $ans است.",
                VisualSpec.IntegerNumberLineSpec(start, false))
        }
        addT("ir_28", "word", DifficultyLevel.EASY) { r ->
            val temp = -r.nextInt(2, 10)
            val drop = r.nextInt(2, 8)
            val ans = temp - drop
            q("ir_28", m, "word", DifficultyLevel.EASY, "temp:$temp:$drop",
                "دمای هوا $temp درجه است و $drop درجه سردتر می‌شود. دمای جدید چند درجه است؟",
                "$temp − $drop", ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((temp + drop - ans).toLong(), -1L, 1L, 2L, -2L), r) { "$it°C" },
                listOf("سردتر شدن یعنی کم کردن: ($temp) − $drop = $ans."), "دمای جدید $ans درجه است.")
        }
        addT("ir_29", "word", DifficultyLevel.MEDIUM) { r ->
            val depth = -r.nextInt(10, 40)
            val rise = r.nextInt(5, 20)
            val ans = depth + rise
            q("ir_29", m, "word", DifficultyLevel.MEDIUM, "subm:$depth:$rise",
                "زیردریایی در عمق $depth متری است و $rise متر بالا می‌آید. موقعیت جدیدش کجاست؟",
                "$depth + $rise", ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf((depth - rise - ans).toLong(), -5L, 5L, -2L, 2L), r) { "$it متر" },
                listOf("بالا آمدن یعنی جمع مثبت: ($depth) + $rise = $ans."), "موقعیت جدید $ans متر است.")
        }
        addT("ir_30", "word", DifficultyLevel.HARD) { r ->
            val wrong = r.nextInt(2, 6)
            val right = r.nextInt(3, 8)
            val ans = right * 2 - wrong
            q("ir_30", m, "word", DifficultyLevel.HARD, "score_neg:$right:$wrong",
                "در آزمونی هر پاسخ درست +2 و هر غلط −1 امتیاز دارد. امتیاز $right درست و $wrong غلط چند است؟",
                "$right×(+2) + $wrong×(−1)",
                ChoiceBuilder.buildNumericChoices(ans.toLong(), listOf(-1L, 1L, 2L, -2L, (right * 2 + wrong - ans).toLong()), r),
                listOf("امتیاز درست: ${right * 2}.", "امتیاز غلط: −$wrong.", "مجموع: ${right * 2} − $wrong = $ans."),
                "امتیاز کل برابر $ans است.")
        }
    }
}
