package com.r.m.f.r.feature.reference.divisibility

import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch

data class DivisibilityRuleSpec(
    val divisor: Int,
    val explanation: String,
    val keyCriterion: String,
    val swatch: TonalSwatch,
    val commonMistake: String = "",
    val isChallenge: Boolean = false,
    val combinedParts: List<Int> = emptyList()
)

/**
 * Original eight divisibility rules preserved in [rules] (2, 3, 4, 5, 6, 9, 10, 15)
 * for backward compatibility, plus [extendedRules] (7, 8, 11, 12, 14, 18) and
 * sorted [allRules].
 */
object DivisibilityCatalog {
    val rules: List<DivisibilityRuleSpec> = listOf(
        DivisibilityRuleSpec(
            divisor = 2,
            explanation = "عددی بر 2 بخش‌پذیر است که یکان آن زوج باشد (0, 2, 4, 6, 8).",
            keyCriterion = "یکان: 0، 2، 4، 6، 8",
            swatch = CategorySwatches.Rose,
            commonMistake = "بررسی مجموع رقم‌ها به‌جای نگاه کردن به رقم یکان."
        ),
        DivisibilityRuleSpec(
            divisor = 3,
            explanation = "عددی بر 3 بخش‌پذیر است که مجموع رقم‌هایش بر 3 بخش‌پذیر باشد.",
            keyCriterion = "مجموع رقم‌ها مضرب 3",
            swatch = CategorySwatches.Plum,
            commonMistake = "تصور اینکه هر عددی یکانش 3، 6 یا 9 است بر 3 بخش‌پذیر می‌شود (مثل 13)."
        ),
        DivisibilityRuleSpec(
            divisor = 4,
            explanation = "عددی بر 4 بخش‌پذیر است که دو رقم سمت راست آن صفر یا بر 4 بخش‌پذیر باشد.",
            keyCriterion = "دو رقم آخر: 00 یا مضرب 4",
            swatch = CategorySwatches.Amber,
            commonMistake = "بررسی فقط یکان عدد (مثل 14 که زوج است اما بر 4 بخش‌پذیر نیست)."
        ),
        DivisibilityRuleSpec(
            divisor = 5,
            explanation = "عددی بر 5 بخش‌پذیر است که یکان آن 0 یا 5 باشد.",
            keyCriterion = "یکان: 0 یا 5",
            swatch = CategorySwatches.Teal,
            commonMistake = "نادیده گرفتن عددهای ختم به صفر مثل 40 یا 100."
        ),
        DivisibilityRuleSpec(
            divisor = 6,
            explanation = "عددی بر 6 بخش‌پذیر است که هم بر 2 و هم بر 3 بخش‌پذیر باشد.",
            keyCriterion = "شرط ترکیبی: 2 و 3",
            swatch = CategorySwatches.Coral,
            commonMistake = "کافی دانستن بخش‌پذیری بر 2 یا 3 به تنهایی.",
            combinedParts = listOf(2, 3)
        ),
        DivisibilityRuleSpec(
            divisor = 9,
            explanation = "عددی بر 9 بخش‌پذیر است که مجموع رقم‌هایش بر 9 بخش‌پذیر باشد.",
            keyCriterion = "مجموع رقم‌ها مضرب 9",
            swatch = CategorySwatches.Rose,
            commonMistake = "هر مضرب 9 بر 3 بخش‌پذیر است، اما برعکس آن همیشه درست نیست (مثل 12)."
        ),
        DivisibilityRuleSpec(
            divisor = 10,
            explanation = "عددی بر 10 بخش‌پذیر است که یکان آن صفر باشد.",
            keyCriterion = "یکان: 0",
            swatch = CategorySwatches.Plum,
            commonMistake = "اشتباه گرفتن شرط 10 با شرط 5 برای عددهای ختم به 5."
        ),
        DivisibilityRuleSpec(
            divisor = 15,
            explanation = "عددی بر 15 بخش‌پذیر است که هم بر 3 و هم بر 5 بخش‌پذیر باشد.",
            keyCriterion = "شرط ترکیبی: 3 و 5",
            swatch = CategorySwatches.Amber,
            commonMistake = "فراموش‌کردن بررسی مجموع رقم‌ها وقتی یکان عدد 5 است (مثل 25).",
            combinedParts = listOf(3, 5)
        )
    )

