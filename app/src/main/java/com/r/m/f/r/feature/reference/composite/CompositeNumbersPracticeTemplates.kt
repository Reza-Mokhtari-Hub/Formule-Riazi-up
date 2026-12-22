package com.r.m.f.r.feature.reference.composite

import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_5 (moduleKey = "level5_composite_numbers"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object CompositeNumbersPracticeTemplates {
    const val MODULE_KEY = "level5_composite_numbers"

    private val primes = (2L..100L).filter { NumberTheoryEngine.isPrime(it) }
    private val composites = (4L..100L).filter { !NumberTheoryEngine.isPrime(it) }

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
        addT("cn_01", "pick_comp", DifficultyLevel.EASY) { r ->
            val c = composites.filter { it <= 45 }.random(r)
            val bads = primes.filter { it <= 45 }.shuffled(r).take(3)
            val pair = NumberTheoryEngine.findFirstNontrivialFactorPair(c)!!
            q("cn_01", "pick_comp", DifficultyLevel.EASY, "pc:$c:${bads.sorted()}",
                "کدام یک از اعداد زیر مرکب است؟", null, "$c", bads.map { "$it" },
                listOf("$c = ${pair.first} × ${pair.second}؛ پس بیش از 2 شمارنده دارد."), "$c عدد مرکب است.", r)
        }
        addT("cn_02", "smallest_comp", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("cn_02", "smallest_comp", DifficultyLevel.EASY, "sc:$v",
                "کوچک‌ترین عدد مرکب طبیعی کدام است؟", null, "4", listOf("1", "2", "6"),
                listOf("1 نه اول نه مرکب، 2 و 3 اول، و 4 = 2 × 2 کوچک‌ترین مرکب است."), "پاسخ: 4.", r)
        }
        addT("cn_03", "smallest_odd_comp", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("cn_03", "smallest_odd_comp", DifficultyLevel.EASY, "soc:$v",
                "کوچک‌ترین عدد مرکب فرد کدام است؟", null, "9", listOf("3", "5", "15"),
                listOf("1 نه اول نه مرکب، 3 و 5 و 7 اول، و 9 = 3 × 3 اولین مرکب فرد است."), "پاسخ: 9.", r)
        }
        addT("cn_04", "min_divisors", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("cn_04", "min_divisors", DifficultyLevel.EASY, "md:$v",
                "هر عدد مرکب حداقل چند شمارنده طبیعی دارد؟", null, "3", listOf("1", "2", "4"),
                listOf("علاوه بر 1 و خودش، حداقل یک شمارنده دیگر دارد."), "حداقل 3 شمارنده.", r)
        }
        addT("cn_05", "factor_pair", DifficultyLevel.EASY) { r ->
            val c = listOf(6L, 8L, 10L, 12L, 14L, 15L, 18L, 20L, 21L, 24L).random(r)
            val pair = NumberTheoryEngine.findFirstNontrivialFactorPair(c)!!
            q("cn_05", "factor_pair", DifficultyLevel.EASY, "fp:$c",
                "کدام ضرب غیربدیهی نشان می‌دهد $c مرکب است؟", "$c = ? × ?",
                "${pair.first} × ${pair.second}",
                listOf("1 × $c", "${pair.first} × ${pair.second + 1}", "${pair.first + 1} × ${pair.second}"),
                listOf("${pair.first} × ${pair.second} = $c."), "پاسخ: ${pair.first} × ${pair.second}.", r)
        }
        addT("cn_06", "even_gt_2", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 30) * 2
            q("cn_06", "even_gt_2", DifficultyLevel.EASY, "eg:$k",
                "چرا عدد زوج $k حتماً مرکب است؟", "$k = 2 × ${k / 2}",
                "چون علاوه بر 1 و خودش بر 2 بخش‌پذیر است",
                listOf("چون یکانش صفر است", "چون عدد کوچکی است", "چون بر 3 بخش‌پذیر است"),
                listOf("همه اعداد زوج بزرگ‌تر از 2 مرکب هستند."), "پاسخ مشخص است.", r)
        }
        addT("cn_07", "not_comp", DifficultyLevel.EASY) { r ->
            val p = primes.filter { it <= 47 }.random(r)
            val bads = composites.filter { it <= 48 }.shuffled(r).take(3)
            q("cn_07", "not_comp", DifficultyLevel.EASY, "nc:$p:${bads.sorted()}",
                "کدام یک از اعداد زیر مرکب نیست؟", null, "$p", bads.map { "$it" },
                listOf("$p تنها دو شمارنده دارد (اول است)."), "$p مرکب نیست.", r)
        }
        addT("cn_08", "square_comp", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 12)
            val sq = (k * k).toLong()
            q("cn_08", "square_comp", DifficultyLevel.EASY, "sqc:$k",
                "عدد $sq = $k² چه نوع عددی است؟", "$k × $k = $sq",
                "مرکب", listOf("اول", "نه اول و نه مرکب", "نامعین"),
                listOf("$sq بر 1، $k و $sq بخش‌پذیر است (حداقل 3 شمارنده)."), "پاسخ: مرکب.", r)
        }
        addT("cn_09", "count_comp_10", DifficultyLevel.EASY) { r ->
            val start = listOf(1L, 10L, 20L, 30L).random(r)
            val end = start + 10L
            val cnt = (start..end).count { it >= 4L && !NumberTheoryEngine.isPrime(it) }
            q("cn_09", "count_comp_10", DifficultyLevel.EASY, "cc10:$start",
                "از $start تا $end چند عدد مرکب وجود دارد؟", null, "$cnt",
                listOf("${cnt + 1}", "${maxOf(0, cnt - 1)}", "${cnt + 2}"),
                listOf("اعداد مرکب این بازه: ${(start..end).filter { it >= 4L && !NumberTheoryEngine.isPrime(it) }.joinToString(", ")}."), "دقیقاً $cnt عدد مرکب.", r)
        }
        addT("cn_10", "first_comp_after", DifficultyLevel.EASY) { r ->
            val n = primes.filter { it in 5..50 }.random(r)
            val nextC = ((n + 1)..(n + 6)).first { !NumberTheoryEngine.isPrime(it) }
            q("cn_10", "first_comp_after", DifficultyLevel.EASY, "fca:$n",
                "اولین عدد مرکب بزرگ‌تر از $n کدام است؟", null, "$nextC",
                listOf("${nextC + 1}", "${nextC + 2}", "$n"),
                listOf("$nextC = ${NumberTheoryEngine.findFirstNontrivialFactorPair(nextC)?.let { "${it.first}×${it.second}" }}."), "پاسخ: $nextC.", r)
        }
        addT("cn_11", "prod_comp", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 8)
            val b = r.nextInt(2, 8)
            val prod = a * b
            q("cn_11", "prod_comp", DifficultyLevel.EASY, "prc:$a:$b",
                "حاصل‌ضرب دو عدد طبیعی بزرگ‌تر از 1 ($a × $b = $prod) همیشه چه نوع عددی است؟", null,
                "مرکب", listOf("اول", "نه اول و نه مرکب", "فرد"),
                listOf("چون حداقل شمارنده‌های 1، $a و $prod را دارد."), "همیشه مرکب است.", r)
        }
        addT("cn_12", "one_not_comp", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("cn_12", "one_not_comp", DifficultyLevel.EASY, "onc:$v",
                "کدام عدد نه اول است و نه مرکب؟", null, "1", listOf("2", "4", "9"),
                listOf("عدد 1 تنها یک شمارنده دارد."), "پاسخ: 1.", r)
        }

        // 10 MEDIUM
        addT("cn_13", "odd_comp_pick", DifficultyLevel.MEDIUM) { r ->
            val c = composites.filter { it in 15..95 && it % 2L == 1L }.random(r)
            val bads = primes.filter { it in 15..95 }.shuffled(r).take(3)
            val pair = NumberTheoryEngine.findFirstNontrivialFactorPair(c)!!
            q("cn_13", "odd_comp_pick", DifficultyLevel.MEDIUM, "ocp:$c:${bads.sorted()}",
                "کدام عدد فرد زیر مرکب است؟", null, "$c", bads.map { "$it" },
                listOf("$c = ${pair.first} × ${pair.second}."), "$c مرکب است.", r)
        }
        addT("cn_14", "count_comp_range", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(4, 30).toLong()
            val end = start + r.nextInt(12, 20).toLong()
            val cnt = (start..end).count { !NumberTheoryEngine.isPrime(it) }
            q("cn_14", "count_comp_range", DifficultyLevel.MEDIUM, "ccr:$start:$end",
                "از $start تا $end (شامل دو سر) چند عدد مرکب داریم؟", null, "$cnt",
                listOf("${cnt + 1}", "${maxOf(0, cnt - 1)}", "${cnt + 2}"),
                listOf("تعداد کل اعداد (${end - start + 1}) منهای تعداد اعداد اول."), "دقیقاً $cnt عدد مرکب.", r)
        }
        addT("cn_15", "smallest_three_div", DifficultyLevel.MEDIUM) { r ->
            val p = primes.take(5).random(r)
            val sq = p * p
            q("cn_15", "smallest_three_div", DifficultyLevel.MEDIUM, "s3d:$p",
                "عدد $sq دقیقاً چند شمارنده طبیعی دارد؟", "$p² = $sq", "3",
                listOf("2", "4", "5"),
                listOf("شمارنده‌های $sq: 1، $p و $sq."), "دقیقاً 3 شمارنده.", r)
        }
        addT("cn_16", "smallest_comp_div_3_5", DifficultyLevel.MEDIUM) { r ->
            val d1 = listOf(2, 3, 4, 5).random(r)
            val d2 = listOf(3, 5, 7).first { it != d1 }
            val g = java.math.BigInteger.valueOf(d1.toLong()).gcd(java.math.BigInteger.valueOf(d2.toLong())).toInt()
            val lcm = (d1 * d2) / g
            q("cn_16", "smallest_comp_div_3_5", DifficultyLevel.MEDIUM, "sc2:$d1:$d2",
                "کوچک‌ترین عدد مرکبی که هم بر $d1 و هم بر $d2 بخش‌پذیر است کدام است؟", null,
                "$lcm", listOf("${d1 + d2}", "${lcm * 2}", "${lcm + 1}"),
                listOf("کوچک‌ترین مضرب مشترک $d1 و $d2 برابر $lcm است."), "پاسخ: $lcm.", r)
        }
        addT("cn_17", "comp_proof_div", DifficultyLevel.MEDIUM) { r ->
            val c = listOf(27L, 35L, 49L, 51L, 57L, 63L, 77L, 91L).random(r)
            val pair = NumberTheoryEngine.findFirstNontrivialFactorPair(c)!!
            q("cn_17", "comp_proof_div", DifficultyLevel.MEDIUM, "cpd:$c",
                "کوچک‌ترین شمارنده اول عدد مرکب $c کدام است؟", null, "${pair.first}",
                listOf("${pair.first + 1}", "${pair.second}", "${pair.first + 2}").distinct().filter { it != "${pair.first}" },
                listOf("$c = ${pair.first} × ${pair.second}."), "کوچک‌ترین شمارنده اول برابر ${pair.first} است.", r)
        }
        addT("cn_18", "comp_sum_trap", DifficultyLevel.MEDIUM) { r ->
            val c1 = listOf(4, 6, 8, 9, 10).random(r)
            val c2 = listOf(9, 15, 21, 25).random(r)
            val s = c1 + c2
            val isP = NumberTheoryEngine.isPrime(s.toLong())
            q("cn_18", "comp_sum_trap", DifficultyLevel.MEDIUM, "cst:$c1:$c2",
                "مجموع دو عدد مرکب $c1 و $c2 برابر $s است. عدد $s چه نوع عددی است؟", "$c1 + $c2 = $s",
                if (isP) "اول" else "مرکب",
                listOf(if (isP) "مرکب" else "اول", "نه اول نه مرکب", "نامعین"),
                listOf("جمع دو عدد مرکب می‌تواند اول یا مرکب باشد!"), "عدد $s ${if (isP) "اول" else "مرکب"} است.", r)
        }
        addT("cn_19", "two_consecutive_comp", DifficultyLevel.MEDIUM) { r ->
            val a = composites.firstOrNull { it >= r.nextInt(8, 60) && !NumberTheoryEngine.isPrime(it + 1) } ?: 8L
            q("cn_19", "two_consecutive_comp", DifficultyLevel.MEDIUM, "tcc:$a",
                "کدام جفت عدد زیر هر دو مرکب و متوالی هستند؟", null,
                "$a و ${a + 1}", listOf("2 و 3", "3 و 4", "5 و 6"),
                listOf("هم $a و هم ${a + 1} بیش از دو شمارنده دارند."), "پاسخ: $a و ${a + 1}.", r)
        }
        addT("cn_20", "comp_pair_count", DifficultyLevel.MEDIUM) { r ->
            val c = listOf(12L, 18L, 20L, 24L, 30L, 36L).random(r)
            val pairs = NumberTheoryEngine.findFactorPairs(c)
            q("cn_20", "comp_pair_count", DifficultyLevel.MEDIUM, "cpc:$c",
                "عدد مرکب $c را به چند صورت می‌توان به‌شکل ضرب دو عدد طبیعی (بدون توجه به ترتیب) نوشت؟", null,
                "${pairs.size}", listOf("${pairs.size + 1}", "${maxOf(1, pairs.size - 1)}", "${pairs.size + 2}"),
                listOf("جفت‌های ضرب: ${pairs.joinToString(" , ") { "${it.first}×${it.second}" }}."), "دقیقاً ${pairs.size} حالت.", r)
        }
        addT("cn_21", "comp_ends_5", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(2, 19) * 10 + 5
            q("cn_21", "comp_ends_5", DifficultyLevel.MEDIUM, "ce5:$n",
                "چرا عدد $n یک عدد مرکب است؟", "$n = 5 × ${n / 5}",
                "چون بر 5 بخش‌پذیر و بزرگ‌تر از 5 است",
                listOf("چون عدد فردی است", "چون دو رقم دارد", "چون مجموع ارقامش فرد است"),
                listOf("هر عدد ختم به 5 (بزرگ‌تر از 5) مضرب 5 و مرکب است."), "پاسخ مشخص است.", r)
        }
        addT("cn_22", "comp_div_9", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 11)
            val n = 9 * k
            q("cn_22", "comp_div_9", DifficultyLevel.MEDIUM, "cd9:$n",
                "عدد $n مضرب 9 است؛ پس کوچک‌ترین عدد مرکبی که حتماً $n بر آن بخش‌پذیر است کدام است؟", null,
                "9", listOf("3", "2", "6"),
                listOf("خود عدد 9 یک عدد مرکب است (3 × 3)."), "پاسخ: 9.", r)
        }

        // 8 HARD
        addT("cn_23", "run_of_comp", DifficultyLevel.HARD) { r ->
            val start = 24L
            val offset = r.nextInt(0, 2)
            val s = start + offset
            q("cn_23", "run_of_comp", DifficultyLevel.HARD, "roc:$s",
                "چند عدد مرکب متوالی از $s تا ${s + 4} وجود دارد؟", null,
                "${(s..(s + 4)).count { !NumberTheoryEngine.isPrime(it) }}",
                listOf("2", "3", "1", "6").distinct().filter { it != "${(s..(s + 4)).count { !NumberTheoryEngine.isPrime(it) }}" },
                listOf("بررسی تک‌تک اعداد از $s تا ${s + 4}."), "پاسخ دقیق با بررسی شمارنده‌ها.", r)
        }
        addT("cn_24", "comp_from_primes", DifficultyLevel.HARD) { r ->
            val p1 = primes.take(5).random(r)
            val p2 = primes.take(5).filter { it != p1 }.random(r)
            val n = p1 * p2
            q("cn_24", "comp_from_primes", DifficultyLevel.HARD, "cfp:$n",
                "حاصل‌ضرب دو عدد اول متمایز $p1 و $p2 ($n) چند شمارنده طبیعی دارد؟", "$p1 × $p2 = $n",
                "4", listOf("2", "3", "6"),
                listOf("شمارنده‌ها: 1، $p1، $p2 و $n."), "دقیقاً 4 شمارنده.", r)
        }
        addT("cn_25", "max_comp_under", DifficultyLevel.HARD) { r ->
            val lim = listOf(20L, 30L, 40L, 50L, 60L, 100L).random(r)
            val ans = ((lim - 1) downTo 4).first { !NumberTheoryEngine.isPrime(it) }
            q("cn_25", "max_comp_under", DifficultyLevel.HARD, "mcu:$lim",
                "بزرگ‌ترین عدد مرکب کمتر از $lim کدام است؟", null, "$ans",
                listOf("${ans - 1}", "${ans - 2}", "$lim").distinct().filter { it != "$ans" },
                listOf("$ans بر ${NumberTheoryEngine.findFirstNontrivialFactorPair(ans)?.first} بخش‌پذیر است."), "پاسخ: $ans.", r)
        }
        addT("cn_26", "count_prime_vs_comp", DifficultyLevel.HARD) { r ->
            val k = listOf(10, 15, 20, 25, 30).random(r)
            val pCnt = (2L..k.toLong()).count { NumberTheoryEngine.isPrime(it) }
            val cCnt = k - 1 - pCnt // exclude 1
            q("cn_26", "count_prime_vs_comp", DifficultyLevel.HARD, "cpvc:$k",
                "از 1 تا $k دقیقاً $pCnt عدد اول وجود دارد. چند عدد مرکب در این بازه هست؟", "$k − 1 − $pCnt",
                "$cCnt", listOf("${cCnt + 1}", "${cCnt - 1}", "${k - pCnt}"),
                listOf("عدد 1 نه اول است و نه مرکب؛ پس آن را هم کم می‌کنیم."), "$k − 1 − $pCnt = $cCnt.", r)
        }
        addT("cn_27", "smallest_with_4_div", DifficultyLevel.HARD) { r ->
            val v = r.nextInt(1, 5)
            q("cn_27", "smallest_with_4_div", DifficultyLevel.HARD, "s4d:$v",
                "کوچک‌ترین عدد مرکبی که دقیقاً 4 شمارنده دارد کدام است؟", null,
                "6", listOf("4", "8", "12"),
                listOf("شمارنده‌های 4 سه تا است؛ شمارنده‌های 6 چهار تا است: {1, 2, 3, 6}."), "پاسخ: 6.", r)
        }
        addT("cn_28", "missing_factor_comp", DifficultyLevel.HARD) { r ->
            val p = listOf(3, 5, 7, 11).random(r)
            val m = r.nextInt(4, 15)
            val n = p * m
            q("cn_28", "missing_factor_comp", DifficultyLevel.HARD, "mfc:$n:$p",
                "می‌دانیم $n مرکب است و $n = $p × a. مقدار a چیست؟", "$n ÷ $p",
                "$m", listOf("${m + 1}", "${m - 1}", "${m + 2}"),
                listOf("a = $n ÷ $p = $m."), "پاسخ: $m.", r)
        }
        addT("cn_29", "odd_comp_gt_50", DifficultyLevel.HARD) { r ->
            val c = listOf(51L, 55L, 57L, 63L, 65L, 69L, 77L, 81L, 87L, 91L, 93L, 95L).random(r)
            val p1 = NumberTheoryEngine.findFirstNontrivialFactorPair(c)!!
            q("cn_29", "odd_comp_gt_50", DifficultyLevel.HARD, "oc50:$c",
                "عدد $c از ضرب دو عدد طبیعی بزرگ‌تر از 1 ساخته شده. مجموع آن دو عدد (${p1.first} و ${p1.second}) چیست؟",
                "$c = ${p1.first} × ${p1.second}",
                "${p1.first + p1.second}",
                listOf("${p1.first + p1.second + 2}", "${p1.first + p1.second - 2}", "${p1.second - p1.first}"),
                listOf("${p1.first} + ${p1.second} = ${p1.first + p1.second}."), "پاسخ: ${p1.first + p1.second}.", r)
        }
        addT("cn_30", "comp_cube", DifficultyLevel.HARD) { r ->
            val p = listOf(2, 3, 5).random(r)
            val cube = p * p * p
            q("cn_30", "comp_cube", DifficultyLevel.HARD, "ccub:$p",
                "عدد $cube = $p³ دقیقاً چند شمارنده طبیعی دارد؟", "$p³",
                "4", listOf("3", "6", "5"),
                listOf("شمارنده‌ها: 1، $p، ${p * p} و $cube."), "دقیقاً 4 شمارنده.", r)
        }
    }
}
