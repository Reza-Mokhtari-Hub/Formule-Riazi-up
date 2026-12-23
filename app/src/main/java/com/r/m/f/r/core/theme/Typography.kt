package com.r.m.f.r.core.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.r.m.f.r.R

// Locally bundled OFL 1.1 static Google Fonts (Vazirmatn for Persian UI, JetBrains Mono for math/formulas)
val PersianFontFamily = FontFamily(
    Font(R.font.vazirmatn, FontWeight.Normal),
    Font(R.font.vazirmatn_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_semibold, FontWeight.SemiBold),
    Font(R.font.vazirmatn_bold, FontWeight.Bold)
)

val MathFontFamily = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono_medium, FontWeight.Medium),
    Font(R.font.jetbrains_mono_semibold, FontWeight.SemiBold),
    Font(R.font.jetbrains_mono_bold, FontWeight.Bold)
)

val FormulaTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 21.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    titleSmall = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 19.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 22.sp
    ),
    bodySmall = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = PersianFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp
    )
)

enum class AgeBand {
    EARLY_PRIMARY,   // Grades 1–3: larger readable sizes for early readers
    UPPER_PRIMARY,   // Grades 4–6: balanced comfortable density
    LOWER_SECONDARY  // Grades 7–9: crisp standard density
}

object AgeBandTypography {
    fun typographyFor(band: AgeBand): Typography = when (band) {
        AgeBand.EARLY_PRIMARY -> FormulaTypography.copy(
            headlineMedium = FormulaTypography.headlineMedium.copy(fontSize = 27.sp, lineHeight = 36.sp),
            titleLarge = FormulaTypography.titleLarge.copy(fontSize = 22.sp, lineHeight = 30.sp),
            titleMedium = FormulaTypography.titleMedium.copy(fontSize = 17.sp, lineHeight = 25.sp),
            bodyLarge = FormulaTypography.bodyLarge.copy(fontSize = 18.sp, lineHeight = 29.sp),
            bodyMedium = FormulaTypography.bodyMedium.copy(fontSize = 16.sp, lineHeight = 26.sp),
            labelLarge = FormulaTypography.labelLarge.copy(fontSize = 16.sp, lineHeight = 22.sp)
        )
        AgeBand.UPPER_PRIMARY -> FormulaTypography.copy(
            bodyLarge = FormulaTypography.bodyLarge.copy(fontSize = 16.sp, lineHeight = 26.sp),
            bodyMedium = FormulaTypography.bodyMedium.copy(fontSize = 15.sp, lineHeight = 24.sp),
            labelLarge = FormulaTypography.labelLarge.copy(fontSize = 15.sp, lineHeight = 21.sp)
        )
        AgeBand.LOWER_SECONDARY -> FormulaTypography
    }
}

