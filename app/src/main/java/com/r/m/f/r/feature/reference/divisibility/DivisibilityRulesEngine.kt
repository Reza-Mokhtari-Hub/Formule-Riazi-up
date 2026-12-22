package com.r.m.f.r.feature.reference.divisibility

import kotlin.math.abs

data class DivisibilityCheckResult(
    val number: Long,
    val divisor: Int,
    val isDivisible: Boolean,
    val steps: List<String>,
    val summaryFa: String
)

/**
 * Pure Kotlin step-by-step divisibility test engine for divisors:
 * 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15, 18.
 */
object DivisibilityRulesEngine {

    val supportedDivisors: List<Int> = listOf(2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15, 18)

    fun check(number: Long, divisor: Int): DivisibilityCheckResult {
        val absN = abs(number)
        val divisible = divisor != 0 && (absN % divisor == 0L)
        val digits = absN.toString().map { it - '0' }

        val steps = when (divisor) {
            2 -> {
                val last = digits.last()
                listOf(
                    "رقم یکان عدد $absN برابر $last است.",
                    if (last % 2 == 0) "چون $last زوج است (0، 2، 4، 6 یا 8)، عدد بر 2 بخش‌پذیر است."
                    else "چون $last فرد است، عدد بر 2 بخش‌پذیر نیست."
                )
            }
            3 -> {
                val sum = digits.sum()
                listOf(
                    "مجموع رقم‌ها: ${digits.joinToString(" + ")} = $sum.",
                    if (sum % 3 == 0) "چون $sum بر 3 بخش‌پذیر است (باقی‌مانده 0)، عدد بر 3 بخش‌پذیر است."
                    else "چون $sum ÷ 3 باقی‌مانده ${sum % 3} دارد، عدد بر 3 بخش‌پذیر نیست."
                )
            }
            4 -> {
                val lastTwo = (absN % 100L).toInt()
                listOf(
                    "دو رقم سمت راست عدد $absN برابر $lastTwo است.",
                    if (lastTwo % 4 == 0) "چون $lastTwo بر 4 بخش‌پذیر است (4 × ${lastTwo / 4} = $lastTwo)، عدد بر 4 بخش‌پذیر است."
                    else "چون $lastTwo ÷ 4 باقی‌مانده ${lastTwo % 4} دارد، عدد بر 4 بخش‌پذیر نیست."
                )
            }
            5 -> {
                val last = digits.last()
                listOf(
                    "رقم یکان عدد $absN برابر $last است.",
                    if (last == 0 || last == 5) "چون یکان 0 یا 5 است، عدد بر 5 بخش‌پذیر است."
                    else "چون یکان نه 0 است و نه 5، عدد بر 5 بخش‌پذیر نیست."
                )
            }
            6 -> {
                val by2 = absN % 2 == 0L
                val sum = digits.sum()
                val by3 = sum % 3 == 0
                listOf(
                    "قانون ترکیبی 6 = 2 × 3: باید هم بر 2 و هم بر 3 بخش‌پذیر باشد.",
                    "بررسی 2: رقم یکان ${digits.last()} ← ${if (by2) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}.",
                    "بررسی 3: مجموع رقم‌ها $sum ← ${if (by3) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}."
                )
            }
            7 -> buildSevenSteps(absN)
            8 -> {
                val lastThree = (absN % 1000L).toInt()
                listOf(
                    "سه رقم سمت راست عدد $absN برابر $lastThree است.",
                    if (lastThree % 8 == 0) "چون $lastThree بر 8 بخش‌پذیر است (8 × ${lastThree / 8} = $lastThree)، عدد بر 8 بخش‌پذیر است."
                    else "چون $lastThree ÷ 8 باقی‌مانده ${lastThree % 8} دارد، عدد بر 8 بخش‌پذیر نیست."
                )
            }
            9 -> {
                val sum = digits.sum()
                listOf(
                    "مجموع رقم‌ها: ${digits.joinToString(" + ")} = $sum.",
                    if (sum % 9 == 0) "چون $sum بر 9 بخش‌پذیر است، عدد بر 9 بخش‌پذیر است."
                    else "چون $sum ÷ 9 باقی‌مانده ${sum % 9} دارد، عدد بر 9 بخش‌پذیر نیست."
                )
            }
            10 -> {
                val last = digits.last()
                listOf(
                    "رقم یکان عدد $absN برابر $last است.",
                    if (last == 0) "چون یکان صفر است، عدد بر 10 بخش‌پذیر است."
                    else "چون یکان صفر نیست، عدد بر 10 بخش‌پذیر نیست."
                )
            }
            11 -> {
                val revDigits = digits.reversed()
                val evenPosSum = revDigits.filterIndexed { i, _ -> i % 2 == 0 }.sum()
                val oddPosSum = revDigits.filterIndexed { i, _ -> i % 2 == 1 }.sum()
                val diff = abs(evenPosSum - oddPosSum)
                listOf(
                    "از سمت راست رقم‌ها را یکی در میان جمع می‌کنیم:",
                    "جمع جایگاه‌های فرد (یکان، صدگان، …): $evenPosSum.",
                    "جمع جایگاه‌های زوج (دهگان، هزارگان، …): $oddPosSum.",
                    "اختلاف دو جمع: |$evenPosSum − $oddPosSum| = $diff.",
                    if (diff % 11 == 0) "چون $diff مضرب 11 (یا صفر) است، عدد بر 11 بخش‌پذیر است."
                    else "چون $diff بر 11 بخش‌پذیر نیست، عدد بر 11 بخش‌پذیر نیست."
                )
            }
            12 -> {
                val sum = digits.sum()
                val by3 = sum % 3 == 0
                val lastTwo = (absN % 100L).toInt()
                val by4 = lastTwo % 4 == 0
                listOf(
                    "قانون ترکیبی 12 = 3 × 4 (دو عدد نسبت به هم اول):",
                    "بررسی 3: مجموع رقم‌ها $sum ← ${if (by3) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}.",
                    "بررسی 4: دو رقم آخر $lastTwo ← ${if (by4) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}."
                )
            }
            14 -> {
                val by2 = absN % 2 == 0L
                val by7 = absN % 7 == 0L
                listOf(
                    "قانون ترکیبی 14 = 2 × 7 (دو عدد نسبت به هم اول):",
                    "بررسی 2: رقم یکان ${digits.last()} ← ${if (by2) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}.",
                    "بررسی 7: با قاعده دو برابر یکان ← ${if (by7) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}."
                )
            }
            15 -> {
                val sum = digits.sum()
                val by3 = sum % 3 == 0
                val last = digits.last()
                val by5 = last == 0 || last == 5
                listOf(
                    "قانون ترکیبی 15 = 3 × 5:",
                    "بررسی 3: مجموع رقم‌ها $sum ← ${if (by3) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}.",
                    "بررسی 5: رقم یکان $last ← ${if (by5) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}."
                )
            }
            18 -> {
                val by2 = absN % 2 == 0L
                val sum = digits.sum()
                val by9 = sum % 9 == 0
                listOf(
                    "قانون ترکیبی 18 = 2 × 9 (دو عدد نسبت به هم اول):",
                    "بررسی 2: رقم یکان ${digits.last()} ← ${if (by2) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}.",
                    "بررسی 9: مجموع رقم‌ها $sum ← ${if (by9) "بخش‌پذیر ✓" else "نابخش‌پذیر ✗"}."
                )
            }
            else -> listOf(
                "$absN ÷ $divisor باقی‌مانده ${absN % divisor} دارد."
            )
        }

        val summary = if (divisible) {
            "عدد $number بر $divisor بخش‌پذیر است ($absN = $divisor × ${absN / divisor})."
        } else {
            "عدد $number بر $divisor بخش‌پذیر نیست (باقی‌مانده: ${absN % divisor})."
        }

        return DivisibilityCheckResult(
            number = number,
            divisor = divisor,
            isDivisible = divisible,
            steps = steps,
            summaryFa = summary
        )
    }

    private fun buildSevenSteps(n: Long): List<String> {
        val list = mutableListOf(
            "روش: رقم یکان را جدا کرده، دو برابر آن را از بقیه عدد کم می‌کنیم."
        )
        var cur = n
        var safety = 0
        while (cur >= 70 && safety < 12) {
            val last = cur % 10
            val rest = cur / 10
            val next = abs(rest - 2 * last)
            list.add("$rest − (2 × $last) = $next")
            cur = next
            safety++
        }
        if (cur % 7 == 0L) {
            list.add("چون $cur بر 7 بخش‌پذیر است (7 × ${cur / 7} = $cur)، عدد اصلی بر 7 بخش‌پذیر است.")
        } else {
            list.add("چون $cur بر 7 بخش‌پذیر نیست (باقی‌مانده ${cur % 7})، عدد اصلی بر 7 بخش‌پذیر نیست.")
        }
        return list
    }
}
