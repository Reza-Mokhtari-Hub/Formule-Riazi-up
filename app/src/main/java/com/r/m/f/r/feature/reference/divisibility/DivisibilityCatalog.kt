package com.r.m.f.r.feature.reference.divisibility

import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch

data class DivisibilityRuleSpec(
    val divisor: Int,
    val explanation: String,
    val keyCriterion: String,
    val swatch: TonalSwatch
)

/**
 * Exact eight original divisibility rules preserved from level2.xml:
 * 2, 3, 4, 5, 6, 9, 10, 15.
 */
object DivisibilityCatalog {
    val rules: List<DivisibilityRuleSpec> = listOf(
        DivisibilityRuleSpec(
            divisor = 2,
            explanation = "عددی بر 2 بخش‌پذیر است که یکان آن زوج باشد (0, 2, 4, 6, 8).",
            keyCriterion = "یکان: 0، 2، 4، 6، 8",
            swatch = CategorySwatches.Rose
        ),
        DivisibilityRuleSpec(
            divisor = 3,
            explanation = "عددی بر 3 بخش‌پذیر است که مجموع رقم‌هایش بر 3 بخش‌پذیر باشد.",
            keyCriterion = "مجموع رقم‌ها مضرب 3",
            swatch = CategorySwatches.Plum
        ),
        DivisibilityRuleSpec(
            divisor = 4,
            explanation = "عددی بر 4 بخش‌پذیر است که دو رقم سمت راست آن صفر یا بر 4 بخش‌پذیر باشد.",
            keyCriterion = "دو رقم آخر: 00 یا مضرب 4",
            swatch = CategorySwatches.Amber
        ),
        DivisibilityRuleSpec(
            divisor = 5,
            explanation = "عددی بر 5 بخش‌پذیر است که یکان آن 0 یا 5 باشد.",
            keyCriterion = "یکان: 0 یا 5",
            swatch = CategorySwatches.Teal
        ),
        DivisibilityRuleSpec(
            divisor = 6,
            explanation = "عددی بر 6 بخش‌پذیر است که هم بر 2 و هم بر 3 بخش‌پذیر باشد.",
            keyCriterion = "شرط ترکیبی: 2 و 3",
            swatch = CategorySwatches.Coral
        ),
        DivisibilityRuleSpec(
            divisor = 9,
            explanation = "عددی بر 9 بخش‌پذیر است که مجموع رقم‌هایش بر 9 بخش‌پذیر باشد.",
            keyCriterion = "مجموع رقم‌ها مضرب 9",
            swatch = CategorySwatches.Rose
        ),
        DivisibilityRuleSpec(
            divisor = 10,
            explanation = "عددی بر 10 بخش‌پذیر است که یکان آن صفر باشد.",
            keyCriterion = "یکان: 0",
            swatch = CategorySwatches.Plum
        ),
        DivisibilityRuleSpec(
            divisor = 15,
            explanation = "عددی بر 15 بخش‌پذیر است که هم بر 3 و هم بر 5 بخش‌پذیر باشد.",
            keyCriterion = "شرط ترکیبی: 3 و 5",
            swatch = CategorySwatches.Amber
        )
    )
}
