package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.MathResult
import com.r.m.f.r.domain.math.PercentageMath
import com.r.m.f.r.domain.math.RatioMath
import com.r.m.f.r.domain.math.Rational
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.VisualSpec
import java.math.BigDecimal
import java.math.BigInteger
import java.util.UUID
import kotlin.random.Random

/**
 * 60 diverse parametric templates for Phase 4 Modules 19–20:
 * - RATIO (30 templates: EASY, MEDIUM, HARD)
 * - PERCENTAGE (30 templates: EASY, MEDIUM, HARD)
 */
object Phase4TemplatesPart2 {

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

    private fun coprimeRatio(random: Random, maxVal: Int = 9): Pair<Int, Int> {
        var a = random.nextInt(1, maxVal)
        var b = random.nextInt(2, maxVal + 1)
        while (a == b || BigInteger.valueOf(a.toLong()).gcd(BigInteger.valueOf(b.toLong())) != BigInteger.ONE) {
            a = random.nextInt(1, maxVal)
            b = random.nextInt(2, maxVal + 1)
        }
        return a to b
    }

    // =========================================================================
    // LEVEL 19: RATIO & PROPORTION (30 templates)
    // =========================================================================
    val ratioTemplates: List<QuestionTemplate> = listOf(
        // 1. Visual ratio bar identification
        QuestionTemplate("rat_t1", "ratio", "concept", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimeRatio(r, 7)
            q(
                "rat_t1", LearningModuleId.RATIO, "concept", DifficultyLevel.EASY,
                "bar:$a:$b",
                "در نمودار زیر، نسبت «آبی به قرمز» کدام است؟",
                null,
                "$a : $b",
                listOf("$b : $a", "$a : ${a + b}", "${a + 1} : $b", "1 : $b"),
                listOf("تعداد بخش آبی $a و قرمز $b است؛ پس نسبت آبی به قرمز $a : $b است."),
                "ترتیب نوشتن نسبت بسیار مهم است: ابتدا مقدار اول ($a) و سپس مقدار دوم ($b).",
                "درک مفهوم نسبت",
                r,
                VisualSpec.RatioBarSpec(a, b, "آبی", "قرمز")
            )
        },
        // 2. Simplify integer ratio
        QuestionTemplate("rat_t2", "ratio", "simplify", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimeRatio(r, 8)
            val k = r.nextInt(2, 8)
            val ra = a * k
            val rb = b * k
            val res = (RatioMath.simplify(BigInteger.valueOf(ra.toLong()), BigInteger.valueOf(rb.toLong())) as MathResult.Success).value
            q(
                "rat_t2", LearningModuleId.RATIO, "simplify", DifficultyLevel.EASY,
                "simp:$ra:$rb",
                "ساده‌ترین شکل نسبت $ra : $rb کدام است؟",
                "$ra : $rb",
                res.display,
                listOf("$b : $a", "${a * 2} : ${b * 2}", "${a + 1} : $b", "$a : ${b + 1}"),
                res.steps,
                "با تقسیم هر دو طرف بر ب.م.م ($k)، نسبت ساده ${res.display} به‌دست می‌آید.",
                "ساده‌کردن نسبت",
                r
            )
        },
        // 3. Simplify larger ratio
        QuestionTemplate("rat_t3", "ratio", "simplify", DifficultyLevel.MEDIUM) { r ->
            val (a, b) = coprimeRatio(r, 11)
            val k = r.nextInt(6, 15)
            val ra = a * k
            val rb = b * k
            val res = (RatioMath.simplify(BigInteger.valueOf(ra.toLong()), BigInteger.valueOf(rb.toLong())) as MathResult.Success).value
            q(
                "rat_t3", LearningModuleId.RATIO, "simplify", DifficultyLevel.MEDIUM,
                "simp_big:$ra:$rb",
                "نسبت $ra به $rb پس از ساده‌سازی کدام است؟",
                "$ra : $rb",
                res.display,
                listOf("$b : $a", "${ra / 2} : ${rb / 2 + 1}", "${a + 1} : $b", "$a : ${b + 2}"),
                res.steps,
                "هر دو طرف را بر ب.م.م ($k) تقسیم می‌کنیم.",
                "ساده‌کردن نسبت",
                r
            )
        },
        // 4. Equivalent ratio selection
        QuestionTemplate("rat_t4", "ratio", "equivalent", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimeRatio(r, 8)
            val k = r.nextInt(2, 9)
            val ans = "${a * k} : ${b * k}"
            q(
                "rat_t4", LearningModuleId.RATIO, "equivalent", DifficultyLevel.EASY,
                "eq:$a:$b*$k",
                "کدام نسبت با نسبت $a : $b مساوی است؟",
                "$a : $b = ?",
                ans,
                listOf("$b : $a", "${a + k} : ${b + k}", "${a * k} : ${b + k}", "${a * 2} : ${b * 3}"),
                listOf("هر دو طرف را در $k ضرب می‌کنیم: (${a}×$k) : (${b}×$k) = $ans."),
                "ضرب دو طرف نسبت در عدد غیرصفر $k نسبت هم‌ارز می‌سازد.",
                "نسبت‌های مساوی",
                r
            )
        },
        // 5. Ratio as simplified fraction
        QuestionTemplate("rat_t5", "ratio", "representation", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimeRatio(r, 9)
            val k = r.nextInt(2, 6)
            val ans = Rational.of(a.toLong(), b.toLong()).toDisplayString()
            q(
                "rat_t5", LearningModuleId.RATIO, "representation", DifficultyLevel.EASY,
                "frac:${a * k}:${b * k}",
                "نسبت ${a * k} به ${b * k} به‌صورت کسر ساده‌شده کدام است؟",
                "${a * k} : ${b * k}",
                ans,
                listOf("$b/$a", "${a + 1}/$b", "$a/${b + 1}", "${a * k}/${b * k}"),
                listOf("نسبت ${a * k}:${b * k} معادل کسر ${a * k}/${b * k} است که پس از ساده‌شدن $ans می‌شود."),
                "نسبت a به b را می‌توان به‌صورت کسر ساده نوشت.",
                "نمایش کسری نسبت",
                r
            )
        },
        // 6. Solve unknown x in direct proportion (right bottom)
        QuestionTemplate("rat_t6", "ratio", "proportion", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimeRatio(r, 7)
            val k = r.nextInt(2, 9)
            val c = a * k
            val res = (RatioMath.solveDirectProportion(BigDecimal(a), BigDecimal(b), BigDecimal(c)) as MathResult.Success).value
            q(
                "rat_t6", LearningModuleId.RATIO, "proportion", DifficultyLevel.EASY,
                "prop_x:$a/$b=$c",
                "مقدار x در تناسب زیر کدام است؟",
                "$a/$b = $c/x",
                res.displayX,
                listOf("${b + k}", "${a * k + b}", "${(res.unknownX.toInt() + a)}", "${(res.unknownX.toInt() - 1).coerceAtLeast(1)}"),
                res.steps,
                "صورت $k برابر شده، پس مخرج $b هم $k برابر شده و ${res.displayX} می‌شود.",
                "حل تناسب مستقیم",
                r
            )
        },
        // 7. Solve unknown x in top position (a/b = x/d)
        QuestionTemplate("rat_t7", "ratio", "proportion", DifficultyLevel.MEDIUM) { r ->
            val (a, b) = coprimeRatio(r, 8)
            val k = r.nextInt(2, 10)
            val d = b * k
            val ans = a * k
            q(
                "rat_t7", LearningModuleId.RATIO, "proportion", DifficultyLevel.MEDIUM,
                "prop_top:$a/$b=$d",
                "مقدار مجهول x در تناسب زیر کدام است؟",
                "$a/$b = x/$d",
                ans.toString(),
                listOf("${a + k}", "${b * k}", "${ans + b}", "${(ans - 2).coerceAtLeast(1)}"),
                listOf("طرفین و وسطین: $b × x = $a × $d", "x = ($a × $d) ÷ $b = $ans"),
                "مخرج $k برابر شده است؛ پس صورت نیز $k برابر می‌شود.",
                "یافتن مجهول در تناسب",
                r
            )
        },
        // 8. Cross-multiplication decimal answer
        QuestionTemplate("rat_t8", "ratio", "proportion", DifficultyLevel.HARD) { r ->
            val a = listOf(2, 4, 5, 8, 10)[r.nextInt(5)]
            val b = r.nextInt(3, 12)
            val c = r.nextInt(3, 12)
            val res = (RatioMath.solveDirectProportion(BigDecimal(a), BigDecimal(b), BigDecimal(c)) as MathResult.Success).value
            q(
                "rat_t8", LearningModuleId.RATIO, "proportion", DifficultyLevel.HARD,
                "prop_dec:$a:$b:$c",
                "با ضرب طرفین و وسطین، مقدار دقیق x را بیابید:",
                "$a/$b = $c/x",
                res.displayX,
                listOf(
                    DecimalMath.formatClean(res.unknownX.add(BigDecimal("1"))),
                    DecimalMath.formatClean(res.unknownX.add(BigDecimal("0.5"))),
                    DecimalMath.formatClean(BigDecimal(b + c)),
                    DecimalMath.formatClean(res.unknownX.multiply(BigDecimal("2")))
                ),
                res.steps,
                "x = ($b × $c) ÷ $a = ${res.displayX}.",
                "کاربرد طرفین و وسطین",
                r
            )
        },
        // 9. Unit conversion in ratio: cm to m
        QuestionTemplate("rat_t9", "ratio", "unit_ratio", DifficultyLevel.MEDIUM) { r ->
            val cm = listOf(10, 20, 25, 40, 50, 60, 75, 80)[r.nextInt(8)]
            val m = r.nextInt(1, 5)
            val res = (RatioMath.simplify(BigInteger.valueOf(cm.toLong()), BigInteger.valueOf((m * 100).toLong())) as MathResult.Success).value
            q(
                "rat_t9", LearningModuleId.RATIO, "unit_ratio", DifficultyLevel.MEDIUM,
                "ur_cm_m:$cm:$m",
                "نسبت $cm سانتی‌متر به $m متر در ساده‌ترین حالت کدام است؟",
                "$cm cm : $m m",
                res.display,
                listOf("$cm : $m", "$m : $cm", "${res.right} : ${res.left}", "1 : 10"),
                listOf("ابتدا $m متر را به ${m * 100} سانتی‌متر تبدیل می‌کنیم.") + res.steps,
                "پیش از نوشتن نسبت باید واحدها یکسان شوند (1m = 100cm).",
                "هم‌واحدکردن پیش از نسبت",
                r
            )
        },
        // 10. Unit conversion in ratio: minutes to hour
        QuestionTemplate("rat_t10", "ratio", "unit_ratio", DifficultyLevel.MEDIUM) { r ->
            val min = listOf(10, 12, 15, 20, 30, 40, 45)[r.nextInt(7)]
            val hours = r.nextInt(1, 4)
            val res = (RatioMath.simplify(BigInteger.valueOf(min.toLong()), BigInteger.valueOf((hours * 60).toLong())) as MathResult.Success).value
            q(
                "rat_t10", LearningModuleId.RATIO, "unit_ratio", DifficultyLevel.MEDIUM,
                "ur_min_h:$min:$hours",
                "نسبت $min دقیقه به $hours ساعت پس از هم‌واحدکردن و ساده‌سازی کدام است؟",
                "$min min : $hours h",
                res.display,
                listOf("$min : $hours", "${res.right} : ${res.left}", "1 : ${min}", "2 : 5"),
                listOf("$hours ساعت برابر ${hours * 60} دقیقه است.") + res.steps,
                "هر ساعت ۶۰ دقیقه است؛ پس $min به ${hours * 60} ساده می‌شود.",
                "نسبت واحدهای زمان",
                r
            )
        },
        // 11. Unit conversion: grams to kilograms
        QuestionTemplate("rat_t11", "ratio", "unit_ratio", DifficultyLevel.HARD) { r ->
            val g = listOf(100, 200, 250, 400, 500, 600, 750, 800)[r.nextInt(8)]
            val kg = r.nextInt(1, 4)
            val res = (RatioMath.simplify(BigInteger.valueOf(g.toLong()), BigInteger.valueOf((kg * 1000).toLong())) as MathResult.Success).value
            q(
                "rat_t11", LearningModuleId.RATIO, "unit_ratio", DifficultyLevel.HARD,
                "ur_g_kg:$g:$kg",
                "نسبت $g گرم به $kg کیلوگرم کدام است؟",
                "$g g : $kg kg",
                res.display,
                listOf("$g : $kg", "${res.right} : ${res.left}", "${g / 10} : $kg", "1 : 100"),
                listOf("$kg کیلوگرم = ${kg * 1000} گرم") + res.steps,
                "با تبدیل کیلوگرم به گرم (×1000)، نسبت ساده ${res.display} است.",
                "نسبت واحدهای جرم",
                r
            )
        },
        // 12..30 Word problems & direct proportions & part-to-whole
        QuestionTemplate("rat_t12", "ratio", "word_price", DifficultyLevel.EASY) { r ->
            val qty1 = r.nextInt(2, 6)
            val unitPrice = r.nextInt(5, 25)
            val price1 = qty1 * unitPrice
            val qty2 = r.nextInt(qty1 + 2, 12)
            val price2 = qty2 * unitPrice
            q(
                "rat_t12", LearningModuleId.RATIO, "word_price", DifficultyLevel.EASY,
                "price:$qty1=$price1->$qty2",
                "قیمت $qty1 دفترچه $price1 هزار تومان است. قیمت $qty2 دفترچه همان‌نوع چند هزار تومان است؟",
                "$qty1/$price1 = $qty2/x",
                price2.toString(),
                listOf("${price2 + unitPrice}", "${price2 - unitPrice}", "${price1 + qty2}", "${qty2 * qty1}"),
                listOf("قیمت هر دفترچه: $price1 ÷ $qty1 = $unitPrice هزار تومان", "قیمت $qty2 دفترچه: $qty2 × $unitPrice = $price2"),
                "با افزایش تعداد دفترچه، قیمت به همان نسبت افزایش می‌یابد (تناسب مستقیم).",
                "حل مسئله خرید با تناسب",
                r
            )
        },
        QuestionTemplate("rat_t13", "ratio", "word_recipe", DifficultyLevel.EASY) { r ->
            val people1 = r.nextInt(2, 5)
            val spoons1 = r.nextInt(2, 6)
            val mul = r.nextInt(2, 6)
            val people2 = people1 * mul
            val ans = spoons1 * mul
            q(
                "rat_t13", LearningModuleId.RATIO, "word_recipe", DifficultyLevel.EASY,
                "recipe:$people1:$spoons1*$mul",
                "برای تهیه شربت برای $people1 نفر به $spoons1 قاشق شکر نیاز است. برای $people2 نفر چند قاشق شکر لازم است؟",
                "$people1/$spoons1 = $people2/x",
                ans.toString(),
                listOf("${ans + spoons1}", "${ans - 1}", "${spoons1 + mul}", "${people2 + spoons1}"),
                listOf("تعداد نفرات $mul برابر شده است ($people2 ÷ $people1 = $mul).", "پس شکر هم $mul برابر می‌شود: $spoons1 × $mul = $ans"),
                "در دستور آشپزی مقدار مواد با تعداد نفرات تناسب مستقیم دارد.",
                "تناسب مستقیم در مسائل روزمره",
                r
            )
        },
        QuestionTemplate("rat_t14", "ratio", "part_whole", DifficultyLevel.MEDIUM) { r ->
            val (a, b) = coprimeRatio(r, 7)
            val total = a + b
            val askFirst = r.nextBoolean()
            val part = if (askFirst) a else b
            val label = if (askFirst) "پسرها به کل کلاس" else "دخترها به کل کلاس"
            val ans = "$part : $total"
            q(
                "rat_t14", LearningModuleId.RATIO, "part_whole", DifficultyLevel.MEDIUM,
                "pw:$a:$b:${if (askFirst) 1 else 2}",
                "اگر نسبت تعداد پسرها به دخترها در یک گروه $a به $b باشد، نسبت $label کدام است؟",
                "$a : $b  →  ? : ($a+$b)",
                ans,
                listOf("$a : $b", "$b : $a", "$total : $part", "${part + 1} : $total"),
                listOf("تعداد کل سهم‌ها برابر $a + $b = $total است.", "پس نسبت جزء به کل برابر $ans است."),
                "برای نسبت جزء به کل، باید سهم‌ها را جمع بزنیم ($a + $b = $total).",
                "نسبت جزء به کل",
                r
            )
        },
        QuestionTemplate("rat_t15", "ratio", "share_divide", DifficultyLevel.HARD) { r ->
            val (a, b) = coprimeRatio(r, 6)
            val partValue = r.nextInt(4, 15)
            val total = (a + b) * partValue
            val askFirst = r.nextBoolean()
            val ans = (if (askFirst) a else b) * partValue
            val other = (if (askFirst) b else a) * partValue
            q(
                "rat_t15", LearningModuleId.RATIO, "share_divide", DifficultyLevel.HARD,
                "share:$a:$b:$total:${if (askFirst) 1 else 2}",
                "مبلغ $total هزار تومان را به نسبت $a به $b بین علی و رضا تقسیم کرده‌ایم. سهم ${if (askFirst) "علی" else "رضا"} چند هزار تومان است؟",
                "$total → $a : $b",
                ans.toString(),
                listOf(other.toString(), "$partValue", "${ans + partValue}", "${total / 2}"),
                listOf("مجموع سهم‌ها = $a + $b = ${a + b}", "ارزش هر سهم = $total ÷ ${a + b} = $partValue", "سهم مورد نظر = ${if (askFirst) a else b} × $partValue = $ans"),
                "ابتدا کل را بر مجموع بخش‌های نسبت تقسیم کرده و سهم هر فرد را می‌یابیم.",
                "تقسیم مقدار به نسبت معلوم",
                r
            )
        },
        QuestionTemplate("rat_t16", "ratio", "table", DifficultyLevel.EASY) { r ->
            val rate = r.nextInt(8, 25)
            val col1 = "1" to "$rate"
            val col2 = "2" to "${rate * 2}"
            val col3 = "3" to "${rate * 3}"
            val askX = 4
            val ans = rate * askX
            q(
                "rat_t16", LearningModuleId.RATIO, "table", DifficultyLevel.EASY,
                "table:$rate:$askX",
                "در جدول تناسب زیر، قیمت ۴ عدد دفتر چند هزار تومان است؟",
                null,
                ans.toString(),
                listOf("${ans - rate}", "${ans + rate}", "${ans + 5}", "${rate * 5}"),
                listOf("در ردیف بالا ×$askX شده، پس در ردیف پایین هم ×$askX می‌شود: $rate × $askX = $ans."),
                "قیمت واحد ثابت برابر $rate است؛ پس ۴ عدد می‌شود $ans.",
                "خواندن جدول تناسب",
                r,
                VisualSpec.ProportionTableSpec("تعداد", "قیمت", listOf(col1, col2, col3, "4" to "?"))
            )
        },
        QuestionTemplate("rat_t17", "ratio", "speed", DifficultyLevel.MEDIUM) { r ->
            val speed = r.nextInt(40, 100)
            val h1 = r.nextInt(2, 5)
            val d1 = speed * h1
            val h2 = h1 + r.nextInt(1, 4)
            val d2 = speed * h2
            q(
                "rat_t17", LearningModuleId.RATIO, "speed", DifficultyLevel.MEDIUM,
                "speed:$speed:$h1:$h2",
                "خودرویی با سرعت ثابت در $h1 ساعت مسافتی برابر $d1 کیلومتر می‌رود. در $h2 ساعت چند کیلومتر طی می‌کند؟",
                "$h1/$d1 = $h2/x",
                d2.toString(),
                listOf("${d2 + speed}", "${d2 - speed}", "${d1 + h2}", "${speed * 2}"),
                listOf("مسافت در ۱ ساعت: $d1 ÷ $h1 = $speed کیلومتر", "در $h2 ساعت: $h2 × $speed = $d2 کیلومتر"),
                "با سرعت ثابت، مسافت با زمان تناسب مستقیم دارد.",
                "مسائل سرعت و تناسب",
                r
            )
        },
        QuestionTemplate("rat_t18", "ratio", "scale", DifficultyLevel.HARD) { r ->
            val scaleCmPerM = listOf(1, 2, 5, 10)[r.nextInt(4)]
            val mapCm = r.nextInt(3, 12)
            val realMeters = mapCm * scaleCmPerM * 10
            val ans = realMeters
            val cmPer10 = scaleCmPerM * 10
            q(
                "rat_t18", LearningModuleId.RATIO, "scale", DifficultyLevel.HARD,
                "scale:$cmPer10:$mapCm",
                "در یک نقشه، هر ۱ سانتی‌متر نمایانگر $cmPer10 متر در واقعیت است. طول $mapCm سانتی‌متر روی نقشه برابر چند متر واقعی است؟",
                "1/$cmPer10 = $mapCm/x",
                ans.toString(),
                listOf("${ans + cmPer10}", "${ans / 10}", "${mapCm + cmPer10}", "${ans * 2}"),
                listOf("x = $mapCm × $cmPer10 = $ans متر"),
                "فاصلهٔ روی نقشه با فاصلهٔ واقعی متناسب است.",
                "کاربرد تناسب در مقیاس نقشه",
                r
            )
        },
        QuestionTemplate("rat_t19", "ratio", "compare_ratios", DifficultyLevel.HARD) { r ->
            val (a1, b1) = coprimeRatio(r, 6)
            val (a2, b2) = coprimeRatio(r, 6)
            val r1 = Rational.of(a1.toLong(), b1.toLong())
            val r2 = Rational.of(a2.toLong(), b2.toLong())
            val symbol = when {
                r1 > r2 -> ">"
                r1 < r2 -> "<"
                else -> "="
            }
            q(
                "rat_t19", LearningModuleId.RATIO, "compare_ratios", DifficultyLevel.HARD,
                "cmpr:$a1:$b1|$a2:$b2",
                "برای مقایسهٔ دو نسبت زیر کدام علامت درست است؟",
                "$a1/$b1  ؟  $a2/$b2",
                symbol,
                listOf(">", "<", "=", "نامشخص"),
                listOf("دو نسبت را هم‌مخرج می‌کنیم و مقایسه می‌کنیم."),
                "نسبت $a1:$b1 به‌صورت کسر با $a2:$b2 مقایسه می‌شود.",
                "مقایسه دو نسبت",
                r
            )
        },
        QuestionTemplate("rat_t20", "ratio", "check_proportion", DifficultyLevel.MEDIUM) { r ->
            val (a, b) = coprimeRatio(r, 7)
            val k = r.nextInt(2, 6)
            val valid = r.nextBoolean()
            val c = a * k
            val d = if (valid) b * k else b * k + 1
            q(
                "rat_t20", LearningModuleId.RATIO, "check_proportion", DifficultyLevel.MEDIUM,
                "chk:$a/$b=$c/$d",
                "آیا تساوی دو نسبت زیر یک «تناسب» برقرار می‌کند؟",
                "$a/$b  ؟  $c/$d",
                if (valid) "بله، تناسب برقرار است" else "خیر، تناسب نیست",
                listOf("بله، تناسب برقرار است", "خیر، تناسب نیست", "فقط در اعداد فرد", "نیاز به واحد دارد"),
                listOf("حاصل‌ضرب طرفین: ${a * d} و حاصل‌ضرب وسطین: ${b * c}"),
                if (valid) "چون ${a * d} = ${b * c} است، تناسب برقرار است." else "چون ${a * d} ≠ ${b * c} است، تناسب برقرار نیست.",
                "بررسی درستی تناسب با طرفین و وسطین",
                r
            )
        },
        QuestionTemplate("rat_t21", "ratio", "word_fuel", DifficultyLevel.MEDIUM) { r ->
            val litersPer100 = r.nextInt(5, 11)
            val km = r.nextInt(2, 7) * 100
            val needed = litersPer100 * (km / 100)
            q(
                "rat_t21", LearningModuleId.RATIO, "word_fuel", DifficultyLevel.MEDIUM,
                "fuel:$litersPer100:$km",
                "خودرویی در هر ۱۰۰ کیلومتر، $litersPer100 لیتر بنزین مصرف می‌کند. برای $km کیلومتر چند لیتر بنزین نیاز دارد؟",
                "100/$litersPer100 = $km/x",
                needed.toString(),
                listOf("${needed + litersPer100}", "${needed - litersPer100}", "${km / 10}", "${litersPer100 * 10}"),
                listOf("$km ÷ 100 = ${km / 100} برابر", "مصرف = ${km / 100} × $litersPer100 = $needed لیتر"),
                "مصرف سوخت با مسافت تناسب مستقیم دارد.",
                "مسئله مصرف سوخت",
                r
            )
        },
        QuestionTemplate("rat_t22", "ratio", "word_garden", DifficultyLevel.EASY) { r ->
            val (a, b) = coprimeRatio(r, 6)
            val mul = r.nextInt(2, 8)
            val apples = a * mul
            val pears = b * mul
            q(
                "rat_t22", LearningModuleId.RATIO, "word_garden", DifficultyLevel.EASY,
                "garden:$a:$b*$mul",
                "در باغی به ازای هر $a درخت سیب، $b درخت گلابی هست. اگر $apples درخت سیب داشته باشیم، چند درخت گلابی داریم؟",
                "$a/$b = $apples/x",
                pears.toString(),
                listOf("${pears + b}", "${pears - 1}", "${apples + b}", "${a * mul + 1}"),
                listOf("$apples ÷ $a = $mul برابر", "$b × $mul = $pears"),
                "نسبت سیب به گلابی ثابت و برابر $a:$b است.",
                "حل مسئله تناسب",
                r
            )
        },
        QuestionTemplate("rat_t23", "ratio", "ratio_to_other", DifficultyLevel.MEDIUM) { r ->
            val (a, b) = coprimeRatio(r, 8)
            val ans = "$b : $a"
            q(
                "rat_t23", LearningModuleId.RATIO, "ratio_to_other", DifficultyLevel.MEDIUM,
                "flip:$a:$b",
                "اگر نسبت طول به عرض مستطیلی $a : $b باشد، نسبت «عرض به طول» کدام است؟",
                "$a : $b  →  عرض : طول",
                ans,
                listOf("$a : $b", "$a : ${a + b}", "${a + b} : $b", "1 : $a"),
                listOf("با عوض‌شدن ترتیب خواندن (عرض به طول)، جای دو عدد نسبت نیز جابه‌جا می‌شود."),
                "ترتیب نسبت با ترتیب عبارت کلامی مطابقت دارد: عرض به طول = $b : $a.",
                "دقت در ترتیب نسبت",
                r
            )
        },
        QuestionTemplate("rat_t24", "ratio", "unit_rate", DifficultyLevel.EASY) { r ->
            val qty = r.nextInt(3, 9)
            val unitRate = r.nextInt(12, 45)
            val total = qty * unitRate
            q(
                "rat_t24", LearningModuleId.RATIO, "unit_rate", DifficultyLevel.EASY,
                "rate:$total/$qty",
                "ماشینی در $qty دقیقه مساوی، $total صفحه چاپ می‌کند. نرخ چاپ در هر ۱ دقیقه چند صفحه است؟",
                "$total ÷ $qty",
                unitRate.toString(),
                listOf("${unitRate + 2}", "${(unitRate - 2).coerceAtLeast(1)}", "${total - qty}", "${qty * 2}"),
                listOf("نرخ واحد = کل کار ÷ زمان = $total ÷ $qty = $unitRate"),
                "برای یافتن نرخ واحد، مقدار کل را بر تعداد واحد تقسیم می‌کنیم.",
                "یافتن نرخ واحد",
                r
            )
        },
        QuestionTemplate("rat_t25", "ratio", "perimeter_ratio", DifficultyLevel.HARD) { r ->
            val (a, b) = coprimeRatio(r, 7)
            val k = r.nextInt(2, 7)
            val perimeter = 2 * (a + b) * k
            val ans = a * k
            q(
                "rat_t25", LearningModuleId.RATIO, "perimeter_ratio", DifficultyLevel.HARD,
                "rect_p:$a:$b:$k",
                "محیط مستطیلی $perimeter سانتی‌متر و نسبت طول به عرض آن $a : $b است. طول آن چند سانتی‌متر است؟",
                "2(l+w)=$perimeter, l:w=$a:$b",
                ans.toString(),
                listOf("${b * k}", "${ans * 2}", "${(a + b) * k}", "${ans + k}"),
                listOf("نصف محیط = طول + عرض = ${perimeter / 2}", "ارزش هر سهم = ${perimeter / 2} ÷ ${a + b} = $k", "طول = $a × $k = $ans"),
                "مجموع طول و عرض نصف محیط است؛ آن را به نسبت $a:$b تقسیم می‌کنیم.",
                "مسئله هندسی با نسبت",
                r
            )
        },
        QuestionTemplate("rat_t26", "ratio", "missing_both", DifficultyLevel.MEDIUM) { r ->
            val (a, b) = coprimeRatio(r, 6)
            val k = r.nextInt(2, 7)
            val m = k + 2
            val ans = b * m
            q(
                "rat_t26", LearningModuleId.RATIO, "missing_both", DifficultyLevel.MEDIUM,
                "chain:$a:$b:$k:$m",
                "در زنجیره تناسب $a/$b = ${a * k}/${b * k} = ${a * m}/x، مقدار x کدام است؟",
                "$a/$b = ${a * m}/x",
                ans.toString(),
                listOf("${b * k}", "${ans + b}", "${a * m}", "${ans - 2}"),
                listOf("نسبت پایه $a:$b است و در $m ضرب شده: $b × $m = $ans."),
                "همهٔ ستون‌های جدول تناسب از ضرب یک نسبت پایه در عددهای صحیح ساخته می‌شوند.",
                "جدول تناسب‌های زنجیره‌ای",
                r
            )
        },
        QuestionTemplate("rat_t27", "ratio", "decimal_ratio", DifficultyLevel.HARD) { r ->
            val d1 = BigDecimal("0.${r.nextInt(2, 9)}")
            val d2 = BigDecimal("0.${r.nextInt(2, 9)}")
            val i1 = d1.multiply(BigDecimal("10")).toBigInteger()
            val i2 = d2.multiply(BigDecimal("10")).toBigInteger()
            val res = (RatioMath.simplify(i1, i2) as MathResult.Success).value
            q(
                "rat_t27", LearningModuleId.RATIO, "decimal_ratio", DifficultyLevel.HARD,
                "dec_rat:${d1.toPlainString()}:${d2.toPlainString()}",
                "شکل ساده‌شدهٔ نسبت دو عدد اعشاری ${d1.toPlainString()} : ${d2.toPlainString()} کدام است؟",
                "${d1.toPlainString()} : ${d2.toPlainString()}",
                res.display,
                listOf("${res.right} : ${res.left}", "${i1 + java.math.BigInteger.ONE} : ${i2 + java.math.BigInteger.ONE}", "${i1 * java.math.BigInteger.valueOf(2L)} : $i2", "1 : 10"),
                listOf("ابتدا هر دو طرف را در ۱۰ ضرب می‌کنیم تا عدد صحیح شوند: $i1 : $i2") + res.steps,
                "ضرب هر دو طرف نسبت در ۱۰ ممیز را حذف می‌کند و ساده‌سازی آسان می‌شود.",
                "ساده‌کردن نسبت اعشاری",
                r
            )
        },
        QuestionTemplate("rat_t28", "ratio", "non_zero_rule", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(2, 9)
            q(
                "rat_t28", LearningModuleId.RATIO, "non_zero_rule", DifficultyLevel.EASY,
                "nz_rule:$a:$b",
                "اگر هر دو طرف نسبت $a : $b را در عدد ۴ ضرب کنیم، چه اتفاقی می‌افتد؟",
                "($a×4) : ($b×4)",
                "نسبت جدید با نسبت قبلی مساوی می‌ماند",
                listOf("نسبت ۴ برابر بزرگ‌تر می‌شود", "نسبت ۴ برابر کوچک‌تر می‌شود", "ترتیب نسبت برعکس می‌شود"),
                listOf("ضرب هر دو طرف در یک عدد غیرصفر مقدار نسبت را تغییر نمی‌دهد."),
                "مانند کسرها، ضرب هم‌زمان در ۴ یک نسبت هم‌ارز تولید می‌کند.",
                "ویژگی نسبت‌های مساوی",
                r
            )
        },
        QuestionTemplate("rat_t29", "ratio", "angle_ratio", DifficultyLevel.HARD) { r ->
            val triples = listOf(Triple(1, 1, 1), Triple(1, 2, 3), Triple(1, 1, 2), Triple(2, 3, 4), Triple(1, 2, 2))
            val (a, b, c) = triples[r.nextInt(triples.size)]
            val sum = a + b + c
            val unit = 180 / sum
            val maxAngle = maxOf(a, b, c) * unit
            q(
                "rat_t29", LearningModuleId.RATIO, "angle_ratio", DifficultyLevel.HARD,
                "tri_ang:$a:$b:$c",
                "نسبت زوایای یک مثلث $a : $b : $c است. بزرگ‌ترین زاویه چند درجه است؟",
                "$a : $b : $c  (مجموع = 180°)",
                "${maxAngle}°",
                listOf("${minOf(a, b, c) * unit}°", "${unit}°", "${(maxAngle + 10)}°", "90°").distinct(),
                listOf("مجموع زاویه‌های مثلث ۱۸۰° است.", "ارزش هر سهم: 180 ÷ $sum = $unit°", "بزرگ‌ترین زاویه: ${maxOf(a, b, c)} × $unit° = ${maxAngle}°"),
                "۱۸۰ درجه را به نسبت زاویه‌ها تقسیم می‌کنیم.",
                "تناسب در زوایای مثلث",
                r
            )
        },
        QuestionTemplate("rat_t30", "ratio", "mixture", DifficultyLevel.HARD) { r ->
            val (a, b) = coprimeRatio(r, 5)
            val mul = r.nextInt(3, 10)
            val first = a * mul
            val second = b * mul
            val total = first + second
            q(
                "rat_t30", LearningModuleId.RATIO, "mixture", DifficultyLevel.HARD,
                "mix:$a:$b:$total",
                "در مخلوطی به وزن کل $total گرم، نسبت آب به شربت $a : $b است. چند گرم شربت در مخلوط است؟",
                "$total g  →  $a : $b",
                "$second گرم",
                listOf("$first گرم", "${mul} گرم", "${second + mul} گرم", "${total / 2} گرم"),
                listOf("کل بخش‌ها = $a + $b = ${a + b}", "هر سهم = $total ÷ ${a + b} = $mul گرم", "مقدار شربت = $b × $mul = $second گرم"),
                "شربت $b سهم از ${a + b} سهم کل مخلوط است.",
                "کاربرد نسبت در مخلوط‌ها",
                r
            )
        }
    )

