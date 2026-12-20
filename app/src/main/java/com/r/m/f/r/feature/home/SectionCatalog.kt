package com.r.m.f.r.feature.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CallSplit
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.Rule
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Architecture
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.DonutLarge
import androidx.compose.material.icons.rounded.Exposure
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.JoinInner
import androidx.compose.material.icons.rounded.LinearScale
import androidx.compose.material.icons.rounded.Numbers
import androidx.compose.material.icons.rounded.Pentagon
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material.icons.rounded.PieChart
import androidx.compose.material.icons.rounded.ScatterPlot
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.Superscript
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.ViewWeek
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material.icons.rounded.Workspaces
import androidx.compose.ui.graphics.vector.ImageVector
import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId

enum class SectionId {
    LEVEL_1,
    LEVEL_2,
    LEVEL_3,
    LEVEL_4,
    LEVEL_5,
    LEVEL_6,
    LEVEL_7,
    LEVEL_8,
    LEVEL_9,
    LEVEL_10,
    LEVEL_11,
    LEVEL_12,
    LEVEL_13,
    LEVEL_14,
    LEVEL_15,
    LEVEL_16,
    LEVEL_17,
    LEVEL_18,
    LEVEL_19,
    LEVEL_20,
    LEVEL_21,
    LEVEL_22,
    LEVEL_23,
    LEVEL_24,
    LEVEL_25,
    LEVEL_26,
    LEVEL_27,
    LEVEL_28
}

data class MathSection(
    val id: SectionId,
    val title: String,
    val keywords: List<String>,
    val icon: ImageVector,
    val swatch: TonalSwatch,
    val isNewSection: Boolean = false
)

