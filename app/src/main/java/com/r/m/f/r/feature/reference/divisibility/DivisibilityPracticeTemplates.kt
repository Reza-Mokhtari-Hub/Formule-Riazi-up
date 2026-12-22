package com.r.m.f.r.feature.reference.divisibility

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric practice templates for LEVEL_2 (moduleKey = "level2_divisibility"):
 * 12 EASY / 10 MEDIUM / 8 HARD covering rules 2..18, combined rules, missing-digit puzzles,
 * and common conceptual traps.
 */
object DivisibilityPracticeTemplates {

    const val MODULE_KEY = "level2_divisibility"

    private fun q(
        tId: String,
        skill: String,
        diff: DifficultyLevel,
        fp: String,
        prompt: String,
        expr: String?,
        correct: String,
        distractors: List<String>,
        steps: List<String>,
        explanation: String,
        r: Random
    ): GeneratedQuestion {
        val (opts, idx) = ChoiceBuilder.buildChoices(correct, distractors, r)
        return GeneratedQuestion(
            id = "${tId}_${fp.hashCode()}",
            templateId = tId,
            moduleKey = MODULE_KEY,
            skillTag = skill,
            difficulty = diff,
            semanticFingerprint = "$MODULE_KEY:$fp",
            prompt = prompt,
            mathExpression = expr,
            options = opts,
            correctOptionIndex = idx,
            steps = steps,
            explanation = explanation
        )
    }

    private fun pickDivisible(divisor: Int, minVal: Long, maxVal: Long, r: Random): Long {
        val lo = ((minVal + divisor - 1) / divisor).toInt()
        val hi = (maxVal / divisor).toInt()
        return r.nextInt(lo, hi + 1).toLong() * divisor
    }

    private fun pickNonDivisible(divisor: Int, minVal: Long, maxVal: Long, r: Random): Long {
        while (true) {
            val v = r.nextLong(minVal, maxVal + 1)
            if (v % divisor != 0L) return v
        }
    }

    private fun pickByRule(divisor: Int, r: Random, promptTitle: String, tId: String, diff: DifficultyLevel): GeneratedQuestion {
        val good = pickDivisible(divisor, divisor * 5L, divisor * 80L, r)
        val badSet = mutableSetOf<Long>()
        while (badSet.size < 3) {
            val candidate = pickNonDivisible(divisor, maxOf(10L, good - 60), good + 60, r)
            if (candidate != good) badSet.add(candidate)
        }
        val check = DivisibilityRulesEngine.check(good, divisor)
        return q(
            tId, "div_$divisor", diff, "pick:$divisor:$good:${badSet.sorted()}",
            promptTitle, null,
            good.toString(), badSet.map { it.toString() },
            check.steps, check.summaryFa, r
        )
    }

