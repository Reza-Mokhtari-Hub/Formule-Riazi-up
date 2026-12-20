package com.r.m.f.r.feature.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Balance
import androidx.compose.material.icons.rounded.CallSplit
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.DonutLarge
import androidx.compose.material.icons.rounded.Exposure
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.JoinInner
import androidx.compose.material.icons.rounded.LinearScale
import androidx.compose.material.icons.rounded.Pentagon
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material.icons.rounded.PieChart
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.Superscript
import androidx.compose.material.icons.rounded.ViewWeek
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
    LEVEL_20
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
     * Exact 16 original sections preserved in order with verified titles and keywords
     * matching each legacy Activity's actual educational scope.
     */
    val allSections: List<MathSection> = listOf(
        MathSection(
            id = SectionId.LEVEL_1,
            title = "فرمول انواع شکل",
            keywords = listOf("دایره", "مثلث", "متوازی الاضلاع", "مستطیل", "لوزی", "کره", "محیط", "مساحت", "حجم", "هندسه", "شکل"),
            icon = Icons.Rounded.Category,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFD9E6),
                lightContent = Color(0xFFC2185B),
                darkContainer = Color(0xFF561831),
                darkContent = Color(0xFFFF9EC0)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_2,
            title = "قانون بخش پذیری",
            keywords = listOf("بخش پذیری", "تقسیم", "باقیمانده", "2", "3", "4", "5", "6", "9", "10", "15", "قانون"),
            icon = Icons.Rounded.Percent,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFD6F5F1),
                lightContent = Color(0xFF00695C),
                darkContainer = Color(0xFF13443E),
                darkContent = Color(0xFF7CE8D8)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_3,
            title = "واحد های اندازه گیری",
            keywords = listOf("طول", "زمان", "جرم", "سطح", "زاویه", "حجم", "متر", "لیتر", "کیلوگرم", "ثانیه", "درجه", "اندازه گیری"),
            icon = Icons.Rounded.Straighten,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFF0C2),
                lightContent = Color(0xFF8C5A00),
                darkContainer = Color(0xFF4B3700),
                darkContent = Color(0xFFFFDC73)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_4,
            title = "قدرمطلق",
            keywords = listOf("قدر مطلق", "فاصله", "علامت", "مثبت", "منفی", "abs"),
            icon = Icons.Rounded.Exposure,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFDFDB),
                lightContent = Color(0xFFC62828),
                darkContainer = Color(0xFF541D1D),
                darkContent = Color(0xFFFFA199)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_5,
            title = "اعداد مرکب",
            keywords = listOf("عدد مرکب", "بازه", "فهرست اعداد مرکب"),
            icon = Icons.Rounded.GridView,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFDDF5E1),
                lightContent = Color(0xFF2E7D32),
                darkContainer = Color(0xFF184220),
                darkContent = Color(0xFF8BE596)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_6,
            title = "اعداد اول",
            keywords = listOf("عدد اول", "بازه", "فهرست اعداد اول"),
            icon = Icons.Rounded.Diamond,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFD4F3FA),
                lightContent = Color(0xFF00778F),
                darkContainer = Color(0xFF12414C),
                darkContent = Color(0xFF7BE2F5)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_7,
            title = "شمارنده",
            keywords = listOf("شمارنده ها", "مقسوم علیه", "بخش پذیر"),
            icon = Icons.Rounded.AccountTree,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFE0F4DC),
                lightContent = Color(0xFF33691E),
                darkContainer = Color(0xFF1F3E18),
                darkContent = Color(0xFFA2DF8B)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_8,
            title = "ب.م.م و ک.م.م",
            keywords = listOf("ب م م", "ک م م", "بزرگترین مقسوم علیه مشترک", "کوچکترین مضرب مشترک", "gcd", "lcm"),
            icon = Icons.Rounded.JoinInner,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFE5E1FF),
                lightContent = Color(0xFF4527A0),
                darkContainer = Color(0xFF2B1F5B),
                darkContent = Color(0xFFC2B2FF)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_9,
            title = "گسترده نویس",
            keywords = listOf("گسترده نویسی", "ارزش مکانی", "یکان", "دهگان", "صدگان", "باز کردن عدد"),
            icon = Icons.Rounded.ViewWeek,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFDCF7E8),
                lightContent = Color(0xFF1B7A4B),
                darkContainer = Color(0xFF14422B),
                darkContent = Color(0xFF7AE5AD)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_10,
            title = "اول یا مرکب",
            keywords = listOf("تشخیص عدد اول", "بررسی اول بودن", "مرکب"),
            icon = Icons.Rounded.Rule,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFE6CE),
                lightContent = Color(0xFFBF4E00),
                darkContainer = Color(0xFF4F280D),
                darkContent = Color(0xFFFFB780)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_11,
            title = "مشخصات اشکال",
            keywords = listOf("چندضلعی", "زاویه داخلی", "زاویه خارجی", "تعداد ضلع", "منتظم", "مجموع زوایا"),
            icon = Icons.Rounded.Pentagon,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFF3DEF7),
                lightContent = Color(0xFF8E24AA),
                darkContainer = Color(0xFF461B52),
                darkContent = Color(0xFFE69BF5)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_12,
            title = "تجزیه اعداد",
            keywords = listOf("تجزیه به عوامل اول", "عوامل اول", "ضرب اعداد اول"),
            icon = Icons.Rounded.CallSplit,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFD8EEFF),
                lightContent = Color(0xFF026AA7),
                darkContainer = Color(0xFF133854),
                darkContent = Color(0xFF88CCFF)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_13,
            title = "بزرگ و کوچک",
            keywords = listOf("مقایسه اعداد", "بزرگتر", "کوچکتر", "مساوی"),
            icon = Icons.Rounded.CompareArrows,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFECF7D4),
                lightContent = Color(0xFF4D7B0F),
                darkContainer = Color(0xFF2B4112),
                darkContent = Color(0xFFC2E87A)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_14,
            title = "اول یا مرکب (بازی)",
            keywords = listOf("بازی", "آزمون", "امتیاز", "زمان", "تمرین اعداد اول"),
            icon = Icons.Rounded.SportsEsports,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFD6EB),
                lightContent = Color(0xFFD81B60),
                darkContainer = Color(0xFF5D1336),
                darkContent = Color(0xFFFF8BC2)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_15,
            title = "نماد علمی",
            keywords = listOf("توان ده", "ارقام معنادار", "ضریب", "scientific"),
            icon = Icons.Rounded.Superscript,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFEDE0FF),
                lightContent = Color(0xFF6A1B9A),
                darkContainer = Color(0xFF361957),
                darkContent = Color(0xFFD5A8FF)
            )
        ),
        MathSection(
            id = SectionId.LEVEL_16,
            title = "محاسبه گر جبری",
            keywords = listOf("جبر", "معادله", "متغیر", "عبارت جبری", "پرانتز", "محاسبه"),
            icon = Icons.Rounded.Functions,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFD6F3F5),
                lightContent = Color(0xFF006D77),
                darkContainer = Color(0xFF134045),
                darkContent = Color(0xFF7CE0E8)
            )
        ),
        // Four new Phase 4 educational learning modules
        MathSection(
            id = SectionId.LEVEL_17,
            title = "کسرها",
            keywords = LearningContentRepository.getModule(LearningModuleId.FRACTIONS).keywords,
            icon = Icons.Rounded.PieChart,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFD6E7),
                lightContent = Color(0xFFC2185B),
                darkContainer = Color(0xFF5A1835),
                darkContent = Color(0xFFFF98C1)
            ),
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_18,
            title = "اعداد اعشاری و تقریب",
            keywords = LearningContentRepository.getModule(LearningModuleId.DECIMALS).keywords,
            icon = Icons.Rounded.LinearScale,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFCFF3F8),
                lightContent = Color(0xFF00798C),
                darkContainer = Color(0xFF13424B),
                darkContent = Color(0xFF7CE2F0)
            ),
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_19,
            title = "نسبت و تناسب",
            keywords = LearningContentRepository.getModule(LearningModuleId.RATIO).keywords,
            icon = Icons.Rounded.Balance,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFFFEEC2),
                lightContent = Color(0xFF8C5A00),
                darkContainer = Color(0xFF4D3700),
                darkContent = Color(0xFFFFDA75)
            ),
            isNewSection = true
        ),
        MathSection(
            id = SectionId.LEVEL_20,
            title = "درصد",
            keywords = LearningContentRepository.getModule(LearningModuleId.PERCENTAGE).keywords,
            icon = Icons.Rounded.DonutLarge,
            swatch = TonalSwatch(
                lightContainer = Color(0xFFF3DCF8),
                lightContent = Color(0xFF7B1FA2),
                darkContainer = Color(0xFF431A55),
                darkContent = Color(0xFFE3A2FA)
            ),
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
