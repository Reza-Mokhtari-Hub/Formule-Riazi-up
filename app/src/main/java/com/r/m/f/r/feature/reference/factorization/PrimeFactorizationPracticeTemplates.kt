package com.r.m.f.r.feature.reference.factorization

import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_12 (moduleKey = "level12_prime_factorization"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object PrimeFactorizationPracticeTemplates {
    const val MODULE_KEY = "level12_prime_factorization"

    private val smallPrimes = listOf(2L, 3L, 5L, 7L, 11L, 13L)

    private fun fact(n: Long) = NumberTheoryEngine.primeFactorize(n)!!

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
        addT("pf_01", "two_prime_prod", DifficultyLevel.EASY) { r ->
            val p1 = listOf(2L, 3L, 5L).random(r)
            val p2 = listOf(3L, 5L, 7L, 11L).filter { x -> x != p1 }.random(r)
            val n = p1 * p2
            q("pf_01", "two_prime_prod", DifficultyLevel.EASY, "2pp:$n",
                "تجزیه عدد $n به عوامل اول کدام است؟", "$n",
                "${minOf(p1, p2)} × ${maxOf(p1, p2)}",
                listOf("1 × $n", "${minOf(p1, p2) + 1} × ${maxOf(p1, p2)}", "$p1 × ${p2 + 1}"),
                listOf("$n = ${minOf(p1, p2)} × ${maxOf(p1, p2)} و هر دو اول هستند."), "پاسخ: ${minOf(p1, p2)} × ${maxOf(p1, p2)}.", r)
        }
        addT("pf_02", "power_of_2", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 6)
            val n = 1L shl k
            q("pf_02", "power_of_2", DifficultyLevel.EASY, "p2:$k",
                "شکل توانی تجزیه عدد $n کدام است؟", "$n",
                "{pow:2|$k}",
                listOf("{pow:2|${k + 1}}", "{pow:2|${k - 1}}", "{pow:$k|2}"),
                listOf("$n حاصل $k بار ضرب شدن عدد 2 است."), "پاسخ: {pow:2|$k}.", r)
        }
        addT("pf_03", "factorize_flat_small", DifficultyLevel.EASY) { r ->
            val n = listOf(8L, 12L, 18L, 20L, 24L, 28L, 30L, 32L, 45L).random(r)
            val f = fact(n)
            q("pf_03", "factorize_flat_small", DifficultyLevel.EASY, "ffs:$n",
                "تجزیه کامل عدد $n به صورت ضرب عوامل اول کدام است؟", "$n",
                f.flatExpression,
                listOf("1 × $n", "2 × ${n / 2}", "${n / 2} × 2 + 0"),
                listOf("با تقسیم متوالی بر عوامل اول: ${f.flatExpression}."), "$n = ${f.flatExpression}.", r)
        }
        addT("pf_04", "is_fully_factored", DifficultyLevel.EASY) { r ->
            val p1 = listOf(2, 3, 5).random(r)
            val p2 = listOf(3, 5, 7).random(r)
            val ok = "$p1 × $p2"
            q("pf_04", "is_fully_factored", DifficultyLevel.EASY, "iff:$p1:$p2",
                "کدام یک از عبارت‌های زیر فقط از عوامل اول ساخته شده است؟", null,
                ok,
                listOf("4 × $p2", "$p1 × 9", "1 × ${p1 * p2}"),
                listOf("4 و 9 مرکب‌اند و 1 اول نیست؛ فقط $p1 و $p2 اول‌اند."), "پاسخ: $ok.", r)
        }
        addT("pf_05", "prime_self_factor", DifficultyLevel.EASY) { r ->
            val p = listOf(7L, 11L, 13L, 17L, 19L, 23L, 29L).random(r)
            q("pf_05", "prime_self_factor", DifficultyLevel.EASY, "psf:$p",
                "تجزیه عدد اول $p به عوامل اول کدام است؟", "$p",
                "$p",
                listOf("1 × $p", "2 × ${p / 2}", "1"),
                listOf("عدد $p اول است؛ پس تنها عامل اول آن خودش است."), "پاسخ: $p.", r)
        }
        addT("pf_06", "from_factors_2", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 4)
            val p = listOf(3, 5, 7).random(r)
            val n = (1 shl a) * p
            q("pf_06", "from_factors_2", DifficultyLevel.EASY, "ff2:$a:$p",
                "تجزیه {pow:2|$a} × $p متعلق به کدام عدد است؟", "{pow:2|$a} × $p",
                "$n",
                listOf("${n + p}", "${n - p}", "${2 * a * p}"),
                listOf("{pow:2|$a} = ${1 shl a} و ${1 shl a} × $p = $n."), "پاسخ: $n.", r)
        }
        addT("pf_07", "smallest_prime_factor", DifficultyLevel.EASY) { r ->
            val n = listOf(14L, 15L, 21L, 25L, 27L, 33L, 35L, 49L, 55L).random(r)
            val spf = fact(n).terms.first().prime
            q("pf_07", "smallest_prime_factor", DifficultyLevel.EASY, "spf:$n",
                "کوچک‌ترین عامل اول عدد $n کدام است؟", "$n",
                "$spf",
                listOf("1", "$spf".toInt().let { "${it + 2}" }, "${n / spf}").distinct().filter { it != "$spf" },
                listOf("اولین عدد اولی که $n را می‌شمارد $spf است."), "پاسخ: $spf.", r)
        }
        addT("pf_08", "largest_prime_factor_small", DifficultyLevel.EASY) { r ->
            val n = listOf(12L, 18L, 20L, 28L, 35L, 44L, 50L, 63L).random(r)
            val lpf = fact(n).terms.last().prime
            q("pf_08", "largest_prime_factor_small", DifficultyLevel.EASY, "lpf:$n",
                "بزرگ‌ترین عامل اول عدد $n کدام است؟", "$n",
                "$lpf",
                listOf("2", "${lpf + 1}", "${maxOf(1L, lpf - 1)}").distinct().filter { it != "$lpf" },
                listOf("تجزیه $n: ${fact(n).flatExpression}."), "بزرگ‌ترین عامل اول برابر $lpf است.", r)
        }
        addT("pf_09", "exp_of_2_in_even", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 5)
            val odd = listOf(3L, 5L, 7L).random(r)
            val n = (1L shl a) * odd
            q("pf_09", "exp_of_2_in_even", DifficultyLevel.EASY, "e2:$n",
                "در تجزیه عدد $n به عوامل اول، توان عدد 2 چیست؟", "$n",
                "$a",
                listOf("${a + 1}", "${maxOf(0, a - 1)}", "${a + 2}"),
                listOf("$n = {pow:2|$a} × $odd."), "توان 2 برابر $a است.", r)
        }
        addT("pf_10", "distinct_prime_count", DifficultyLevel.EASY) { r ->
            val n = listOf(12L, 18L, 24L, 27L, 30L, 36L, 42L, 50L, 60L).random(r)
            val cnt = fact(n).terms.size
            q("pf_10", "distinct_prime_count", DifficultyLevel.EASY, "dpc:$n",
                "عدد $n چند عامل اول متمایز دارد؟", "$n",
                "$cnt",
                listOf("${cnt + 1}", "${maxOf(0, cnt - 1)}", "${cnt + 2}"),
                listOf("تجزیه $n: ${fact(n).exponentialExpression}."), "دقیقاً $cnt عامل اول متمایز.", r)
        }
        addT("pf_11", "factor_3_power", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 5)
            var n = 1L
            repeat(k) { n *= 3L }
            q("pf_11", "factor_3_power", DifficultyLevel.EASY, "f3p:$k",
                "شکل توانی عدد $n کدام است؟", "$n",
                "{pow:3|$k}",
                listOf("{pow:3|${k + 1}}", "{pow:3|${k - 1}}", "{pow:$k|3}"),
                listOf("$n حاصل $k بار ضرب شدن عدد 3 است."), "پاسخ: {pow:3|$k}.", r)
        }
        addT("pf_12", "one_cannot_factor", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("pf_12", "one_cannot_factor", DifficultyLevel.EASY, "ocf:$v",
                "کدام عدد طبیعی تجزیه به عوامل اول ندارد؟", null,
                "1",
                listOf("2", "4", "9"),
                listOf("عدد 1 نه اول است و نه مرکب."), "پاسخ: 1.", r)
        }

        // 10 MEDIUM
        addT("pf_13", "factorize_exp_medium", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(36L, 40L, 48L, 54L, 60L, 72L, 75L, 84L, 90L, 96L, 100L, 108L, 120L).random(r)
            val f = fact(n)
            val wrong1 = f.terms.joinToString(" × ") { if (it.exponent == 1) "${it.prime}" else "${it.prime}×${it.exponent}" }
            val wrong2 = f.terms.joinToString(" × ") { "${it.prime} ^ ${it.exponent + 1}" }
            q("pf_13", "factorize_exp_medium", DifficultyLevel.MEDIUM, "fem:$n",
                "شکل توانی تجزیه عدد $n به عوامل اول کدام است؟", "$n",
                f.exponentialExpression,
                listOf(wrong1, wrong2, "2 × ${n / 2}").distinct().filter { it != f.exponentialExpression },
                listOf("تقسیم‌های متوالی: ${f.flatExpression} = ${f.exponentialExpression}."), "پاسخ: ${f.exponentialExpression}.", r)
        }
        addT("pf_14", "missing_prime_factor", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 3)
            val p = listOf(5L, 7L, 11L).random(r)
            val part = (1L shl a) * (if (b == 1) 3L else 9L)
            val n = part * p
            q("pf_14", "missing_prime_factor", DifficultyLevel.MEDIUM, "mpf:$n",
                "عامل اول گم‌شده در تجزیه عدد $n چیست؟", "$n = {pow:2|$a} × {pow:3|$b} × ?",
                "$p",
                listOf("${p + 2}", "${maxOf(2L, p - 2)}", "${p * 2}").distinct().filter { it != "$p" },
                listOf("$n ÷ $part = $p."), "عامل گم‌شده برابر $p است.", r)
        }
        addT("pf_15", "from_exp_calc", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 3)
            val c = r.nextInt(0, 2)
            val pow2 = 1 shl a
            val pow3 = if (b == 1) 3 else 9
            val pow5 = if (c == 1) 5 else 1
            val n = pow2 * pow3 * pow5
            val expr = if (c == 1) "{pow:2|$a} × {pow:3|$b} × 5" else "{pow:2|$a} × {pow:3|$b}"
            q("pf_15", "from_exp_calc", DifficultyLevel.MEDIUM, "fec:$n",
                "عدد دارای تجزیه زیر کدام است؟", expr,
                "$n",
                listOf("${n * 2}", "${n / 2}", "${n + pow3}"),
                listOf("$pow2 × $pow3 × $pow5 = $n."), "پاسخ: $n.", r)
        }
        addT("pf_16", "count_total_prime_factors", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(24L, 36L, 48L, 54L, 72L, 80L, 90L, 100L, 108L, 120L).random(r)
            val total = fact(n).terms.sumOf { it.exponent }
            q("pf_16", "count_total_prime_factors", DifficultyLevel.MEDIUM, "ctpf:$n",
                "مجموع توان‌های عوامل اول در تجزیه عدد $n چند است؟", "$n",
                "$total",
                listOf("${total + 1}", "${total - 1}", "${fact(n).terms.size}").distinct().filter { it != "$total" },
                listOf("تجزیه: ${fact(n).exponentialExpression}؛ جمع توان‌ها = $total."), "پاسخ: $total.", r)
        }
        addT("pf_17", "square_from_factors", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(12L, 18L, 20L, 27L, 32L, 45L, 50L, 75L).random(r)
            val mult = fact(n).terms.filter { it.exponent % 2 == 1 }.fold(1L) { acc, t -> acc * t.prime }
            q("pf_17", "square_from_factors", DifficultyLevel.MEDIUM, "sff:$n",
                "عدد $n را در چه کوچک‌ترین عدد طبیعی ضرب کنیم تا مربع کامل شود؟", "$n = ${fact(n).exponentialExpression}",
                "$mult",
                listOf("${mult * 2}", "${mult + 1}", "${maxOf(1L, mult - 1)}").distinct().filter { it != "$mult" },
                listOf("توان‌های فرد را با یک بار ضرب زوج می‌کنیم: عامل لازم = $mult."), "پاسخ: $mult.", r)
        }
        addT("pf_18", "div_count_from_fact", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 3)
            val n = (1L shl a) * (if (b == 1) 3L else 9L)
            val cnt = (a + 1) * (b + 1)
            q("pf_18", "div_count_from_fact", DifficultyLevel.MEDIUM, "dcff:$n",
                "با توجه به تجزیه $n = {pow:2|$a} × {pow:3|$b}، این عدد چند شمارنده طبیعی دارد؟", "{pow:2|$a} × {pow:3|$b}",
                "$cnt",
                listOf("${a * b}", "${a + b + 1}", "${cnt + 1}"),
                listOf("تعداد شمارنده‌ها = ($a + 1)($b + 1) = $cnt."), "پاسخ: $cnt.", r)
        }
        addT("pf_19", "power_of_10_fact", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 5)
            var n = 1L
            repeat(k) { n *= 10L }
            q("pf_19", "power_of_10_fact", DifficultyLevel.MEDIUM, "p10f:$k",
                "تجزیه عدد $n به عوامل اول کدام است؟", "$n",
                "{pow:2|$k} × {pow:5|$k}",
                listOf("{pow:10|$k}", "{pow:2|$k} × 5", "2 × {pow:5|$k}"),
                listOf("10 = 2 × 5، پس {pow:10|$k} = {pow:2|$k} × {pow:5|$k}."), "پاسخ: {pow:2|$k} × {pow:5|$k}.", r)
        }
        addT("pf_20", "sum_distinct_primes", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(30L, 42L, 60L, 66L, 70L, 78L, 84L, 90L, 105L).random(r)
            val sum = fact(n).terms.sumOf { it.prime }
            q("pf_20", "sum_distinct_primes", DifficultyLevel.MEDIUM, "sdp:$n",
                "مجموع عوامل اول متمایز عدد $n چند است؟", "$n",
                "$sum",
                listOf("${sum + 2}", "${sum - 1}", "${sum + 1}"),
                listOf("عوامل اول متمایز: ${fact(n).terms.joinToString(" , ") { "${it.prime}" }}."), "مجموع = $sum.", r)
        }
        addT("pf_21", "trailing_zeros_fact", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(1, 5)
            val zeros = minOf(a, b)
            q("pf_21", "trailing_zeros_fact", DifficultyLevel.MEDIUM, "tzf:$a:$b",
                "عدد {pow:2|$a} × {pow:5|$b} به چند صفر ختم می‌شود؟", "{pow:2|$a} × {pow:5|$b}",
                "$zeros",
                listOf("${maxOf(a, b)}", "${a + b}", "${zeros + 1}").distinct().filter { it != "$zeros" },
                listOf("هر جفت 2 × 5 یک صفر می‌سازد؛ تعداد = کمینه($a, $b) = $zeros."), "پاسخ: $zeros صفر.", r)
        }
        addT("pf_22", "cube_check_fact", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(8L, 12L, 18L, 27L, 36L, 64L, 125L).random(r)
            val isCube = fact(n).terms.all { it.exponent % 3 == 0 }
            q("pf_22", "cube_check_fact", DifficultyLevel.MEDIUM, "ccf:$n",
                "با توجه به تجزیه ${fact(n).exponentialExpression}، آیا عدد $n مکعب کامل است؟", fact(n).exponentialExpression,
                if (isCube) "بله، چون همه توان‌ها مضرب 3 هستند" else "خیر، چون همه توان‌ها مضرب 3 نیستند",
                listOf(
                    if (isCube) "خیر، چون همه توان‌ها مضرب 3 نیستند" else "بله، چون همه توان‌ها مضرب 3 هستند",
                    "بله، چون عدد زوج است",
                    "نمی‌توان از روی تجزیه تشخیص داد"
                ),
                listOf("مکعب کامل زمانی است که تمام توان‌های عوامل اول مضرب 3 باشند."), if (isCube) "بله." else "خیر.", r)
        }

        // 8 HARD
        addT("pf_23", "gcd_from_fact", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(1, 4); val b1 = r.nextInt(1, 3)
            val a2 = r.nextInt(1, 4); val b2 = r.nextInt(1, 3)
            val gA = minOf(a1, a2); val gB = minOf(b1, b2)
            val gcd = (1L shl gA) * (if (gB == 1) 3L else 9L)
            q("pf_23", "gcd_from_fact", DifficultyLevel.HARD, "gf:$a1:$b1:$a2:$b2",
                "ب.م.م دو عدد A = {pow:2|$a1}×{pow:3|$b1} و B = {pow:2|$a2}×{pow:3|$b2} کدام است؟",
                "A = {pow:2|$a1}×{pow:3|$b1} , B = {pow:2|$a2}×{pow:3|$b2}",
                "$gcd",
                listOf("${gcd * 2}", "${gcd * 3}", "${gcd / 2}").distinct().filter { it != "$gcd" },
                listOf("در ب.م.م عوامل مشترک با کمترین توان: {pow:2|$gA} × {pow:3|$gB} = $gcd."), "پاسخ: $gcd.", r)
        }
        addT("pf_24", "lcm_from_fact", DifficultyLevel.HARD) { r ->
            val a1 = r.nextInt(1, 3); val b1 = r.nextInt(0, 2)
            val a2 = r.nextInt(1, 3); val b2 = r.nextInt(1, 2)
            val lA = maxOf(a1, a2); val lB = maxOf(b1, b2)
            val lcm = (1L shl lA) * (if (lB == 0) 1L else if (lB == 1) 3L else 9L)
            q("pf_24", "lcm_from_fact", DifficultyLevel.HARD, "lf:$a1:$b1:$a2:$b2",
                "ک.م.م دو عدد {pow:2|$a1}×{pow:3|$b1} و {pow:2|$a2}×{pow:3|$b2} چیست؟",
                "A = {pow:2|$a1}×{pow:3|$b1} , B = {pow:2|$a2}×{pow:3|$b2}",
                "$lcm",
                listOf("${lcm * 2}", "${lcm * 3}", "${maxOf(1L, lcm / 2)}").distinct().filter { it != "$lcm" },
                listOf("در ک.م.م تمام عوامل با بیشترین توان: {pow:2|$lA} × {pow:3|$lB} = $lcm."), "پاسخ: $lcm.", r)
        }
        addT("pf_25", "factorize_larger", DifficultyLevel.HARD) { r ->
            val n = listOf(140L, 150L, 168L, 180L, 196L, 210L, 225L, 240L, 250L, 300L, 360L).random(r)
            val f = fact(n)
            val wrongs = listOf(
                f.terms.joinToString(" × ") { "${it.prime}^${it.exponent + 1}" },
                "2 × ${n / 2}",
                "${f.flatExpression} × 2"
            ).distinct().filter { it != f.exponentialExpression }
            q("pf_25", "factorize_larger", DifficultyLevel.HARD, "fl:$n",
                "تجزیه توانی عدد $n به عوامل اول کدام است؟", "$n",
                f.exponentialExpression,
                wrongs,
                listOf("تجزیه کامل: ${f.flatExpression} = ${f.exponentialExpression}."), "پاسخ: ${f.exponentialExpression}.", r)
        }
        addT("pf_26", "smallest_with_primes", DifficultyLevel.HARD) { r ->
            val chosen = smallPrimes.take(5).shuffled(r).take(3).sorted()
            val prod = chosen.fold(1L) { acc, v -> acc * v }
            q("pf_26", "smallest_with_primes", DifficultyLevel.HARD, "swp:${chosen.joinToString(",")}",
                "کوچک‌ترین عدد طبیعی که عوامل اول آن دقیقاً ${chosen.joinToString("، ")} باشند کدام است؟", null,
                "$prod",
                listOf("${prod * 2}", "${chosen.sum()}", "${prod + chosen.first()}"),
                listOf("هر عامل را با توان 1 ضرب می‌کنیم: ${chosen.joinToString(" × ")} = $prod."), "پاسخ: $prod.", r)
        }
        addT("pf_27", "exponent_after_mult", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 4)
            val c = a + b
            q("pf_27", "exponent_after_mult", DifficultyLevel.HARD, "eam:$a:$b",
                "در تجزیه حاصل‌ضرب {pow:2|$a}×3 در {pow:2|$b}×5، توان عامل 2 چیست؟",
                "({pow:2|$a}×3) × ({pow:2|$b}×5)",
                "$c",
                listOf("${a * b}", "${maxOf(a, b)}", "${c + 1}"),
                listOf("توان‌های پایه یکسان جمع می‌شوند: $a + $b = $c."), "پاسخ: $c.", r)
        }
        addT("pf_28", "make_divisible_by_prime", DifficultyLevel.HARD) { r ->
            val p = listOf(3L, 5L, 7L).random(r)
            val k = r.nextInt(1, 4)
            val n = (1L shl k) * p * p
            q("pf_28", "make_divisible_by_prime", DifficultyLevel.HARD, "mdp:$n:$p",
                "عدد $n بر چه بیشترین توانی از $p بخش‌پذیر است؟", "$n = {pow:2|$k} × {pow:$p|2}",
                "{pow:$p|2}",
                listOf("$p", "{pow:$p|3}", "1"),
                listOf("توان $p در تجزیه $n برابر 2 است."), "بیشترین توان برابر {pow:$p|2} است.", r)
        }
        addT("pf_29", "odd_divisors_from_fact", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 3)
            val c = r.nextInt(1, 2)
            val n = (1L shl a) * (if (b == 1) 3L else 9L) * 5L
            val oddCnt = (b + 1) * (c + 1)
            q("pf_29", "odd_divisors_from_fact", DifficultyLevel.HARD, "odf:$n",
                "عدد $n = {pow:2|$a}×{pow:3|$b}×5 چند شمارنده فرد دارد؟", "{pow:2|$a}×{pow:3|$b}×5",
                "$oddCnt",
                listOf("${(a + 1) * oddCnt}", "${oddCnt + 1}", "${maxOf(1, oddCnt - 1)}"),
                listOf("عامل 2 را کنار می‌گذاریم: ($b + 1)(1 + 1) = $oddCnt."), "پاسخ: $oddCnt شمارنده فرد.", r)
        }
        addT("pf_30", "divide_to_make_square", DifficultyLevel.HARD) { r ->
            val n = listOf(18L, 27L, 45L, 50L, 72L, 75L, 98L, 108L, 147L).random(r)
            val div = fact(n).terms.filter { it.exponent % 2 == 1 }.fold(1L) { acc, t -> acc * t.prime }
            val sq = n / div
            q("pf_30", "divide_to_make_square", DifficultyLevel.HARD, "dms:$n",
                "عدد $n را بر چه کوچک‌ترین عدد طبیعی تقسیم کنیم تا مربع کامل ($sq) به دست آید؟", "$n = ${fact(n).exponentialExpression}",
                "$div",
                listOf("${div * 2}", "${div + 1}", "${sq}").distinct().filter { it != "$div" },
                listOf("عوامل با توان فرد را جدا می‌کنیم: تقسیم بر $div."), "پاسخ: $div.", r)
        }
    }
}
