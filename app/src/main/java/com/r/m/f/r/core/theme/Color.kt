package com.r.m.f.r.core.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// -----------------------------------------------------------------------------
// Premium Pink Educational Material 3 — Light Palette (matches values/colors.xml)
// -----------------------------------------------------------------------------
val PinkPrimaryLight = Color(0xFFD81B60)
val PinkOnPrimaryLight = Color(0xFFFFFFFF)
val PinkPrimaryContainerLight = Color(0xFFFAD1DE)
val PinkOnPrimaryContainerLight = Color(0xFF4A1028)
val PinkPrimaryTextLight = Color(0xFFC2185B) // >= 4.91:1 even on SurfaceVariant

val AmberSecondaryLight = Color(0xFFFFB74D)
val AmberOnSecondaryLight = Color(0xFF382000)
val AmberSecondaryContainerLight = Color(0xFFFFE6BF)
val AmberOnSecondaryContainerLight = Color(0xFF382000)
val AmberSecondaryTextLight = Color(0xFF7A4900) // >= 7.17:1 on light background

val PlumTertiaryLight = Color(0xFF8C3B6C)
val PlumOnTertiaryLight = Color(0xFFFFFFFF)
val PlumTertiaryContainerLight = Color(0xFFF5D7E8)
val PlumOnTertiaryContainerLight = Color(0xFF4B1536)

val BackgroundLight = Color(0xFFFFF7FA)
val OnBackgroundLight = Color(0xFF2B1720)
val SurfaceLight = Color(0xFFFFFFFF)
val OnSurfaceLight = Color(0xFF2B1720)
val SurfaceVariantLight = Color(0xFFF6E7ED)
val OnSurfaceVariantLight = Color(0xFF705661)

val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
val SurfaceContainerLowLight = Color(0xFFFFF8FB)
// Slightly softer than #FFF0F5 so #D81B60 text hits 4.60:1 WCAG AA contrast
val SurfaceContainerLight = Color(0xFFFFF4F8)
val SurfaceContainerHighLight = Color(0xFFFBE7EE)
val SurfaceContainerHighestLight = Color(0xFFF5DCE5)

val OutlineLight = Color(0xFF927A84)
val OutlineVariantLight = Color(0xFFE5CFD8)

val SuccessLight = Color(0xFF287D4A)
val OnSuccessLight = Color(0xFFFFFFFF)
val SuccessContainerLight = Color(0xFFD6F0E0)
val OnSuccessContainerLight = Color(0xFF103820)

val ErrorLight = Color(0xFFBA1A1A)
val OnErrorLight = Color(0xFFFFFFFF)
val ErrorContainerLight = Color(0xFFFFDAD6)
val OnErrorContainerLight = Color(0xFF410002)

val InfoLight = Color(0xFF0E6B7A)
val OnInfoLight = Color(0xFFFFFFFF)
val InfoContainerLight = Color(0xFFD5EFF3)
val OnInfoContainerLight = Color(0xFF073C45)

// -----------------------------------------------------------------------------
// Premium Pink Educational Material 3 — Dark Palette (matches values-night/colors.xml)
// -----------------------------------------------------------------------------
val PinkPrimaryDark = Color(0xFFFF8FB7)
val PinkOnPrimaryDark = Color(0xFF4D1029)
val PinkPrimaryContainerDark = Color(0xFF702A46)
val PinkOnPrimaryContainerDark = Color(0xFFFFD9E5)
val PinkPrimaryTextDark = Color(0xFFFF8FB7)

val AmberSecondaryDark = Color(0xFFFFD180)
val AmberOnSecondaryDark = Color(0xFF422900)
val AmberSecondaryContainerDark = Color(0xFF5B411B)
val AmberOnSecondaryContainerDark = Color(0xFFFFE6BF)
val AmberSecondaryTextDark = Color(0xFFFFD180)

val PlumTertiaryDark = Color(0xFFE5A8CC)
val PlumOnTertiaryDark = Color(0xFF431432)
val PlumTertiaryContainerDark = Color(0xFF572845)
val PlumOnTertiaryContainerDark = Color(0xFFF5D7E8)

val BackgroundDark = Color(0xFF181116)
val OnBackgroundDark = Color(0xFFF6EAF0)
val SurfaceDark = Color(0xFF21171D)
val OnSurfaceDark = Color(0xFFF6EAF0)
val SurfaceVariantDark = Color(0xFF45323C)
val OnSurfaceVariantDark = Color(0xFFD0BFC8)

val SurfaceContainerLowestDark = Color(0xFF140D11)
val SurfaceContainerLowDark = Color(0xFF1D141A)
val SurfaceContainerDark = Color(0xFF2C2027)
val SurfaceContainerHighDark = Color(0xFF352730)
val SurfaceContainerHighestDark = Color(0xFF41313A)

val OutlineDark = Color(0xFFB49AA6)
val OutlineVariantDark = Color(0xFF59414C)

val SuccessDark = Color(0xFF81D6A0)
val OnSuccessDark = Color(0xFF102A18)
val SuccessContainerDark = Color(0xFF1D472C)
val OnSuccessContainerDark = Color(0xFFD6F5E1)

val ErrorDark = Color(0xFFFFB4AB)
val OnErrorDark = Color(0xFF690005)
val ErrorContainerDark = Color(0xFF691D1C)
val OnErrorContainerDark = Color(0xFFFFDAD6)

val InfoDark = Color(0xFF7AD7E6)
val OnInfoDark = Color(0xFF00343D)
val InfoContainerDark = Color(0xFF16444C)
val OnInfoContainerDark = Color(0xFFD5EFF3)

