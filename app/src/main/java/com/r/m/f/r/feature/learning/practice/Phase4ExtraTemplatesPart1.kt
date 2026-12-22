package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.VisualSpec
import java.math.BigDecimal
import java.math.BigInteger
import java.math.RoundingMode
import java.util.UUID
import kotlin.random.Random

/**
 * Additional 20 parametric templates (10 Fractions + 10 Decimals) bringing both
 * FRACTIONS and DECIMALS modules to 40 balanced templates each (Phase 4).
 */
object Phase4ExtraTemplatesPart1 {

    private fun makeQ(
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

    val extraFractionsTemplates: List<QuestionTemplate> = listOf(
        // 31. Fraction on number line (EASY)
        QuestionTemplate("frac_t31", "fractions", "number_line", DifficultyLevel.EASY) { r ->
            val d = listOf(2, 3, 4, 5, 6, 8)[r.nextInt(6)]
            val n = r.nextInt(1, d * 2)
            val ans = "$n/$d"
            val low = n / d
            val rem = n % d
            makeQ(
                "frac_t31", LearningModuleId.FRACTIONS, "number_line", DifficultyLevel.EASY,
                "f_nl:$n/$d",
                "نقطهٔ علامت‌گذاری‌شده روی محور اعداد کدام کسر را نشان می‌دهد؟",
                null,
                ans,
                listOf("$d/$n", "${n + 1}/$d", "${(n - 1).coerceAtLeast(1)}/$d", "$n/${d + 1}", "${n + d}/$d"),
                listOf("هر واحد به $d قسمت مساوی تقسیم شده است.", "نقطه روی ${n}امین بخش از صفر قرار دارد یعنی $n/$d (بین $low و ${low + 1}${if (rem == 0) " دقیقاً روی $low" else ""})."),
                "مخرج برابر تعداد بخش‌های مساوی بین دو عدد صحیح متوالی ($d) و صورت برابر فاصله از صفر ($n) است.",
                "نمایش کسر روی محور اعداد",
                r,
                VisualSpec.FractionNumberLineSpec(n, d, maxWhole = 2, label = "نقطهٔ کسر روی محور")
            )
        },
        // 32. Fraction as division (EASY)
        QuestionTemplate("frac_t32", "fractions", "as_division", DifficultyLevel.EASY) { r ->
            val items = r.nextInt(2, 10)
            val people = listOf(3, 4, 5, 6, 7, 8, 9).filter { it != items }.let { it[r.nextInt(it.size)] }
            val rat = Rational.of(items.toLong(), people.toLong())
            val ans = rat.toDisplayString()
            val inv = Rational.of(people.toLong(), items.toLong()).toDisplayString()
            makeQ(
                "frac_t32", LearningModuleId.FRACTIONS, "as_division", DifficultyLevel.EASY,
                "f_div_mean:$items:$people",
                "اگر $items کیک را به‌طور مساوی بین $people نفر تقسیم کنیم، سهم هر نفر کدام کسر است؟",
                "$items ÷ $people",
                ans,
                listOf(inv, "1/$people", "$items/${people + 1}", "${items + 1}/$people", "${items + people}"),
                listOf("تقسیم مساوی $items بر $people به صورت کسر $items/$people نوشته می‌شود.", "ساده‌شده: $ans."),
                "در تفسیر کسر به‌عنوان تقسیم، مقسوم در صورت و مقسوم‌علیه در مخرج قرار می‌گیرد.",
                "کسر به‌عنوان تقسیم",
                r
            )
        },
        // 33. Fraction of an amount (EASY)
        QuestionTemplate("frac_t33", "fractions", "of_amount", DifficultyLevel.EASY) { r ->
            val d = listOf(2, 3, 4, 5, 6, 8)[r.nextInt(6)]
            val n = r.nextInt(1, d)
            val k = r.nextInt(2, 12)
            val total = d * k
            val ans = n * k
            makeQ(
                "frac_t33", LearningModuleId.FRACTIONS, "of_amount", DifficultyLevel.EASY,
                "f_of:$n/$d*$total",
                "مقدار $n/$d از عدد $total چند می‌شود؟",
                "{frac:$n|$d} × $total",
                ans.toString(),
                listOf("${k}", "${(d - n) * k}", "${ans + k}", "${ans + d}", "${n * total}"),
                listOf("ابتدا کل را بر مخرج تقسیم می‌کنیم: $total ÷ $d = $k.", "سپس در صورت ضرب می‌کنیم: $k × $n = $ans."),
                "برای یافتن کسر از یک مقدار، ابتدا یک قسمت ($k) را پیدا کرده و سپس در صورت ($n) ضرب می‌کنیم.",
                "کسر از یک مقدار",
                r,
                VisualSpec.FractionOfAmountSpec(n, d, total, "$n/$d از $total")
            )
        },
        // 34. Between which two whole numbers (MEDIUM)
        QuestionTemplate("frac_t34", "fractions", "number_line", DifficultyLevel.MEDIUM) { r ->
            val d = listOf(3, 4, 5, 6, 7)[r.nextInt(5)]
            val whole = r.nextInt(1, 6)
            val rem = r.nextInt(1, d)
            val n = whole * d + rem
            val ans = "$whole و ${whole + 1}"
            makeQ(
                "frac_t34", LearningModuleId.FRACTIONS, "number_line", DifficultyLevel.MEDIUM,
                "f_btw:$n/$d",
                "کسر $n/$d روی محور اعداد بین کدام دو عدد صحیح متوالی قرار دارد؟",
                "{frac:$n|$d}",
                ans,
                listOf("${whole - 1} و $whole", "${whole + 1} و ${whole + 2}", "${whole + 2} و ${whole + 3}", "$whole و ${whole + 2}"),
                listOf("تقسیم $n بر $d برابر $whole با باقیمانده $rem است.", "پس کسر از $whole بزرگ‌تر و از ${whole + 1} کوچک‌تر است."),
                "با تبدیل به عدد مخلوط، بخش صحیح ($whole) مرز پایین و عدد بعدی (${whole + 1}) مرز بالای کسر است.",
                "جایگاه کسر بزرگ‌تر از واحد روی محور",
                r
            )
        },
        // 35. Complement to 1 word problem (HARD)
        QuestionTemplate("frac_t35", "fractions", "word_problem", DifficultyLevel.HARD) { r ->
            val d = listOf(4, 5, 6, 8, 10, 12)[r.nextInt(6)]
            val n = r.nextInt(1, d - 1)
            val k = r.nextInt(3, 15)
            val total = d * k
            val used = n * k
            val remain = total - used
            makeQ(
                "frac_t35", LearningModuleId.FRACTIONS, "word_problem", DifficultyLevel.HARD,
                "f_rem:$n/$d:$total",
                "سارا $n/$d یک کتاب $total صفحه‌ای را خوانده است. چند صفحه باقی مانده است؟",
                "$total − ({frac:$n|$d} × $total)",
                remain.toString(),
                listOf("$used", "${remain + k}", "${(remain - k).coerceAtLeast(1)}", "$k", "${total + used}"),
                listOf("صفحه‌های خوانده‌شده: ($total ÷ $d) × $n = $used.", "صفحه‌های باقی‌مانده: $total − $used = $remain."),
                "کسر باقی‌مانده برابر ${d - n}/$d است که مقدار آن $remain صفحه می‌شود.",
                "مسئلهٔ کلامی کسر باقی‌مانده",
                r
            )
        },
        // 36. Whole from fraction (reverse fraction of amount) (HARD)
        QuestionTemplate("frac_t36", "fractions", "word_problem", DifficultyLevel.HARD) { r ->
            val d = listOf(3, 4, 5, 6, 7, 8)[r.nextInt(6)]
            val n = r.nextInt(2, d)
            val unit = r.nextInt(3, 16)
            val part = n * unit
            val whole = d * unit
            makeQ(
                "frac_t36", LearningModuleId.FRACTIONS, "word_problem", DifficultyLevel.HARD,
                "f_rev:$n/$d=$part",
                "اگر $n/$d یک عدد برابر $part باشد، کل آن عدد کدام است؟",
                "{frac:$n|$d} × ? = $part",
                whole.toString(),
                listOf("${part * n}", "$unit", "${whole + unit}", "${(whole - unit).coerceAtLeast(1)}", "${part + d}"),
                listOf("ابتدا یک قسمت را می‌یابیم: $part ÷ $n = $unit.", "کل عدد شامل $d قسمت است: $unit × $d = $whole."),
                "در مسئلهٔ معکوس کسر از مقدار، ابتدا بر صورت تقسیم و سپس در مخرج ضرب می‌کنیم.",
                "یافتن کل از روی کسر",
                r
            )
        },
        // 37. Two-step fraction word problem (HARD)
        QuestionTemplate("frac_t37", "fractions", "word_problem", DifficultyLevel.HARD) { r ->
            val d1 = listOf(3, 4, 5)[r.nextInt(3)]
            val d2 = listOf(2, 4, 5, 6).firstOrNull { it != d1 } ?: 2
            val lcm = (d1 * d2) / BigInteger.valueOf(d1.toLong()).gcd(BigInteger.valueOf(d2.toLong())).toInt()
            val total = lcm * r.nextInt(2, 6)
            val part1 = total / d1
            val part2 = total / d2
            val remain = total - part1 - part2
            makeQ(
                "frac_t37", LearningModuleId.FRACTIONS, "word_problem", DifficultyLevel.HARD,
                "f_2step:$total:$d1:$d2",
                "در مخزنی $total لیتر آب است. ابتدا 1/$d1 و سپس 1/$d2 کل آب مصرف می‌شود. چند لیتر باقی می‌ماند؟",
                "$total − {frac:$total|$d1} − {frac:$total|$d2}",
                remain.toString(),
                listOf("${part1 + part2}", "$part1", "$part2", "${remain + 2}", "${total - part1}"),
                listOf("مصرف اول: $total ÷ $d1 = $part1 لیتر.", "مصرف دوم: $total ÷ $d2 = $part2 لیتر.", "باقی‌مانده: $total − ($part1 + $part2) = $remain لیتر."),
                "در مسئله‌های دو مرحله‌ای، سهم هر دو مصرف را جداگانه از کل حساب کرده و از کل کم می‌کنیم.",
                "حل مسئلهٔ کلامی دو مرحله‌ای",
                r
            )
        },
        // 38. Fraction of a fraction (HARD)
        QuestionTemplate("frac_t38", "fractions", "multiply", DifficultyLevel.HARD) { r ->
            val d1 = listOf(2, 3, 4, 5)[r.nextInt(4)]
            val n1 = r.nextInt(1, d1)
            val d2 = listOf(3, 4, 5, 6)[r.nextInt(4)]
            val n2 = r.nextInt(1, d2)
            val prod = Rational.of(n1.toLong(), d1.toLong()) * Rational.of(n2.toLong(), d2.toLong())
            val sumTrap = (Rational.of(n1.toLong(), d1.toLong()) + Rational.of(n2.toLong(), d2.toLong())).toDisplayString()
            makeQ(
                "frac_t38", LearningModuleId.FRACTIONS, "multiply", DifficultyLevel.HARD,
                "f_of_f:$n1/$d1*$n2/$d2",
                "کسر $n1/$d1 از $n2/$d2 یک باغ برابر چه کسری از کل باغ است؟",
                "{frac:$n1|$d1} × {frac:$n2|$d2}",
                prod.toDisplayString(),
                listOf(sumTrap, "${n1 + n2}/${d1 + d2}", "${n1 * d2}/${d1 * n2}", "1/${d1 * d2}"),
                listOf("کسر از کسر یعنی ضرب دو کسر: ($n1 × $n2) / ($d1 × $d2) = ${n1 * n2}/${d1 * d2}.", "شکل ساده‌شده: ${prod.toDisplayString()}."),
                "واژهٔ «از» بین دو کسر نشان‌دهندهٔ ضرب آن‌هاست.",
                "کسر از یک کسر",
                r
            )
        },
        // 39. Equivalent fraction missing numerator/denominator (MEDIUM)
        QuestionTemplate("frac_t39", "fractions", "equivalent", DifficultyLevel.MEDIUM) { r ->
            val baseD = listOf(3, 4, 5, 6, 7, 8)[r.nextInt(6)]
            val baseN = r.nextInt(1, baseD)
            val mult = r.nextInt(2, 9)
            val askNum = r.nextBoolean()
            val targetN = baseN * mult
            val targetD = baseD * mult
            val ans = if (askNum) targetN else targetD
            makeQ(
                "frac_t39", LearningModuleId.FRACTIONS, "equivalent", DifficultyLevel.MEDIUM,
                "f_eq_miss:${if (askNum) "n" else "d"}:$baseN/$baseD:$mult",
                "برای اینکه دو کسر زیر مساوی باشند، عدد جای خالی کدام است؟",
                if (askNum) "{frac:$baseN|$baseD} = {frac:?|$targetD}" else "{frac:$baseN|$baseD} = {frac:$targetN|?}",
                ans.toString(),
                listOf("${ans + mult}", "${(ans - 1).coerceAtLeast(1)}", "${if (askNum) baseN + mult else baseD + mult}", "${mult}"),
                listOf("عامل ضرب برابر $mult است.", "پس عدد مجهول برابر $ans می‌شود."),
                "صورت و مخرج هر دو در یک عدد ثابت ($mult) ضرب شده‌اند.",
                "یافتن جزء مجهول کسر مساوی",
                r
            )
        },
        // 40. Order of operations with fractions (HARD)
        QuestionTemplate("frac_t40", "fractions", "mixed_ops", DifficultyLevel.HARD) { r ->
            val a = Rational.of(r.nextInt(1, 5).toLong(), listOf(2, 3, 4)[r.nextInt(3)].toLong())
            val b = Rational.of(r.nextInt(1, 4).toLong(), listOf(2, 3, 4)[r.nextInt(3)].toLong())
            val c = Rational.of(r.nextInt(1, 4).toLong(), listOf(2, 3, 5)[r.nextInt(3)].toLong())
            val ans = a + (b * c)
            val trap = (a + b) * c
            makeQ(
                "frac_t40", LearningModuleId.FRACTIONS, "mixed_ops", DifficultyLevel.HARD,
                "f_ops:${a.toDisplayString()}+${b.toDisplayString()}*${c.toDisplayString()}",
                "با رعایت تقدم ضرب بر جمع، حاصل عبارت زیر چیست؟",
                "{frac:${a.numerator}|${a.denominator}} + {frac:${b.numerator}|${b.denominator}} × {frac:${c.numerator}|${c.denominator}}",
                ans.toDisplayString(),
                listOf(trap.toDisplayString(), (b * c).toDisplayString(), (a + b).toDisplayString(), (a + c).toDisplayString()),
                listOf("ابتدا ضرب: ${(b * c).toDisplayString()}.", "سپس جمع با ${a.toDisplayString()} برابر ${ans.toDisplayString()}."),
                "در عبارت‌های ترکیبی کسرها نیز ضرب همیشه بر جمع تقدم دارد.",
                "ترتیب عملیات در کسرها",
                r
            )
        }
    )

    val extraDecimalsTemplates: List<QuestionTemplate> = listOf(
        // 31. Multiply by 10 / 100 / 1000 (EASY)
        QuestionTemplate("dec_t31", "decimals", "pow10_mul", DifficultyLevel.EASY) { r ->
            val factor = listOf(10, 100, 1000)[r.nextInt(3)]
            val whole = r.nextInt(0, 15)
            val frac = r.nextInt(1, 999).toString().padStart(r.nextInt(1, 4), '0').trimEnd('0').ifEmpty { "5" }
            val a = BigDecimal("$whole.$frac")
            val res = a.multiply(BigDecimal(factor))
            val ans = DecimalMath.formatClean(res)
            makeQ(
                "dec_t31", LearningModuleId.DECIMALS, "pow10_mul", DifficultyLevel.EASY,
                "d_mul10:${a.toPlainString()}*$factor",
                "حاصل ضرب سریع زیر کدام است؟",
                "${a.toPlainString()} × $factor",
                ans,
                listOf(
                    DecimalMath.formatClean(a.divide(BigDecimal(factor))),
                    DecimalMath.formatClean(res.multiply(BigDecimal.TEN)),
                    DecimalMath.formatClean(res.divide(BigDecimal.TEN)),
                    a.toPlainString()
                ),
                listOf("در ضرب در $factor، ممیز به تعداد صفرها به سمت راست می‌رود.", "حاصل دقیق: $ans."),
                "ضرب در ۱۰، ۱۰۰ و ۱۰۰۰ باعث حرکت ممیز به راست می‌شود.",
                "ضرب سریع در توان‌های ۱۰",
                r
            )
        },
        // 32. Divide by 10 / 100 / 1000 (EASY)
        QuestionTemplate("dec_t32", "decimals", "pow10_div", DifficultyLevel.EASY) { r ->
            val factor = listOf(10, 100, 1000)[r.nextInt(3)]
            val a = BigDecimal("${r.nextInt(1, 95)}.${r.nextInt(1, 9)}")
            val res = a.divide(BigDecimal(factor))
            val ans = DecimalMath.formatClean(res)
            makeQ(
                "dec_t32", LearningModuleId.DECIMALS, "pow10_div", DifficultyLevel.EASY,
                "d_div10:${a.toPlainString()}/$factor",
                "حاصل تقسیم سریع زیر کدام است؟",
                "${a.toPlainString()} ÷ $factor",
                ans,
                listOf(
                    DecimalMath.formatClean(a.multiply(BigDecimal(factor))),
                    DecimalMath.formatClean(res.multiply(BigDecimal.TEN)),
                    DecimalMath.formatClean(res.divide(BigDecimal.TEN)),
                    a.toPlainString()
                ),
                listOf("در تقسیم بر $factor، ممیز به تعداد صفرها به سمت چپ می‌رود.", "حاصل دقیق: $ans."),
                "تقسیم بر ۱۰، ۱۰۰ و ۱۰۰۰ عدد را کوچک‌تر می‌کند و ممیز را به چپ می‌برد.",
                "تقسیم سریع بر توان‌های ۱۰",
                r
            )
        },
        // 33. Decimal to simplified fraction (EASY)
        QuestionTemplate("dec_t33", "decimals", "dec_to_frac", DifficultyLevel.EASY) { r ->
            val pairs = listOf(
                "0.5" to "1/2", "0.25" to "1/4", "0.75" to "3/4",
                "0.2" to "1/5", "0.4" to "2/5", "0.6" to "3/5",
                "0.8" to "4/5", "0.125" to "1/8", "0.375" to "3/8",
                "0.625" to "5/8", "0.35" to "7/20", "0.45" to "9/20"
            )
            val (dec, frac) = pairs[r.nextInt(pairs.size)]
            val den = frac.substringAfter('/').toInt()
            val num = frac.substringBefore('/').toInt()
            makeQ(
                "dec_t33", LearningModuleId.DECIMALS, "dec_to_frac", DifficultyLevel.EASY,
                "d_to_f:$dec",
                "شکل ساده‌شده کسر معادل عدد اعشاری $dec کدام است؟",
                dec,
                frac,
                listOf("$den/$num", "$num/${den * 10}", "${num + 1}/$den", "1/$den", "${(num - 1).coerceAtLeast(1)}/${den + 1}"),
                listOf("$dec را به‌صورت کسر اعشاری با مخرج ۱۰، ۱۰۰ یا ۱۰۰۰ می‌نویسیم.", "با ساده‌کردن به $frac می‌رسیم."),
                "تعداد ارقام بعد از ممیز، تعداد صفرهای مخرج کسر اولیه را مشخص می‌کند.",
                "تبدیل اعشار به کسر",
                r
            )
        },
        // 34. Rounding to nearest whole number (EASY)
        QuestionTemplate("dec_t34", "decimals", "rounding", DifficultyLevel.EASY) { r ->
            val w = r.nextInt(2, 40)
            val t = r.nextInt(0, 10)
            val h = r.nextInt(0, 10)
            val orig = BigDecimal("$w.$t$h")
            val rounded = orig.setScale(0, RoundingMode.HALF_UP)
            val ans = rounded.toPlainString()
            makeQ(
                "dec_t34", LearningModuleId.DECIMALS, "rounding", DifficultyLevel.EASY,
                "d_rnd0:${orig.toPlainString()}",
                "عدد ${orig.toPlainString()} را به نزدیک‌ترین عدد صحیح گرد کنید.",
                "${orig.toPlainString()} ≈ ?",
                ans,
                listOf("${w + 1}", "$w", "${(w - 1).coerceAtLeast(0)}", "${w + 2}", "${w}.5"),
                listOf("رقم دهم $t است.", if (t >= 5) "چون $t ≥ 5 است، یک واحد به $w اضافه می‌شود." else "چون $t < 5 است، $w ثابت می‌ماند."),
                "برای گرد کردن به عدد صحیح، تنها رقم دهم را بررسی می‌کنیم.",
                "گرد کردن به عدد صحیح",
                r,
                VisualSpec.DecimalRoundingSpec(orig.toPlainString(), ans, "یکان", t)
            )
        },
        // 35. Rounding to hundredths (MEDIUM)
        QuestionTemplate("dec_t35", "decimals", "rounding", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(1, 20)
            val d1 = r.nextInt(0, 10)
            val d2 = r.nextInt(0, 9)
            val d3 = r.nextInt(0, 10)
            val orig = BigDecimal("$w.$d1$d2$d3")
            val rounded = orig.setScale(2, RoundingMode.HALF_UP)
            val ans = rounded.toPlainString()
            val other = (if (d3 >= 5) orig.setScale(2, RoundingMode.DOWN) else orig.setScale(2, RoundingMode.DOWN).add(BigDecimal("0.01"))).toPlainString()
            makeQ(
                "dec_t35", LearningModuleId.DECIMALS, "rounding", DifficultyLevel.MEDIUM,
                "d_rnd2:${orig.toPlainString()}",
                "حاصل گرد کردن ${orig.toPlainString()} تا جایگاه صدم کدام است؟",
                "${orig.toPlainString()} ≈ ?",
                ans,
                listOf(other, orig.setScale(1, RoundingMode.HALF_UP).toPlainString(), orig.setScale(0, RoundingMode.HALF_UP).toPlainString(), orig.toPlainString()),
                listOf("رقم هزارم (تصمیم‌گیرنده) $d3 است.", if (d3 >= 5) "پس یک صدم به $w.$d1$d2 اضافه می‌شود: $ans." else "پس تا صدم همان $ans باقی می‌ماند."),
                "برای گرد کردن به صدم، رقم سوم پس از ممیز (هزارم) ملاک تصمیم است.",
                "گرد کردن تا صدم",
                r,
                VisualSpec.DecimalRoundingSpec(orig.toPlainString(), ans, "صدم", d3)
            )
        },
        // 36. Unit conversion via decimal ×100 / ÷1000 (MEDIUM)
        QuestionTemplate("dec_t36", "decimals", "unit_word", DifficultyLevel.MEDIUM) { r ->
            val grams = r.nextInt(12, 98) * 50
            val kg = BigDecimal(grams).divide(BigDecimal(1000))
            val ans = DecimalMath.formatClean(kg)
            makeQ(
                "dec_t36", LearningModuleId.DECIMALS, "unit_word", DifficultyLevel.MEDIUM,
                "d_kg:$grams",
                "جرم یک بسته $grams گرم است. این مقدار چند کیلوگرم می‌شود؟",
                "$grams ÷ 1000",
                ans,
                listOf(
                    DecimalMath.formatClean(kg.multiply(BigDecimal.TEN)),
                    DecimalMath.formatClean(kg.divide(BigDecimal.TEN)),
                    DecimalMath.formatClean(kg.multiply(BigDecimal(100))),
                    grams.toString()
                ),
                listOf("هر کیلوگرم برابر ۱۰۰۰ گرم است.", "پس $grams ÷ 1000 = $ans کیلوگرم."),
                "برای تبدیل گرم به کیلوگرم، عدد را بر ۱۰۰۰ تقسیم می‌کنیم (ممیز ۳ خانه به چپ).",
                "کاربرد اعشار در تبدیل واحد",
                r
            )
        },
        // 37. Repeating vs terminating fraction recognition (HARD)
        QuestionTemplate("dec_t37", "decimals", "terminating", DifficultyLevel.HARD) { r ->
            val terminating = listOf("1/2", "1/4", "3/4", "1/5", "2/5", "1/8", "3/8", "7/10")
            val nonTerm = listOf("1/3", "2/3", "1/6", "5/6", "1/7", "1/9", "4/9", "5/11")
            val ans = terminating[r.nextInt(terminating.size)]
            val d1 = nonTerm.shuffled(r).take(3)
            makeQ(
                "dec_t37", LearningModuleId.DECIMALS, "terminating", DifficultyLevel.HARD,
                "d_term:$ans:${d1.joinToString(",")}",
                "کدام کسر دارای نمایش اعشاری مختوم (پایان‌پذیر) است؟",
                null,
                ans,
                d1,
                listOf("مخرج کسر ساده‌شده $ans تنها از عامل‌های اول ۲ و/یا ۵ ساخته شده است.", "بنابراین تقسیم آن پایان می‌یابد."),
                "کسر ساده‌شده زمانی اعشار مختوم دارد که مخرجش فقط عامل اول ۲ و ۵ داشته باشد.",
                "تشخیص اعشار مختوم",
                r
            )
        },
        // 38. Decimal division producing clean decimal (HARD)
        QuestionTemplate("dec_t38", "decimals", "divide_dec", DifficultyLevel.HARD) { r ->
            val qVal = BigDecimal("${r.nextInt(1, 9)}.${r.nextInt(1, 9)}")
            val div = BigDecimal("0.${listOf(2, 4, 5, 8)[r.nextInt(4)]}")
            val dividend = qVal.multiply(div)
            val dStr = DecimalMath.formatClean(dividend)
            val divStr = DecimalMath.formatClean(div)
            val ans = DecimalMath.formatClean(qVal)
            makeQ(
                "dec_t38", LearningModuleId.DECIMALS, "divide_dec", DifficultyLevel.HARD,
                "d_div_clean:$dStr/$divStr",
                "حاصل تقسیم دقیق زیر کدام است؟",
                "$dStr ÷ $divStr",
                ans,
                listOf(
                    DecimalMath.formatClean(qVal.movePointLeft(1)),
                    DecimalMath.formatClean(qVal.movePointRight(1)),
                    DecimalMath.formatClean(qVal.add(BigDecimal.ONE)),
                    DecimalMath.formatClean(qVal.subtract(BigDecimal("0.5")).abs())
                ),
                listOf("هر دو عدد را در ۱۰ ضرب می‌کنیم تا مقسوم‌علیه صحیح شود.", "حاصل دقیق: $ans."),
                "با ضرب مقسوم و مقسوم‌علیه در توان مناسب ۱۰، تقسیم به تقسیم ساده تبدیل می‌شود.",
                "تقسیم دقیق اعشاری",
                r
            )
        },
        // 39. Multi-item shopping word problem (HARD)
        QuestionTemplate("dec_t39", "decimals", "word_change", DifficultyLevel.HARD) { r ->
            val p1 = BigDecimal("${r.nextInt(3, 12)}.${listOf(25, 50, 75)[r.nextInt(3)]}")
            val p2 = BigDecimal("${r.nextInt(2, 8)}.${listOf(25, 50, 75)[r.nextInt(3)]}")
            val paid = p1.add(p2).setScale(0, RoundingMode.CEILING).add(BigDecimal(r.nextInt(1, 6)))
            val change = paid.subtract(p1.add(p2))
            val ans = DecimalMath.formatClean(change)
            makeQ(
                "dec_t39", LearningModuleId.DECIMALS, "word_change", DifficultyLevel.HARD,
                "d_chg:$p1+$p2:$paid",
                "دو کالا به قیمت ${DecimalMath.formatClean(p1)} و ${DecimalMath.formatClean(p2)} هزار تومان خریدیم و ${DecimalMath.formatClean(paid)} هزار تومان پرداخت کردیم. چقدر باید پس بگیریم؟",
                "${DecimalMath.formatClean(paid)} − (${DecimalMath.formatClean(p1)} + ${DecimalMath.formatClean(p2)})",
                ans,
                listOf(
                    DecimalMath.formatClean(p1.add(p2)),
                    DecimalMath.formatClean(change.add(BigDecimal.ONE)),
                    DecimalMath.formatClean(change.subtract(BigDecimal("0.5")).coerceAtLeast(BigDecimal("0.25"))),
                    DecimalMath.formatClean(paid.subtract(p1))
                ),
                listOf("جمع خرید: ${DecimalMath.formatClean(p1.add(p2))} هزار تومان.", "باقیمانده: ${DecimalMath.formatClean(paid)} − ${DecimalMath.formatClean(p1.add(p2))} = $ans."),
                "ابتدا مجموع قیمت دو کالا را جمع زده و سپس از مبلغ پرداختی کم می‌کنیم.",
                "مسئلهٔ دو مرحله‌ای باقیمانده پول",
                r
            )
        },
        // 40. Reverse rounding range (HARD)
        QuestionTemplate("dec_t40", "decimals", "rounding_inv", DifficultyLevel.HARD) { r ->
            val w = r.nextInt(3, 18)
            val t = r.nextInt(1, 9)
            val target = BigDecimal("$w.$t")
            val valid = target.subtract(BigDecimal("0.04"))
            val wrong1 = target.subtract(BigDecimal("0.06"))
            val wrong2 = target.add(BigDecimal("0.06"))
            val wrong3 = target.add(BigDecimal("0.15"))
            val ans = DecimalMath.formatClean(valid)
            makeQ(
                "dec_t40", LearningModuleId.DECIMALS, "rounding_inv", DifficultyLevel.HARD,
                "d_rnd_inv:${DecimalMath.formatClean(target)}",
                "کدام عدد اگر تا جایگاه دهم گرد شود، برابر ${DecimalMath.formatClean(target)} می‌شود؟",
                "? ≈ ${DecimalMath.formatClean(target)}",
                ans,
                listOf(
                    DecimalMath.formatClean(wrong1),
                    DecimalMath.formatClean(wrong2),
                    DecimalMath.formatClean(wrong3),
                    DecimalMath.formatClean(target.add(BigDecimal("0.08")))
                ),
                listOf("عددهایی که تا دهم به ${DecimalMath.formatClean(target)} گرد می‌شوند از ${DecimalMath.formatClean(target.subtract(BigDecimal("0.05")))} تا قبل از ${DecimalMath.formatClean(target.add(BigDecimal("0.05")))} هستند.", "تنها $ans در این بازه قرار دارد."),
                "برای بررسی معکوس تقریب، هر گزینه را جداگانه تا دهم گرد می‌کنیم.",
                "تحلیل معکوس گرد کردن",
                r
            )
        }
    )
}