    // =========================================================================
    // LEVEL 20: PERCENTAGE (30 templates)
    // =========================================================================
    val percentageTemplates: List<QuestionTemplate> = listOf(
        // 1. Visual 100-grid percent recognition
        QuestionTemplate("pct_t1", "percentage", "visual_grid", DifficultyLevel.EASY) { r ->
            val p = listOf(10, 15, 20, 25, 30, 35, 40, 45, 50, 60, 65, 70, 75, 80, 85, 90)[r.nextInt(16)]
            q(
                "pct_t1", LearningModuleId.PERCENTAGE, "visual_grid", DifficultyLevel.EASY,
                "grid:$p",
                "در جدول صدتایی زیر، چند درصد خانه‌ها رنگ شده‌اند؟",
                null,
                "$p%",
                listOf("${100 - p}%", "${p / 5}%", "${(p + 10).coerceAtMost(99)}%", "0.$p%"),
                listOf("از کل ۱۰۰ خانه، $p خانه رنگی است؛ یعنی $p%."),
                "درصد یعنی تعداد بخش‌ها از هر ۱۰۰ قسمت مساوی.",
                "درک تصویری درصد",
                r,
                VisualSpec.PercentageGridSpec(p, "$p خانه از ۱۰۰ خانه")
            )
        },
        // 2. Percent to simplified fraction
        QuestionTemplate("pct_t2", "percentage", "pct_to_frac", DifficultyLevel.EASY) { r ->
            val p = listOf(5, 10, 15, 20, 25, 30, 40, 50, 60, 70, 75, 80, 90)[r.nextInt(13)]
            val conv = PercentageMath.percentToAll(BigDecimal(p))
            q(
                "pct_t2", LearningModuleId.PERCENTAGE, "pct_to_frac", DifficultyLevel.EASY,
                "p2f:$p",
                "شکل کسری ساده‌شدهٔ $p% کدام است؟",
                "$p%",
                conv.fractionDisplay,
                listOf("$p/10", "1/$p", "${p}/1000", if (conv.fractionDisplay == "1/4") "1/2" else "1/4"),
                conv.steps,
                "$p% برابر $p/100 است که پس از ساده‌کردن ${conv.fractionDisplay} می‌شود.",
                "تبدیل درصد به کسر",
                r
            )
        },
        // 3. Percent to decimal
        QuestionTemplate("pct_t3", "percentage", "pct_to_dec", DifficultyLevel.EASY) { r ->
            val p = r.nextInt(2, 99)
            val conv = PercentageMath.percentToAll(BigDecimal(p))
            q(
                "pct_t3", LearningModuleId.PERCENTAGE, "pct_to_dec", DifficultyLevel.EASY,
                "p2d:$p",
                "نمایش اعشاری $p% کدام است؟",
                "$p%",
                conv.decimalDisplay,
                listOf("$p.0", DecimalMath.formatClean(BigDecimal(p).divide(BigDecimal("10"))), DecimalMath.formatClean(BigDecimal(p).divide(BigDecimal("1000"))), "0.0$p"),
                conv.steps,
                "با تقسیم $p بر ۱۰۰ (دو رقم به چپ)، عدد اعشاری ${conv.decimalDisplay} به‌دست می‌آید.",
                "تبدیل درصد به اعشار",
                r
            )
        },
        // 4. Decimal to percent
        QuestionTemplate("pct_t4", "percentage", "dec_to_pct", DifficultyLevel.EASY) { r ->
            val p = r.nextInt(5, 98)
            val dec = BigDecimal(p).divide(BigDecimal("100"))
            val res = PercentageMath.decimalToPercent(dec)
            q(
                "pct_t4", LearningModuleId.PERCENTAGE, "dec_to_pct", DifficultyLevel.EASY,
                "d2p:${DecimalMath.formatClean(dec)}",
                "عدد اعشاری ${DecimalMath.formatClean(dec)} معادل چند درصد است؟",
                DecimalMath.formatClean(dec),
                res.display,
                listOf("${DecimalMath.formatClean(dec)}%", "${p * 10}%", "${p / 10.0}%", "${100 - p}%"),
                res.steps,
                "برای تبدیل اعشار به درصد، آن را در ۱۰۰ ضرب می‌کنیم.",
                "تبدیل اعشار به درصد",
                r
            )
        },
        // 5. Small decimal (< 0.1) to percent
        QuestionTemplate("pct_t5", "percentage", "dec_to_pct", DifficultyLevel.MEDIUM) { r ->
            val p = r.nextInt(1, 10)
            val dec = BigDecimal(p).divide(BigDecimal("100"))
            val res = PercentageMath.decimalToPercent(dec)
            q(
                "pct_t5", LearningModuleId.PERCENTAGE, "dec_to_pct", DifficultyLevel.MEDIUM,
                "d2p_sm:${dec.toPlainString()}",
                "عدد اعشاری ${dec.toPlainString()} برابر چند درصد است؟",
                dec.toPlainString(),
                res.display,
                listOf("${p * 10}%", "0.${p}%", "${p * 100}%", "1%"),
                res.steps,
                "${dec.toPlainString()} × 100 = $p%.",
                "دقت در درصدهای یک‌رقمی",
                r
            )
        },
        // 6. Fraction to percent
        QuestionTemplate("pct_t6", "percentage", "frac_to_pct", DifficultyLevel.EASY) { r ->
            val pairs = listOf(1 to 2, 1 to 4, 3 to 4, 1 to 5, 2 to 5, 3 to 5, 4 to 5, 1 to 10, 3 to 10, 7 to 10, 9 to 10, 3 to 20, 7 to 20, 9 to 20, 11 to 25, 13 to 50)
            val (n, d) = pairs[r.nextInt(pairs.size)]
            val res = (PercentageMath.fractionToPercent(BigDecimal(n), BigDecimal(d)) as MathResult.Success).value
            q(
                "pct_t6", LearningModuleId.PERCENTAGE, "frac_to_pct", DifficultyLevel.EASY,
                "f2p:$n/$d",
                "کسر $n/$d معادل چند درصد است؟",
                "$n/$d",
                res.display,
                listOf("$n%", "${n * d}%", "${res.value.toInt() + 10}%", "${(res.value.toInt() - 5).coerceAtLeast(1)}%"),
                res.steps,
                "($n ÷ $d) × 100 = ${res.display}.",
                "تبدیل کسر به درصد",
                r
            )
        },
        // 7. Compute P% of N (easy multiples of 10)
        QuestionTemplate("pct_t7", "percentage", "pct_of_num", DifficultyLevel.EASY) { r ->
            val p = listOf(10, 20, 25, 30, 40, 50, 60, 75, 80, 90)[r.nextInt(10)]
            val n = listOf(40, 60, 80, 100, 120, 160, 200, 240, 300, 400)[r.nextInt(10)]
            val res = PercentageMath.percentOf(BigDecimal(p), BigDecimal(n))
            q(
                "pct_t7", LearningModuleId.PERCENTAGE, "pct_of_num", DifficultyLevel.EASY,
                "pof:$p*$n",
                "$p% از عدد $n برابر چند است؟",
                "$p% × $n",
                res.display,
                listOf(
                    "${(res.value.toInt() + 10)}",
                    "${(res.value.toInt() - 5).coerceAtLeast(1)}",
                    "${p + n}",
                    "${res.value.toInt() * 2}"
                ),
                res.steps,
                "($p × $n) ÷ 100 = ${res.display}.",
                "محاسبه درصد یک مقدار",
                r
            )
        },
        // 8. Compute any P% of any nice N
        QuestionTemplate("pct_t8", "percentage", "pct_of_num", DifficultyLevel.MEDIUM) { r ->
            val p = r.nextInt(5, 95)
            val n = listOf(100, 200, 300, 400, 500)[r.nextInt(5)]
            val res = PercentageMath.percentOf(BigDecimal(p), BigDecimal(n))
            q(
                "pct_t8", LearningModuleId.PERCENTAGE, "pct_of_num", DifficultyLevel.MEDIUM,
                "pof_m:$p*$n",
                "مقدار $p درصد از $n چقدر است؟",
                "$p% × $n",
                res.display,
                listOf(
                    "${res.value.toInt() + n / 100}",
                    "${(res.value.toInt() - 3).coerceAtLeast(1)}",
                    "${p + n / 100}",
                    "${res.value.toInt() + 10}"
                ),
                res.steps,
                "$p% از $n یعنی ($p × $n) ÷ 100 = ${res.display}.",
                "محاسبه درصد یک مقدار",
                r
            )
        },
        // 9. What percent is part of whole?
        QuestionTemplate("pct_t9", "percentage", "part_to_pct", DifficultyLevel.MEDIUM) { r ->
            val whole = listOf(20, 25, 40, 50, 80, 100, 200)[r.nextInt(7)]
            val p = listOf(15, 20, 25, 30, 40, 50, 60, 75, 80)[r.nextInt(9)]
            val partBd = BigDecimal(whole * p).divide(BigDecimal("100"))
            val part = DecimalMath.formatClean(partBd)
            val res = (PercentageMath.whatPercentOf(partBd, BigDecimal(whole)) as MathResult.Success).value
            q(
                "pct_t9", LearningModuleId.PERCENTAGE, "part_to_pct", DifficultyLevel.MEDIUM,
                "whatp:$part/$whole",
                "عدد $part چند درصد از $whole است؟",
                "($part ÷ $whole) × 100%",
                res.display,
                listOf("${whole - p}%", "${res.value.toInt() + 10}%", "${(res.value.toInt() - 5).coerceAtLeast(1)}%", "$part%"),
                res.steps,
                "نسبت $part به $whole را در ۱۰۰ ضرب می‌کنیم.",
                "درصد جزء نسبت به کل",
                r
            )
        },
        // 10. Score out of 20 to percentage
        QuestionTemplate("pct_t10", "percentage", "exam_score", DifficultyLevel.EASY) { r ->
            val score = r.nextInt(8, 20)
            val res = (PercentageMath.whatPercentOf(BigDecimal(score), BigDecimal(20)) as MathResult.Success).value
            q(
                "pct_t10", LearningModuleId.PERCENTAGE, "exam_score", DifficultyLevel.EASY,
                "score20:$score",
                "دانش‌آموزی نمرهٔ $score از ۲۰ گرفته است. نمرهٔ او چند درصد است؟",
                "$score / 20",
                res.display,
                listOf("${score * 4}%", "${(score * 5 + 5).coerceAtMost(100)}%", "${score}%", "${100 - score * 5}%"),
                res.steps,
                "مخرج ۲۰ را در ۵ ضرب می‌کنیم تا ۱۰۰ شود؛ پس نمره $score × 5 = ${res.display} است.",
                "تبدیل نمره به درصد",
                r
            )
        },
        // 11. Percentage increase
        QuestionTemplate("pct_t11", "percentage", "increase", DifficultyLevel.MEDIUM) { r ->
            val base = listOf(40, 50, 80, 100, 120, 150, 200, 300, 400)[r.nextInt(9)]
            val p = listOf(10, 20, 25, 30, 50)[r.nextInt(5)]
            val res = PercentageMath.increaseByPercent(BigDecimal(base), BigDecimal(p))
            q(
                "pct_t11", LearningModuleId.PERCENTAGE, "increase", DifficultyLevel.MEDIUM,
                "inc:$base+$p",
                "اگر عدد $base به میزان $p% افزایش یابد، به چه عددی می‌رسد؟",
                "$base + $p%",
                res.display,
                listOf("${base + p}", "${base - (res.value.toInt() - base)}", "${res.value.toInt() + 10}", "${res.value.toInt() - base}"),
                res.steps,
                "مقدار افزایش را به $base اضافه می‌کنیم.",
                "محاسبه افزایش درصدی",
                r
            )
        },
        // 12. Percentage decrease / discount
        QuestionTemplate("pct_t12", "percentage", "decrease", DifficultyLevel.MEDIUM) { r ->
            val price = listOf(60, 80, 100, 120, 160, 200, 250, 300, 400)[r.nextInt(9)]
            val p = listOf(10, 15, 20, 25, 30, 50)[r.nextInt(6)]
            val res = PercentageMath.decreaseByPercent(BigDecimal(price), BigDecimal(p))
            val delta = price - res.value.toInt()
            q(
                "pct_t12", LearningModuleId.PERCENTAGE, "decrease", DifficultyLevel.MEDIUM,
                "dec:$price-$p",
                "کالایی با قیمت $price هزار تومان با $p% تخفیف فروخته می‌شود. قیمت نهایی چند هزار تومان است؟",
                "$price - $p%",
                res.display,
                listOf("${price - p}", "$delta", "${price + delta}", "${res.value.toInt() + 5}"),
                res.steps,
                "مبلغ تخفیف ($delta) را از قیمت اولیه ($price) کم می‌کنیم تا ${res.display} به‌دست آید.",
                "محاسبه تخفیف و کاهش درصدی",
                r
            )
        },
        // 13..30 rich variety of percentage problems (find discount only, find original price, successive change, tax, 50%/25%/10% shortcuts, >100% meaning, decimal percent)
        QuestionTemplate("pct_t13", "percentage", "discount_amount", DifficultyLevel.EASY) { r ->
            val price = r.nextInt(4, 30) * 10
            val p = listOf(10, 20, 30, 40, 50)[r.nextInt(5)]
            val disc = PercentageMath.percentOf(BigDecimal(p), BigDecimal(price))
            q(
                "pct_t13", LearningModuleId.PERCENTAGE, "discount_amount", DifficultyLevel.EASY,
                "disc_only:$price*$p",
                "برای کتابی به قیمت $price هزار تومان، $p% تخفیف در نظر گرفته شده است. «مقدار تخفیف» چند هزار تومان است؟",
                "$p% × $price",
                disc.display,
                listOf("${price - disc.value.toInt()}", "$p", "${disc.value.toInt() + 5}", "${price + disc.value.toInt()}"),
                disc.steps,
                "سؤال فقط مقدار تخفیف را خواسته است: $p% از $price = ${disc.display}.",
                "تفکیک مقدار تخفیف از قیمت نهایی",
                r
            )
        },
        QuestionTemplate("pct_t14", "percentage", "find_whole", DifficultyLevel.HARD) { r ->
            val p = listOf(10, 20, 25, 50)[r.nextInt(4)]
            val whole = (r.nextInt(4, 25)) * (100 / p)
            val part = (whole * p) / 100
            q(
                "pct_t14", LearningModuleId.PERCENTAGE, "find_whole", DifficultyLevel.HARD,
                "whole_of:$p:$part",
                "اگر $p% از یک عدد برابر $part باشد، خود آن عدد کدام است؟",
                "$p% × x = $part",
                whole.toString(),
                listOf("${part * 2}", "${whole + part}", "${(whole - 10).coerceAtLeast(1)}", "${part + p}"),
                listOf("$p% = $p/100", "x = ($part × 100) ÷ $p = $whole"),
                "وقتی $p% از عدد $part است، عدد کامل برابر ($part × 100) ÷ $p = $whole می‌شود.",
                "یافتن مقدار کل از روی درصد",
                r
            )
        },
        QuestionTemplate("pct_t15", "percentage", "word_tax", DifficultyLevel.HARD) { r ->
            val base = listOf(100, 200, 300, 400, 500)[r.nextInt(5)]
            val tax = listOf(9, 10)[r.nextInt(2)]
            val res = PercentageMath.increaseByPercent(BigDecimal(base), BigDecimal(tax))
            q(
                "pct_t15", LearningModuleId.PERCENTAGE, "word_tax", DifficultyLevel.HARD,
                "tax:$base+$tax",
                "قیمت فاکتور $base هزار تومان است و $tax% مالیات به آن اضافه می‌شود. مبلغ قابل پرداخت کدام است؟",
                "$base + $tax%",
                res.display,
                listOf("${base - (res.value.toInt() - base)}", "${res.value.toInt() - base}", "$base", "${base + tax + 5}"),
                res.steps,
                "مالیات یک افزایش درصدی است که روی قیمت اولیه جمع می‌شود.",
                "کاربرد مالیات در درصد",
                r
            )
        },
        QuestionTemplate("pct_t16", "percentage", "find_orig_after_discount", DifficultyLevel.HARD) { r ->
            val disc = listOf(10, 20, 25, 50)[r.nextInt(4)]
            val orig = r.nextInt(4, 15) * 20
            val paid = (orig * (100 - disc)) / 100
            q(
                "pct_t16", LearningModuleId.PERCENTAGE, "find_orig_after_discount", DifficultyLevel.HARD,
                "orig:$orig:$disc",
                "کالایی پس از $disc% تخفیف، به قیمت $paid هزار تومان خریده شده است. قیمت اولیهٔ آن چند هزار تومان بوده است؟",
                "x × ${100 - disc}% = $paid",
                orig.toString(),
                listOf("${paid + (paid * disc / 100)}", "${paid + disc}", "${orig + 20}", "${paid * 2}"),
                listOf("قیمت پرداختی معادل ${100 - disc}% قیمت اصلی است.", "قیمت اصلی = ($paid × 100) ÷ ${100 - disc} = $orig"),
                "توجه کنید: درصد تخفیف روی قیمت اصلی اعمال شده، نه روی قیمت پرداختی!",
                "یافتن قیمت اولیه پیش از تخفیف",
                r
            )
        },
        QuestionTemplate("pct_t17", "percentage", "shortcut", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(4, 45) * 4
            val ans = n / 4
            q(
                "pct_t17", LearningModuleId.PERCENTAGE, "shortcut", DifficultyLevel.EASY,
                "25pct:$n",
                "۲۵% از عدد $n معادل تقسیم $n بر چه عددی و برابر چند است؟",
                "25% × $n",
                "$ans",
                listOf("${n / 2}", "${n / 5}", "${ans + 4}", "${n - 25}"),
                listOf("25% = 1/4؛ پس ۲۵% هر عدد برابر یک‌چهارم آن است: $n ÷ 4 = $ans."),
                "محاسبه ذهنی ۲۵% با تقسیم بر ۴ انجام می‌شود.",
                "محاسبه ذهنی درصدهای پرکاربرد",
                r
            )
        },
        QuestionTemplate("pct_t18", "percentage", "shortcut", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(3, 50) * 10
            val ans = n / 10
            q(
                "pct_t18", LearningModuleId.PERCENTAGE, "shortcut", DifficultyLevel.EASY,
                "10pct:$n",
                "۱۰% از عدد $n برابر کدام گزینه است؟",
                "10% × $n",
                "$ans",
                listOf("${n - 10}", "${n / 5}", "${ans * 2}", "${ans + 1}"),
                listOf("10% = 1/10؛ یعنی عدد $n را بر ۱۰ تقسیم می‌کنیم: $ans."),
                "برای ۱۰% یک عدد کافی است یک صفر آن را برداریم (یا ممیز را یک رقم به چپ ببریم).",
                "محاسبه ذهنی ۱۰ درصد",
                r
            )
        },
        QuestionTemplate("pct_t19", "percentage", "decimal_percent", DifficultyLevel.MEDIUM) { r ->
            val p = BigDecimal("${r.nextInt(1, 9)}.5")
            val n = listOf(200, 400, 600, 800, 1000)[r.nextInt(5)]
            val res = PercentageMath.percentOf(p, BigDecimal(n))
            q(
                "pct_t19", LearningModuleId.PERCENTAGE, "decimal_percent", DifficultyLevel.MEDIUM,
                "dec_p:${p.toPlainString()}*$n",
                "${p.toPlainString()}% از عدد $n چقدر است؟",
                "${p.toPlainString()}% × $n",
                res.display,
                listOf(
                    DecimalMath.formatClean(res.value.multiply(BigDecimal("10"))),
                    DecimalMath.formatClean(res.value.add(BigDecimal("5"))),
                    DecimalMath.formatClean(res.value.subtract(BigDecimal("2")).coerceAtLeast(BigDecimal.ONE)),
                    "${n / 10}"
                ),
                res.steps,
                "درصد می‌تواند اعشاری باشد؛ (${p.toPlainString()} × $n) ÷ 100 = ${res.display}.",
                "محاسبه درصد اعشاری",
                r
            )
        },
        QuestionTemplate("pct_t20", "percentage", "gt100", DifficultyLevel.MEDIUM) { r ->
            val p = listOf(120, 125, 150, 200)[r.nextInt(4)]
            val n = listOf(20, 40, 60, 80, 100)[r.nextInt(5)]
            val res = PercentageMath.percentOf(BigDecimal(p), BigDecimal(n))
            q(
                "pct_t20", LearningModuleId.PERCENTAGE, "gt100", DifficultyLevel.MEDIUM,
                "gt100:$p*$n",
                "$p% از عدد $n برابر چند است؟",
                "$p% × $n",
                res.display,
                listOf("$n", "${res.value.toInt() - n}", "${res.value.toInt() + 10}", "${n / 2}"),
                res.steps,
                "درصد بیش از ۱۰۰% یعنی مقداری بزرگ‌تر از خود عدد اولیه.",
                "درصدهای بزرگ‌تر از ۱۰۰٪",
                r
            )
        },
        QuestionTemplate("pct_t21", "percentage", "complement", DifficultyLevel.EASY) { r ->
            val p = r.nextInt(15, 85)
            val rest = 100 - p
            q(
                "pct_t21", LearningModuleId.PERCENTAGE, "complement", DifficultyLevel.EASY,
                "comp:$p",
                "اگر $p% ظرفیت یک مخزن پر باشد، چند درصد آن خالی است؟",
                "100% - $p%",
                "$rest%",
                listOf("${(rest + 10).coerceAtMost(99)}%", "${(rest - 5).coerceAtLeast(1)}%", "$p%", "50%"),
                listOf("ظرفیت کامل ۱۰۰% است؛ 100% - $p% = $rest%."),
                "مجموع بخش پر و خالی همیشه ۱۰۰% است.",
                "درصد مکمل",
                r
            )
        },
        QuestionTemplate("pct_t22", "percentage", "word_library", DifficultyLevel.MEDIUM) { r ->
            val base = listOf(40, 50, 80, 120, 200)[r.nextInt(5)]
            val p = listOf(10, 20, 25, 50)[r.nextInt(4)]
            val res = PercentageMath.increaseByPercent(BigDecimal(base), BigDecimal(p))
            q(
                "pct_t22", LearningModuleId.PERCENTAGE, "word_library", DifficultyLevel.MEDIUM,
                "lib:$base+$p",
                "قفسه‌ای $base کتاب دارد. اگر تعداد کتاب‌ها $p% بیشتر شود، چند کتاب در قفسه خواهد بود؟",
                "$base + $p%",
                res.display,
                listOf("${res.value.toInt() - base}", "${base + p}", "${res.value.toInt() + 5}", "${base - (res.value.toInt() - base)}"),
                res.steps,
                "افزایش برابر ${res.value.toInt() - base} کتاب است و مجموع ${res.display} می‌شود.",
                "مسئله افزایش درصدی",
                r
            )
        },
        QuestionTemplate("pct_t23", "percentage", "word_attendance", DifficultyLevel.MEDIUM) { r ->
            val total = listOf(20, 25, 40, 50)[r.nextInt(4)]
            val absentPct = listOf(10, 20, 25)[r.nextInt(3)]
            val absent = (total * absentPct) / 100
            if (absent * 100 != total * absentPct) {
                // fallback clean values
                val t = 40
                val ab = 8
                val presentPct = 80
                q(
                    "pct_t23", LearningModuleId.PERCENTAGE, "word_attendance", DifficultyLevel.MEDIUM,
                    "att:$t:$ab",
                    "در کلاسی با $t دانش‌آموز، $ab نفر غایب‌اند. چند درصد دانش‌آموزان «حاضر» هستند؟",
                    "(($t - $ab) ÷ $t) × 100%",
                    "$presentPct%",
                    listOf("20%", "70%", "85%", "32%"),
                    listOf("تعداد حاضران: 40 - 8 = 32", "32/40 = 80/100 = 80%"),
                    "درصد حاضران برابر نسبت افراد حاضر به کل دانش‌آموزان × 100 است.",
                    "حل مسئله درصد حاضران",
                    r
                )
            } else {
                val presentPct = 100 - absentPct
                q(
                    "pct_t23", LearningModuleId.PERCENTAGE, "word_attendance", DifficultyLevel.MEDIUM,
                    "att:$total:$absent",
                    "در کلاسی با $total دانش‌آموز، $absent نفر غایب‌اند. چند درصد دانش‌آموزان «حاضر» هستند؟",
                    "(($total - $absent) ÷ $total) × 100%",
                    "$presentPct%",
                    listOf("$absentPct%", "${(presentPct + 10).coerceAtMost(99)}%", "${(presentPct - 5).coerceAtLeast(5)}%", "${total - absent}%"),
                    listOf("حاضران = $total - $absent = ${total - absent}", "(${total - absent} ÷ $total) × 100% = $presentPct%"),
                    "ابتدا تعداد حاضران را پیدا کرده و درصد آن را به کل می‌سنجیم.",
                    "حل مسئله درصد حاضران",
                    r
                )
            }
        },
        QuestionTemplate("pct_t24", "percentage", "successive", DifficultyLevel.HARD) { r ->
            val base = 100
            val p1 = listOf(10, 20, 50)[r.nextInt(3)]
            val p2 = listOf(10, 20, 25)[r.nextInt(3)]
            val afterInc = base + p1
            val finalVal = afterInc - (afterInc * p2) / 100
            q(
                "pct_t24", LearningModuleId.PERCENTAGE, "successive", DifficultyLevel.HARD,
                "succ:$p1:$p2",
                "قیمتی ۱۰۰ هزار تومان است؛ ابتدا $p1% افزایش می‌یابد و سپس قیمت جدید $p2% کاهش پیدا می‌کند. قیمت نهایی چند هزار تومان است؟",
                "100 → +$p1% → -$p2%",
                finalVal.toString(),
                listOf("${100 + p1 - p2}", "${afterInc}", "${finalVal + 5}", "${100 - p2}"),
                listOf("پس از افزایش: $afterInc", "کاهش $p2% از $afterInc = ${(afterInc * p2) / 100}", "قیمت نهایی: $afterInc - ${(afterInc * p2) / 100} = $finalVal"),
                "تغییر دوم روی قیمت جدید ($afterInc) محاسبه می‌شود، نه ۱۰۰ اولیه!",
                "درصدهای متوالی",
                r
            )
        },
        QuestionTemplate("pct_t25", "percentage", "compare_equiv", DifficultyLevel.EASY) { r ->
            val idx = r.nextInt(4)
            val data = listOf(
                Triple("0.5", "1/2", "50%"),
                Triple("0.25", "1/4", "25%"),
                Triple("0.75", "3/4", "75%"),
                Triple("0.2", "1/5", "20%")
            )[idx]
            val wrong = listOf("0.05", "0.025", "0.075", "0.02")[idx]
            q(
                "pct_t25", LearningModuleId.PERCENTAGE, "compare_equiv", DifficultyLevel.EASY,
                "eqv_set:$idx",
                "کدام گزینه با سایر گزینه‌ها مساوی «نیست»؟",
                "${data.first}  ,  ${data.second}  ,  ${data.third}  ,  $wrong",
                wrong,
                listOf(data.first, data.second, data.third),
                listOf("${data.first} = ${data.second} = ${data.third} است؛ اما $wrong مقدار متفاوتی دارد."),
                "$wrong معادل درصد بسیار کوچک‌تری است.",
                "ارتباط کسر، اعشار و درصد",
                r
            )
        },
        QuestionTemplate("pct_t26", "percentage", "ratio_to_pct", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 5)
            val total = listOf(5, 10, 20, 25)[r.nextInt(4)]
            val b = total - a
            val p = (a * 100) / total
            q(
                "pct_t26", LearningModuleId.PERCENTAGE, "ratio_to_pct", DifficultyLevel.MEDIUM,
                "r2p:$a:$b",
                "در یک کیسه $a مهرهٔ صورتی و $b مهرهٔ سفید هست. چند درصد مهره‌ها صورتی هستند؟",
                "$a / ($a + $b)",
                "$p%",
                listOf("${100 - p}%", "${a * 10}%", "${p + 5}%", "$a%"),
                listOf("کل مهره‌ها = $a + $b = $total", "نسبت صورتی به کل: $a/$total = $p%"),
                "ابتدا تعداد کل را حساب کرده، سپس کسر $a/$total را به درصد تبدیل می‌کنیم.",
                "تبدیل نسبت به درصد",
                r
            )
        },
        QuestionTemplate("pct_t27", "percentage", "word_battery", DifficultyLevel.EASY) { r ->
            val fullMins = listOf(100, 200, 300, 400)[r.nextInt(4)]
            val p = listOf(15, 25, 30, 40, 60, 75)[r.nextInt(6)]
            val ans = (fullMins * p) / 100
            q(
                "pct_t27", LearningModuleId.PERCENTAGE, "word_battery", DifficultyLevel.EASY,
                "bat:$fullMins:$p",
                "شارژ کامل یک باتری $fullMins دقیقه کار می‌کند. وقتی شارژ آن $p% است، چند دقیقه کارایی باقی مانده؟",
                "$p% × $fullMins",
                "$ans دقیقه",
                listOf("${fullMins - ans} دقیقه", "${ans + 15} دقیقه", "$p دقیقه", "${fullMins / 2} دقیقه"),
                listOf("($p × $fullMins) ÷ 100 = $ans دقیقه"),
                "$p% از $fullMins دقیقه برابر $ans دقیقه است.",
                "کاربرد درصد در زندگی روزمره",
                r
            )
        },
        QuestionTemplate("pct_t28", "percentage", "percent_change_rate", DifficultyLevel.HARD) { r ->
            val oldVal = listOf(20, 40, 50, 80, 100)[r.nextInt(5)]
            val p = listOf(10, 20, 25, 50)[r.nextInt(4)]
            val delta = (oldVal * p) / 100
            val newVal = oldVal + delta
            q(
                "pct_t28", LearningModuleId.PERCENTAGE, "percent_change_rate", DifficultyLevel.HARD,
                "chg:$oldVal->$newVal",
                "تعداد اعضای یک گروه از $oldVal نفر به $newVal نفر رسیده است. این رشد چند درصد است؟",
                "($newVal - $oldVal) ÷ $oldVal × 100%",
                "$p%",
                listOf("$delta%", "${p + 10}%", "${100 - p}%", "${newVal - oldVal}%"),
                listOf("مقدار افزایش = $newVal - $oldVal = $delta", "نسبت به مقدار اولیه: ($delta ÷ $oldVal) × 100% = $p%"),
                "درصد تغییر نسبت به مقدار اولیه ($oldVal) سنجیده می‌شود.",
                "محاسبه درصد تغییر",
                r
            )
        },
        QuestionTemplate("pct_t29", "percentage", "half_of_percent", DifficultyLevel.MEDIUM) { r ->
            val p = listOf(20, 30, 40, 50, 60, 80)[r.nextInt(6)]
            val half = p / 2
            q(
                "pct_t29", LearningModuleId.PERCENTAGE, "half_of_percent", DifficultyLevel.MEDIUM,
                "half:$p",
                "نصف $p% یک عدد معادل چند درصد همان عدد است؟",
                "($p% ÷ 2)",
                "$half%",
                listOf("$p%", "${p * 2}%", "${half + 5}%", "5%"),
                listOf("وقتی مقدار نصف می‌شود، درصد آن نیز نصف می‌گردد: $p% ÷ 2 = $half%."),
                "نصف $p درصد برابر $half درصد است.",
                "تناسب درصدها",
                r
            )
        },
        QuestionTemplate("pct_t30", "percentage", "zero_hundred_percent", DifficultyLevel.EASY) { r ->
            val n = r.nextInt(12, 950)
            val askHundred = r.nextBoolean()
            val ans = if (askHundred) "$n" else "0"
            q(
                "pct_t30", LearningModuleId.PERCENTAGE, "zero_hundred_percent", DifficultyLevel.EASY,
                "bound:${if (askHundred) 100 else 0}:$n",
                if (askHundred) "۱۰۰% از عدد $n برابر چند است؟" else "۰% از عدد $n برابر چند است؟",
                if (askHundred) "100% × $n" else "0% × $n",
                ans,
                if (askHundred) listOf("100", "${n * 10}", "0", "${n / 2}") else listOf("$n", "1", "100", "${n / 10}"),
                listOf(if (askHundred) "۱۰۰% هر عدد یعنی تمام خود آن عدد." else "۰% هر عدد یعنی هیچ بخشی از آن (صفر)."),
                if (askHundred) "100% × $n = $n" else "0% × $n = 0",
                "درصدهای مرزی ۰٪ و ۱۰۰٪",
                r
            )
        }
    )
}