@Immutable
data class FormulaSemanticColors(
    val primaryText: Color,
    val secondaryText: Color,
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val onInfoContainer: Color
)

val LightSemanticColors = FormulaSemanticColors(
    primaryText = PinkPrimaryTextLight,
    secondaryText = AmberSecondaryTextLight,
    success = SuccessLight,
    onSuccess = OnSuccessLight,
    successContainer = SuccessContainerLight,
    onSuccessContainer = OnSuccessContainerLight,
    info = InfoLight,
    onInfo = OnInfoLight,
    infoContainer = InfoContainerLight,
    onInfoContainer = OnInfoContainerLight
)

val DarkSemanticColors = FormulaSemanticColors(
    primaryText = PinkPrimaryTextDark,
    secondaryText = AmberSecondaryTextDark,
    success = SuccessDark,
    onSuccess = OnSuccessDark,
    successContainer = SuccessContainerDark,
    onSuccessContainer = OnSuccessContainerDark,
    info = InfoDark,
    onInfo = OnInfoDark,
    infoContainer = InfoContainerDark,
    onInfoContainer = OnInfoContainerDark
)

// Tonal swatch pair for harmonious, restrained category icon containers
@Immutable
data class TonalSwatch(
    val lightContainer: Color,
    val lightContent: Color,
    val darkContainer: Color,
    val darkContent: Color
) {
    fun container(isDark: Boolean): Color = if (isDark) darkContainer else lightContainer
    fun content(isDark: Boolean): Color = if (isDark) darkContent else lightContent
}

// Five cohesive Pink-led tonal families (matching badge_* resources; all WCAG AA >= 5.52:1)
object CategorySwatches {
    val Rose = TonalSwatch(
        lightContainer = Color(0xFFFCE0EA),
        lightContent = Color(0xFFA6144C),
        darkContainer = Color(0xFF542038),
        darkContent = Color(0xFFFFA3C4)
    )
    val Plum = TonalSwatch(
        lightContainer = Color(0xFFF4DCEB),
        lightContent = Color(0xFF6F2558),
        darkContainer = Color(0xFF48223C),
        darkContent = Color(0xFFE8B0D6)
    )
    val Coral = TonalSwatch(
        lightContainer = Color(0xFFFCE1E3),
        lightContent = Color(0xFFA3323E),
        darkContainer = Color(0xFF53232A),
        darkContent = Color(0xFFFFADB4)
    )
    val Amber = TonalSwatch(
        lightContainer = Color(0xFFFFECC9),
        lightContent = Color(0xFF7A4900),
        darkContainer = Color(0xFF4E3816),
        darkContent = Color(0xFFFFD791)
    )
    val Teal = TonalSwatch(
        lightContainer = Color(0xFFD8EFF2),
        lightContent = Color(0xFF11616B),
        darkContainer = Color(0xFF1A4147),
        darkContent = Color(0xFF8CD9E2)
    )
}

// -----------------------------------------------------------------------------
// Phase 8: Grade-Band Accent Palettes (WCAG AA >= 4.5:1 in Light & Dark)
// -----------------------------------------------------------------------------
@Immutable
data class GradeBandPalette(
    val lightAccent: Color,
    val lightOnAccent: Color,
    val lightContainer: Color,
    val lightOnContainer: Color,
    val darkAccent: Color,
    val darkOnAccent: Color,
    val darkContainer: Color,
    val darkOnContainer: Color
) {
    fun accent(isDark: Boolean): Color = if (isDark) darkAccent else lightAccent
    fun onAccent(isDark: Boolean): Color = if (isDark) darkOnAccent else lightOnAccent
    fun container(isDark: Boolean): Color = if (isDark) darkContainer else lightContainer
    fun onContainer(isDark: Boolean): Color = if (isDark) darkOnContainer else lightOnContainer
}

object GradeBandPalettes {
    // Grades 1–3: Warm Blossom Coral (playful, friendly, high contrast)
    val EarlyPrimary = GradeBandPalette(
        lightAccent = Color(0xFFC23B4B),
        lightOnAccent = Color(0xFFFFFFFF),
        lightContainer = Color(0xFFFFE2E5),
        lightOnContainer = Color(0xFF5A111B),
        darkAccent = Color(0xFFFFA6AE),
        darkOnAccent = Color(0xFF4F1019),
        darkContainer = Color(0xFF5D212A),
        darkOnContainer = Color(0xFFFFE2E5)
    )

    // Grades 4–6: Calm Sky Teal (clarity, structure, focus)
    val UpperPrimary = GradeBandPalette(
        lightAccent = Color(0xFF0E6873),
        lightOnAccent = Color(0xFFFFFFFF),
        lightContainer = Color(0xFFD4EEF2),
        lightOnContainer = Color(0xFF06383E),
        darkAccent = Color(0xFF7FD6E0),
        darkOnAccent = Color(0xFF00363C),
        darkContainer = Color(0xFF16434A),
        darkOnContainer = Color(0xFFD4EEF2)
    )

    // Grades 7–9: Focused Royal Plum (maturity, depth, precision)
    val LowerSecondary = GradeBandPalette(
        lightAccent = Color(0xFF6B3480),
        lightOnAccent = Color(0xFFFFFFFF),
        lightContainer = Color(0xFFF0DDF7),
        lightOnContainer = Color(0xFF39114A),
        darkAccent = Color(0xFFE0B4F2),
        darkOnAccent = Color(0xFF3D1450),
        darkContainer = Color(0xFF4A265B),
        darkOnContainer = Color(0xFFF0DDF7)
    )
}