object SectionCatalog {
    /**
     * Exact 16 original sections + 4 Phase 4 sections + 8 Phase 8 sections (28 total),
     * styled using 5 cohesive Premium Pink Material 3 tonal families (Rose, Plum, Coral, Amber, Teal).
     */
    val allSections: List<MathSection> = listOf(
        MathSection(
            id = SectionId.LEVEL_1,
            title = "فرمول انواع شکل",
            keywords = listOf("دایره", "مثلث", "متوازی الاضلاع", "مستطیل", "لوزی", "کره", "محیط", "مساحت", "حجم", "هندسه", "شکل"),
            icon = Icons.Rounded.Category,
            swatch = CategorySwatches.Rose
        ),
        MathSection(
            id = SectionId.LEVEL_2,
            title = "قانون بخش پذیری",
            keywords = listOf("بخش پذیری", "تقسیم", "باقیمانده", "2", "3", "4", "5", "6", "9", "10", "15", "قانون"),
            icon = Icons.Rounded.Percent,
            swatch = CategorySwatches.Plum
        ),
        MathSection(
            id = SectionId.LEVEL_3,
            title = "واحد های اندازه گیری",
            keywords = listOf("طول", "زمان", "جرم", "سطح", "زاویه", "حجم", "متر", "لیتر", "کیلوگرم", "ثانیه", "درجه", "اندازه گیری"),
            icon = Icons.Rounded.Straighten,
            swatch = CategorySwatches.Amber
        ),
        MathSection(
            id = SectionId.LEVEL_4,
            title = "قدرمطلق",
            keywords = listOf("قدر مطلق", "فاصله", "علامت", "مثبت", "منفی", "abs"),
            icon = Icons.Rounded.Exposure,
            swatch = CategorySwatches.Coral
        ),
        MathSection(
            id = SectionId.LEVEL_5,
            title = "اعداد مرکب",
            keywords = listOf("عدد مرکب", "بازه", "فهرست اعداد مرکب"),
            icon = Icons.Rounded.GridView,
            swatch = CategorySwatches.Teal
        ),
        MathSection(
            id = SectionId.LEVEL_6,
            title = "اعداد اول",
            keywords = listOf("عدد اول", "بازه", "فهرست اعداد اول"),
            icon = Icons.Rounded.Diamond,
            swatch = CategorySwatches.Rose
        ),
        MathSection(
            id = SectionId.LEVEL_7,
            title = "شمارنده",
            keywords = listOf("شمارنده ها", "مقسوم علیه", "بخش پذیر"),
            icon = Icons.Rounded.AccountTree,
            swatch = CategorySwatches.Plum
        ),
        MathSection(
            id = SectionId.LEVEL_8,
            title = "ب.م.م و ک.م.م",
            keywords = listOf("ب م م", "ک م م", "بزرگترین مقسوم علیه مشترک", "کوچکترین مضرب مشترک", "gcd", "lcm"),
            icon = Icons.Rounded.JoinInner,
            swatch = CategorySwatches.Teal
        ),
        MathSection(
            id = SectionId.LEVEL_9,
            title = "گسترده نویس",
            keywords = listOf("گسترده نویسی", "ارزش مکانی", "یکان", "دهگان", "صدگان", "باز کردن عدد"),
            icon = Icons.Rounded.ViewWeek,
            swatch = CategorySwatches.Amber
        ),
        MathSection(
            id = SectionId.LEVEL_10,
            title = "اول یا مرکب",
            keywords = listOf("تشخیص عدد اول", "بررسی اول بودن", "مرکب"),
            icon = Icons.AutoMirrored.Rounded.Rule,
            swatch = CategorySwatches.Coral
        ),
        MathSection(
            id = SectionId.LEVEL_11,
            title = "مشخصات اشکال",
            keywords = listOf("چندضلعی", "زاویه داخلی", "زاویه خارجی", "تعداد ضلع", "منتظم", "مجموع زوایا"),
            icon = Icons.Rounded.Pentagon,
            swatch = CategorySwatches.Plum
        ),
        MathSection(
            id = SectionId.LEVEL_12,
            title = "تجزیه اعداد",
            keywords = listOf("تجزیه به عوامل اول", "عوامل اول", "ضرب اعداد اول"),
            icon = Icons.AutoMirrored.Rounded.CallSplit,
            swatch = CategorySwatches.Teal
        ),
        MathSection(
            id = SectionId.LEVEL_13,
            title = "بزرگ و کوچک",
            keywords = listOf("مقایسه اعداد", "بزرگتر", "کوچکتر", "مساوی"),
            icon = Icons.AutoMirrored.Rounded.CompareArrows,
            swatch = CategorySwatches.Amber
        ),
        MathSection(
            id = SectionId.LEVEL_14,
            title = "اول یا مرکب (بازی)",
            keywords = listOf("بازی", "آزمون", "امتیاز", "زمان", "تمرین اعداد اول"),
            icon = Icons.Rounded.SportsEsports,
            swatch = CategorySwatches.Rose
        ),
        MathSection(
            id = SectionId.LEVEL_15,
            title = "نماد علمی",
            keywords = listOf("توان ده", "ارقام معنادار", "ضریب", "scientific"),
            icon = Icons.Rounded.Superscript,
            swatch = CategorySwatches.Plum
        ),
        MathSection(
            id = SectionId.LEVEL_16,
            title = "محاسبه گر جبری",
            keywords = listOf("جبر", "معادله", "متغیر", "عبارت جبری", "پرانتز", "محاسبه"),
            icon = Icons.Rounded.Functions,
            swatch = CategorySwatches.Coral
        ),
        // Four Phase 4 educational learning modules
        MathSection(
            id = SectionId.LEVEL_17,
            title = "کسرها",
            keywords = LearningContentRepository.getModule(LearningModuleId.FRACTIONS).keywords,
            icon = Icons.Rounded.PieChart,
            swatch = CategorySwatches.Rose,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_18,
            title = "اعداد اعشاری و تقریب",
            keywords = LearningContentRepository.getModule(LearningModuleId.DECIMALS).keywords,
            icon = Icons.Rounded.LinearScale,
            swatch = CategorySwatches.Teal,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_19,
            title = "نسبت و تناسب",
            keywords = LearningContentRepository.getModule(LearningModuleId.RATIO).keywords,
            icon = Icons.Rounded.Balance,
            swatch = CategorySwatches.Amber,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_20,
            title = "درصد",
            keywords = LearningContentRepository.getModule(LearningModuleId.PERCENTAGE).keywords,
            icon = Icons.Rounded.DonutLarge,
            swatch = CategorySwatches.Plum,
            isNewSection = true
        ),
        // Eight Phase 8 educational learning modules
        MathSection(
            id = SectionId.LEVEL_21,
            title = "توان و ریشه",
            keywords = LearningContentRepository.getModule(LearningModuleId.POWERS_ROOTS).keywords,
            icon = Icons.Rounded.Calculate,
            swatch = CategorySwatches.Coral,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_22,
            title = "اعداد صحیح و گویا",
            keywords = LearningContentRepository.getModule(LearningModuleId.INTEGERS_RATIONALS).keywords,
            icon = Icons.Rounded.Numbers,
            swatch = CategorySwatches.Teal,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_23,
            title = "عبارت‌های جبری و معادله",
            keywords = LearningContentRepository.getModule(LearningModuleId.ALGEBRA_EQUATIONS).keywords,
            icon = Icons.Rounded.VpnKey,
            swatch = CategorySwatches.Rose,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_24,
            title = "الگوها و دنباله‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.PATTERNS_SEQUENCES).keywords,
            icon = Icons.Rounded.Timeline,
            swatch = CategorySwatches.Amber,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_25,
            title = "خط‌ها، زاویه‌ها و مثلث‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.LINES_ANGLES_TRIANGLES).keywords,
            icon = Icons.Rounded.Architecture,
            swatch = CategorySwatches.Plum,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_26,
            title = "صفحه مختصات و نمودارها",
            keywords = LearningContentRepository.getModule(LearningModuleId.COORDINATE_GRAPHS).keywords,
            icon = Icons.Rounded.ScatterPlot,
            swatch = CategorySwatches.Teal,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_27,
            title = "آمار و احتمال",
            keywords = LearningContentRepository.getModule(LearningModuleId.STATISTICS_PROBABILITY).keywords,
            icon = Icons.Rounded.BarChart,
            swatch = CategorySwatches.Coral,
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_28,
            title = "مجموعه‌ها و دسته‌بندی اعداد",
            keywords = LearningContentRepository.getModule(LearningModuleId.SETS_NUMBER_SYSTEMS).keywords,
            icon = Icons.Rounded.Workspaces,
            swatch = CategorySwatches.Rose,
            isNewSection = true
        )
    )

    val originalSections: List<MathSection>
        get() = allSections.filterNot { it.isNewSection }

    val newSections: List<MathSection>
        get() = allSections.filter { it.isNewSection }

    fun filterSections(query: String): List<MathSection> {
        if (query.isBlank()) return allSections
        return allSections.filter { section ->
            SearchNormalizer.matches(query, listOf(section.title) + section.keywords)
        }
    }
}
