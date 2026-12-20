package com.r.m.f.r.feature.reference

import com.r.m.f.r.feature.home.SectionId

/**
 * Explicit identifiers for original Java/XML educational sections migrated
 * into native Jetpack Compose reference screens.
 *
 * Migrated original Java/XML educational sections (Batches 1–4: LEVEL_1..LEVEL_16).
 */
enum class ReferenceSectionId(
    val wireId: String,
    val sectionId: SectionId,
    val defaultTitleFa: String
) {
    GEOMETRY_FORMULAS(
        wireId = "geometry_formulas",
        sectionId = SectionId.LEVEL_1,
        defaultTitleFa = "فرمول انواع شکل"
    ),
    DIVISIBILITY_RULES(
        wireId = "divisibility_rules",
        sectionId = SectionId.LEVEL_2,
        defaultTitleFa = "قانون بخش پذیری"
    ),
    MEASUREMENT_UNITS(
        wireId = "measurement_units",
        sectionId = SectionId.LEVEL_3,
        defaultTitleFa = "واحد های اندازه گیری"
    ),
    ABSOLUTE_VALUE(
        wireId = "absolute_value",
        sectionId = SectionId.LEVEL_4,
        defaultTitleFa = "قدرمطلق"
    ),
    COMPOSITE_NUMBERS(
        wireId = "composite_numbers",
        sectionId = SectionId.LEVEL_5,
        defaultTitleFa = "اعداد مرکب"
    ),
    PRIME_NUMBERS(
        wireId = "prime_numbers",
        sectionId = SectionId.LEVEL_6,
        defaultTitleFa = "اعداد اول"
    ),
    DIVISORS(
        wireId = "divisors",
        sectionId = SectionId.LEVEL_7,
        defaultTitleFa = "شمارنده"
    ),
    GCD_LCM(
        wireId = "gcd_lcm",
        sectionId = SectionId.LEVEL_8,
        defaultTitleFa = "ب.م.م و ک.م.م"
    ),
    EXPANDED_FORM(
        wireId = "expanded_form",
        sectionId = SectionId.LEVEL_9,
        defaultTitleFa = "گسترده نویس"
    ),
    PRIME_CHECK(
        wireId = "prime_check",
        sectionId = SectionId.LEVEL_10,
        defaultTitleFa = "اول یا مرکب"
    ),
    POLYGON_PROPERTIES(
        wireId = "polygon_properties",
        sectionId = SectionId.LEVEL_11,
        defaultTitleFa = "مشخصات اشکال"
    ),
    PRIME_FACTORIZATION(
        wireId = "prime_factorization",
        sectionId = SectionId.LEVEL_12,
        defaultTitleFa = "تجزیه اعداد"
    ),
    NUMBER_COMPARISON(
        wireId = "number_comparison",
        sectionId = SectionId.LEVEL_13,
        defaultTitleFa = "بزرگ و کوچک"
    ),
    PRIME_GAME(
        wireId = "prime_game",
        sectionId = SectionId.LEVEL_14,
        defaultTitleFa = "اول یا مرکب (بازی)"
    ),
    SCIENTIFIC_NOTATION(
        wireId = "scientific_notation",
        sectionId = SectionId.LEVEL_15,
        defaultTitleFa = "نماد علمی"
    ),
    ALGEBRAIC_CALCULATOR(
        wireId = "algebraic_calculator",
        sectionId = SectionId.LEVEL_16,
        defaultTitleFa = "محاسبه گر جبری"
    );

    companion object {
        fun fromSectionId(sectionId: SectionId): ReferenceSectionId? =
            entries.firstOrNull { it.sectionId == sectionId }

        fun fromWireId(wireId: String?): ReferenceSectionId? =
            entries.firstOrNull { it.wireId == wireId }
    }
}