    val extendedRules: List<DivisibilityRuleSpec> = listOf(
        DivisibilityRuleSpec(
            divisor = 7,
            explanation = "رقم یکان را جدا کنید و دو برابر آن را از بقیه عدد کم کنید؛ اگر نتیجه (یا صفر) مضرب 7 باشد، عدد اصلی بر 7 بخش‌پذیر است.",
            keyCriterion = "بقیه − (2 × یکان) مضرب 7",
            swatch = CategorySwatches.Teal,
            commonMistake = "اضافه‌کردن دو برابر یکان به‌جای کم‌کردن آن از بقیه عدد.",
            isChallenge = true
        ),
        DivisibilityRuleSpec(
            divisor = 8,
            explanation = "عددی بر 8 بخش‌پذیر است که سه رقم سمت راست آن (000 تا 999) بر 8 بخش‌پذیر باشد.",
            keyCriterion = "سه رقم آخر: 000 یا مضرب 8",
            swatch = CategorySwatches.Coral,
            commonMistake = "استفاده از شرط دو رقم آخر (که مخصوص 4 است) به‌جای سه رقم آخر."
        ),
        DivisibilityRuleSpec(
            divisor = 11,
            explanation = "جمع رقم‌های جایگاه فرد و جمع رقم‌های جایگاه زوج را از هم کم کنید؛ اگر اختلاف برابر 0 یا مضرب 11 باشد، عدد بر 11 بخش‌پذیر است.",
            keyCriterion = "اختلاف جمع‌های یک‌درمیان مضرب 11",
            swatch = CategorySwatches.Rose,
            commonMistake = "فراموش‌کردن اینکه اختلاف 0 نیز مضرب 11 محسوب می‌شود (مثل 121).",
            isChallenge = true
        ),
        DivisibilityRuleSpec(
            divisor = 12,
            explanation = "عددی بر 12 بخش‌پذیر است که هم بر 3 و هم بر 4 بخش‌پذیر باشد (زیرا 3 و 4 نسبت به هم اول‌اند).",
            keyCriterion = "شرط ترکیبی: 3 و 4",
            swatch = CategorySwatches.Plum,
            commonMistake = "استفاده از 2 و 6 به‌جای 3 و 4؛ عدد 18 بر 2 و 6 بخش‌پذیر است ولی بر 12 نیست!",
            combinedParts = listOf(3, 4)
        ),
        DivisibilityRuleSpec(
            divisor = 14,
            explanation = "عددی بر 14 بخش‌پذیر است که هم بر 2 (زوج بودن) و هم بر 7 بخش‌پذیر باشد.",
            keyCriterion = "شرط ترکیبی: 2 و 7",
            swatch = CategorySwatches.Amber,
            commonMistake = "بررسی تنها بخش‌پذیری بر 7 و فراموش‌کردن زوج بودن عدد (مثل 21).",
            isChallenge = true,
            combinedParts = listOf(2, 7)
        ),
        DivisibilityRuleSpec(
            divisor = 18,
            explanation = "عددی بر 18 بخش‌پذیر است که هم بر 2 (زوج بودن) و هم بر 9 بخش‌پذیر باشد.",
            keyCriterion = "شرط ترکیبی: 2 و 9",
            swatch = CategorySwatches.Teal,
            commonMistake = "استفاده از 3 و 6 به‌جای 2 و 9؛ عدد 12 بر 3 و 6 بخش‌پذیر است ولی بر 18 نیست!",
            isChallenge = true,
            combinedParts = listOf(2, 9)
        )
    )

    val allRules: List<DivisibilityRuleSpec> =
        (rules + extendedRules).sortedBy { it.divisor }
}
