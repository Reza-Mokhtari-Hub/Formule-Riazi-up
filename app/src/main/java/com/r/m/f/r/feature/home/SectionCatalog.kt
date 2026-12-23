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
    LEVEL_28,
    LEVEL_29,
    LEVEL_30,
    LEVEL_31,
    LEVEL_32,
    LEVEL_33,
    LEVEL_34,
    LEVEL_35,
    LEVEL_36,
    LEVEL_37,
    LEVEL_38,
    LEVEL_39,
    LEVEL_40,
    LEVEL_41,
    LEVEL_42,
    LEVEL_43,
    LEVEL_44,
    LEVEL_45,
    LEVEL_46,
    LEVEL_47,
    LEVEL_48,
    LEVEL_49,
    LEVEL_50,
    LEVEL_51,
    LEVEL_52,
    LEVEL_53,
    LEVEL_54,
    LEVEL_55,
    LEVEL_56,
    LEVEL_57,
    LEVEL_58,
    LEVEL_59;

    companion object {
        fun fromWireName(name: String?): SectionId? =
            entries.firstOrNull { it.name == name }
    }
}

enum class SectionCategory(val labelFa: String) {
    NUMBERS_OPERATIONS("عدد و عملیات"),
    ALGEBRA_PATTERNS("جبر و الگو"),
    GEOMETRY_MEASUREMENT("هندسه و اندازه‌گیری"),
    STATISTICS_PROBABILITY("آمار و احتمال"),
    TOOLS("ابزارها"),
    GAMES("بازی‌ها")
}

enum class SectionKind(val labelFa: String) {
    LEARNING("درس و تمرین"),
    REFERENCE("مرجع"),
    TOOL("ابزار"),
    GAME("بازی")
}

sealed class GradeFilter(val key: String, val labelFa: String) {
    data object All : GradeFilter("all", "همه")
    data object MyGrade : GradeFilter("my_grade", "پایهٔ من")
    data object Band1To3 : GradeFilter("band_1_3", "۱ تا ۳")
    data object Band4To6 : GradeFilter("band_4_6", "۴ تا ۶")
    data object Band7To9 : GradeFilter("band_7_9", "۷ تا ۹")
    data class SingleGrade(val grade: Int) : GradeFilter("grade_$grade", "پایه $grade")

    fun matches(sectionGrades: Set<Int>, studentGrade: Int): Boolean = when (this) {
        All -> true
        MyGrade -> studentGrade in sectionGrades
        Band1To3 -> sectionGrades.any { it in 1..3 }
        Band4To6 -> sectionGrades.any { it in 4..6 }
        Band7To9 -> sectionGrades.any { it in 7..9 }
        is SingleGrade -> grade in sectionGrades
    }

    companion object {
        // Use lazy initialization to avoid JVM/ART circular static init NPE where
        // GradeFilter.<clinit> runs before nested data object INSTANCE fields are set.
        val quickFilters: List<GradeFilter> by lazy {
            listOf(All, MyGrade, Band1To3, Band4To6, Band7To9)
        }
        val individualGrades: List<SingleGrade> by lazy {
            (1..9).map { SingleGrade(it) }
        }
    }
}

data class LessonSearchHit(
    val sectionId: SectionId,
    val sectionTitle: String,
    val moduleId: LearningModuleId,
    val lessonId: String,
    val lessonTitle: String
)

data class MathSection(
    val id: SectionId,
    val title: String,
    val keywords: List<String>,
    val icon: ImageVector,
    val swatch: TonalSwatch,
    val grades: Set<Int>,
    val category: SectionCategory,
    val kind: SectionKind,
    val sinceVersion: String,
    val curriculumBadge: String? = null
) {
    val gradeRangeLabelFa: String
        get() {
            if (grades.isEmpty()) return ""
            val min = grades.min()
            val max = grades.max()
            return if (min == max) "پایه $min" else "پایه $min تا $max"
        }

    fun isNewInVersion(currentVersion: String = SectionCatalog.CURRENT_RELEASE_VERSION): Boolean =
        sinceVersion == currentVersion
}

