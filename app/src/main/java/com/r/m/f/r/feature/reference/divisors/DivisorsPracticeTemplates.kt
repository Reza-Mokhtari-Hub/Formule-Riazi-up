package com.r.m.f.r.feature.reference.divisors

import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_7 (moduleKey = "level7_divisors"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object DivisorsPracticeTemplates {
    const val MODULE_KEY = "level7_divisors"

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
        addT("dv_01", "div_count", DifficultyLevel.EASY) { r ->
            val n = listOf(6L, 8L, 10L, 12L, 14L, 15L, 16L, 18L, 20L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n)
            q("dv_01", "div_count", DifficultyLevel.EASY, "dc:$n",
                "عدد $n دقیقاً چند شمارنده طبیعی دارد؟", null, "${divs.size}",
                listOf("${divs.size + 1}", "${maxOf(1, divs.size - 1)}", "${divs.size + 2}"),
                listOf("شمارنده‌های $n: ${divs.joinToString(", ")}."), "دقیقاً ${divs.size} شمارنده.", r)
        }
        addT("dv_02", "is_divisor", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(2, 10)
            val n = d * r.nextInt(3, 12)
            val bads = (2..15).filter { n % it != 0 }.shuffled(r).take(3)
            q("dv_02", "is_divisor", DifficultyLevel.EASY, "id:$n:$d:${bads.sorted()}",
                "کدام یک از اعداد زیر شمارنده عدد $n است؟", null, "$d", bads.map { "$it" },
                listOf("$n ÷ $d = ${n / d} (باقی‌مانده صفر)."), "$d شمارنده $n است.", r)
        }
        addT("dv_03", "not_divisor", DifficultyLevel.EASY) { r ->
            val n = listOf(12, 18, 20, 24, 30, 36).random(r)
            val goods = NumberTheoryEngine.findDivisors(n.toLong()).filter { it in 2..12 }.shuffled(r).take(3)
            val bad = (2..11).first { n % it != 0 }
            q("dv_03", "not_divisor", DifficultyLevel.EASY, "nd:$n:$bad:${goods.sorted()}",
                "کدام عدد شمارنده $n نیست؟", null, "$bad", goods.map { "$it" },
                listOf("$n ÷ $bad باقی‌مانده ${n % bad} دارد."), "$bad شمارنده $n نیست.", r)
        }
        addT("dv_04", "smallest_div", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(2, 99)
            q("dv_04", "smallest_div", DifficultyLevel.EASY, "sd:$n",
                "کوچک‌ترین شمارنده طبیعی عدد $n کدام است؟", null, "1", listOf("0", "2", "$n"),
                listOf("عدد 1 شمارنده همه اعداد طبیعی است."), "پاسخ: 1.", r)
        }
        addT("dv_05", "largest_div", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(3, 99)
            q("dv_05", "largest_div", DifficultyLevel.EASY, "ld:$n",
                "بزرگ‌ترین شمارنده طبیعی عدد $n کدام است؟", null, "$n", listOf("${n / 2}", "1", "${n - 1}"),
                listOf("بزرگ‌ترین شمارنده هر عدد طبیعی خودش است."), "پاسخ: $n.", r)
        }
        addT("dv_06", "div_pair", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            val n = a * b
            q("dv_06", "div_pair", DifficultyLevel.EASY, "dp:$n:$a",
                "در جفت شمارنده‌های عدد $n، هم‌زوج عدد $a کدام عدد است؟", "$a × ? = $n",
                "$b", listOf("${b + 1}", "${maxOf(1, b - 1)}", "${a + b}"),
                listOf("$n ÷ $a = $b."), "پاسخ: $b.", r)
        }
        addT("dv_07", "list_divs_small", DifficultyLevel.EASY) { r ->
            val n = listOf(4L, 6L, 8L, 9L, 10L, 14L, 15L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n)
            val correct = "{${divs.joinToString(", ")}}"
            q("dv_07", "list_divs_small", DifficultyLevel.EASY, "lds:$n",
                "مجموعه کامل شمارنده‌های طبیعی عدد $n کدام است؟", null, correct,
                listOf("{${divs.drop(1).joinToString(", ")}}", "{${divs.dropLast(1).joinToString(", ")}}", "{1, $n}"),
                listOf("همه اعدادی که $n بر آن‌ها بخش‌پذیر است."), "پاسخ: $correct.", r)
        }
        addT("dv_08", "prime_div_count", DifficultyLevel.EASY) { r ->
            val p = listOf(7, 11, 13, 17, 19, 23, 29, 31).random(r)
            q("dv_08", "prime_div_count", DifficultyLevel.EASY, "pdc:$p",
                "عدد $p دقیقاً چند شمارنده طبیعی دارد؟", null, "2", listOf("1", "3", "4"),
                listOf("$p عدد اول است؛ پس فقط 1 و خودش شمارنده‌اش هستند."), "پاسخ: 2.", r)
        }
        addT("dv_09", "sum_divs_small", DifficultyLevel.EASY) { r ->
            val n = listOf(4L, 6L, 8L, 9L, 10L, 12L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n)
            val s = divs.sum()
            q("dv_09", "sum_divs_small", DifficultyLevel.EASY, "sumd:$n",
                "مجموع شمارنده‌های طبیعی عدد $n چند است؟", divs.joinToString(" + "), "$s",
                listOf("${s + 1}", "${s - 1}", "${s + 2}"),
                listOf("شمارنده‌ها: ${divs.joinToString(", ")} ← مجموع = $s."), "پاسخ: $s.", r)
        }
        addT("dv_10", "even_divs_count", DifficultyLevel.EASY) { r ->
            val n = listOf(6L, 8L, 10L, 12L, 14L, 16L, 18L, 20L).random(r)
            val evenDivs = NumberTheoryEngine.findDivisors(n).filter { it % 2L == 0L }
            q("dv_10", "even_divs_count", DifficultyLevel.EASY, "edc:$n",
                "عدد $n چند شمارنده زوج دارد؟", null, "${evenDivs.size}",
                listOf("${evenDivs.size + 1}", "${maxOf(0, evenDivs.size - 1)}", "${evenDivs.size + 2}"),
                listOf("شمارنده‌های زوج: ${evenDivs.joinToString(", ")}."), "دقیقاً ${evenDivs.size} شمارنده زوج.", r)
        }
        addT("dv_11", "odd_divs_count", DifficultyLevel.EASY) { r ->
            val n = listOf(9L, 12L, 15L, 18L, 20L, 24L).random(r)
            val oddDivs = NumberTheoryEngine.findDivisors(n).filter { it % 2L == 1L }
            q("dv_11", "odd_divs_count", DifficultyLevel.EASY, "odc:$n",
                "عدد $n چند شمارنده فرد دارد؟", null, "${oddDivs.size}",
                listOf("${oddDivs.size + 1}", "${maxOf(0, oddDivs.size - 1)}", "${oddDivs.size + 2}"),
                listOf("شمارنده‌های فرد: ${oddDivs.joinToString(", ")}."), "دقیقاً ${oddDivs.size} شمارنده فرد.", r)
        }
        addT("dv_12", "one_div_count", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("dv_12", "one_div_count", DifficultyLevel.EASY, "1dc:$v",
                "کدام عدد طبیعی دقیقاً یک شمارنده دارد؟", null, "1", listOf("2", "0", "3"),
                listOf("فقط عدد 1 دارای یک شمارنده (خودش) است."), "پاسخ: 1.", r)
        }

        // 10 MEDIUM
        addT("dv_13", "div_count_med", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(24L, 28L, 30L, 32L, 36L, 40L, 42L, 45L, 48L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n)
            q("dv_13", "div_count_med", DifficultyLevel.MEDIUM, "dcm:$n",
                "تعداد کل شمارنده‌های طبیعی عدد $n چند است؟", null, "${divs.size}",
                listOf("${divs.size + 1}", "${maxOf(1, divs.size - 1)}", "${divs.size + 2}"),
                listOf("شمارنده‌ها: ${divs.joinToString(", ")}."), "پاسخ: ${divs.size}.", r)
        }
        addT("dv_14", "common_divs_count", DifficultyLevel.MEDIUM) { r ->
            val pairs = listOf(12L to 18L, 16L to 24L, 18L to 24L, 20L to 30L, 24L to 36L)
            val (a, b) = pairs.random(r)
            val g = java.math.BigInteger.valueOf(a).gcd(java.math.BigInteger.valueOf(b)).toLong()
            val cDivs = NumberTheoryEngine.findDivisors(g)
            q("dv_14", "common_divs_count", DifficultyLevel.MEDIUM, "cdc:$a:$b",
                "تعداد شمارنده‌های مشترک دو عدد $a و $b چند است؟", "ب.م.م($a, $b) = $g", "${cDivs.size}",
                listOf("${cDivs.size + 1}", "${maxOf(1, cDivs.size - 1)}", "${cDivs.size + 2}"),
                listOf("شمارنده‌های مشترک همان شمارنده‌های ب.م.م ($g) هستند: ${cDivs.joinToString(", ")}."), "پاسخ: ${cDivs.size}.", r)
        }
        addT("dv_15", "largest_proper_div", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(18L, 24L, 27L, 30L, 35L, 36L, 45L, 49L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n)
            val properMax = divs[divs.size - 2]
            q("dv_15", "largest_proper_div", DifficultyLevel.MEDIUM, "lpd:$n",
                "بزرگ‌ترین شمارنده عدد $n (غیر از خودش) کدام است؟", null, "$properMax",
                listOf("$n", "${divs.getOrElse(divs.size - 3) { 1L }}", "${properMax + 1}").distinct().filter { it != "$properMax" },
                listOf("شمارنده‌ها: ${divs.joinToString(", ")}."), "پاسخ: $properMax.", r)
        }
        addT("dv_16", "factor_pairs_count", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(16L, 24L, 28L, 32L, 36L, 40L, 48L, 50L).random(r)
            val pairs = NumberTheoryEngine.findFactorPairs(n)
            q("dv_16", "factor_pairs_count", DifficultyLevel.MEDIUM, "fpc:$n",
                "مستطیلی با مساحت $n و اضلاع طبیعی به چند شکل متفاوت قابل رسم است؟", null, "${pairs.size}",
                listOf("${pairs.size + 1}", "${maxOf(1, pairs.size - 1)}", "${pairs.size + 2}"),
                listOf("هر جفت شمارنده یک مستطیل می‌سازد: ${pairs.size} حالت."), "پاسخ: ${pairs.size} شکل.", r)
        }
        addT("dv_17", "perfect_square_odd_divs", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(3, 10)
            val n = k * k
            q("dv_17", "perfect_square_odd_divs", DifficultyLevel.MEDIUM, "psod:$n",
                "تعداد شمارنده‌های طبیعی مربع کامل $n زوج است یا فرد؟", "$n = $k²",
                "فرد", listOf("زوج", "همیشه 2", "همیشه 4"),
                listOf("مربع‌های کامل تنها اعدادی هستند که تعداد شمارنده‌هایشان فرد است."), "پاسخ: فرد.", r)
        }
        addT("dv_18", "div_count_formula", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 4)
            val b = r.nextInt(1, 4)
            val cnt = (a + 1) * (b + 1)
            q("dv_18", "div_count_formula", DifficultyLevel.MEDIUM, "dcf:$a:$b",
                "عددی با تجزیه {pow:2|$a} × {pow:3|$b} دقیقاً چند شمارنده طبیعی دارد؟", "($a + 1) × ($b + 1)",
                "$cnt", listOf("${a * b}", "${cnt + 1}", "${a + b + 1}"),
                listOf("به هر توان 1 واحد اضافه کرده و ضرب می‌کنیم: ${a + 1} × ${b + 1} = $cnt."), "پاسخ: $cnt.", r)
        }
        addT("dv_19", "proper_divs_sum", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(6L, 12L, 16L, 20L, 28L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n).dropLast(1)
            val s = divs.sum()
            q("dv_19", "proper_divs_sum", DifficultyLevel.MEDIUM, "pds:$n",
                "مجموع شمارنده‌های حقیقی (به‌جز خودش) عدد $n کدام است؟", divs.joinToString(" + "), "$s",
                listOf("${s + n}", "${s + 1}", "${s - 2}"),
                listOf("شمارنده‌ها غیر از $n: ${divs.joinToString(", ")} ← مجموع = $s."), "پاسخ: $s.", r)
        }
        addT("dv_20", "prime_divisors_of_n", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(12L, 18L, 20L, 24L, 30L, 36L, 42L, 60L).random(r)
            val pDivs = NumberTheoryEngine.findDivisors(n).filter { NumberTheoryEngine.isPrime(it) }
            q("dv_20", "prime_divisors_of_n", DifficultyLevel.MEDIUM, "pdon:$n",
                "تعداد شمارنده‌های «اول» عدد $n چند است؟", null, "${pDivs.size}",
                listOf("${pDivs.size + 1}", "${pDivs.size + 2}", "${maxOf(1, pDivs.size - 1)}"),
                listOf("شمارنده‌های اول $n: ${pDivs.joinToString(", ")}."), "دقیقاً ${pDivs.size} شمارنده اول.", r)
        }
        addT("dv_21", "missing_in_list", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(12L, 16L, 18L, 20L, 24L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n)
            val missing = divs[r.nextInt(1, divs.size - 1)]
            val shown = divs.filter { it != missing }
            q("dv_21", "missing_in_list", DifficultyLevel.MEDIUM, "mil:$n:$missing",
                "در فهرست شمارنده‌های $n (${shown.joinToString(", ")}) کدام عدد جا افتاده است؟", null,
                "$missing", listOf("${missing + 1}", "${missing + 2}", "${n - 1}").distinct().filter { it != "$missing" },
                listOf("فهرست کامل: ${divs.joinToString(", ")}."), "عدد جاافتاده $missing است.", r)
        }
        addT("dv_22", "share_items", DifficultyLevel.MEDIUM) { r ->
            val n = listOf(12L, 15L, 18L, 20L, 24L).random(r)
            val cnt = NumberTheoryEngine.findDivisors(n).size
            q("dv_22", "share_items", DifficultyLevel.MEDIUM, "shr:$n",
                "$n مداد را به چند حالت مختلف می‌توان به‌طور مساوی در بسته‌های هم‌اندازه قرار داد؟", null,
                "$cnt", listOf("${cnt + 1}", "${maxOf(1, cnt - 1)}", "${cnt + 2}"),
                listOf("تعداد حالت‌ها برابر تعداد شمارنده‌های طبیعی $n است."), "پاسخ: $cnt حالت.", r)
        }

        // 8 HARD
        addT("dv_23", "div_count_3_primes", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 3)
            val b = r.nextInt(1, 3)
            val c = r.nextInt(1, 3)
            val cnt = (a + 1) * (b + 1) * (c + 1)
            q("dv_23", "div_count_3_primes", DifficultyLevel.HARD, "dc3:$a:$b:$c",
                "عدد {pow:2|$a} × {pow:3|$b} × {pow:5|$c} دقیقاً چند شمارنده طبیعی دارد؟", "($a+1)($b+1)($c+1)",
                "$cnt", listOf("${a * b * c}", "${cnt + 2}", "${cnt - 1}"),
                listOf("${a + 1} × ${b + 1} × ${c + 1} = $cnt."), "پاسخ: $cnt شمارنده.", r)
        }
        addT("dv_24", "div_count_60_100", DifficultyLevel.HARD) { r ->
            val n = listOf(60L, 72L, 84L, 90L, 96L, 100L).random(r)
            val cnt = NumberTheoryEngine.findDivisors(n).size
            q("dv_24", "div_count_60_100", DifficultyLevel.HARD, "dc60:$n",
                "تعداد کل شمارنده‌های طبیعی عدد $n چند است؟", null, "$cnt",
                listOf("${cnt + 2}", "${cnt - 2}", "${cnt + 1}"),
                listOf("با تجزیه به عوامل اول و ضرب توان‌های اضافه‌شده به 1."), "پاسخ: $cnt.", r)
        }
        addT("dv_25", "product_of_divs", DifficultyLevel.HARD) { r ->
            val n = listOf(6L, 8L, 10L, 15L).random(r)
            val prod = n * n
            q("dv_25", "product_of_divs", DifficultyLevel.HARD, "pofd:$n",
                "عدد $n دارای 4 شمارنده است. حاصل‌ضرب تمام 4 شمارنده $n چند است؟", "$n²",
                "$prod", listOf("${n * 4}", "${n * 3}", "${prod + n}"),
                listOf("جفت شمارنده‌ها دو جفت با ضرب $n می‌سازند: $n × $n = $prod."), "پاسخ: $prod.", r)
        }
        addT("dv_26", "perfect_num", DifficultyLevel.HARD) { r ->
            val p = listOf(6L, 28L).random(r)
            val divs = NumberTheoryEngine.findDivisors(p).dropLast(1)
            q("dv_26", "perfect_num", DifficultyLevel.HARD, "pfn:$p",
                "مجموع شمارنده‌های حقیقی (به‌جز خودش) عدد $p برابر خودش است ($p). چنین عددی چه نام دارد؟",
                divs.joinToString(" + ") + " = $p",
                "عدد کامل (تام)", listOf("عدد اول", "عدد فرد", "عدد گنگ"),
                listOf("مجموع شمارنده‌های کوچک‌تر از $p برابر $p است."), "پاسخ: عدد کامل (تام).", r)
        }
        addT("dv_27", "find_k_for_divs", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 6)
            val total = (k + 1) * 2
            q("dv_27", "find_k_for_divs", DifficultyLevel.HARD, "fkd:$k",
                "اگر عدد {pow:2|k} × 3 دقیقاً $total شمارنده طبیعی داشته باشد، k چند است؟", "(k + 1) × 2 = $total",
                "$k", listOf("${k + 1}", "${k - 1}", "${k + 2}"),
                listOf("k + 1 = $total ÷ 2 = ${k + 1} ← k = $k."), "پاسخ: $k.", r)
        }
        addT("dv_28", "common_div_max_min", DifficultyLevel.HARD) { r ->
            val pairs = listOf(24L to 36L, 18L to 30L, 20L to 50L, 36L to 48L, 28L to 42L)
            val (a, b) = pairs.random(r)
            val g = java.math.BigInteger.valueOf(a).gcd(java.math.BigInteger.valueOf(b)).toLong()
            q("dv_28", "common_div_max_min", DifficultyLevel.HARD, "cdmm:$a:$b",
                "بزرگ‌ترین شمارنده مشترک دو عدد $a و $b کدام است؟", "ب.م.م($a, $b)", "$g",
                listOf("${g * 2}", "${g / 2}", "${minOf(a, b)}").distinct().filter { it != "$g" },
                listOf("بزرگ‌ترین شمارنده مشترک همان ب.م.م است: $g."), "پاسخ: $g.", r)
        }
        addT("dv_29", "odd_div_count_exp", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 5)
            val b = r.nextInt(1, 4)
            val ans = b + 1
            q("dv_29", "odd_div_count_exp", DifficultyLevel.HARD, "odce:$a:$b",
                "عدد {pow:2|$a} × {pow:5|$b} دقیقاً چند شمارنده «فرد» دارد؟", null,
                "$ans", listOf("${(a + 1) * (b + 1)}", "${a + 1}", "${ans + 1}"),
                listOf("برای شمارنده‌های فرد، عامل 2 را کنار می‌گذاریم: ($b + 1) = $ans."), "پاسخ: $ans.", r)
        }
        addT("dv_30", "divisors_between", DifficultyLevel.HARD) { r ->
            val n = listOf(24L, 36L, 48L, 60L).random(r)
            val divs = NumberTheoryEngine.findDivisors(n).filter { it in 4L..12L }
            q("dv_30", "divisors_between", DifficultyLevel.HARD, "dbw:$n",
                "تعداد شمارنده‌های عدد $n که بین 4 تا 12 (شامل 4 و 12) قرار دارند چند تا است؟", null,
                "${divs.size}", listOf("${divs.size + 1}", "${maxOf(0, divs.size - 1)}", "${divs.size + 2}"),
                listOf("شمارنده‌های در این بازه: ${divs.joinToString(", ")}."), "پاسخ: ${divs.size}.", r)
        }
    }
}
