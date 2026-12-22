package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

/**
 * Phase 4 Batch 3 extra parametric templates:
 * - STATISTICS_PROBABILITY: +3 EASY, +2 MEDIUM, +5 HARD → 16E / 14M / 10H = 40 total
 * - SETS_NUMBER_SYSTEMS:    +2 EASY, +2 MEDIUM, +6 HARD → 16E / 14M / 10H = 40 total
 */
object Phase4ExtraTemplatesPart5 {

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
    // STATISTICS_PROBABILITY (+10 → 16E / 14M / 10H = 40)
    // =========================================================================
    val extraStatisticsProbabilityTemplates: List<QuestionTemplate> = buildList {
        val m = "statistics_probability"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        // +3 EASY (sp_31..sp_33)
        addT("sp_31", "freq_table", DifficultyLevel.EASY) { r ->
            val f1 = r.nextInt(2, 7)
            val f2 = r.nextInt(2, 7)
            val f3 = r.nextInt(2, 7)
            val tot = (f1 + f2 + f3).toLong()
            q(
                "sp_31", m, "freq_table", DifficultyLevel.EASY, "ft_sum:$f1:$f2:$f3",
                "طبق جدول فراوانی زیر، فراوانی تجمعی ردیف آخر (جمع کل داده‌ها) چند است؟", null,
                ChoiceBuilder.buildNumericChoices(tot, listOf(-1L, 1L, 2L, -2L), r),
                listOf("$f1 + $f2 = ${f1 + f2}.", "${f1 + f2} + $f3 = $tot."),
                "مجموع کل فراوانی‌ها برابر $tot است.",
                VisualSpec.FrequencyTableSpec(
                    rows = listOf(
                        Triple("دسته اول", f1, f1),
                        Triple("دسته دوم", f2, f1 + f2),
                        Triple("دسته سوم", f3, tot.toInt())
                    ),
                    label = "جدول فراوانی سه دسته"
                )
            )
        }

        addT("sp_32", "pie_angle", DifficultyLevel.EASY) { r ->
            val pct = listOf(10, 20, 25, 30, 40, 50, 75).random(r)
            val angle = (pct * 360) / 100
            q(
                "sp_32", m, "pie_angle", DifficultyLevel.EASY, "pie_ang:$pct",
                "اگر سهم یک دسته در نمودار دایره‌ای برابر $pct٪ باشد، زاویه مرکزی آن چند درجه است؟",
                "$pct٪ × 360°",
                ChoiceBuilder.buildNumericChoices(angle.toLong(), listOf(-18L, 18L, 36L, -36L), r) { "$it°" },
                listOf("($pct ÷ 100) × 360 = $angle°."),
                "زاویه مرکزی برابر $angle° است."
            )
        }

        addT("sp_33", "spinner", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 5)
            val b = r.nextInt(1, 5)
            val c = r.nextInt(1, 5)
            val tot = a + b + c
            val p = Rational.of(a, tot)
            q(
                "sp_33", m, "spinner", DifficultyLevel.EASY, "spin:$a:$b:$c",
                "در گردونه زیر، احتمال توقف عقربه روی بخش «آبی» به‌صورت کسر ساده‌شده کدام است؟", null,
                ChoiceBuilder.buildChoices(
                    p.toDisplayString(),
                    listOf(
                        Rational.of(b, tot).toDisplayString(),
                        Rational.of(c, tot).toDisplayString(),
                        Rational.of(a + b, tot).toDisplayString(),
                        Rational.of(1, tot + 1).toDisplayString()
                    ), r
                ),
                listOf("کل بخش‌ها = $a + $b + $c = $tot.", "مطلوب = $a، پس احتمال = $a/$tot = ${p.toDisplayString()}."),
                "پاسخ برابر ${p.toDisplayString()} است.",
                VisualSpec.ProbabilitySpinnerSpec(
                    sectors = listOf("آبی" to a, "صورتی" to b, "زرد" to c),
                    label = "گردونه احتمال"
                )
            )
        }

