package com.r.m.f.r.feature.reference.prime

import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_6 (moduleKey = "level6_prime_numbers"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object PrimeNumbersPracticeTemplates {
    const val MODULE_KEY = "level6_prime_numbers"

    private val primesUnder100 = (2L..100L).filter { NumberTheoryEngine.isPrime(it) }
    private val compositesUnder100 = (4L..100L).filter { !NumberTheoryEngine.isPrime(it) }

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
        addT("pr_01", "pick_prime", DifficultyLevel.EASY) { r ->
            val p = primesUnder100.filter { it < 50 }.random(r)
            val bads = compositesUnder100.filter { it < 50 }.shuffled(r).take(3)
            q("pr_01", "pick_prime", DifficultyLevel.EASY, "pp:$p:${bads.sorted()}",
                "کدام یک از اعداد زیر اول است؟", null, "$p", bads.map { "$it" },
                listOf("عدد $p دقیقاً دو شمارنده مثبت (1 و خودش) دارد."), "$p عدد اول است.", r)
        }
        addT("pr_02", "smallest_prime", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("pr_02", "smallest_prime", DifficultyLevel.EASY, "sp:$v",
                "کوچک‌ترین عدد اول کدام عدد است؟", null, "2", listOf("1", "0", "3"),
                listOf("عدد 1 نه اول است و نه مرکب.", "کوچک‌ترین و تنها عدد اول زوج عدد 2 است."), "پاسخ: 2.", r)
        }
        addT("pr_03", "even_prime", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("pr_03", "even_prime", DifficultyLevel.EASY, "ep:$v",
                "کدام عدد تنها عدد اول زوج است؟", null, "2", listOf("4", "0", "6"),
                listOf("هر عدد زوج بزرگ‌تر از 2 حداقل بر 2 بخش‌پذیر است."), "پاسخ: 2.", r)
        }
        addT("pr_04", "one_rule", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("pr_04", "one_rule", DifficultyLevel.EASY, "or:$v",
                "وضعیت عدد 1 از نظر اول یا مرکب بودن چیست؟", "1",
                "نه اول است و نه مرکب", listOf("اول است", "مرکب است", "هم اول و هم مرکب"),
                listOf("عدد 1 تنها یک شمارنده مثبت دارد."), "نه اول است و نه مرکب.", r)
        }
        addT("pr_05", "divisor_count", DifficultyLevel.EASY) { r ->
            val p = primesUnder100.random(r)
            q("pr_05", "divisor_count", DifficultyLevel.EASY, "dc:$p",
                "عدد اول $p دقیقاً چند شمارنده طبیعی دارد؟", "$p", "2", listOf("1", "3", "4"),
                listOf("هر عدد اول فقط بر 1 و خودش بخش‌پذیر است."), "دقیقاً 2 شمارنده.", r)
        }
        addT("pr_06", "next_prime", DifficultyLevel.EASY) { r ->
            val idx = r.nextInt(0, 12)
            val a = primesUnder100[idx]
            val b = primesUnder100[idx + 1]
            q("pr_06", "next_prime", DifficultyLevel.EASY, "np:$a",
                "اولین عدد اول بعد از $a کدام است؟", "$a < ?", "$b",
                listOf("${b + 1}", "${b + 2}", "${a + 1}").distinct().filter { it != "$b" },
                listOf("اعداد بین $a و $b مرکب‌اند."), "اولین عدد اول بعد از $a برابر $b است.", r)
        }
        addT("pr_07", "prev_prime", DifficultyLevel.EASY) { r ->
            val idx = r.nextInt(2, 14)
            val a = primesUnder100[idx]
            val b = primesUnder100[idx - 1]
            q("pr_07", "prev_prime", DifficultyLevel.EASY, "prp:$a",
                "بزرگ‌ترین عدد اول کمتر از $a کدام است؟", "? < $a", "$b",
                listOf("${b - 1}", "${a - 1}", "${b - 2}").distinct().filter { it != "$b" },
                listOf("عدد $b اول است و بعد از آن تا $a عدد اول دیگری نیست."), "پاسخ: $b.", r)
        }
        addT("pr_08", "is_prime_check", DifficultyLevel.EASY) { r ->
            val n = (10L..45L).random(r)
            val ok = NumberTheoryEngine.isPrime(n)
            q("pr_08", "is_prime_check", DifficultyLevel.EASY, "ipc:$n",
                "آیا عدد $n یک عدد اول است؟", null,
                if (ok) "بله، اول است" else "خیر، مرکب است",
                listOf(if (ok) "خیر، مرکب است" else "بله، اول است", "نه اول و نه مرکب", "قابل تشخیص نیست"),
                listOf("بررسی مقسوم‌علیه‌ها نشان می‌دهد $n ${if (ok) "فقط بر 1 و خودش بخش‌پذیر است" else "شمارنده غیربدیهی دارد"}."),
                if (ok) "$n عدد اول است." else "$n مرکب است.", r)
        }
        addT("pr_09", "not_prime", DifficultyLevel.EASY) { r ->
            val bad = compositesUnder100.filter { it in 9..49 && it % 2L == 1L }.random(r)
            val goods = primesUnder100.filter { it in 5..50 }.shuffled(r).take(3)
            q("pr_09", "not_prime", DifficultyLevel.EASY, "ntp:$bad:${goods.sorted()}",
                "کدام یک از اعداد زیر اول نیست؟", null, "$bad", goods.map { "$it" },
                listOf("هر عدد فرد لزوماً اول نیست؛ $bad مرکب است."), "$bad عدد اول نیست.", r)
        }
        addT("pr_10", "sum_two_primes", DifficultyLevel.EASY) { r ->
            val p1 = primesUnder100.take(8).random(r)
            val p2 = primesUnder100.take(8).random(r)
            val s = p1 + p2
            q("pr_10", "sum_two_primes", DifficultyLevel.EASY, "s2p:$p1:$p2",
                "جمع دو عدد اول $p1 و $p2 چند است؟", "$p1 + $p2", "$s",
                listOf("${s + 1}", "${s - 1}", "${s + 2}"),
                listOf("$p1 + $p2 = $s."), "پاسخ: $s.", r)
        }
        addT("pr_11", "primes_in_10", DifficultyLevel.EASY) { r ->
            val start = listOf(1L, 10L, 20L, 30L, 40L, 50L).random(r)
            val end = start + 10L
            val cnt = (start..end).count { NumberTheoryEngine.isPrime(it) }
            q("pr_11", "primes_in_10", DifficultyLevel.EASY, "p10:$start",
                "بین $start تا $end چند عدد اول وجود دارد؟", null, "$cnt",
                listOf("${cnt + 1}", "${maxOf(0, cnt - 1)}", "${cnt + 2}"),
                listOf("اعداد اول این بازه: ${(start..end).filter { NumberTheoryEngine.isPrime(it) }}."), "تعداد = $cnt.", r)
        }
        addT("pr_12", "prime_div_list", DifficultyLevel.EASY) { r ->
            val p = primesUnder100.random(r)
            q("pr_12", "prime_div_list", DifficultyLevel.EASY, "pdl:$p",
                "مجموعه شمارنده‌های طبیعی عدد $p کدام است؟", null,
                "{1, $p}", listOf("{$p}", "{1, 2, $p}", "{0, 1, $p}"),
                listOf("شمارنده‌های عدد اول تنها 1 و خودش هستند."), "پاسخ: {1, $p}.", r)
        }

        // 10 MEDIUM
        addT("pr_13", "pick_prime_big", DifficultyLevel.MEDIUM) { r ->
            val p = primesUnder100.filter { it >= 50 }.random(r)
            val bads = compositesUnder100.filter { it >= 50 && it % 2L == 1L }.shuffled(r).take(3)
            q("pr_13", "pick_prime_big", DifficultyLevel.MEDIUM, "ppb:$p:${bads.sorted()}",
                "از بین اعداد فرد زیر کدام یک اول است؟", null, "$p", bads.map { "$it" },
                listOf("$p بر هیچ عدد اول کوچک‌تر از جذرش بخش‌پذیر نیست."), "$p عدد اول است.", r)
        }
        addT("pr_14", "count_primes_range", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(1, 30).toLong()
            val end = start + r.nextInt(15, 25).toLong()
            val list = (start..end).filter { NumberTheoryEngine.isPrime(it) }
            q("pr_14", "count_primes_range", DifficultyLevel.MEDIUM, "cpr:$start:$end",
                "از $start تا $end (شامل دو سر) چند عدد اول داریم؟", null, "${list.size}",
                listOf("${list.size + 1}", "${maxOf(0, list.size - 1)}", "${list.size + 2}"),
                listOf("اعداد اول: ${list.joinToString(", ")}."), "دقیقاً ${list.size} عدد اول.", r)
        }
        addT("pr_15", "trap_51_57_91", DifficultyLevel.MEDIUM) { r ->
            val traps = listOf(51L to "3 × 17", 57L to "3 × 19", 87L to "3 × 29", 91L to "7 × 13", 93L to "3 × 31")
            val (n, fac) = traps.random(r)
            val p = primesUnder100.filter { it > 50 }.random(r)
            q("pr_15", "trap_51_57_91", DifficultyLevel.MEDIUM, "trp:$n",
                "کدام عدد مرکب است و ممکن است اشتباهی اول فرض شود؟", null, "$n",
                listOf("$p", "53", "59", "61").distinct().filter { it != "$n" },
                listOf("$n = $fac، پس مرکب است!"), "عدد $n مرکب است.", r)
        }
        addT("pr_16", "twin_primes", DifficultyLevel.MEDIUM) { r ->
            val twins = listOf(3 to 5, 5 to 7, 11 to 13, 17 to 19, 29 to 31, 41 to 43, 59 to 61, 71 to 73)
            val (a, b) = twins.random(r)
            q("pr_16", "twin_primes", DifficultyLevel.MEDIUM, "tw:$a",
                "دو عدد اول دوقلو (با اختلاف 2) که کوچک‌ترشان $a است کدام زوج‌اند؟", "$a , ?",
                "$a و $b", listOf("$a و ${a + 1}", "$a و ${a + 4}", "${a + 1} و ${b + 1}"),
                listOf("اعداد اول دوقلو دو عدد اول با اختلاف دقیقاً 2 هستند."), "پاسخ: $a و $b.", r)
        }
        addT("pr_17", "last_digit_prime", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(1, 5)
            q("pr_17", "last_digit_prime", DifficultyLevel.MEDIUM, "ldp:$k",
                "رقم یکان هیچ عدد اول بزرگ‌تر از 5 کدام نمی‌تواند باشد؟", null,
                "5 (یا زوج)", listOf("1", "3", "7", "9"),
                listOf("اعداد ختم به 0، 2، 4، 6، 8 بر 2 و ختم به 5 بر 5 بخش‌پذیرند."), "پاسخ: 5 (یا زوج).", r)
        }
        addT("pr_18", "sum_first_n_primes", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(3, 7)
            val list = primesUnder100.take(n)
            val s = list.sum()
            q("pr_18", "sum_first_n_primes", DifficultyLevel.MEDIUM, "sfn:$n",
                "مجموع $n عدد اول اول (از 2 به بعد) چند است؟", list.joinToString(" + "), "$s",
                listOf("${s + 1}", "${s - 2}", "${s + 3}"),
                listOf("اعداد: ${list.joinToString(", ")} ← مجموع = $s."), "پاسخ: $s.", r)
        }
        addT("pr_19", "two_digit_min_max", DifficultyLevel.MEDIUM) { r ->
            val isMin = r.nextBoolean()
            val ans = if (isMin) "11" else "97"
            val prompt = if (isMin) "کوچک‌ترین عدد اول دورقمی کدام است؟" else "بزرگ‌ترین عدد اول دورقمی کدام است؟"
            q("pr_19", "two_digit_min_max", DifficultyLevel.MEDIUM, "td:$isMin",
                prompt, null, ans,
                if (isMin) listOf("10", "13", "12") else listOf("99", "91", "93"),
                listOf(if (isMin) "10 زوج و مرکب است؛ پس 11 کوچک‌ترین است." else "99، 98، 96، 95، 93، 91 همگی مرکب‌اند؛ پس 97 بزرگ‌ترین است."),
                "پاسخ: $ans.", r)
        }
        addT("pr_20", "prime_product_odd", DifficultyLevel.MEDIUM) { r ->
            val p1 = primesUnder100.filter { it in 3..13 }.random(r)
            val p2 = primesUnder100.filter { it in 3..13 }.random(r)
            val prod = p1 * p2
            q("pr_20", "prime_product_odd", DifficultyLevel.MEDIUM, "ppo:$p1:$p2",
                "عدد $prod از ضرب دو عدد اول $p1 و $p2 ساخته شده. آیا $prod اول است؟", "$p1 × $p2 = $prod",
                "خیر، مرکب است", listOf("بله، اول است", "نه اول و نه مرکب", "فقط اگر $p1 = $p2 باشد اول است"),
                listOf("حاصل‌ضرب دو عدد اول همیشه شمارنده‌های غیربدیهی دارد."), "$prod مرکب است.", r)
        }
        addT("pr_21", "check_limit", DifficultyLevel.MEDIUM) { r ->
            val lim = listOf(49, 64, 81, 100, 121).random(r)
            val rt = kotlin.math.sqrt(lim.toDouble()).toInt()
            q("pr_21", "check_limit", DifficultyLevel.MEDIUM, "chl:$lim",
                "برای بررسی اول بودن عدد $lim، حداکثر تا کدام عدد نیاز است تقسیم را امتحان کنیم؟", "√$lim",
                "$rt", listOf("${lim / 2}", "${rt + 3}", "${rt - 1}"),
                listOf("کافی است تا جذر عدد (√$lim = $rt) مقسوم‌علیه‌ها را بررسی کنیم."), "پاسخ: $rt.", r)
        }
        addT("pr_22", "goldbach_pair", DifficultyLevel.MEDIUM) { r ->
            val pairs = listOf(10 to (3 to 7), 12 to (5 to 7), 14 to (3 to 11), 16 to (5 to 11), 18 to (7 to 11), 20 to (7 to 13))
            val (even, p) = pairs.random(r)
            q("pr_22", "goldbach_pair", DifficultyLevel.MEDIUM, "gb:$even",
                "عدد زوج $even برابر مجموع کدام جفت عدد اول است؟", "? + ? = $even",
                "${p.first} + ${p.second}", listOf("1 + ${even - 1}", "2 + ${even - 2}", "4 + ${even - 4}"),
                listOf("هر دو عدد ${p.first} و ${p.second} اول هستند و مجموعشان $even است."), "پاسخ: ${p.first} + ${p.second}.", r)
        }

        // 8 HARD
        addT("pr_23", "coprime_check", DifficultyLevel.HARD) { r ->
            val goods = listOf(8 to 15, 9 to 14, 10 to 21, 12 to 25, 14 to 15)
            val (a, b) = goods.random(r)
            q("pr_23", "coprime_check", DifficultyLevel.HARD, "cp:$a:$b",
                "دو عدد $a و $b چه رابطه‌ای دارند؟", "ب.م.م($a, $b) = 1",
                "نسبت به هم اول‌اند", listOf("هر دو اول‌اند", "یکی بر دیگری بخش‌پذیر است", "ب.م.م آن‌ها 2 است"),
                listOf("تنها شمارنده مشترک $a و $b عدد 1 است."), "نسبت به هم اول‌اند.", r)
        }
        addT("pr_24", "prime_over_100", DifficultyLevel.HARD) { r ->
            val p = listOf(101L, 103L, 107L, 109L, 113L).random(r)
            val bads = listOf(105L, 111L, 115L, 117L, 119L, 121L).shuffled(r).take(3)
            q("pr_24", "prime_over_100", DifficultyLevel.HARD, "p100:$p:${bads.sorted()}",
                "کدام یک از اعداد سه‌رقمی زیر اول است؟", null, "$p", bads.map { "$it" },
                listOf("بررسی تقسیم بر 2، 3، 5، 7 و 11 نشان می‌دهد $p اول است."), "$p عدد اول است.", r)
        }
        addT("pr_25", "sum_two_primes_odd", DifficultyLevel.HARD) { r ->
            val p = primesUnder100.filter { it in 5..31 }.random(r)
            val sum = 2 + p
            q("pr_25", "sum_two_primes_odd", DifficultyLevel.HARD, "spod:$sum",
                "مجموع دو عدد اول برابر عدد فرد $sum شده است. یکی از آن دو عدد حتماً کدام است؟", "p₁ + p₂ = $sum",
                "2", listOf("3", "5", "7"),
                listOf("جمع دو عدد فرد همواره زوج است؛ پس یکی از دو عدد اول باید زوج یعنی 2 باشد."), "حتماً 2.", r)
        }
        addT("pr_26", "div_of_p_sq", DifficultyLevel.HARD) { r ->
            val p = primesUnder100.filter { it <= 19 }.random(r)
            q("pr_26", "div_of_p_sq", DifficultyLevel.HARD, "psq:$p",
                "مربع عدد اول $p (یعنی ${p * p}) دقیقاً چند شمارنده طبیعی دارد؟", "$p²",
                "3", listOf("2", "4", "1"),
                listOf("شمارنده‌ها عبارتند از 1، $p و ${p * p}."), "دقیقاً 3 شمارنده.", r)
        }
        addT("pr_27", "prime_count_under_50", DifficultyLevel.HARD) { r ->
            val lim = listOf(20L, 30L, 40L, 50L).random(r)
            val cnt = primesUnder100.count { it <= lim }
            q("pr_27", "prime_count_under_50", DifficultyLevel.HARD, "pcu:$lim",
                "تعداد اعداد اول کوچک‌تر یا مساوی $lim چند تا است؟", null, "$cnt",
                listOf("${cnt + 1}", "${cnt - 1}", "${cnt + 2}"),
                listOf("اعداد اول تا $lim: ${primesUnder100.filter { it <= lim }.joinToString(", ")}."), "دقیقاً $cnt عدد اول.", r)
        }
        addT("pr_28", "prime_gap", DifficultyLevel.HARD) { r ->
            val idx = r.nextInt(4, 15)
            val a = primesUnder100[idx]
            val b = primesUnder100[idx + 1]
            val gap = b - a
            q("pr_28", "prime_gap", DifficultyLevel.HARD, "pg:$a",
                "اختلاف عدد اول $a با عدد اول بعدی‌اش ($b) چند است؟", "$b − $a", "$gap",
                listOf("${gap + 2}", "${maxOf(1L, gap - 1)}", "${gap + 1}"),
                listOf("$b − $a = $gap."), "پاسخ: $gap.", r)
        }
        addT("pr_29", "composite_from_prime_rule", DifficultyLevel.HARD) { r ->
            val n = listOf(111L, 119L, 121L, 133L, 143L, 169L).random(r)
            val pair = NumberTheoryEngine.findFirstNontrivialFactorPair(n)!!
            q("pr_29", "composite_from_prime_rule", DifficultyLevel.HARD, "cfp:$n",
                "کدام ضرب ثابت می‌کند عدد $n اول نیست؟", "$n = ? × ?",
                "${pair.first} × ${pair.second}",
                listOf("${pair.first + 1} × ${pair.second}", "${pair.first} × ${pair.second + 1}", "1 × $n"),
                listOf("${pair.first} × ${pair.second} = $n."), "پاسخ: ${pair.first} × ${pair.second}.", r)
        }
        addT("pr_30", "twin_sum", DifficultyLevel.HARD) { r ->
            val twins = listOf(5 to 7, 11 to 13, 17 to 19, 29 to 31, 41 to 43)
            val (a, b) = twins.random(r)
            val s = a + b
            q("pr_30", "twin_sum", DifficultyLevel.HARD, "tws:$a",
                "مجموع دو عدد اول دوقلو برابر $s است. آن دو عدد کدامند؟", "p + (p + 2) = $s",
                "$a و $b", listOf("${a - 1} و ${b + 1}", "${a + 1} و ${b + 1}", "${a - 2} و $a"),
                listOf("2p + 2 = $s ← p = $a و p + 2 = $b."), "پاسخ: $a و $b.", r)
        }
    }
}
