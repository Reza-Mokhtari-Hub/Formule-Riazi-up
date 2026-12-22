package com.r.m.f.r.feature.reference.scientific

import com.r.m.f.r.core.math.Batch4MathEngine
import com.r.m.f.r.core.math.ScientificNotationResult
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_15 (moduleKey = "level15_scientific_notation"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object ScientificNotationPracticeTemplates {
    const val MODULE_KEY = "level15_scientific_notation"

    private fun sci(raw: String): ScientificNotationResult.Success =
        Batch4MathEngine.toScientificNotation(raw, "") as ScientificNotationResult.Success

    private fun fmt(coeff: String, exp: Int) = "$coeff × {pow:10|$exp}"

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
        addT("sn_ref_01", "big_int_to_sci", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(1, 9)
            val zeros = r.nextInt(2, 6)
            val raw = "$d" + "0".repeat(zeros)
            q("sn_ref_01", "big_int_to_sci", DifficultyLevel.EASY, "bits:$raw",
                "نماد علمی عدد $raw کدام است؟", raw,
                fmt("$d", zeros),
                listOf(fmt("$d", zeros + 1), fmt("$d", zeros - 1), fmt("$d", -zeros)),
                listOf("ممیز $zeros رقم به چپ جابه‌جا می‌شود."), "پاسخ: $d × {pow:10|$zeros}.", r)
        }
        addT("sn_ref_02", "two_digit_big", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val zeros = r.nextInt(2, 5)
            val raw = "$a$b" + "0".repeat(zeros)
            val exp = zeros + 1
            q("sn_ref_02", "two_digit_big", DifficultyLevel.EASY, "tdb:$raw",
                "نماد علمی عدد $raw چیست؟", raw,
                fmt("$a.$b", exp),
                listOf(fmt("$a$b", zeros), fmt("$a.$b", zeros), fmt("$a.$b", exp + 1)),
                listOf("ممیز $exp رقم به چپ می‌رود تا ضریب بین 1 و 10 شود."), "پاسخ: $a.$b × {pow:10|$exp}.", r)
        }
        addT("sn_ref_03", "small_dec_to_sci", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(1, 9)
            val zeros = r.nextInt(1, 4)
            val raw = "0." + "0".repeat(zeros) + "$d"
            val exp = -(zeros + 1)
            q("sn_ref_03", "small_dec_to_sci", DifficultyLevel.EASY, "sdts:$raw",
                "نماد علمی عدد کوچک $raw کدام است؟", raw,
                fmt("$d", exp),
                listOf(fmt("$d", -zeros), fmt("$d", -exp), fmt("$d", exp - 1)),
                listOf("ممیز ${-exp} رقم به راست می‌رود؛ پس توان منفی است."), "پاسخ: $d × {pow:10|$exp}.", r)
        }
        addT("sn_ref_04", "sci_to_standard_pos", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(1, 9)
            val exp = r.nextInt(2, 5)
            val std = "$d" + "0".repeat(exp)
            q("sn_ref_04", "sci_to_standard_pos", DifficultyLevel.EASY, "ssp:$d:$exp",
                "شکل معمولی (استاندارد) عدد زیر کدام است؟", fmt("$d", exp),
                std,
                listOf("$d" + "0".repeat(exp + 1), "$d" + "0".repeat(exp - 1), "${d * 10}"),
                listOf("به اندازه توان $exp، صفر به راست اضافه می‌کنیم."), "پاسخ: $std.", r)
        }
        addT("sn_ref_05", "sci_to_standard_neg", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(1, 9)
            val exp = r.nextInt(1, 4)
            val std = "0." + "0".repeat(exp - 1) + "$d"
            q("sn_ref_05", "sci_to_standard_neg", DifficultyLevel.EASY, "ssn:$d:$exp",
                "مقدار معمولی عدد زیر کدام است؟", fmt("$d", -exp),
                std,
                listOf("0." + "0".repeat(exp) + "$d", "$d" + "0".repeat(exp), "0.$d"),
                listOf("ممیز را $exp رقم به چپ می‌بریم."), "پاسخ: $std.", r)
        }
        addT("sn_ref_06", "valid_sci_check", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(1, 9)
            val e = r.nextInt(2, 7)
            val ok = fmt("$a.$b", e)
            q("sn_ref_06", "valid_sci_check", DifficultyLevel.EASY, "vsc:$a:$b:$e",
                "کدام گزینه یک نماد علمی معتبر است؟", "1 ≤ |a| < 10",
                ok,
                listOf(fmt("$a$b", e - 1), fmt("0.$a$b", e + 1), fmt("10.$b", e - 1)),
                listOf("قدر مطلق ضریب باید از 1 بزرگ‌تر یا مساوی و از 10 کوچک‌تر باشد."), "پاسخ: $ok.", r)
        }
        addT("sn_ref_07", "already_between_1_10", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val raw = "$a.$b"
            q("sn_ref_07", "already_between_1_10", DifficultyLevel.EASY, "ab10:$raw",
                "نماد علمی عدد $raw چیست؟", raw,
                fmt(raw, 0),
                listOf(fmt(raw, 1), fmt(raw, -1), fmt("$a$b", -1)),
                listOf("عدد از قبل بین 1 و 10 است؛ پس توان 10 برابر 0 است."), "پاسخ: $raw × {pow:10|0}.", r)
        }
        addT("sn_ref_08", "exponent_sign_big", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(1, 9) * 1000
            q("sn_ref_08", "exponent_sign_big", DifficultyLevel.EASY, "esb:$k",
                "در نماد علمی عدد $k، علامت توان 10 چیست؟", "$k",
                "مثبت",
                listOf("منفی", "صفر", "نامشخص"),
                listOf("برای اعداد بزرگ‌تر از 10، توان 10 مثبت است."), "پاسخ: مثبت.", r)
        }
        addT("sn_ref_09", "exponent_sign_small", DifficultyLevel.EASY) { r ->
            val zeros = r.nextInt(1, 4)
            val raw = "0." + "0".repeat(zeros) + r.nextInt(1, 9)
            q("sn_ref_09", "exponent_sign_small", DifficultyLevel.EASY, "ess:$raw",
                "در نماد علمی عدد $raw، علامت توان 10 چیست؟", raw,
                "منفی",
                listOf("مثبت", "صفر", "نامشخص"),
                listOf("برای اعداد مثبت کوچک‌تر از 1، توان 10 منفی است."), "پاسخ: منفی.", r)
        }
        addT("sn_ref_10", "extract_exponent", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 9)
            val zeros = r.nextInt(2, 6)
            val raw = "$a" + "0".repeat(zeros)
            q("sn_ref_10", "extract_exponent", DifficultyLevel.EASY, "ee:$raw",
                "اگر $raw = $a × {pow:10|n} باشد، مقدار n کدام است؟", raw,
                "$zeros",
                listOf("${zeros + 1}", "${zeros - 1}", "-$zeros"),
                listOf("تعداد صفرها برابر $zeros است."), "پاسخ: n = $zeros.", r)
        }
        addT("sn_ref_11", "extract_coeff", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val zeros = r.nextInt(2, 4)
            val raw = "$a$b" + "0".repeat(zeros)
            q("sn_ref_11", "extract_coeff", DifficultyLevel.EASY, "ec:$raw",
                "ضریب علمی (a) در نماد علمی عدد $raw کدام است؟", raw,
                "$a.$b",
                listOf("$a$b", "0.$a$b", "$a"),
                listOf("ضریب باید بین 1 و 10 باشد: $a.$b."), "پاسخ: $a.$b.", r)
        }
        addT("sn_ref_12", "shift_direction_big", DifficultyLevel.EASY) { r ->
            val v = r.nextInt(1, 5)
            q("sn_ref_12", "shift_direction_big", DifficultyLevel.EASY, "sdb:$v",
                "برای تبدیل عدد 45000 به نماد علمی، ممیز به کدام سمت حرکت می‌کند؟", "45000",
                "به سمت چپ",
                listOf("به سمت راست", "حرکت نمی‌کند", "به بالا"),
                listOf("برای کوچک کردن عدد بزرگ‌تر از 10، ممیز به چپ می‌رود."), "پاسخ: به سمت چپ.", r)
        }

        // 10 MEDIUM
        addT("sn_ref_13", "neg_big_to_sci", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val zeros = r.nextInt(2, 5)
            val raw = "-$a$b" + "0".repeat(zeros)
            val s = sci(raw)
            q("sn_ref_13", "neg_big_to_sci", DifficultyLevel.MEDIUM, "nbts:$raw",
                "نماد علمی عدد منفی $raw کدام است؟", raw,
                fmt(s.coefficientDisplay, s.exponent),
                listOf(fmt(s.coefficientDisplay.removePrefix("-"), s.exponent),
                    fmt(s.coefficientDisplay, s.exponent - 1),
                    fmt(s.coefficientDisplay, -s.exponent)),
                listOf("علامت منفی حفظ می‌شود و ممیز ${s.exponent} رقم به چپ می‌رود."), "پاسخ: ${fmt(s.coefficientDisplay, s.exponent)}.", r)
        }
        addT("sn_ref_14", "dec_with_frac_to_sci", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val c = r.nextInt(1, 9)
            val raw = "$a$b$c.${r.nextInt(1, 9)}"
            val s = sci(raw)
            q("sn_ref_14", "dec_with_frac_to_sci", DifficultyLevel.MEDIUM, "dwf:$raw",
                "نماد علمی عدد $raw کدام است؟", raw,
                fmt(s.coefficientDisplay, s.exponent),
                listOf(fmt(s.coefficientDisplay, s.exponent + 1),
                    fmt(s.coefficientDisplay, s.exponent - 1),
                    fmt(s.coefficientDisplay, -s.exponent)),
                listOf("ممیز 2 رقم به چپ منتقل می‌شود."), "پاسخ: ${fmt(s.coefficientDisplay, s.exponent)}.", r)
        }
        addT("sn_ref_15", "small_two_digits", DifficultyLevel.MEDIUM) { r ->
            val zeros = r.nextInt(1, 4)
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val raw = "0." + "0".repeat(zeros) + "$a$b"
            val exp = -(zeros + 1)
            q("sn_ref_15", "small_two_digits", DifficultyLevel.MEDIUM, "std2:$raw",
                "نماد علمی عدد $raw کدام است؟", raw,
                fmt("$a.$b", exp),
                listOf(fmt("$a$b", exp - 1), fmt("$a.$b", exp + 1), fmt("$a.$b", -exp)),
                listOf("ممیز ${-exp} رقم به راست جابه‌جا می‌شود."), "پاسخ: $a.$b × {pow:10|$exp}.", r)
        }
        addT("sn_ref_16", "normalize_too_large_coeff", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(1, 9)
            val e = r.nextInt(2, 6)
            q("sn_ref_16", "normalize_too_large_coeff", DifficultyLevel.MEDIUM, "ntlc:$a:$b:$e",
                "عدد $a$b × {pow:10|$e} را به نماد علمی استاندارد تبدیل کنید.", "$a$b × {pow:10|$e}",
                fmt("$a.$b", e + 1),
                listOf(fmt("$a.$b", e - 1), fmt("$a.$b", e), fmt("$a$b", e + 1)),
                listOf("$a$b = $a.$b × {pow:10|1}؛ پس توان کل $e + 1 = ${e + 1} می‌شود."), "پاسخ: $a.$b × {pow:10|${e + 1}}.", r)
        }
        addT("sn_ref_17", "normalize_too_small_coeff", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val e = r.nextInt(3, 8)
            q("sn_ref_17", "normalize_too_small_coeff", DifficultyLevel.MEDIUM, "ntsc:$a:$b:$e",
                "عدد 0.$a$b × {pow:10|$e} به صورت نماد علمی استاندارد چیست؟", "0.$a$b × {pow:10|$e}",
                fmt("$a.$b", e - 1),
                listOf(fmt("$a.$b", e + 1), fmt("$a.$b", e), fmt("$a$b", e - 2)),
                listOf("0.$a$b = $a.$b × {pow:10|-1}؛ پس توان کل $e − 1 = ${e - 1} است."), "پاسخ: $a.$b × {pow:10|${e - 1}}.", r)
        }
        addT("sn_ref_18", "sci_to_std_dec_pos", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val e = r.nextInt(2, 5)
            val ans = "$a$b" + "0".repeat(e - 1)
            q("sn_ref_18", "sci_to_std_dec_pos", DifficultyLevel.MEDIUM, "ssdp:$a:$b:$e",
                "شکل معمولی عدد زیر کدام است؟", fmt("$a.$b", e),
                ans,
                listOf("$a$b" + "0".repeat(e), "$a$b" + "0".repeat(e - 2), "$a.$b" + "0".repeat(e)),
                listOf("یک حرکت ممیز صرف $b می‌شود و ${e - 1} صفر اضافه می‌کنیم."), "پاسخ: $ans.", r)
        }
        addT("sn_ref_19", "sci_to_std_dec_neg", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val e = r.nextInt(2, 4)
            val ans = "0." + "0".repeat(e - 1) + "$a$b"
            q("sn_ref_19", "sci_to_std_dec_neg", DifficultyLevel.MEDIUM, "ssdn:$a:$b:$e",
                "شکل اعشاری معمولی عدد زیر چیست؟", fmt("$a.$b", -e),
                ans,
                listOf("0." + "0".repeat(e) + "$a$b", "0." + "0".repeat(e - 2) + "$a$b", "$a.$b"),
                listOf("ممیز را $e رقم به چپ می‌بریم."), "پاسخ: $ans.", r)
        }
        addT("sn_ref_20", "compare_sci", DifficultyLevel.MEDIUM) { r ->
            val e1 = r.nextInt(3, 7)
            val e2 = e1 + 1
            val c1 = r.nextInt(5, 9)
            val c2 = r.nextInt(1, 4)
            q("sn_ref_20", "compare_sci", DifficultyLevel.MEDIUM, "cs:$c1:$e1:$c2:$e2",
                "کدام عدد بزرگ‌تر است؟", "${fmt("$c1", e1)}  یا  ${fmt("$c2", e2)}",
                fmt("$c2", e2),
                listOf(fmt("$c1", e1), "با هم برابرند", "نمی‌توان مقایسه کرد"),
                listOf("توان بزرگ‌تر ($e2 > $e1) عدد بزرگ‌تر را مشخص می‌کند."), "پاسخ: ${fmt("$c2", e2)}.", r)
        }
        addT("sn_ref_21", "neg_small_to_sci", DifficultyLevel.MEDIUM) { r ->
            val zeros = r.nextInt(1, 3)
            val d = r.nextInt(1, 9)
            val raw = "-0." + "0".repeat(zeros) + "$d"
            val exp = -(zeros + 1)
            q("sn_ref_21", "neg_small_to_sci", DifficultyLevel.MEDIUM, "nsts:$raw",
                "نماد علمی عدد $raw کدام است؟", raw,
                fmt("-$d", exp),
                listOf(fmt("$d", exp), fmt("-$d", -exp), fmt("-$d", exp + 1)),
                listOf("علامت منفی حفظ شده و توان منفی ${exp} به دست می‌آید."), "پاسخ: ${fmt("-$d", exp)}.", r)
        }
        addT("sn_ref_22", "earth_fact_sci", DifficultyLevel.MEDIUM) { r ->
            val facts = listOf(
                Triple("300000", "3 × {pow:10|5}", "سرعت نور (کیلومتر بر ثانیه)"),
                Triple("150000000", "1.5 × {pow:10|8}", "فاصله زمین تا خورشید (کیلومتر)"),
                Triple("6400", "6.4 × {pow:10|3}", "شعاع زمین (کیلومتر)"),
                Triple("384000", "3.84 × {pow:10|5}", "فاصله زمین تا ماه (کیلومتر)")
            )
            val (raw, ans, desc) = facts.random(r)
            val s = sci(raw)
            q("sn_ref_22", "earth_fact_sci", DifficultyLevel.MEDIUM, "efsci:$raw",
                "$desc حدود $raw است. نماد علمی آن کدام است؟", raw,
                ans,
                listOf(fmt(s.coefficientDisplay, s.exponent + 1),
                    fmt(s.coefficientDisplay, s.exponent - 1),
                    fmt(s.coefficientDisplay, -s.exponent)),
                listOf("ممیز را تا رسیدن به ضریب بین 1 و 10 به چپ می‌بریم."), "پاسخ: $ans.", r)
        }

        // 8 HARD
        addT("sn_ref_23", "mult_sci_exact", DifficultyLevel.HARD) { r ->
            val a = listOf(2, 3, 4).random(r)
            val b = listOf(2, 3).random(r)
            val e1 = r.nextInt(2, 5)
            val e2 = r.nextInt(2, 5)
            val prod = a * b
            val exp = e1 + e2
            val (coeff, fExp) = if (prod >= 10) ("${prod / 10}.${prod % 10}") to (exp + 1) else "$prod" to exp
            q("sn_ref_23", "mult_sci_exact", DifficultyLevel.HARD, "mse:$a:$b:$e1:$e2",
                "حاصل ضرب زیر به صورت نماد علمی کدام است؟", "(${fmt("$a", e1)}) × (${fmt("$b", e2)})",
                fmt(coeff, fExp),
                listOf(fmt(coeff, fExp + 1), fmt(coeff, fExp - 1), fmt("$prod", e1 * e2)).distinct().filter { it != fmt(coeff, fExp) },
                listOf("ضریب‌ها ضرب و توان‌های 10 جمع می‌شوند: $prod × {pow:10|$exp} = ${fmt(coeff, fExp)}."), "پاسخ: ${fmt(coeff, fExp)}.", r)
        }
        addT("sn_ref_24", "div_sci_exact", DifficultyLevel.HARD) { r ->
            val b = listOf(2, 3, 4).random(r)
            val qVal = listOf(2, 3, 4).random(r)
            val a = b * qVal
            val e1 = r.nextInt(5, 9)
            val e2 = r.nextInt(2, 4)
            val exp = e1 - e2
            val (coeff, fExp) = if (a >= 10) {
                val cA = "${a / 10}.${a % 10}"
                val cQ = "${qVal}"
                if (qVal >= 10) "${qVal / 10}.${qVal % 10}" to exp + 2 else cQ to exp + 1
            } else "$qVal" to exp
            val promptExpr = if (a >= 10) "(${fmt("${a / 10}.${a % 10}", e1 + 1)}) ÷ (${fmt("$b", e2)})" else "(${fmt("$a", e1)}) ÷ (${fmt("$b", e2)})"
            val trueExp = exp
            q("sn_ref_24", "div_sci_exact", DifficultyLevel.HARD, "dse:$a:$b:$e1:$e2",
                "حاصل تقسیم زیر به صورت نماد علمی چیست؟", promptExpr,
                fmt("$qVal", trueExp),
                listOf(fmt("$qVal", trueExp + 1), fmt("$qVal", trueExp - 1), fmt("$qVal", e1 + e2)),
                listOf("ضریب‌ها تقسیم و توان‌ها از هم کم می‌شوند."), "پاسخ: ${fmt("$qVal", trueExp)}.", r)
        }
        addT("sn_ref_25", "mult_sci_neg_exp", DifficultyLevel.HARD) { r ->
            val a = listOf(2, 3, 4).random(r)
            val b = 2
            val e1 = r.nextInt(-5, -2)
            val e2 = r.nextInt(4, 7)
            val prod = a * b
            val exp = e1 + e2
            q("sn_ref_25", "mult_sci_neg_exp", DifficultyLevel.HARD, "msne:$a:$e1:$e2",
                "حاصل ضرب زیر به صورت نماد علمی چیست؟", "(${fmt("$a", e1)}) × (${fmt("$b", e2)})",
                fmt("$prod", exp),
                listOf(fmt("$prod", exp + 1), fmt("$prod", exp - 1), fmt("$prod", e1 - e2)),
                listOf("$a × $b = $prod و ($e1) + $e2 = $exp."), "پاسخ: ${fmt("$prod", exp)}.", r)
        }
        addT("sn_ref_26", "add_same_exp", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 5)
            val b = r.nextInt(1, 4)
            val e = r.nextInt(3, 6)
            val sum = a + b
            q("sn_ref_26", "add_same_exp", DifficultyLevel.HARD, "ase:$a:$b:$e",
                "حاصل جمع دو عدد هم‌توان زیر کدام است؟", "${fmt("$a", e)} + ${fmt("$b", e)}",
                fmt("$sum", e),
                listOf(fmt("$sum", e * 2), fmt("$sum", e + 1), fmt("${a * b}", e)),
                listOf("چون توان‌ها مساوی است، ضریب‌ها را جمع می‌کنیم."), "پاسخ: ${fmt("$sum", e)}.", r)
        }
        addT("sn_ref_27", "add_diff_exp_1", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 6)
            val b = r.nextInt(1, 8)
            val e = r.nextInt(3, 6)
            val coeff = "$a.$b"
            val ans = fmt(coeff, e + 1)
            q("sn_ref_27", "add_diff_exp_1", DifficultyLevel.HARD, "ade:$a:$b:$e",
                "حاصل جمع زیر را به صورت نماد علمی بیابید.", "${fmt("$a", e + 1)} + ${fmt("$b", e)}",
                ans,
                listOf(fmt("${a + b}", e + 1), fmt("${a + b}", e), fmt(coeff, e)),
                listOf("${fmt("$b", e)} = 0.$b × {pow:10|${e + 1}}؛ پس جمع ضریب‌ها $a.$b است."), "پاسخ: $ans.", r)
        }
        addT("sn_ref_28", "normalize_neg_too_small", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 9)
            val b = r.nextInt(1, 9)
            val e = r.nextInt(2, 6)
            q("sn_ref_28", "normalize_neg_too_small", DifficultyLevel.HARD, "nnts:$a:$b:$e",
                "عدد 0.$a$b × {pow:10|-$e} به صورت نماد علمی استاندارد کدام است؟", "0.$a$b × {pow:10|-$e}",
                fmt("$a.$b", -(e + 1)),
                listOf(fmt("$a.$b", -(e - 1)), fmt("$a.$b", -e), fmt("$a$b", -(e + 2))),
                listOf("0.$a$b = $a.$b × {pow:10|-1}؛ پس توان کل −1 + (-$e) = ${-(e + 1)}."), "پاسخ: ${fmt("$a.$b", -(e + 1))}.", r)
        }
        addT("sn_ref_29", "zero_sig_digits_count", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 9)
            val e = r.nextInt(4, 8)
            val totalDigits = e + 1
            q("sn_ref_29", "zero_sig_digits_count", DifficultyLevel.HARD, "zsdc:$a:$e",
                "اگر عدد ${fmt("$a", e)} را به صورت معمولی بنویسیم، چند رقم دارد؟", fmt("$a", e),
                "$totalDigits",
                listOf("$e", "${e + 2}", "${maxOf(1, e - 1)}"),
                listOf("یک رقم $a و $e صفر جلوی آن = $totalDigits رقم."), "پاسخ: $totalDigits رقم.", r)
        }
        addT("sn_ref_30", "ratio_of_sci", DifficultyLevel.HARD) { r ->
            val e1 = r.nextInt(5, 8)
            val e2 = r.nextInt(2, 4)
            val gap = e1 - e2
            val mult = "1" + "0".repeat(gap)
            q("sn_ref_30", "ratio_of_sci", DifficultyLevel.HARD, "ros:$e1:$e2",
                "عدد 5 × {pow:10|$e1} چند برابر عدد 5 × {pow:10|$e2} است؟",
                "(5 × {pow:10|$e1}) ÷ (5 × {pow:10|$e2})",
                mult,
                listOf("1" + "0".repeat(gap + 1), "1" + "0".repeat(gap - 1), "${gap * 10}"),
                listOf("ضریب‌های 5 ساده می‌شوند و {pow:10|${e1 - e2}} = $mult."), "پاسخ: $mult برابر.", r)
        }
    }
}