    val templates: List<QuestionTemplate> = buildList {
        // 12 EASY
        add(QuestionTemplate("div_01", MODULE_KEY, "div_2", DifficultyLevel.EASY) { r ->
            pickByRule(2, r, "کدام یک از اعداد زیر بر 2 بخش‌پذیر است؟", "div_01", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_02", MODULE_KEY, "div_3", DifficultyLevel.EASY) { r ->
            pickByRule(3, r, "کدام عدد بر 3 بخش‌پذیر است؟", "div_02", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_03", MODULE_KEY, "div_4", DifficultyLevel.EASY) { r ->
            pickByRule(4, r, "کدام عدد بر 4 بخش‌پذیر است؟", "div_03", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_04", MODULE_KEY, "div_5", DifficultyLevel.EASY) { r ->
            pickByRule(5, r, "کدام عدد بر 5 بخش‌پذیر است؟", "div_04", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_05", MODULE_KEY, "div_9", DifficultyLevel.EASY) { r ->
            pickByRule(9, r, "کدام عدد بر 9 بخش‌پذیر است؟", "div_05", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_06", MODULE_KEY, "div_10", DifficultyLevel.EASY) { r ->
            pickByRule(10, r, "کدام عدد بر 10 بخش‌پذیر است؟", "div_06", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_07", MODULE_KEY, "div_6", DifficultyLevel.EASY) { r ->
            pickByRule(6, r, "کدام عدد هم بر 2 و هم بر 3 (یعنی بر 6) بخش‌پذیر است؟", "div_07", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_08", MODULE_KEY, "div_15", DifficultyLevel.EASY) { r ->
            pickByRule(15, r, "کدام عدد بر 15 بخش‌پذیر است؟", "div_08", DifficultyLevel.EASY)
        })
        add(QuestionTemplate("div_09", MODULE_KEY, "rem_3", DifficultyLevel.EASY) { r ->
            val n = r.nextLong(100, 999)
            val rem = (n % 3).toInt()
            val wrongs = (0..3).filter { it != rem }.map { it.toString() }
            q("div_09", "rem_3", DifficultyLevel.EASY, "rem3:$n",
                "باقی‌مانده تقسیم عدد $n بر 3 چند است؟", "$n ÷ 3",
                rem.toString(), wrongs,
                DivisibilityRulesEngine.check(n, 3).steps,
                "باقی‌مانده تقسیم یک عدد بر 3 با باقی‌مانده مجموع رقم‌هایش بر 3 برابر است: $rem.", r)
        })
        add(QuestionTemplate("div_10", MODULE_KEY, "rem_9", DifficultyLevel.EASY) { r ->
            val n = r.nextLong(100, 999)
            val rem = (n % 9).toInt()
            val wrongs = listOf((rem + 1) % 9, (rem + 2) % 9, (rem + 4) % 9).map { it.toString() }
            q("div_10", "rem_9", DifficultyLevel.EASY, "rem9:$n",
                "باقی‌مانده تقسیم عدد $n بر 9 چند است؟", "$n ÷ 9",
                rem.toString(), wrongs,
                DivisibilityRulesEngine.check(n, 9).steps,
                "مجموع رقم‌های $n برابر ${n.toString().sumOf { it - '0' }} است و باقی‌مانده بر 9 برابر $rem است.", r)
        })
        add(QuestionTemplate("div_11", MODULE_KEY, "rule_sum", DifficultyLevel.EASY) { r ->
            val d = listOf(3, 9).random(r)
            q("div_11", "rule_sum", DifficultyLevel.EASY, "rsum:$d",
                "شرط بخش‌پذیری بر $d چیست؟", null,
                "مجموع رقم‌ها بر $d بخش‌پذیر باشد",
                listOf("رقم یکان برابر $d باشد", "دو رقم آخر بر $d بخش‌پذیر باشد", "عدد حتماً زوج باشد"),
                listOf("برای 3 و 9، تنها مجموع رقم‌ها ملاک است."),
                "عدد بر $d بخش‌پذیر است اگر مجموع رقم‌هایش مضرب $d باشد.", r)
        })
        add(QuestionTemplate("div_12", MODULE_KEY, "rule_last", DifficultyLevel.EASY) { r ->
            val choices = listOf(
                Triple(2, "یکان زوج باشد", listOf("یکان 0 یا 5 باشد", "مجموع رقم‌ها زوج باشد", "دو رقم آخر 00 باشد")),
                Triple(5, "یکان 0 یا 5 باشد", listOf("مجموع رقم‌ها 5 باشد", "یکان فقط 5 باشد", "یکان زوج باشد")),
                Triple(10, "یکان 0 باشد", listOf("یکان 0 یا 5 باشد", "دو رقم آخر 00 باشد", "مجموع رقم‌ها 10 باشد"))
            )
            val pick = choices.random(r)
            q("div_12", "rule_last", DifficultyLevel.EASY, "rlast:${pick.first}",
                "کدام شرط برای بخش‌پذیری بر ${pick.first} درست است؟", null,
                pick.second, pick.third,
                listOf("شرط ${pick.first}: ${pick.second}."),
                "پاسخ: ${pick.second}.", r)
        })

        // 10 MEDIUM
        add(QuestionTemplate("div_13", MODULE_KEY, "div_8", DifficultyLevel.MEDIUM) { r ->
            pickByRule(8, r, "کدام یک از اعداد زیر بر 8 بخش‌پذیر است؟", "div_13", DifficultyLevel.MEDIUM)
        })
        add(QuestionTemplate("div_14", MODULE_KEY, "div_12", DifficultyLevel.MEDIUM) { r ->
            pickByRule(12, r, "کدام عدد بر 12 (هم بر 3 و هم بر 4) بخش‌پذیر است؟", "div_14", DifficultyLevel.MEDIUM)
        })
        add(QuestionTemplate("div_15", MODULE_KEY, "div_7", DifficultyLevel.MEDIUM) { r ->
            pickByRule(7, r, "کدام عدد بر 7 بخش‌پذیر است؟", "div_15", DifficultyLevel.MEDIUM)
        })
        add(QuestionTemplate("div_16", MODULE_KEY, "div_11", DifficultyLevel.MEDIUM) { r ->
            pickByRule(11, r, "کدام عدد بر 11 بخش‌پذیر است؟", "div_16", DifficultyLevel.MEDIUM)
        })
        add(QuestionTemplate("div_17", MODULE_KEY, "div_14", DifficultyLevel.MEDIUM) { r ->
            pickByRule(14, r, "کدام عدد بر 14 (هم بر 2 و هم بر 7) بخش‌پذیر است؟", "div_17", DifficultyLevel.MEDIUM)
        })
        add(QuestionTemplate("div_18", MODULE_KEY, "div_18", DifficultyLevel.MEDIUM) { r ->
            pickByRule(18, r, "کدام عدد بر 18 (هم بر 2 و هم بر 9) بخش‌پذیر است؟", "div_18", DifficultyLevel.MEDIUM)
        })
        add(QuestionTemplate("div_19", MODULE_KEY, "combined_def", DifficultyLevel.MEDIUM) { r ->
            val items = listOf(
                Triple(6, "2 و 3", listOf("2 و 4", "3 و 4", "2 و 6")),
                Triple(12, "3 و 4", listOf("2 و 6", "2 و 10", "4 و 8")),
                Triple(14, "2 و 7", listOf("2 و 6", "3 و 7", "4 و 7")),
                Triple(15, "3 و 5", listOf("2 و 5", "5 و 10", "3 و 9")),
                Triple(18, "2 و 9", listOf("3 و 6", "2 و 6", "3 و 9"))
            )
            val pick = items.random(r)
            q("div_19", "combined_def", DifficultyLevel.MEDIUM, "cmb:${pick.first}",
                "برای بررسی بخش‌پذیری بر ${pick.first}، کافی است بخش‌پذیری بر کدام دو عدد نسبت به هم اول را بررسی کنیم؟", null,
                pick.second, pick.third,
                listOf("دو عدد باید حاصل‌ضربشان ${pick.first} باشد و ب.م.م آن‌ها 1 باشد."),
                "پاسخ درست: ${pick.second}.", r)
        })
        add(QuestionTemplate("div_20", MODULE_KEY, "not_div", DifficultyLevel.MEDIUM) { r ->
            val d = listOf(4, 6, 8, 9).random(r)
            val bad = pickNonDivisible(d, d * 8L, d * 50L, r)
            val goods = mutableSetOf<Long>()
            while (goods.size < 3) goods.add(pickDivisible(d, d * 8L, d * 50L, r))
            q("div_20", "not_div", DifficultyLevel.MEDIUM, "ndiv:$d:$bad:${goods.sorted()}",
                "کدام یک از اعداد زیر بر $d بخش‌پذیر نیست؟", null,
                bad.toString(), goods.map { it.toString() },
                DivisibilityRulesEngine.check(bad, d).steps,
                DivisibilityRulesEngine.check(bad, d).summaryFa, r)
        })
        add(QuestionTemplate("div_21", MODULE_KEY, "rem_4", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextLong(1000, 9999)
            val rem = (n % 4).toInt()
            q("div_21", "rem_4", DifficultyLevel.MEDIUM, "rem4:$n",
                "باقی‌مانده تقسیم عدد $n بر 4 چند است؟", "$n ÷ 4",
                rem.toString(), (0..3).filter { it != rem }.map { it.toString() },
                DivisibilityRulesEngine.check(n, 4).steps,
                "باقی‌مانده بر 4 تنها به دو رقم آخر (${n % 100}) بستگی دارد: $rem.", r)
        })
        add(QuestionTemplate("div_22", MODULE_KEY, "rem_8", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextLong(1000, 9999)
            val rem = (n % 8).toInt()
            val wrongs = listOf((rem + 1) % 8, (rem + 2) % 8, (rem + 4) % 8).map { it.toString() }
            q("div_22", "rem_8", DifficultyLevel.MEDIUM, "rem8:$n",
                "باقی‌مانده تقسیم عدد $n بر 8 چند است؟", "$n ÷ 8",
                rem.toString(), wrongs,
                DivisibilityRulesEngine.check(n, 8).steps,
                "سه رقم آخر (${n % 1000}) تقسیم بر 8 باقی‌مانده $rem می‌دهد.", r)
        })

        // 8 HARD
        add(QuestionTemplate("div_23", MODULE_KEY, "missing_digit_3", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(0, 9)
            val c = r.nextInt(0, 9)
            val sumRest = a + b + c
            val needed = (3 - sumRest % 3) % 3
            val best = if (needed == 0) 9 else needed + 6
            val wrong = listOf(best - 1, best - 2, (best + 1).coerceAtMost(9)).filter { it in 0..9 && (sumRest + it) % 3 != 0 }
            val safeWrongs = (wrong + listOf((best + 1) % 10, (best + 2) % 10, (best + 4) % 10))
                .distinct().filter { (sumRest + it) % 3 != 0 }.take(3).map { it.toString() }
            q("div_23", "missing_digit_3", DifficultyLevel.HARD, "md3:$a:$b:$c:$best",
                "بزرگ‌ترین رقم جای خالی تا عدد ${a}${b}□${c} بر 3 بخش‌پذیر شود کدام است؟", null,
                best.toString(), safeWrongs,
                listOf("مجموع رقم‌های معلوم = $sumRest.", "برای بیشترین رقم، $best قرار می‌دهیم تا مجموع ${sumRest + best} مضرب 3 شود."),
                "بزرگ‌ترین رقم ممکن برابر $best است.", r)
        })
        add(QuestionTemplate("div_24", MODULE_KEY, "missing_digit_9", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(0, 9)
            val c = r.nextInt(0, 9)
            val sumRest = a + b + c
            val ans = (9 - sumRest % 9) % 9
            val wrongs = (0..9).filter { it != ans && (sumRest + it) % 9 != 0 }.shuffled(r).take(3).map { it.toString() }
            q("div_24", "missing_digit_9", DifficultyLevel.HARD, "md9:$a:$b:$c",
                "کدام رقم در جای خالی عدد ${a}□${b}${c} قرار گیرد تا بر 9 بخش‌پذیر شود؟", null,
                ans.toString(), wrongs,
                listOf("مجموع رقم‌های معلوم = $sumRest.", "با افزودن $ans مجموع برابر ${sumRest + ans} (مضرب 9) می‌شود."),
                "پاسخ برابر $ans است.", r)
        })
        add(QuestionTemplate("div_25", MODULE_KEY, "missing_digit_11", DifficultyLevel.HARD) { r ->
            var a2 = 1
            var b = 0
            var c = 0
            var ansDigit = 0
            while (true) {
                a2 = r.nextInt(1, 9)
                b = r.nextInt(0, 9)
                c = r.nextInt(0, 9)
                val raw = ((c + b - a2) % 11 + 11) % 11
                if (raw in 0..9) {
                    ansDigit = raw
                    break
                }
            }
            val fullNum = "${a2}${b}${ansDigit}${c}".toLong()
            val wrongs = (0..9).filter { it != ansDigit && "${a2}${b}${it}${c}".toLong() % 11 != 0L }.shuffled(r).take(3).map { it.toString() }
            q("div_25", "missing_digit_11", DifficultyLevel.HARD, "md11:$a2:$b:$c:$ansDigit",
                "کدام رقم در جای خالی عدد ${a2}${b}□${c} قرار گیرد تا بر 11 بخش‌پذیر شود؟", null,
                ansDigit.toString(), wrongs,
                DivisibilityRulesEngine.check(fullNum, 11).steps,
                "با قرار دادن $ansDigit عدد $fullNum بر 11 بخش‌پذیر می‌شود.", r)
        })
        add(QuestionTemplate("div_26", MODULE_KEY, "both_div", DifficultyLevel.HARD) { r ->
            val pairs = listOf(Triple(4, 6, 12), Triple(6, 9, 18), Triple(4, 10, 20), Triple(6, 10, 30), Triple(4, 9, 36))
            val (a, b, lcm) = pairs.random(r)
            val good = lcm * r.nextInt(3, 15).toLong()
            val bad1 = a * ((good / a) + 1) // divisible by a, maybe not b
            val safeBad1 = if (bad1 % lcm != 0L) bad1 else bad1 + a
            val safeBad2 = good + 1
            val safeBad3 = good + 2
            q("div_26", "both_div", DifficultyLevel.HARD, "both:$a:$b:$good",
                "کدام عدد هم‌زمان بر $a و بر $b بخش‌پذیر است؟", "ک.م.م($a, $b) = $lcm",
                good.toString(), listOf(safeBad1.toString(), safeBad2.toString(), safeBad3.toString()),
                listOf("عدد باید مضرب ک.م.م($a, $b) یعنی $lcm باشد.", "$good ÷ $lcm = ${good / lcm}."),
                "عدد $good هم بر $a و هم بر $b بخش‌پذیر است.", r)
        })
        add(QuestionTemplate("div_27", MODULE_KEY, "count_div", DifficultyLevel.HARD) { r ->
            val d = listOf(3, 4, 5, 6, 7, 8, 9).random(r)
            val limit = r.nextInt(30, 99)
            val cnt = limit / d
            q("div_27", "count_div", DifficultyLevel.HARD, "cntd:$d:$limit",
                "از عدد 1 تا $limit دقیقاً چند عدد طبیعی بر $d بخش‌پذیرند؟", "⌊$limit ÷ $d⌋",
                cnt.toString(), listOf((cnt + 1).toString(), (cnt - 1).coerceAtLeast(1).toString(), (cnt + 2).toString()),
                listOf("خارج‌قسمت صحیح $limit تقسیم بر $d برابر $cnt است."),
                "دقیقاً $cnt عدد مضرب $d وجود دارد.", r)
        })
        add(QuestionTemplate("div_28", MODULE_KEY, "trap_12", DifficultyLevel.HARD) { r ->
            val n = listOf(18, 30, 42, 54, 66, 78, 90, 102, 114).random(r)
            q("div_28", "trap_12", DifficultyLevel.HARD, "trp12:$n",
                "عدد $n هم بر 2 و هم بر 6 بخش‌پذیر است. آیا حتماً بر 12 بخش‌پذیر است؟", "$n ÷ 12",
                "خیر، چون 2 و 6 نسبت به هم اول نیستند",
                listOf("بله، چون 2 × 6 = 12", "بله، چون رقم آخر زوج است", "خیر، چون بر 3 بخش‌پذیر نیست"),
                listOf("شرط درست 12، بخش‌پذیری بر 3 و 4 است.", "$n ÷ 12 باقی‌مانده ${n % 12} دارد."),
                "خیر؛ برای 12 باید هم بر 3 و هم بر 4 بخش‌پذیر باشد.", r)
        })
        add(QuestionTemplate("div_29", MODULE_KEY, "rem_11", DifficultyLevel.HARD) { r ->
            val n = r.nextLong(1000, 9999)
            val rem = (n % 11).toInt()
            val wrongs = listOf((rem + 1) % 11, (rem + 3) % 11, (rem + 5) % 11).map { it.toString() }
            q("div_29", "rem_11", DifficultyLevel.HARD, "rem11:$n",
                "باقی‌مانده تقسیم عدد $n بر 11 چند است؟", "$n ÷ 11",
                rem.toString(), wrongs,
                DivisibilityRulesEngine.check(n, 11).steps,
                "باقی‌مانده تقسیم $n بر 11 برابر $rem است.", r)
        })
        add(QuestionTemplate("div_30", MODULE_KEY, "div_18_trap", DifficultyLevel.HARD) { r ->
            val mult = r.nextInt(3, 15) * 2 - 1 // odd multiplier
            val n = 9L * mult // divisible by 9, NOT by 2, so NOT by 18
            val good = n * 2
            val bad2 = n + 2
            val bad3 = n + 4
            val safeBad2 = if (bad2 % 18 != 0L) bad2 else bad2 + 1
            val safeBad3 = if (bad3 % 18 != 0L) bad3 else bad3 + 1
            q("div_30", "div_18_trap", DifficultyLevel.HARD, "t18:$n",
                "کدام یک از اعداد زیر بر 18 بخش‌پذیر است؟", "18 = 2 × 9",
                good.toString(), listOf(n.toString(), safeBad2.toString(), safeBad3.toString()),
                listOf("عدد باید هم زوج (بر 2) و هم مجموع رقم‌هایش مضرب 9 باشد.", "عدد $n بر 9 بخش‌پذیر است ولی فرد است؛ پس $good پاسخ است."),
                DivisibilityRulesEngine.check(good, 18).summaryFa, r)
        })
    }
}
