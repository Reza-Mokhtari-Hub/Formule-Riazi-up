package com.r.m.f.r.feature.reference.expanded

import com.r.m.f.r.core.math.Batch3MathEngine
import com.r.m.f.r.core.math.ExpandedFormResult
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import kotlin.random.Random

/**
 * 30 balanced parametric templates for LEVEL_9 (moduleKey = "level9_expanded_form"):
 * 12 EASY / 10 MEDIUM / 8 HARD.
 */
object ExpandedFormPracticeTemplates {
    const val MODULE_KEY = "level9_expanded_form"

    private val placeNames = listOf(
        "یکان", "دهگان", "صدگان", "هزارگان", "ده‌هزارگان", "صدهزارگان", "یکان میلیون"
    )

    private fun expandedExpr(n: Long): String {
        val res = Batch3MathEngine.expandWholeNumber(n.toString()) as ExpandedFormResult.Success
        return res.expression
    }

    private fun placeValueOf(n: Long, pow: Int): Long {
        var div = 1L
        repeat(pow) { div *= 10L }
        return ((n / div) % 10L) * div
    }

    private fun digitOf(n: Long, pow: Int): Int {
        var div = 1L
        repeat(pow) { div *= 10L }
        return ((n / div) % 10L).toInt()
    }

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
        addT("ef_01", "two_digit_expand", DifficultyLevel.EASY) { r ->
            val t = r.nextInt(1, 10)
            val o = r.nextInt(1, 10)
            val n = t * 10 + o
            q("ef_01", "two_digit_expand", DifficultyLevel.EASY, "2d:$n",
                "شکل گسترده عدد $n کدام است؟", "$n",
                "${t * 10} + $o",
                listOf("$t + $o", "${o * 10} + $t", "${t * 100} + $o"),
                listOf("رقم دهگان $t ارزش ${t * 10} دارد و یکان $o است."), "$n = ${t * 10} + $o.", r)
        }
        addT("ef_02", "three_digit_expand", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 10)
            val t = r.nextInt(1, 10)
            val o = r.nextInt(1, 10)
            val n = h * 100 + t * 10 + o
            q("ef_02", "three_digit_expand", DifficultyLevel.EASY, "3d:$n",
                "شکل گسترده عدد $n کدام است؟", "$n",
                "${h * 100} + ${t * 10} + $o",
                listOf("${h * 10} + ${t * 10} + $o", "${h * 100} + $t + $o", "${o * 100} + ${t * 10} + $h"),
                listOf("صدگان ${h * 100}، دهگان ${t * 10} و یکان $o."), "$n = ${h * 100} + ${t * 10} + $o.", r)
        }
        addT("ef_03", "from_expanded_2d", DifficultyLevel.EASY) { r ->
            val t = r.nextInt(1, 10)
            val o = r.nextInt(1, 10)
            val n = t * 10 + o
            q("ef_03", "from_expanded_2d", DifficultyLevel.EASY, "fe2:$n",
                "عبارت گسترده زیر نشان‌دهنده کدام عدد است؟", "${t * 10} + $o",
                "$n",
                listOf("${o * 10 + t}", "${t + o}", "${t * 100 + o}"),
                listOf("${t * 10} + $o = $n."), "پاسخ: $n.", r)
        }
        addT("ef_04", "from_expanded_3d", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 10)
            val t = r.nextInt(0, 10)
            val o = r.nextInt(1, 10)
            val n = h * 100 + t * 10 + o
            val exp = if (t == 0) "${h * 100} + $o" else "${h * 100} + ${t * 10} + $o"
            q("ef_04", "from_expanded_3d", DifficultyLevel.EASY, "fe3:$n",
                "کدام عدد شکل گسترده زیر را دارد؟", exp,
                "$n",
                listOf("${h * 100 + o * 10 + t}", "${h * 10 + t + o}", "${n + 100}"),
                listOf("مقادیر را با هم جمع می‌کنیم: $exp = $n."), "پاسخ: $n.", r)
        }
        addT("ef_05", "place_value_tens", DifficultyLevel.EASY) { r ->
            val n = r.nextLong(100, 999)
            val d = digitOf(n, 1)
            val val1 = d * 10
            q("ef_05", "place_value_tens", DifficultyLevel.EASY, "pvt:$n",
                "ارزش مکانی رقم دهگان در عدد $n کدام است؟", "$n",
                "$val1",
                listOf("$d", "${d * 100}", "${(d + 1) * 10}"),
                listOf("رقم دهگان $d است؛ پس ارزش آن $d × 10 = $val1 است."), "پاسخ: $val1.", r)
        }
        addT("ef_06", "place_value_hundreds", DifficultyLevel.EASY) { r ->
            val n = r.nextLong(100, 9999)
            val d = digitOf(n, 2)
            val val1 = d * 100
            q("ef_06", "place_value_hundreds", DifficultyLevel.EASY, "pvh:$n",
                "ارزش مکانی رقم صدگان در عدد $n چیست؟", "$n",
                "$val1",
                listOf("${d * 10}", "$d", "${d * 1000}"),
                listOf("رقم صدگان $d است؛ ارزش مکانی آن $d × 100 = $val1."), "پاسخ: $val1.", r)
        }
        addT("ef_07", "identify_place_name", DifficultyLevel.EASY) { r ->
            val pow = r.nextInt(0, 4)
            val mult = listOf(1, 10, 100, 1000)[pow]
            q("ef_07", "identify_place_name", DifficultyLevel.EASY, "ipn:$pow",
                "نام مرتبه‌ای که ارزش مکانی آن $mult است چیست؟", null,
                placeNames[pow],
                placeNames.filterIndexed { i, _ -> i != pow && i < 5 }.shuffled(r).take(3),
                listOf("ارزش $mult متعلق به مرتبه ${placeNames[pow]} است."), "پاسخ: ${placeNames[pow]}.", r)
        }
        addT("ef_08", "zero_in_middle_3d", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 10)
            val o = r.nextInt(1, 10)
            val n = h * 100 + o
            q("ef_08", "zero_in_middle_3d", DifficultyLevel.EASY, "zm3:$n",
                "در عدد $n کدام جمله در نوشتن شکل گسترده بدون اثر است؟", "$n",
                "0 (دهگان)",
                listOf("$o (یکان)", "${h * 100} (صدگان)", "10 (دهگان)"),
                listOf("چون رقم دهگان 0 است، ارزش آن 0 × 10 = 0 است."), "رقم صفر در جمع اثری ندارد.", r)
        }
        addT("ef_09", "from_words_thousands", DifficultyLevel.EASY) { r ->
            val th = r.nextInt(1, 10)
            val o = r.nextInt(1, 10)
            val n = th * 1000 + o
            q("ef_09", "from_words_thousands", DifficultyLevel.EASY, "fwt:$n",
                "عددی که $th تا هزارتایی و $o تا یکی دارد کدام است؟", null,
                "$n",
                listOf("${th * 100 + o}", "${th * 1000 + o * 10}", "${th * 1000 + o * 100}"),
                listOf("${th * 1000} + $o = $n."), "پاسخ: $n.", r)
        }
        addT("ef_10", "ones_digit", DifficultyLevel.EASY) { r ->
            val n = r.nextLong(1000, 99999)
            val o = (n % 10).toInt()
            q("ef_10", "ones_digit", DifficultyLevel.EASY, "od:$n",
                "ارزش مکانی رقم یکان در عدد $n کدام است؟", "$n",
                "$o",
                listOf("${o * 10}", "${digitOf(n, 1) * 10}", "${o + 1}"),
                listOf("یکان برابر $o است."), "پاسخ: $o.", r)
        }
        addT("ef_11", "four_digit_zero_expand", DifficultyLevel.EASY) { r ->
            val th = r.nextInt(1, 10)
            val t = r.nextInt(1, 10)
            val n = th * 1000 + t * 10
            q("ef_11", "four_digit_zero_expand", DifficultyLevel.EASY, "fdz:$n",
                "شکل گسترده عدد $n کدام است؟", "$n",
                "${th * 1000} + ${t * 10}",
                listOf("${th * 100} + ${t * 10}", "${th * 1000} + $t", "${th * 1000} + ${t * 100}"),
                listOf("صدگان و یکان صفرند: ${th * 1000} + ${t * 10}."), "پاسخ: ${th * 1000} + ${t * 10}.", r)
        }
        addT("ef_12", "power_of_ten_basic", DifficultyLevel.EASY) { r ->
            val pow = r.nextInt(1, 5)
            var ans = 1L
            repeat(pow) { ans *= 10L }
            q("ef_12", "power_of_ten_basic", DifficultyLevel.EASY, "p10:$pow",
                "مقدار {pow:10|$pow} کدام عدد است؟", "{pow:10|$pow}",
                "$ans",
                listOf("${ans * 10}", "${ans / 10}", "${pow * 10}"),
                listOf("یک 1 همراه با $pow صفر."), "پاسخ: $ans.", r)
        }

        // 10 MEDIUM
        addT("ef_13", "missing_term_4d", DifficultyLevel.MEDIUM) { r ->
            val th = r.nextInt(1, 10)
            val h = r.nextInt(1, 10)
            val t = r.nextInt(1, 10)
            val o = r.nextInt(1, 10)
            val n = th * 1000 + h * 100 + t * 10 + o
            val miss = h * 100
            q("ef_13", "missing_term_4d", DifficultyLevel.MEDIUM, "mt4:$n",
                "مقدار جای خالی در تساوی گسترده زیر کدام است؟", "$n = ${th * 1000} + ? + ${t * 10} + $o",
                "$miss",
                listOf("${h * 10}", "${h * 1000}", "$h"),
                listOf("رقم صدگان $h است؛ پس ارزش آن $miss است."), "پاسخ: $miss.", r)
        }
        addT("ef_14", "unordered_expanded", DifficultyLevel.MEDIUM) { r ->
            val th = r.nextInt(1, 9)
            val h = r.nextInt(1, 9)
            val t = r.nextInt(0, 9)
            val o = r.nextInt(1, 9)
            val n = th * 1000 + h * 100 + t * 10 + o
            val expr = if (t == 0) "$o + ${th * 1000} + ${h * 100}" else "${t * 10} + ${th * 1000} + $o + ${h * 100}"
            q("ef_14", "unordered_expanded", DifficultyLevel.MEDIUM, "ue:$n",
                "عبارت نامرتب زیر برابر کدام عدد است؟", expr,
                "$n",
                listOf("${h * 1000 + th * 100 + t * 10 + o}", "${n + 9}", "${n + 90}"),
                listOf("هر مقدار را در مرتبه درست خودش قرار می‌دهیم."), "پاسخ: $n.", r)
        }
        addT("ef_15", "place_value_thousands", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextLong(10_000, 999_999)
            val d = digitOf(n, 4)
            val pv = d * 10_000L
            q("ef_15", "place_value_thousands", DifficultyLevel.MEDIUM, "pvt4:$n",
                "ارزش مکانی رقم ده‌هزارگان در عدد $n کدام است؟", "$n",
                "$pv",
                listOf("${d * 1000}", "${d * 100_000}", "$d"),
                listOf("رقم ده‌هزارگان $d است؛ پس ارزش آن $d × 10000 = $pv."), "پاسخ: $pv.", r)
        }
        addT("ef_16", "same_digit_ratio", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(2, 9)
            val n = d * 100 + d * 10 + r.nextInt(1, 9)
            q("ef_16", "same_digit_ratio", DifficultyLevel.MEDIUM, "sdr:$n",
                "در عدد $n ارزش مکانی رقم $d در صدگان چند برابر ارزش رقم $d در دهگان است؟", "$n",
                "10",
                listOf("100", "2", "1"),
                listOf("${d * 100} ÷ ${d * 10} = 10."), "هر مرتبه 10 برابر مرتبه راست خود است.", r)
        }
        addT("ef_17", "diff_two_place_values", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(1, 9)
            val n = d * 1000 + r.nextInt(1, 9) * 100 + d * 10 + r.nextInt(0, 9)
            val diff = d * 1000 - d * 10
            q("ef_17", "diff_two_place_values", DifficultyLevel.MEDIUM, "dtp:$n",
                "اختلاف ارزش مکانی دو رقم $d در عدد $n چقدر است؟", "$n",
                "$diff",
                listOf("${d * 1000 + d * 10}", "${d * 100 - d}", "${d * 1000 - d * 100}"),
                listOf("${d * 1000} − ${d * 10} = $diff."), "پاسخ: $diff.", r)
        }
        addT("ef_18", "expanded_with_powers", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val c = r.nextInt(1, 9)
            val n = a * 1000 + b * 100 + c
            q("ef_18", "expanded_with_powers", DifficultyLevel.MEDIUM, "ewp:$n",
                "کدام گزینه صورت توانی عدد $n است؟", "$n",
                "$a×{pow:10|3} + $b×{pow:10|2} + $c",
                listOf("$a×{pow:10|2} + $b×{pow:10|1} + $c", "$a×{pow:10|4} + $b×{pow:10|2} + $c", "$a×{pow:10|3} + $b×{pow:10|1} + $c"),
                listOf("هزارگان {pow:10|3}، صدگان {pow:10|2} و یکان {pow:10|0}."), "پاسخ صحیح مشخص است.", r)
        }
        addT("ef_19", "five_digit_expand", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val c = r.nextInt(1, 9)
            val n = a * 10000L + b * 100L + c
            val ans = expandedExpr(n)
            q("ef_19", "five_digit_expand", DifficultyLevel.MEDIUM, "f5d:$n",
                "شکل گسترده عدد $n کدام است؟", "$n",
                ans,
                listOf("${a * 1000} + ${b * 100} + $c", "${a * 10000} + ${b * 1000} + $c", "${a * 10000} + ${b * 10} + $c"),
                listOf("با حفظ جایگاه صفرها: $ans."), "پاسخ: $ans.", r)
        }
        addT("ef_20", "regroup_tens", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(1, 6)
            val t = r.nextInt(11, 19)
            val o = r.nextInt(1, 9)
            val n = h * 100 + t * 10 + o
            q("ef_20", "regroup_tens", DifficultyLevel.MEDIUM, "rt:$h:$t:$o",
                "عددی که $h صدتایی، $t ده‌تایی و $o یکی دارد کدام است؟", "$h×100 + $t×10 + $o",
                "$n",
                listOf("${h * 100 + t + o}", "${h * 1000 + t * 10 + o}", "${n - 100}"),
                listOf("${h * 100} + ${t * 10} + $o = $n."), "پاسخ: $n.", r)
        }
        addT("ef_21", "nonzero_terms_count", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val mode = r.nextInt(0, 3)
            val (n, cnt) = when (mode) {
                0 -> (a * 10000 + b * 10) to 2
                1 -> (a * 100000 + b * 1000 + 5) to 3
                else -> (a * 100000 + b) to 2
            }
            q("ef_21", "nonzero_terms_count", DifficultyLevel.MEDIUM, "nzt:$n",
                "در شکل گسترده عدد $n چند جمله غیرصفر وجود دارد؟", "$n",
                "$cnt",
                listOf("${cnt + 1}", "${cnt + 2}", "${maxOf(1, cnt - 1)}"),
                listOf("هر رقم غیرصفر یک جمله غیرصفر در گسترده می‌سازد."), "دقیقاً $cnt جمله غیرصفر.", r)
        }
        addT("ef_22", "add_1000_shift", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextLong(1000, 89999)
            val k = r.nextInt(2, 6)
            val ans = n + k * 1000L
            q("ef_22", "add_1000_shift", DifficultyLevel.MEDIUM, "a1k:$n:$k",
                "اگر به عدد $n دقیقاً $k هزارتایی اضافه کنیم حاصل چیست؟", "$n + ${k * 1000}",
                "$ans",
                listOf("${n + k * 100}", "${n + k * 10_000}", "${n - k * 1000}"),
                listOf("تنها مرتبه هزارگان $k واحد بیشتر می‌شود."), "پاسخ: $ans.", r)
        }

        // 8 HARD
        addT("ef_23", "from_powers_missing_zeros", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(1, 9)
            val c = r.nextInt(1, 9)
            val n = a * 100_000L + b * 100L + c * 10L
            q("ef_23", "from_powers_missing_zeros", DifficultyLevel.HARD, "fpmz:$n",
                "عدد متناظر با عبارت توانی زیر کدام است؟", "$a×{pow:10|5} + $b×{pow:10|2} + $c×{pow:10|1}",
                "$n",
                listOf("${a * 10_000 + b * 100 + c}", "${a * 100_000 + b * 1000 + c * 10}", "${a * 100_000 + b * 100 + c}"),
                listOf("${a * 100_000} + ${b * 100} + ${c * 10} = $n."), "پاسخ: $n.", r)
        }
        addT("ef_24", "hundred_times_ratio", DifficultyLevel.HARD) { r ->
            val d = r.nextInt(1, 9)
            val pHigh = r.nextInt(3, 6)
            val pLow = r.nextInt(0, pHigh - 1)
            val gap = pHigh - pLow
            var ratio = 1L
            repeat(gap) { ratio *= 10L }
            q("ef_24", "hundred_times_ratio", DifficultyLevel.HARD, "htr:$d:$pHigh:$pLow",
                "ارزش مکانی رقم $d در مرتبه {pow:10|$pHigh} چند برابر ارزش همان رقم در مرتبه {pow:10|$pLow} است؟",
                "{pow:10|$pHigh} ÷ {pow:10|$pLow}",
                "$ratio",
                listOf("${ratio * 10}", "${ratio / 10}", "${gap * 10}"),
                listOf("اختلاف توان‌ها $gap است؛ پس نسبت برابر {pow:10|$gap} = $ratio."), "پاسخ: $ratio.", r)
        }
        addT("ef_25", "million_expand", DifficultyLevel.HARD) { r ->
            val m = r.nextInt(1, 9)
            val th = r.nextInt(1, 9)
            val o = r.nextInt(1, 9)
            val n = m * 1_000_000L + th * 1000L + o
            q("ef_25", "million_expand", DifficultyLevel.HARD, "me:$n",
                "نام مرتبه رقم $th در عدد $n چیست؟", "$n",
                "هزارگان",
                listOf("ده‌هزارگان", "صدهزارگان", "یکان میلیون"),
                listOf("در گسترده $n: ${m * 1_000_000} + ${th * 1000} + $o."), "رقم $th در هزارگان است.", r)
        }
        addT("ef_26", "swap_digits_diff", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(3, 9)
            val t = r.nextInt(1, h - 1)
            val o = r.nextInt(0, 9)
            val n1 = h * 100 + t * 10 + o
            val n2 = t * 100 + h * 10 + o
            val diff = n1 - n2
            q("ef_26", "swap_digits_diff", DifficultyLevel.HARD, "sdd:$n1",
                "اگر جای رقم صدگان و دهگان در عدد $n1 را عوض کنیم، عدد چه مقدار تغییر می‌کند؟", "$n1 − $n2",
                "$diff",
                listOf("${diff + 90}", "${maxOf(0, diff - 90)}", "${(h - t) * 100}"),
                listOf("($h − $t) × (100 − 10) = ${(h - t) * 90} = $diff."), "پاسخ: $diff.", r)
        }
        addT("ef_27", "missing_power_exp", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 9)
            val pow = r.nextInt(3, 6)
            var pv = 1L
            repeat(pow) { pv *= 10L }
            q("ef_27", "missing_power_exp", DifficultyLevel.HARD, "mpe:$a:$pow",
                "اگر ${a * pv} = $a × {pow:10|k} باشد، مقدار k کدام است؟", "${a * pv} = $a × {pow:10|k}",
                "$pow",
                listOf("${pow - 1}", "${pow + 1}", "${pow + 2}"),
                listOf("تعداد صفرهای $pv برابر $pow است."), "پاسخ: k = $pow.", r)
        }
        addT("ef_28", "mixed_regroup_hard", DifficultyLevel.HARD) { r ->
            val th = r.nextInt(2, 7)
            val h = r.nextInt(12, 18)
            val t = r.nextInt(11, 15)
            val n = th * 1000 + h * 100 + t * 10
            q("ef_28", "mixed_regroup_hard", DifficultyLevel.HARD, "mrh:$th:$h:$t",
                "حاصل عبارت گسترده زیر کدام عدد است؟", "$th×1000 + $h×100 + $t×10",
                "$n",
                listOf("${th * 1000 + h * 100 + t}", "${n + 1000}", "${n - 100}"),
                listOf("${th * 1000} + ${h * 100} + ${t * 10} = $n."), "پاسخ: $n.", r)
        }
        addT("ef_29", "sum_of_place_values_check", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(1, 9)
            val b = r.nextInt(0, 9)
            val c = r.nextInt(1, 9)
            val d = r.nextInt(1, 9)
            val n = a * 10_000L + b * 1000L + c * 100L + d
            val partial = a * 10_000L + b * 1000L + d
            val missing = n - partial
            q("ef_29", "sum_of_place_values_check", DifficultyLevel.HARD, "spvc:$n",
                "در تساوی زیر چه مقداری کم است؟", "$n = $partial + ?",
                "$missing",
                listOf("${c * 10}", "${c * 1000}", "$c"),
                listOf("$n − $partial = $missing."), "پاسخ: $missing.", r)
        }
        addT("ef_30", "digit_value_reverse", DifficultyLevel.HARD) { r ->
            val pv = listOf(1000L, 10_000L, 100_000L).random(r)
            val d = r.nextInt(2, 9)
            val n = d * pv + r.nextInt(100, 999)
            val other = placeValueOf(n, 2)
            val sum = d * pv + other
            q("ef_30", "digit_value_reverse", DifficultyLevel.HARD, "dvr:$n",
                "مجموع ارزش مکانی رقم صدگان و بزرگ‌ترین رقم مرتبه در عدد $n کدام است؟", "$n",
                "$sum",
                listOf("${d * pv}", "${sum + 100}", "${sum - 10}"),
                listOf("${d * pv} + $other = $sum."), "پاسخ: $sum.", r)
        }
    }
}
