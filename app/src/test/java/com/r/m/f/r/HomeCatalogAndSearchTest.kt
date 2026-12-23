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
import com.r.m.f.r.navigation.AppNavigator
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
        val expectedV6 = listOf(
            "شمارش و اعداد تا ۱۰۰",
            "جمع و تفریق",
            "ضرب، تقسیم و جدول ضرب",
            "ساعت، زمان و تقویم",
            "پول و خرید",
            "شکل‌های هندسی و تقارن",
            "اندازه‌گیری و تبدیل واحدها",
            "محیط، مساحت و حجم ساده",
            "تقریب و گرد کردن",
            "نمودارهای دبستانی و داده",
            "الگوهای تصویری و عددی دبستان",
            "حل مسئله و راهبردها",
            "بردارها و جابه‌جایی (تکمیلی)",
            "هم‌نهشتی و تشابه مثلث‌ها",
            "چندضلعی‌ها و زوایا",
            "دایره و زاویه‌های دایره",
            "حجم و مساحت سطح شکل‌های فضایی",
            "اتحادهای جبری و تجزیه",
            "کسرهای جبری ساده",
            "نامعادله و بازه‌ها",
            "دستگاه معادلات خطی",
            "ریشه‌گیری، توان‌های گویا و مقایسه",
            "اعداد گنگ و اعداد حقیقی",
            "استدلال هندسی و اثبات",
            "توابع مقدماتی و گراف",
            "کسر برای شروع‌کننده‌ها",
            "حجم با مکعب‌های واحد",
            "حل مسئله و استدلال",
            "تبدیل‌های هندسی",
            "شمارش و احتمال پیشرفته",
            "دفترچه فرمول‌های من"
        )
        assertEquals(59, SectionCatalog.allSections.size)
        val allTitles = SectionCatalog.allSections.map { it.title }
        assertEquals(expectedOriginal + expectedNew + expectedV6, allTitles)
        assertEquals(16, SectionCatalog.allSections.count { it.sinceVersion == "1.0" })
        assertEquals(12, SectionCatalog.allSections.count { it.sinceVersion == "4.0" })
        assertEquals(31, SectionCatalog.allSections.count { it.sinceVersion == SectionCatalog.CURRENT_RELEASE_VERSION })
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
            SectionId.LEVEL_28 to LearningModuleActivity::class.java,
            SectionId.LEVEL_29 to LearningModuleActivity::class.java,
            SectionId.LEVEL_30 to LearningModuleActivity::class.java,
            SectionId.LEVEL_31 to LearningModuleActivity::class.java,
            SectionId.LEVEL_32 to LearningModuleActivity::class.java,
            SectionId.LEVEL_33 to LearningModuleActivity::class.java,
            SectionId.LEVEL_34 to LearningModuleActivity::class.java,
            SectionId.LEVEL_35 to LearningModuleActivity::class.java,
            SectionId.LEVEL_36 to LearningModuleActivity::class.java,
            SectionId.LEVEL_37 to LearningModuleActivity::class.java,
            SectionId.LEVEL_38 to LearningModuleActivity::class.java,
            SectionId.LEVEL_39 to LearningModuleActivity::class.java,
            SectionId.LEVEL_40 to LearningModuleActivity::class.java,
            SectionId.LEVEL_41 to LearningModuleActivity::class.java,
            SectionId.LEVEL_42 to LearningModuleActivity::class.java,
            SectionId.LEVEL_43 to LearningModuleActivity::class.java,
            SectionId.LEVEL_44 to LearningModuleActivity::class.java,
            SectionId.LEVEL_45 to LearningModuleActivity::class.java,
            SectionId.LEVEL_46 to LearningModuleActivity::class.java,
            SectionId.LEVEL_47 to LearningModuleActivity::class.java,
            SectionId.LEVEL_48 to LearningModuleActivity::class.java,
            SectionId.LEVEL_49 to LearningModuleActivity::class.java,
            SectionId.LEVEL_50 to LearningModuleActivity::class.java,
            SectionId.LEVEL_51 to LearningModuleActivity::class.java,
            SectionId.LEVEL_52 to LearningModuleActivity::class.java,
            SectionId.LEVEL_53 to LearningModuleActivity::class.java,
            SectionId.LEVEL_54 to LearningModuleActivity::class.java,
            SectionId.LEVEL_55 to LearningModuleActivity::class.java,
            SectionId.LEVEL_56 to LearningModuleActivity::class.java,
            SectionId.LEVEL_57 to LearningModuleActivity::class.java,
            SectionId.LEVEL_58 to LearningModuleActivity::class.java,
            SectionId.LEVEL_59 to com.r.m.f.r.feature.notebook.FormulaNotebookActivity::class.java
        )
        assertEquals(59, SectionId.entries.size)
        expectedTargets.forEach { (id, targetClass) ->
            assertEquals(targetClass, AppNavigator.targetActivityFor(id))
        }

        assertEquals(ReferenceSectionId.GEOMETRY_FORMULAS, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_1))
        assertEquals(ReferenceSectionId.DIVISIBILITY_RULES, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_2))
        assertEquals(ReferenceSectionId.MEASUREMENT_UNITS, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_3))
        assertEquals(ReferenceSectionId.ABSOLUTE_VALUE, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_4))
        assertEquals(ReferenceSectionId.COMPOSITE_NUMBERS, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_5))
        assertEquals(ReferenceSectionId.PRIME_NUMBERS, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_6))
        assertEquals(ReferenceSectionId.DIVISORS, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_7))
        assertEquals(ReferenceSectionId.GCD_LCM, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_8))
        assertEquals(ReferenceSectionId.EXPANDED_FORM, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_9))
        assertEquals(ReferenceSectionId.PRIME_CHECK, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_10))
        assertEquals(ReferenceSectionId.POLYGON_PROPERTIES, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_11))
        assertEquals(ReferenceSectionId.PRIME_FACTORIZATION, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_12))
        assertEquals(ReferenceSectionId.NUMBER_COMPARISON, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_13))
        assertEquals(ReferenceSectionId.PRIME_GAME, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_14))
        assertEquals(ReferenceSectionId.SCIENTIFIC_NOTATION, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_15))
        assertEquals(ReferenceSectionId.ALGEBRAIC_CALCULATOR, AppNavigator.referenceSectionIdFor(SectionId.LEVEL_16))

        assertEquals(LearningModuleId.FRACTIONS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_17))
        assertEquals(LearningModuleId.DECIMALS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_18))
        assertEquals(LearningModuleId.RATIO, AppNavigator.learningModuleIdFor(SectionId.LEVEL_19))
        assertEquals(LearningModuleId.PERCENTAGE, AppNavigator.learningModuleIdFor(SectionId.LEVEL_20))
        assertEquals(LearningModuleId.POWERS_ROOTS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_21))
        assertEquals(LearningModuleId.INTEGERS_RATIONALS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_22))
        assertEquals(LearningModuleId.ALGEBRA_EQUATIONS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_23))
        assertEquals(LearningModuleId.PATTERNS_SEQUENCES, AppNavigator.learningModuleIdFor(SectionId.LEVEL_24))
        assertEquals(LearningModuleId.LINES_ANGLES_TRIANGLES, AppNavigator.learningModuleIdFor(SectionId.LEVEL_25))
        assertEquals(LearningModuleId.COORDINATE_GRAPHS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_26))
        assertEquals(LearningModuleId.STATISTICS_PROBABILITY, AppNavigator.learningModuleIdFor(SectionId.LEVEL_27))
        assertEquals(LearningModuleId.SETS_NUMBER_SYSTEMS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_28))
        assertEquals(LearningModuleId.PRIMARY_COUNTING_100, AppNavigator.learningModuleIdFor(SectionId.LEVEL_29))
        assertEquals(LearningModuleId.PRIMARY_ADD_SUB, AppNavigator.learningModuleIdFor(SectionId.LEVEL_30))
        assertEquals(LearningModuleId.PRIMARY_MULT_DIV, AppNavigator.learningModuleIdFor(SectionId.LEVEL_31))
        assertEquals(LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR, AppNavigator.learningModuleIdFor(SectionId.LEVEL_32))
        assertEquals(LearningModuleId.PRIMARY_MONEY_SHOPPING, AppNavigator.learningModuleIdFor(SectionId.LEVEL_33))
        assertEquals(LearningModuleId.PRIMARY_SHAPES_SYMMETRY, AppNavigator.learningModuleIdFor(SectionId.LEVEL_34))
        assertEquals(LearningModuleId.PRIMARY_MEASUREMENT_UNITS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_35))
        assertEquals(LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME, AppNavigator.learningModuleIdFor(SectionId.LEVEL_36))
        assertEquals(LearningModuleId.PRIMARY_ROUNDING_ESTIMATION, AppNavigator.learningModuleIdFor(SectionId.LEVEL_37))
        assertEquals(LearningModuleId.PRIMARY_CHARTS_DATA, AppNavigator.learningModuleIdFor(SectionId.LEVEL_38))
        assertEquals(LearningModuleId.PRIMARY_PATTERNS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_39))
        assertEquals(LearningModuleId.PRIMARY_PROBLEM_SOLVING, AppNavigator.learningModuleIdFor(SectionId.LEVEL_40))
        assertEquals(LearningModuleId.MIDDLE_VECTORS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_41))
        assertEquals(LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY, AppNavigator.learningModuleIdFor(SectionId.LEVEL_42))
        assertEquals(LearningModuleId.MIDDLE_POLYGONS_ANGLES, AppNavigator.learningModuleIdFor(SectionId.LEVEL_43))
        assertEquals(LearningModuleId.MIDDLE_CIRCLE_ANGLES, AppNavigator.learningModuleIdFor(SectionId.LEVEL_44))
        assertEquals(LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE, AppNavigator.learningModuleIdFor(SectionId.LEVEL_45))
        assertEquals(LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES, AppNavigator.learningModuleIdFor(SectionId.LEVEL_46))
        assertEquals(LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_47))
        assertEquals(LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_48))
        assertEquals(LearningModuleId.MIDDLE_LINEAR_SYSTEMS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_49))
        assertEquals(LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_50))
        assertEquals(LearningModuleId.MIDDLE_IRRATIONAL_REALS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_51))
        assertEquals(LearningModuleId.MIDDLE_GEOMETRIC_PROOF, AppNavigator.learningModuleIdFor(SectionId.LEVEL_52))
        assertEquals(LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_53))
        assertEquals(LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_54))
        assertEquals(LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES, AppNavigator.learningModuleIdFor(SectionId.LEVEL_55))
        assertEquals(LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING, AppNavigator.learningModuleIdFor(SectionId.LEVEL_56))
        assertEquals(LearningModuleId.MIDDLE_TRANSFORMATIONS, AppNavigator.learningModuleIdFor(SectionId.LEVEL_57))
        assertEquals(LearningModuleId.MIDDLE_COUNTING_PROB_EXT, AppNavigator.learningModuleIdFor(SectionId.LEVEL_58))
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
        assertTrue(SectionCatalog.filterSections("قدر\u200Cمطلق").any { it.id == SectionId.LEVEL_4 })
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
        assertEquals(59, vm.uiState.value.sections.size)
        assertEquals("۵۹", SearchNormalizer.toPersianDigits(vm.uiState.value.sections.size))
    }

    @Test
    fun responsiveGridColumnsFollowWidthBreakpoints() {
        assertEquals(2, adaptiveGridColumns(320.dp))
        assertEquals(2, adaptiveGridColumns(411.dp))
        assertEquals(3, adaptiveGridColumns(600.dp))
        assertEquals(4, adaptiveGridColumns(900.dp))
    }
}
