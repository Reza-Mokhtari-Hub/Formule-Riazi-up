package com.r.m.f.r

import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.adaptiveGridColumns
import com.r.m.f.r.feature.home.HomeViewModel
import com.r.m.f.r.feature.home.SearchNormalizer
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningModuleActivity
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.navigation.LegacyNavigator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeCatalogAndSearchTest {

    @Test
    fun catalogHasExact20SectionsWith16OriginalAnd4New() {
        val expectedOriginal = listOf(
            "فرمول انواع شکل",
            "قانون بخش پذیری",
            "واحد های اندازه گیری",
            "قدرمطلق",
            "اعداد مرکب",
            "اعداد اول",
            "شمارنده",
            "ب.م.م و ک.م.م",
            "گسترده نویس",
            "اول یا مرکب",
            "مشخصات اشکال",
            "تجزیه اعداد",
            "بزرگ و کوچک",
            "اول یا مرکب (بازی)",
            "نماد علمی",
            "محاسبه گر جبری"
        )
        val expectedNew = listOf(
            "کسرها",
            "اعداد اعشاری و تقریب",
            "نسبت و تناسب",
            "درصد"
        )
        assertEquals(20, SectionCatalog.allSections.size)
        assertEquals(expectedOriginal, SectionCatalog.originalSections.map { it.title })
        assertEquals(expectedNew, SectionCatalog.newSections.map { it.title })
    }

    @Test
    fun navigatorMapsAll20SectionsCorrectly() {
        val expected = mapOf(
            SectionId.LEVEL_1 to level1::class.java,
            SectionId.LEVEL_2 to level2::class.java,
            SectionId.LEVEL_3 to level3::class.java,
            SectionId.LEVEL_4 to level4::class.java,
            SectionId.LEVEL_5 to level5::class.java,
            SectionId.LEVEL_6 to level6::class.java,
            SectionId.LEVEL_7 to level7::class.java,
            SectionId.LEVEL_8 to level8::class.java,
            SectionId.LEVEL_9 to level9::class.java,
            SectionId.LEVEL_10 to level10::class.java,
            SectionId.LEVEL_11 to level11::class.java,
            SectionId.LEVEL_12 to level12::class.java,
            SectionId.LEVEL_13 to level13::class.java,
            SectionId.LEVEL_14 to level14::class.java,
            SectionId.LEVEL_15 to level15::class.java,
            SectionId.LEVEL_16 to level16::class.java,
            SectionId.LEVEL_17 to LearningModuleActivity::class.java,
            SectionId.LEVEL_18 to LearningModuleActivity::class.java,
            SectionId.LEVEL_19 to LearningModuleActivity::class.java,
            SectionId.LEVEL_20 to LearningModuleActivity::class.java
        )
        assertEquals(20, SectionId.entries.size)
        expected.forEach { (id, targetClass) ->
            assertEquals(targetClass, LegacyNavigator.targetActivityFor(id))
        }
        assertEquals(LearningModuleId.FRACTIONS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_17))
        assertEquals(LearningModuleId.DECIMALS, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_18))
        assertEquals(LearningModuleId.RATIO, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_19))
        assertEquals(LearningModuleId.PERCENTAGE, LegacyNavigator.learningModuleIdFor(SectionId.LEVEL_20))
    }

    @Test
    fun searchFindsBothOriginalAndNewSections() {
        assertTrue(SectionCatalog.filterSections("بخش پذيرى").any { it.id == SectionId.LEVEL_2 })
        assertTrue(SectionCatalog.filterSections("قدر\u200Cمطلق").map { it.id } == listOf(SectionId.LEVEL_4))
        assertTrue(SectionCatalog.filterSections("۱۵").any { it.id == SectionId.LEVEL_2 })
        assertTrue(SectionCatalog.filterSections("کسر").any { it.id == SectionId.LEVEL_17 })
        assertTrue(SectionCatalog.filterSections("تقریب").any { it.id == SectionId.LEVEL_18 })
        assertTrue(SectionCatalog.filterSections("تناسب").any { it.id == SectionId.LEVEL_19 })
        assertTrue(SectionCatalog.filterSections("تخفیف").any { it.id == SectionId.LEVEL_20 })
    }

    @Test
    fun searchEmptyAndClearRestore20Sections() {
        val vm = HomeViewModel()
        vm.onSearchQueryChange("عبارت ناموجود تست")
        assertTrue(vm.uiState.value.isEmptyResult)
        assertTrue(vm.uiState.value.isSearching)

        vm.clearSearch()
        assertEquals("", vm.uiState.value.searchQuery)
        assertEquals(20, vm.uiState.value.sections.size)
        assertEquals("۲۰", SearchNormalizer.toPersianDigits(vm.uiState.value.sections.size))
    }

    @Test
    fun responsiveGridColumnsFollowWidthBreakpoints() {
        assertEquals(2, adaptiveGridColumns(320.dp))
        assertEquals(2, adaptiveGridColumns(411.dp))
        assertEquals(3, adaptiveGridColumns(600.dp))
        assertEquals(4, adaptiveGridColumns(900.dp))
    }
}