        // +2 MEDIUM (sp_34..sp_35)
        addT("sp_34", "pie_angle", DifficultyLevel.MEDIUM) { r ->
            val total = listOf(12, 18, 20, 24, 30, 36, 40, 60).random(r)
            val angle = listOf(30, 60, 90, 120, 150, 180).random(r)
            val count = (total * angle) / 360
            // Keep exact integers only
            val safeTotal = if ((total * angle) % 360 == 0) total else 36
            val safeCount = (safeTotal * angle) / 360
            q(
                "sp_34", m, "pie_angle", DifficultyLevel.MEDIUM, "pie_cnt:$safeTotal:$angle",
                "کل داده‌های یک نمودار دایره‌ای $safeTotal عدد است. اگر زاویه مرکزی یک دسته $angle° باشد، فراوانی آن چند است؟",
                "{frac:$angle|360} × $safeTotal",
                ChoiceBuilder.buildNumericChoices(safeCount.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("کسر بخش = $angle ÷ 360.", "فراوانی = ($angle × $safeTotal) ÷ 360 = $safeCount."),
                "فراوانی این دسته برابر $safeCount است."
            )
        }

        addT("sp_35", "experimental_prob", DifficultyLevel.MEDIUM) { r ->
            val trials = listOf(20, 25, 40, 50, 80, 100).random(r)
            val hits = r.nextInt(3, trials - 3)
            val p = Rational.of(hits, trials)
            val pct = (hits * 100.0) / trials
            val isExact = (hits * 100) % trials == 0
            val ansStr = if (isExact) "${pct.toInt()}٪" else p.toDisplayString()
            val distractors = if (isExact) {
                listOf("${100 - pct.toInt()}٪", "${(pct.toInt() + 10).coerceAtMost(99)}٪", "${(pct.toInt() - 5).coerceAtLeast(1)}٪", "${(pct.toInt() + 5).coerceAtMost(98)}٪")
            } else {
                listOf(
                    Rational.of(trials - hits, trials).toDisplayString(),
                    Rational.of(hits + 1, trials).toDisplayString(),
                    Rational.of(1, trials).toDisplayString(),
                    "1/2"
                )
            }
            q(
                "sp_35", m, "experimental_prob", DifficultyLevel.MEDIUM, "exp_p:$trials:$hits",
                "در یک آزمایش تصادفی که $trials بار تکرار شده، رویداد مطلوب $hits بار رخ داده است. احتمال تجربی آن کدام است؟",
                "{frac:$hits|$trials}",
                ChoiceBuilder.buildChoices(ansStr, distractors, r),
                listOf("احتمال تجربی = تعداد رخداد ÷ تعداد کل آزمایش = $hits/$trials."),
                "پاسخ برابر $ansStr است."
            )
        }

        // +5 HARD (sp_36..sp_40)
        addT("sp_36", "weighted_mean", DifficultyLevel.HARD) { r ->
            val n1 = r.nextInt(2, 6)
            val n2 = r.nextInt(2, 6)
            val x1 = r.nextInt(10, 16)
            val x2 = x1 + (n1 + n2) * r.nextInt(1, 2)
            val sumAll = n1 * x1 + n2 * x2
            val avg = sumAll / (n1 + n2)
            q(
                "sp_36", m, "weighted_mean", DifficultyLevel.HARD, "wm:$n1:$x1:$n2:$x2",
                "میانگین $n1 دانش‌آموز برابر $x1 و میانگین $n2 دانش‌آموز دیگر برابر $x2 است. میانگین کل آن‌ها چند است؟",
                "{frac:$n1×$x1 + $n2×$x2|$n1 + $n2}",
                ChoiceBuilder.buildNumericChoices(avg.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf(
                    "مجموع گروه اول = $n1 × $x1 = ${n1 * x1}.",
                    "مجموع گروه دوم = $n2 × $x2 = ${n2 * x2}.",
                    "میانگین کل = $sumAll ÷ ${n1 + n2} = $avg."
                ),
                "میانگین کل برابر $avg است."
            )
        }

        addT("sp_37", "mean_missing", DifficultyLevel.HARD) { r ->
            val targetMean = r.nextInt(12, 19)
            val a = r.nextInt(8, 18)
            val b = r.nextInt(8, 18)
            val c = r.nextInt(8, 18)
            val d = 4 * targetMean - (a + b + c)
            q(
                "sp_37", m, "mean_missing", DifficultyLevel.HARD, "mm4:$targetMean:$a:$b:$c",
                "سه نمرهٔ اول دانش‌آموزی $a، $b و $c است. نمره چهارم چند باشد تا معدل او دقیقاً $targetMean شود؟",
                "4 × $targetMean − ($a + $b + $c)",
                ChoiceBuilder.buildNumericChoices(d.toLong(), listOf(-2L, -1L, 1L, 2L), r),
                listOf(
                    "مجموع لازم = 4 × $targetMean = ${4 * targetMean}.",
                    "مجموع سه نمره فعلی = ${a + b + c}.",
                    "نمره چهارم = ${4 * targetMean} − ${a + b + c} = $d."
                ),
                "نمره چهارم باید $d باشد."
            )
        }

        addT("sp_38", "sample_space_two_dice", DifficultyLevel.HARD) { r ->
            val targetSum = r.nextInt(3, 12)
            var fav = 0
            for (d1 in 1..6) for (d2 in 1..6) if (d1 + d2 == targetSum) fav++
            val p = Rational.of(fav, 36)
            q(
                "sp_38", m, "sample_space_two_dice", DifficultyLevel.HARD, "dice2:$targetSum",
                "در پرتاب هم‌زمان دو تاس سالم، احتمال اینکه مجموع دو عدد دقیقاً برابر $targetSum شود کدام است؟",
                "n(S) = 6 × 6 = 36",
                ChoiceBuilder.buildChoices(
                    p.toDisplayString(),
                    listOf(
                        Rational.of(fav + 1, 36).toDisplayString(),
                        Rational.of(maxOf(1, fav - 1), 36).toDisplayString(),
                        Rational.of(1, 6).toDisplayString(),
                        Rational.of(2, 36).toDisplayString()
                    ), r
                ),
                listOf("فضای نمونه 36 حالت دارد.", "تعداد حالت‌هایی که جمع آن‌ها $targetSum است: $fav.", "احتمال = $fav/36 = ${p.toDisplayString()}."),
                "پاسخ برابر ${p.toDisplayString()} است."
            )
        }

        addT("sp_39", "exp_vs_theo", DifficultyLevel.HARD) { r ->
            val expectedHeads = listOf(50, 100, 150, 200, 250, 300).random(r)
            val totalThrows = expectedHeads * 2
            q(
                "sp_39", m, "exp_vs_theo", DifficultyLevel.HARD, "evt:$totalThrows",
                "در پرتاب $totalThrows بار یک سکه سالم، انتظار نظری داریم تعداد دفعات آمدن «شیر» حدود چند بار باشد؟",
                "{frac:1|2} × $totalThrows",
                ChoiceBuilder.buildNumericChoices(expectedHeads.toLong(), listOf(-20L, 20L, 10L, -10L), r),
                listOf("احتمال نظری شیر 1/2 است.", "تعداد مورد انتظار ≈ (1/2) × $totalThrows = $expectedHeads."),
                "در پرتاب‌های زیاد، تعداد شیر به حدود $expectedHeads نزدیک می‌شود."
            )
        }

        addT("sp_40", "prob_complement_freq", DifficultyLevel.HARD) { r ->
            val total = r.nextInt(15, 30)
            val a = r.nextInt(2, 7)
            val b = r.nextInt(2, 7)
            val fav = total - a - b
            val p = Rational.of(fav, total)
            q(
                "sp_40", m, "prob_complement_freq", DifficultyLevel.HARD, "pcf:$total:$a:$b",
                "کیسه‌ای $total مهره دارد؛ $a مهره آبی، $b مهره سبز و بقیه زرد هستند. احتمال انتخاب مهره زرد کدام است؟",
                "1 − {frac:${a + b}|$total}",
                ChoiceBuilder.buildChoices(
                    p.toDisplayString(),
                    listOf(
                        Rational.of(a + b, total).toDisplayString(),
                        Rational.of(a, total).toDisplayString(),
                        Rational.of(b, total).toDisplayString(),
                        Rational.of(maxOf(1, fav - 1), total).toDisplayString()
                    ), r
                ),
                listOf("تعداد مهره زرد = $total − ($a + $b) = $fav.", "احتمال زرد = $fav/$total = ${p.toDisplayString()}."),
                "احتمال برابر ${p.toDisplayString()} است."
            )
        }
    }

    // =========================================================================
    // SETS_NUMBER_SYSTEMS (+10 → 16E / 14M / 10H = 40)
    // =========================================================================
    val extraSetsNumberSystemsTemplates: List<QuestionTemplate> = buildList {
        val m = "sets_number_systems"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }
        fun fmtSet(s: Set<Int>) = if (s.isEmpty()) "∅" else "{${s.sorted().joinToString(", ")}}"

        // +2 EASY (sn_31..sn_32)
        addT("sn_31", "venn_union", DifficultyLevel.EASY) { r ->
            val onlyA = listOf(r.nextInt(1, 4))
            val both = listOf(r.nextInt(4, 7))
            val onlyB = listOf(r.nextInt(7, 10))
            val unionSet = (onlyA + both + onlyB).toSet()
            q(
                "sn_31", m, "venn_union", DifficultyLevel.EASY, "vu:$onlyA:$both:$onlyB",
                "با توجه به نمودار ون زیر، اجتماع A ∪ B کدام گزینه است؟", "A ∪ B",
                ChoiceBuilder.buildChoices(
                    fmtSet(unionSet),
                    listOf(fmtSet(both.toSet()), fmtSet(onlyA.toSet()), fmtSet(onlyB.toSet())), r
                ),
                listOf("در اجتماع، تمام نواحی داخل دایره‌های A و B گردآوری می‌شوند."),
                "A ∪ B = ${fmtSet(unionSet)}.",
                VisualSpec.SetOperationVennSpec(
                    onlyA = onlyA.map { "$it" },
                    both = both.map { "$it" },
                    onlyB = onlyB.map { "$it" },
                    operation = "UNION",
                    label = "نمودار ون اجتماع"
                )
            )
        }

        addT("sn_32", "number_system_nested", DifficultyLevel.EASY) { r ->
            val isZero = r.nextBoolean()
            val value = if (isZero) 0 else r.nextInt(1, 30)
            val sys = if (isZero) "W" else "N"
            val ans = if (isZero) "اعداد حسابی (W)" else "اعداد طبیعی (N)"
            val wrong = if (isZero) listOf("اعداد طبیعی (N)", "اعداد گنگ (I)", "اعداد منفی")
            else listOf("اعداد حسابی (W)", "اعداد گنگ (I)", "مجموعه تهی (∅)")
            q(
                "sn_32", m, "number_system_nested", DifficultyLevel.EASY, "nsn:$value",
                "مطابق قرارداد کتاب‌های درسی ایران، عدد $value دقیقاً درون کدام کوچک‌ترین مجموعه قرار دارد؟",
                "$value ∈ ?",
                ChoiceBuilder.buildChoices(ans, wrong, r),
                listOf("N = {1, 2, 3, …} و W = {0, 1, 2, 3, …}."),
                "$value ∈ $sys.",
                VisualSpec.NumberSystemNestedSpec("$value", sys, "طبقه‌بندی اعداد")
            )
        }

        // +2 MEDIUM (sn_33..sn_34)
        addT("sn_33", "subset_proper", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(2, 6)
            val total = 1L shl n
            val proper = total - 1
            q(
                "sn_33", m, "subset_proper", DifficultyLevel.MEDIUM, "sbp:$n",
                "یک مجموعهٔ ${n}عضوی چند زیرمجموعهٔ «سره» (به‌جز خود مجموعه) دارد؟",
                "{pow:2|$n} − 1",
                ChoiceBuilder.buildNumericChoices(proper, listOf(1L, -1L, 2L, -2L), r),
                listOf("کل زیرمجموعه‌ها = {pow:2|$n} = $total.", "با حذف خود مجموعه: $total − 1 = $proper."),
                "پاسخ برابر $proper زیرمجموعه سره است."
            )
        }

        addT("sn_34", "venn_diff_ba", DifficultyLevel.MEDIUM) { r ->
            val onlyA = (1..4).shuffled(r).take(2).toSet()
            val both = (5..7).shuffled(r).take(1).toSet()
            val onlyB = (8..11).shuffled(r).take(2).toSet()
            q(
                "sn_34", m, "venn_diff_ba", DifficultyLevel.MEDIUM, "vdba:${onlyA.sorted()}:${both.sorted()}:${onlyB.sorted()}",
                "طبق نمودار ون زیر، تفاضل B − A کدام است؟", "B − A",
                ChoiceBuilder.buildChoices(
                    fmtSet(onlyB),
                    listOf(fmtSet(onlyA), fmtSet(both), fmtSet(onlyA + both + onlyB)), r
                ),
                listOf("B − A شامل عضوهایی است که فقط در B هستند و در A نیستند."),
                "B − A = ${fmtSet(onlyB)}.",
                VisualSpec.SetOperationVennSpec(
                    onlyA = onlyA.sorted().map { "$it" },
                    both = both.sorted().map { "$it" },
                    onlyB = onlyB.sorted().map { "$it" },
                    operation = "DIFF_BA",
                    label = "ناحیه تفاضل B − A"
                )
            )
        }

        // +6 HARD (sn_35..sn_40)
        addT("sn_35", "inclusion_exclusion_inter", DifficultyLevel.HARD) { r ->
            val nA = r.nextInt(10, 22)
            val nB = r.nextInt(10, 22)
            val nInter = r.nextInt(3, minOf(nA, nB) - 2)
            val nUnion = nA + nB - nInter
            q(
                "sn_35", m, "inclusion_exclusion_inter", DifficultyLevel.HARD, "iei:$nA:$nB:$nUnion",
                "اگر n(A) = $nA، n(B) = $nB و n(A ∪ B) = $nUnion باشد، تعداد عضوهای مشترک n(A ∩ B) چند است؟",
                "$nA + $nB − $nUnion",
                ChoiceBuilder.buildNumericChoices(nInter.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("طبق اصل شمول: n(A ∩ B) = n(A) + n(B) − n(A ∪ B).", "$nA + $nB − $nUnion = $nInter."),
                "n(A ∩ B) = $nInter."
            )
        }

        addT("sn_36", "inclusion_exclusion_only_a", DifficultyLevel.HARD) { r ->
            val total = r.nextInt(25, 45)
            val nInter = r.nextInt(4, 10)
            val nA = r.nextInt(nInter + 4, total - 6)
            val onlyA = nA - nInter
            q(
                "sn_36", m, "inclusion_exclusion_only_a", DifficultyLevel.HARD, "ieoa:$nA:$nInter",
                "در گروهی $nA نفر عضو باشگاه کتاب، $nInter نفر هم‌زمان عضو کتاب و موسیقی هستند. چند نفر فقط عضو باشگاه کتاب‌اند؟",
                "n(A − B) = n(A) − n(A ∩ B)",
                ChoiceBuilder.buildNumericChoices(onlyA.toLong(), listOf(-1L, 1L, 2L, nInter.toLong()), r),
                listOf("فقط عضو A یعنی حذف افراد مشترک از A.", "$nA − $nInter = $onlyA."),
                "تعداد نفرات فقط عضو کتاب برابر $onlyA است."
            )
        }

        addT("sn_37", "symmetric_diff", DifficultyLevel.HARD) { r ->
            val shared = (1..9).shuffled(r).take(2).toSet()
            val onlyA = ((1..9) - shared).shuffled(r).take(2).toSet()
            val onlyB = ((1..9) - shared - onlyA).shuffled(r).take(2).toSet()
            val a = shared + onlyA
            val b = shared + onlyB
            val symDiff = Phase8GeometryStatsSetsMath.union(
                Phase8GeometryStatsSetsMath.difference(a, b),
                Phase8GeometryStatsSetsMath.difference(b, a)
            )
            q(
                "sn_37", m, "symmetric_diff", DifficultyLevel.HARD, "symd:${a.sorted()}:${b.sorted()}",
                "برای A = ${fmtSet(a)} و B = ${fmtSet(b)}، حاصل (A − B) ∪ (B − A) کدام است؟",
                "(A − B) ∪ (B − A)",
                ChoiceBuilder.buildChoices(
                    fmtSet(symDiff),
                    listOf(fmtSet(shared), fmtSet(onlyA), fmtSet(onlyB), fmtSet(a + b)), r
                ),
                listOf("A − B = ${fmtSet(onlyA)} و B − A = ${fmtSet(onlyB)}.", "اجتماع آن‌ها = ${fmtSet(symDiff)}."),
                "پاسخ: ${fmtSet(symDiff)}."
            )
        }

        addT("sn_38", "set_difference_systems", DifficultyLevel.HARD) { r ->
            val cases = listOf(
                Triple("W − N", "{0}", listOf("∅", "N", "{1}")),
                Triple("R − Q", "I (اعداد گنگ)", listOf("∅", "Z", "W")),
                Triple("R − I", "Q (اعداد گویا)", listOf("∅", "Z", "N")),
                Triple("Q − Z", "کسرهای غیرصحیح", listOf("∅", "W", "I"))
            )
            val pick = cases.random(r)
            q(
                "sn_38", m, "set_difference_systems", DifficultyLevel.HARD, "sds:${pick.first}",
                "طبق قرارداد کتاب درسی ایران، حاصل تفاضل ${pick.first} کدام است؟", pick.first,
                ChoiceBuilder.buildChoices(pick.second, pick.third, r),
                listOf("سلسله‌مراتب: N ⊂ W ⊂ Z ⊂ Q ⊂ R و R = Q ∪ I."),
                "${pick.first} = ${pick.second}."
            )
        }

        addT("sn_39", "rational_vs_irrational", DifficultyLevel.HARD) { r ->
            val irr = listOf("{sqrt:2}", "{sqrt:3}", "{sqrt:5}", "{sqrt:7}", "{sqrt:11}", "{sqrt:13}").random(r)
            val perf = listOf(4, 9, 16, 25, 36, 49, 64).random(r)
            val dec = listOf("0.25", "1.5", "0.75", "2.4").random(r)
            q(
                "sn_39", m, "rational_vs_irrational", DifficultyLevel.HARD, "rvi:$irr:$perf:$dec",
                "کدام یک از اعداد زیر عدد گنگ (عضو I) است؟", null,
                ChoiceBuilder.buildChoices(irr, listOf("{sqrt:$perf}", dec, "{frac:22|7}"), r),
                listOf("مربع‌های کامل و اعشاری‌های مختوم و کسرهای صحیح گویا هستند.", "تنها $irr گنگ است."),
                "عدد $irr گنگ است."
            )
        }

        addT("sn_40", "subset_count_inverse", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(2, 7)
            val totalSubs = 1L shl n
            q(
                "sn_40", m, "subset_count_inverse", DifficultyLevel.HARD, "sci:$n",
                "اگر یک مجموعه دقیقاً $totalSubs زیرمجموعه داشته باشد، چند عضو دارد؟",
                "{pow:2|n} = $totalSubs",
                ChoiceBuilder.buildNumericChoices(n.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("فرمول تعداد زیرمجموعه‌ها: {pow:2|n} = $totalSubs.", "پس n = $n."),
                "این مجموعه دقیقاً $n عضو دارد."
            )
        }
    }
}
