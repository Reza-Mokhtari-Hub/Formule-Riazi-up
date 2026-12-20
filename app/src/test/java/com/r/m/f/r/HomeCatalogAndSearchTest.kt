package com.r.m.f.r

import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.adaptiveGridColumns
import com.r.m.f.r.feature.home.HomeViewModel
import com.r.m.f.r.feature.home.SearchNormalizer
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningModuleActivity
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.reference.ReferenceSectionActivity
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.navigation.LegacyNavigator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeCatalogAndSearchTest {

    @Test
    fun catalogHasExact20SectionsWith16OriginalAnd4New() {
        val expectedOriginal = listOf(
            "فرمول انواع شکل",
            "قانون بخش‌پذیری",
            "واحدهای اندازه‌گیری",
            "قدرمطلق",
            "اعداد مرکب",
            "اعداد اول",
            "شمارنده",
            "ب.م.م و ک.م.م",
            "گسترده‌نویسی",
            "اول یا مرکب",
            "مشخصات اشکال",
            "تجزیه اعداد",
            "بزرگ و کوچک",
            "اول یا مرکب (بازی)",
            "نماد علمی",
            "محاسبه‌گر جبری"
        )
        val expectedNew = listOf(
            "کسرها",
            "اعداد اعشاری و تقریب",
            "نسبت و تناسب",
            "درصد",
            "توان و ریشه",
            "اعداد صحیح و گویا",
            "عبارت‌های جبری و معادله",
            "الگوها و دنباله‌ها",
            "خط‌ها، زاویه‌ها و مثلث‌ها",
            "صفحه مختصات و نمودارها",
            "آمار و احتمال",
            "مجموعه‌ها و دسته‌بندی اعداد"
        )
        assertEquals(28, SectionCatalog.allSections.size)
        assertEquals(expectedOriginal, SectionCatalog.originalSections.map { it.title })
        assertEquals(expectedNew, SectionCatalog.newSections.map { it.title })
    }

    @Test
    fun navigatorMapsAll20SectionsCorrectly() {
        val expectedTargets = mapOf(
            SectionId.LEVEL_1 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_2 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_3 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_4 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_5 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_6 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_7 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_8 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_9 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_10 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_11 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_12 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_13 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_14 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_15 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_16 to ReferenceSectionActivity::class.java,
            SectionId.LEVEL_17 to LearningModuleActivity::class.java,
            SectionId.LEVEL_18 to LearningModuleActivity::class.java,
            SectionId.LEVEL_19 to LearningModuleActivity::class.java,
            SectionId.LEVEL_20 to LearningModuleActivity::class.java,
            SectionId.LEVEL_21 to LearningModuleActivity::class.java,
            SectionId.LEVEL_22 to LearningModuleActivity::class.java,
            SectionId.LEVEL_23 to LearningModuleActivity::class.java,
            SectionId.LEVEL_24 to LearningModuleActivity::class.java,
            SectionId.LEVEL_25 to LearningModuleActivity::class.java,
            SectionId.LEVEL_26 to LearningModuleActivity::class.java,
            SectionId.LEVEL_27 to LearningModuleActivity::class.java,
            SectionId.LEVEL_28 to LearningModuleActivity::class.java
        )
        assertEquals(28, SectionId.entries.size)
        expectedTargets.forEach { (id, targetClass) ->
            assertEquals(targetClass, LegacyNavigator.targetActivityFor(id))
        }
        assertEquals(level1::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_1))
        assertEquals(level2::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_2))
        assertEquals(level3::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_3))
        assertEquals(level4::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_4))
        assertEquals(level5::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_5))
        assertEquals(level6::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_6))
        assertEquals(level7::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_7))
        assertEquals(level8::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_8))
        assertEquals(level9::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_9))
        assertEquals(level10::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_10))
        assertEquals(level11::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_11))
        assertEquals(level12::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_12))
        assertEquals(level13::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_13))
        assertEquals(level14::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_14))
        assertEquals(level15::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_15))
        assertEquals(level16::class.java, LegacyNavigator.fallbackActivityFor(SectionId.LEVEL_16))

        assertEquals(ReferenceSectionId.GEOMETRY_FORMULAS, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_1))
        assertEquals(ReferenceSectionId.DIVISIBILITY_RULES, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_2))
        assertEquals(ReferenceSectionId.MEASUREMENT_UNITS, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_3))
        assertEquals(ReferenceSectionId.ABSOLUTE_VALUE, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_4))
        assertEquals(ReferenceSectionId.COMPOSITE_NUMBERS, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_5))
        assertEquals(ReferenceSectionId.PRIME_NUMBERS, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_6))
        assertEquals(ReferenceSectionId.DIVISORS, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_7))
        assertEquals(ReferenceSectionId.GCD_LCM, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_8))
        assertEquals(ReferenceSectionId.EXPANDED_FORM, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_9))
        assertEquals(ReferenceSectionId.PRIME_CHECK, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_10))
        assertEquals(ReferenceSectionId.POLYGON_PROPERTIES, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_11))
        assertEquals(ReferenceSectionId.PRIME_FACTORIZATION, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_12))
        assertEquals(ReferenceSectionId.NUMBER_COMPARISON, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_13))
        assertEquals(ReferenceSectionId.PRIME_GAME, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_14))
        assertEquals(ReferenceSectionId.SCIENTIFIC_NOTATION, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_15))
        assertEquals(ReferenceSectionId.ALGEBRAIC_CALCULATOR, LegacyNavigator.referenceSectionIdFor(SectionId.LEVEL_16))

        assertEquals(LearningModuleId.FRACTIONS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_17))
        assertEquals(LearningModuleId.DECIMALS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_18))
        assertEquals(LearningModuleId.RATIO, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_19))
        assertEquals(LearningModuleId.PERCENTAGE, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_20))
        assertEquals(LearningModuleId.POWERS_ROOTS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_21))
        assertEquals(LearningModuleId.INTEGERS_RATIONALS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_22))
        assertEquals(LearningModuleId.ALGEBRA_EQUATIONS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_23))
        assertEquals(LearningModuleId.PATTERNS_SEQUENCES, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_24))
        assertEquals(LearningModuleId.LINES_ANGLES_TRIANGLES, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_25))
        assertEquals(LearningModuleId.COORDINATE_GRAPHS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_26))
        assertEquals(LearningModuleId.STATISTICS_PROBABILITY, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_27))
        assertEquals(LearningModuleId.SETS_NUMBER_SYSTEMS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_28))
    }

    @Test
    fun searchFindsBothOriginalAndNewSections() {
        assertTrue(SectionCatalog.filterSections("بخش پذيرى").any { it.id == SectionId.LEVEL_2 })
        assertTrue(SectionCatalog.filterSections("بخش‌پذیری").any { it.id == SectionId.LEVEL_2 })
        assertTrue(SectionCatalog.filterSections("بخشپذیری").any { it.id == SectionId.LEVEL_2 })
        assertTrue(SectionCatalog.filterSections("واحدهای اندازه‌گیری").any { it.id == SectionId.LEVEL_3 })
        assertTrue(SectionCatalog.filterSections("واحد های اندازه گیری").any { it.id == SectionId.LEVEL_3 })
        assertTrue(SectionCatalog.filterSections("گسترده‌نویسی").any { it.id == SectionId.LEVEL_9 })
        assertTrue(SectionCatalog.filterSections("گسترده نویس").any { it.id == SectionId.LEVEL_9 })
        assertTrue(SectionCatalog.filterSections("محاسبه‌گر جبری").any { it.id == SectionId.LEVEL_16 })
        assertTrue(SectionCatalog.filterSections("محاسبه گر جبری").any { it.id == SectionId.LEVEL_16 })
        assertTrue(SectionCatalog.filterSections("قدر\u200Cمطلق").map { it.id } == listOf(SectionId.LEVEL_4))
        assertTrue(SectionCatalog.filterSections("۱۵").any { it.id == SectionId.LEVEL_2 })
        assertTrue(SectionCatalog.filterSections("کسر").any { it.id == SectionId.LEVEL_17 })
        assertTrue(SectionCatalog.filterSections("تقریب").any { it.id == SectionId.LEVEL_18 })
        assertTrue(SectionCatalog.filterSections("تناسب").any { it.id == SectionId.LEVEL_19 })
        assertTrue(SectionCatalog.filterSections("تخفیف").any { it.id == SectionId.LEVEL_20 })
        assertTrue(SectionCatalog.filterSections("رادیکال").any { it.id == SectionId.LEVEL_21 })
        assertTrue(SectionCatalog.filterSections("اعداد گویا").any { it.id == SectionId.LEVEL_22 })
        assertTrue(SectionCatalog.filterSections("معادله").any { it.id == SectionId.LEVEL_23 })
        assertTrue(SectionCatalog.filterSections("دنباله").any { it.id == SectionId.LEVEL_24 })
        assertTrue(SectionCatalog.filterSections("زاویه").any { it.id == SectionId.LEVEL_25 })
        assertTrue(SectionCatalog.filterSections("مختصات").any { it.id == SectionId.LEVEL_26 })
        assertTrue(SectionCatalog.filterSections("میانگین").any { it.id == SectionId.LEVEL_27 })
        assertTrue(SectionCatalog.filterSections("مجموعه").any { it.id == SectionId.LEVEL_28 })
    }

    @Test
    fun searchEmptyAndClearRestore20Sections() {
        val vm = HomeViewModel()
        vm.onSearchQueryChange("عبارت ناموجود تست")
        assertTrue(vm.uiState.value.isEmptyResult)
        assertTrue(vm.uiState.value.isSearching)

        vm.clearSearch()
        assertEquals("", vm.uiState.value.searchQuery)
        assertEquals(28, vm.uiState.value.sections.size)
        assertEquals("۲۸", SearchNormalizer.toPersianDigits(vm.uiState.value.sections.size))
    }

    @Test
    fun responsiveGridColumnsFollowWidthBreakpoints() {
        assertEquals(2, adaptiveGridColumns(320.dp))
        assertEquals(2, adaptiveGridColumns(411.dp))
        assertEquals(3, adaptiveGridColumns(600.dp))
        assertEquals(4, adaptiveGridColumns(900.dp))
    }
}