object SectionCatalog {
    const val CURRENT_RELEASE_VERSION = "5.0"

    /**
     * All sections organized by Iranian school grades (1..9), category, kind, and sinceVersion.
     * Styled using 5 cohesive Premium Pink Material 3 tonal families (Rose, Plum, Coral, Amber, Teal).
     */
    val allSections: List<MathSection> = listOf(
        MathSection(
            id = SectionId.LEVEL_1,
            title = "فرمول انواع شکل",
            keywords = listOf("دایره", "مثلث", "متوازی الاضلاع", "مستطیل", "لوزی", "کره", "محیط", "مساحت", "حجم", "هندسه", "شکل"),
            icon = Icons.Rounded.Category,
            swatch = CategorySwatches.Rose,
            grades = (4..9).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.REFERENCE,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_2,
            title = "قانون بخش‌پذیری",
            keywords = listOf("بخش پذیری", "تقسیم", "باقیمانده", "2", "3", "4", "5", "6", "9", "10", "15", "قانون"),
            icon = Icons.Rounded.Percent,
            swatch = CategorySwatches.Plum,
            grades = (4..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.REFERENCE,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_3,
            title = "واحدهای اندازه‌گیری",
            keywords = listOf("طول", "زمان", "جرم", "سطح", "زاویه", "حجم", "متر", "لیتر", "کیلوگرم", "ثانیه", "درجه", "اندازه گیری"),
            icon = Icons.Rounded.Straighten,
            swatch = CategorySwatches.Amber,
            grades = (3..8).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_4,
            title = "قدرمطلق",
            keywords = listOf("قدر مطلق", "فاصله", "علامت", "مثبت", "منفی", "abs"),
            icon = Icons.Rounded.Exposure,
            swatch = CategorySwatches.Coral,
            grades = (7..9).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_5,
            title = "اعداد مرکب",
            keywords = listOf("عدد مرکب", "بازه", "فهرست اعداد مرکب"),
            icon = Icons.Rounded.GridView,
            swatch = CategorySwatches.Teal,
            grades = (6..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.REFERENCE,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_6,
            title = "اعداد اول",
            keywords = listOf("عدد اول", "بازه", "فهرست اعداد اول"),
            icon = Icons.Rounded.Diamond,
            swatch = CategorySwatches.Rose,
            grades = (6..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.REFERENCE,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_7,
            title = "شمارنده",
            keywords = listOf("شمارنده ها", "مقسوم علیه", "بخش پذیر"),
            icon = Icons.Rounded.AccountTree,
            swatch = CategorySwatches.Plum,
            grades = (5..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_8,
            title = "ب.م.م و ک.م.م",
            keywords = listOf("ب م م", "ک م م", "بزرگترین مقسوم علیه مشترک", "کوچکترین مضرب مشترک", "gcd", "lcm"),
            icon = Icons.Rounded.JoinInner,
            swatch = CategorySwatches.Teal,
            grades = (6..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_9,
            title = "گسترده‌نویسی",
            keywords = listOf("گسترده نویسی", "ارزش مکانی", "یکان", "دهگان", "صدگان", "باز کردن عدد"),
            icon = Icons.Rounded.ViewWeek,
            swatch = CategorySwatches.Amber,
            grades = (2..5).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_10,
            title = "اول یا مرکب",
            keywords = listOf("تشخیص عدد اول", "بررسی اول بودن", "مرکب"),
            icon = Icons.AutoMirrored.Rounded.Rule,
            swatch = CategorySwatches.Coral,
            grades = (6..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_11,
            title = "مشخصات اشکال",
            keywords = listOf("چندضلعی", "زاویه داخلی", "زاویه خارجی", "تعداد ضلع", "منتظم", "مجموع زوایا"),
            icon = Icons.Rounded.Pentagon,
            swatch = CategorySwatches.Plum,
            grades = (4..8).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.REFERENCE,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_12,
            title = "تجزیه اعداد",
            keywords = listOf("تجزیه به عوامل اول", "عوامل اول", "ضرب اعداد اول"),
            icon = Icons.AutoMirrored.Rounded.CallSplit,
            swatch = CategorySwatches.Teal,
            grades = (6..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_13,
            title = "بزرگ و کوچک",
            keywords = listOf("مقایسه اعداد", "بزرگتر", "کوچکتر", "مساوی"),
            icon = Icons.AutoMirrored.Rounded.CompareArrows,
            swatch = CategorySwatches.Amber,
            grades = (3..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_14,
            title = "اول یا مرکب (بازی)",
            keywords = listOf("بازی", "آزمون", "امتیاز", "زمان", "تمرین اعداد اول"),
            icon = Icons.Rounded.SportsEsports,
            swatch = CategorySwatches.Rose,
            grades = (6..9).toSet(),
            category = SectionCategory.GAMES,
            kind = SectionKind.GAME,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_15,
            title = "نماد علمی",
            keywords = listOf("توان ده", "ارقام معنادار", "ضریب", "scientific"),
            icon = Icons.Rounded.Superscript,
            swatch = CategorySwatches.Plum,
            grades = (8..9).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_16,
            title = "محاسبه‌گر جبری",
            keywords = listOf("جبر", "معادله", "متغیر", "عبارت جبری", "پرانتز", "محاسبه"),
            icon = Icons.Rounded.Functions,
            swatch = CategorySwatches.Coral,
            grades = (7..9).toSet(),
            category = SectionCategory.TOOLS,
            kind = SectionKind.TOOL,
            sinceVersion = "1.0"
        ),
        MathSection(
            id = SectionId.LEVEL_17,
            title = "کسرها",
            keywords = LearningContentRepository.getModule(LearningModuleId.FRACTIONS).keywords,
            icon = Icons.Rounded.PieChart,
            swatch = CategorySwatches.Rose,
            grades = (3..6).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_18,
            title = "اعداد اعشاری و تقریب",
            keywords = LearningContentRepository.getModule(LearningModuleId.DECIMALS).keywords,
            icon = Icons.Rounded.LinearScale,
            swatch = CategorySwatches.Teal,
            grades = (4..6).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_19,
            title = "نسبت و تناسب",
            keywords = LearningContentRepository.getModule(LearningModuleId.RATIO).keywords,
            icon = Icons.Rounded.Balance,
            swatch = CategorySwatches.Amber,
            grades = (5..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_20,
            title = "درصد",
            keywords = LearningContentRepository.getModule(LearningModuleId.PERCENTAGE).keywords,
            icon = Icons.Rounded.DonutLarge,
            swatch = CategorySwatches.Plum,
            grades = (5..7).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_21,
            title = "توان و ریشه",
            keywords = LearningContentRepository.getModule(LearningModuleId.POWERS_ROOTS).keywords,
            icon = Icons.Rounded.Calculate,
            swatch = CategorySwatches.Coral,
            grades = (7..9).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_22,
            title = "اعداد صحیح و گویا",
            keywords = LearningContentRepository.getModule(LearningModuleId.INTEGERS_RATIONALS).keywords,
            icon = Icons.Rounded.Numbers,
            swatch = CategorySwatches.Teal,
            grades = (7..8).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_23,
            title = "عبارت‌های جبری و معادله",
            keywords = LearningContentRepository.getModule(LearningModuleId.ALGEBRA_EQUATIONS).keywords,
            icon = Icons.Rounded.VpnKey,
            swatch = CategorySwatches.Rose,
            grades = (7..9).toSet(),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_24,
            title = "الگوها و دنباله‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.PATTERNS_SEQUENCES).keywords,
            icon = Icons.Rounded.Timeline,
            swatch = CategorySwatches.Amber,
            grades = (6..9).toSet(),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_25,
            title = "خط‌ها، زاویه‌ها و مثلث‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.LINES_ANGLES_TRIANGLES).keywords,
            icon = Icons.Rounded.Architecture,
            swatch = CategorySwatches.Plum,
            grades = (5..8).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_26,
            title = "صفحه مختصات و نمودارها",
            keywords = LearningContentRepository.getModule(LearningModuleId.COORDINATE_GRAPHS).keywords,
            icon = Icons.Rounded.ScatterPlot,
            swatch = CategorySwatches.Teal,
            grades = (6..9).toSet(),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_27,
            title = "آمار و احتمال",
            keywords = LearningContentRepository.getModule(LearningModuleId.STATISTICS_PROBABILITY).keywords,
            icon = Icons.Rounded.BarChart,
            swatch = CategorySwatches.Coral,
            grades = (6..9).toSet(),
            category = SectionCategory.STATISTICS_PROBABILITY,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_28,
            title = "مجموعه‌ها و دسته‌بندی اعداد",
            keywords = LearningContentRepository.getModule(LearningModuleId.SETS_NUMBER_SYSTEMS).keywords,
            icon = Icons.Rounded.Workspaces,
            swatch = CategorySwatches.Rose,
            grades = (8..9).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = "4.0"
        ),
        MathSection(
            id = SectionId.LEVEL_29,
            title = "شمارش و اعداد تا ۱۰۰",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_COUNTING_100).keywords,
            icon = Icons.Rounded.Numbers,
            swatch = CategorySwatches.Rose,
            grades = (1..2).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_30,
            title = "جمع و تفریق",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_ADD_SUB).keywords,
            icon = Icons.Rounded.Calculate,
            swatch = CategorySwatches.Amber,
            grades = (1..3).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_31,
            title = "ضرب، تقسیم و جدول ضرب",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_MULT_DIV).keywords,
            icon = Icons.Rounded.GridView,
            swatch = CategorySwatches.Teal,
            grades = (2..5).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_32,
            title = "ساعت، زمان و تقویم",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR).keywords,
            icon = Icons.Rounded.Timeline,
            swatch = CategorySwatches.Plum,
            grades = (1..4).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_33,
            title = "پول و خرید",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_MONEY_SHOPPING).keywords,
            icon = Icons.Rounded.Calculate,
            swatch = CategorySwatches.Amber,
            grades = (2..5).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_34,
            title = "شکل‌های هندسی و تقارن",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_SHAPES_SYMMETRY).keywords,
            icon = Icons.Rounded.Category,
            swatch = CategorySwatches.Rose,
            grades = (1..5).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_35,
            title = "اندازه‌گیری و تبدیل واحدها",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_MEASUREMENT_UNITS).keywords,
            icon = Icons.Rounded.Straighten,
            swatch = CategorySwatches.Teal,
            grades = (1..6).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_36,
            title = "محیط، مساحت و حجم ساده",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME).keywords,
            icon = Icons.Rounded.Pentagon,
            swatch = CategorySwatches.Coral,
            grades = (3..6).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_37,
            title = "تقریب و گرد کردن",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_ROUNDING_ESTIMATION).keywords,
            icon = Icons.Rounded.LinearScale,
            swatch = CategorySwatches.Plum,
            grades = (3..6).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_38,
            title = "نمودارهای دبستانی و داده",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_CHARTS_DATA).keywords,
            icon = Icons.Rounded.BarChart,
            swatch = CategorySwatches.Amber,
            grades = (2..6).toSet(),
            category = SectionCategory.STATISTICS_PROBABILITY,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_39,
            title = "الگوهای تصویری و عددی دبستان",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_PATTERNS).keywords,
            icon = Icons.Rounded.ViewWeek,
            swatch = CategorySwatches.Rose,
            grades = (1..6).toSet(),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_40,
            title = "حل مسئله و راهبردها",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_PROBLEM_SOLVING).keywords,
            icon = Icons.Rounded.AccountTree,
            swatch = CategorySwatches.Teal,
            grades = (2..6).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_41,
            title = "بردارها و جابه‌جایی (تکمیلی)",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_VECTORS).keywords,
            icon = Icons.AutoMirrored.Rounded.CompareArrows,
            swatch = CategorySwatches.Coral,
            grades = (7..8).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION,
            curriculumBadge = "تکمیلی و چالش"
        ),
        MathSection(
            id = SectionId.LEVEL_42,
            title = "هم‌نهشتی و تشابه مثلث‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY).keywords,
            icon = Icons.Rounded.Architecture,
            swatch = CategorySwatches.Plum,
            grades = (8..9).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_43,
            title = "چندضلعی‌ها و زوایا",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_POLYGONS_ANGLES).keywords,
            icon = Icons.Rounded.Pentagon,
            swatch = CategorySwatches.Amber,
            grades = (7..8).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_44,
            title = "دایره و زاویه‌های دایره",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_CIRCLE_ANGLES).keywords,
            icon = Icons.Rounded.DonutLarge,
            swatch = CategorySwatches.Rose,
            grades = (8..9).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_45,
            title = "حجم و مساحت سطح شکل‌های فضایی",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE).keywords,
            icon = Icons.Rounded.Diamond,
            swatch = CategorySwatches.Teal,
            grades = (7..9).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_46,
            title = "اتحادهای جبری و تجزیه",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES).keywords,
            icon = Icons.Rounded.Functions,
            swatch = CategorySwatches.Coral,
            grades = (8..9).toSet(),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_47,
            title = "کسرهای جبری ساده",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS).keywords,
            icon = Icons.Rounded.Percent,
            swatch = CategorySwatches.Plum,
            grades = setOf(9),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_48,
            title = "نامعادله و بازه‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS).keywords,
            icon = Icons.Rounded.Balance,
            swatch = CategorySwatches.Amber,
            grades = setOf(9),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_49,
            title = "دستگاه معادلات خطی",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_LINEAR_SYSTEMS).keywords,
            icon = Icons.Rounded.JoinInner,
            swatch = CategorySwatches.Rose,
            grades = setOf(9),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_50,
            title = "ریشه‌گیری، توان‌های گویا و مقایسه",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS).keywords,
            icon = Icons.Rounded.Superscript,
            swatch = CategorySwatches.Teal,
            grades = (8..9).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_51,
            title = "اعداد گنگ و اعداد حقیقی",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_IRRATIONAL_REALS).keywords,
            icon = Icons.Rounded.Workspaces,
            swatch = CategorySwatches.Coral,
            grades = (8..9).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_52,
            title = "استدلال هندسی و اثبات",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_GEOMETRIC_PROOF).keywords,
            icon = Icons.AutoMirrored.Rounded.Rule,
            swatch = CategorySwatches.Plum,
            grades = setOf(9),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_53,
            title = "توابع مقدماتی و گراف",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS).keywords,
            icon = Icons.Rounded.ScatterPlot,
            swatch = CategorySwatches.Amber,
            grades = setOf(9),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_54,
            title = "کسر برای شروع‌کننده‌ها",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS).keywords,
            icon = Icons.Rounded.PieChart,
            swatch = CategorySwatches.Rose,
            grades = (2..4).toSet(),
            category = SectionCategory.NUMBERS_OPERATIONS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_55,
            title = "حجم با مکعب‌های واحد",
            keywords = LearningContentRepository.getModule(LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES).keywords,
            icon = Icons.Rounded.GridView,
            swatch = CategorySwatches.Teal,
            grades = (5..6).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_56,
            title = "حل مسئله و استدلال",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING).keywords,
            icon = Icons.AutoMirrored.Rounded.CallSplit,
            swatch = CategorySwatches.Plum,
            grades = (7..9).toSet(),
            category = SectionCategory.ALGEBRA_PATTERNS,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION
        ),
        MathSection(
            id = SectionId.LEVEL_57,
            title = "تبدیل‌های هندسی",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_TRANSFORMATIONS).keywords,
            icon = Icons.AutoMirrored.Rounded.CompareArrows,
            swatch = CategorySwatches.Coral,
            grades = (8..9).toSet(),
            category = SectionCategory.GEOMETRY_MEASUREMENT,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION,
            curriculumBadge = "تکمیلی"
        ),
        MathSection(
            id = SectionId.LEVEL_58,
            title = "شمارش و احتمال پیشرفته",
            keywords = LearningContentRepository.getModule(LearningModuleId.MIDDLE_COUNTING_PROB_EXT).keywords,
            icon = Icons.Rounded.AccountTree,
            swatch = CategorySwatches.Amber,
            grades = setOf(9),
            category = SectionCategory.STATISTICS_PROBABILITY,
            kind = SectionKind.LEARNING,
            sinceVersion = CURRENT_RELEASE_VERSION,
            curriculumBadge = "تکمیلی"
        ),
        MathSection(
            id = SectionId.LEVEL_59,
            title = "دفترچه فرمول‌های من",
            keywords = listOf("فرمول", "دفترچه", "قانون", "مرور", "ستاره", "علاقه مندی", "خلاصه"),
            icon = Icons.Rounded.Functions,
            swatch = CategorySwatches.Rose,
            grades = (1..9).toSet(),
            category = SectionCategory.TOOLS,
            kind = SectionKind.REFERENCE,
            sinceVersion = CURRENT_RELEASE_VERSION
        )
    )

    private val moduleIdBySectionId: Map<SectionId, LearningModuleId> = mapOf(
        SectionId.LEVEL_17 to LearningModuleId.FRACTIONS,
        SectionId.LEVEL_18 to LearningModuleId.DECIMALS,
        SectionId.LEVEL_19 to LearningModuleId.RATIO,
        SectionId.LEVEL_20 to LearningModuleId.PERCENTAGE,
        SectionId.LEVEL_21 to LearningModuleId.POWERS_ROOTS,
        SectionId.LEVEL_22 to LearningModuleId.INTEGERS_RATIONALS,
        SectionId.LEVEL_23 to LearningModuleId.ALGEBRA_EQUATIONS,
        SectionId.LEVEL_24 to LearningModuleId.PATTERNS_SEQUENCES,
        SectionId.LEVEL_25 to LearningModuleId.LINES_ANGLES_TRIANGLES,
        SectionId.LEVEL_26 to LearningModuleId.COORDINATE_GRAPHS,
        SectionId.LEVEL_27 to LearningModuleId.STATISTICS_PROBABILITY,
        SectionId.LEVEL_28 to LearningModuleId.SETS_NUMBER_SYSTEMS,
        SectionId.LEVEL_29 to LearningModuleId.PRIMARY_COUNTING_100,
        SectionId.LEVEL_30 to LearningModuleId.PRIMARY_ADD_SUB,
        SectionId.LEVEL_31 to LearningModuleId.PRIMARY_MULT_DIV,
        SectionId.LEVEL_32 to LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR,
        SectionId.LEVEL_33 to LearningModuleId.PRIMARY_MONEY_SHOPPING,
        SectionId.LEVEL_34 to LearningModuleId.PRIMARY_SHAPES_SYMMETRY,
        SectionId.LEVEL_35 to LearningModuleId.PRIMARY_MEASUREMENT_UNITS,
        SectionId.LEVEL_36 to LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME,
        SectionId.LEVEL_37 to LearningModuleId.PRIMARY_ROUNDING_ESTIMATION,
        SectionId.LEVEL_38 to LearningModuleId.PRIMARY_CHARTS_DATA,
        SectionId.LEVEL_39 to LearningModuleId.PRIMARY_PATTERNS,
        SectionId.LEVEL_40 to LearningModuleId.PRIMARY_PROBLEM_SOLVING,
        SectionId.LEVEL_41 to LearningModuleId.MIDDLE_VECTORS,
        SectionId.LEVEL_42 to LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY,
        SectionId.LEVEL_43 to LearningModuleId.MIDDLE_POLYGONS_ANGLES,
        SectionId.LEVEL_44 to LearningModuleId.MIDDLE_CIRCLE_ANGLES,
        SectionId.LEVEL_45 to LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE,
        SectionId.LEVEL_46 to LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES,
        SectionId.LEVEL_47 to LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS,
        SectionId.LEVEL_48 to LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS,
        SectionId.LEVEL_49 to LearningModuleId.MIDDLE_LINEAR_SYSTEMS,
        SectionId.LEVEL_50 to LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS,
        SectionId.LEVEL_51 to LearningModuleId.MIDDLE_IRRATIONAL_REALS,
        SectionId.LEVEL_52 to LearningModuleId.MIDDLE_GEOMETRIC_PROOF,
        SectionId.LEVEL_53 to LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS,
        SectionId.LEVEL_54 to LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS,
        SectionId.LEVEL_55 to LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES,
        SectionId.LEVEL_56 to LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING,
        SectionId.LEVEL_57 to LearningModuleId.MIDDLE_TRANSFORMATIONS,
        SectionId.LEVEL_58 to LearningModuleId.MIDDLE_COUNTING_PROB_EXT
    )

    private val allLessonHitsIndex: List<LessonSearchHit> by lazy {
        allSections.flatMap { section ->
            val modId = moduleIdBySectionId[section.id] ?: return@flatMap emptyList()
            LearningContentRepository.getModule(modId).lessons.map { lesson ->
                LessonSearchHit(
                    sectionId = section.id,
                    sectionTitle = section.title,
                    moduleId = modId,
                    lessonId = lesson.id,
                    lessonTitle = lesson.title
                )
            }
        }
    }

    fun sectionById(id: SectionId): MathSection? = allSections.firstOrNull { it.id == id }

    fun learningModuleIdFor(id: SectionId): LearningModuleId? = moduleIdBySectionId[id]

    fun filterSections(
        query: String,
        gradeFilter: GradeFilter = GradeFilter.All,
        studentGrade: Int = 4,
        categoryFilter: SectionCategory? = null
    ): List<MathSection> {
        return allSections.filter { section ->
            if (!gradeFilter.matches(section.grades, studentGrade)) return@filter false
            if (categoryFilter != null && section.category != categoryFilter) return@filter false
            if (query.isBlank()) return@filter true

            val lessonTitles = moduleIdBySectionId[section.id]?.let { modId ->
                LearningContentRepository.getModule(modId).lessons.map { it.title }
            }.orEmpty()
            SearchNormalizer.matches(query, listOf(section.title) + section.keywords + lessonTitles)
        }
    }

    fun searchLessons(query: String, limit: Int = 6): List<LessonSearchHit> {
        if (query.isBlank()) return emptyList()
        return allLessonHitsIndex.filter { hit ->
            SearchNormalizer.matches(query, listOf(hit.lessonTitle))
        }.take(limit)
    }

    /**
     * Simple deterministic Today's Suggestion rule:
     * Prioritizes an unstarted or lowest-progress Learning section inside the student's grade.
     */
    fun suggestTodaySection(
        studentGrade: Int,
        sectionProgress: Map<SectionId, Float>
    ): MathSection? {
        val inGrade = allSections.filter { studentGrade in it.grades }
        val pool = inGrade.ifEmpty { allSections }
        val learningFirst = pool.filter { it.kind == SectionKind.LEARNING }.ifEmpty { pool }
        return learningFirst.minByOrNull { sectionProgress[it.id] ?: 0f }
    }
}
