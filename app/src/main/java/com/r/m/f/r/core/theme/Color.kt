package com.r.m.f.r.core.theme

import androidx.compose.ui.graphics.Color

// Cheerful Material Design Pink light palette (primary #D81B60 passes WCAG AA 5.3:1 with white text)
val PinkPrimaryLight = Color(0xFFD81B60)
val PinkOnPrimaryLight = Color(0xFFFFFFFF)
val PinkPrimaryContainerLight = Color(0xFFFFD9E4)
val PinkOnPrimaryContainerLight = Color(0xFF3E001D)

// Sunny amber accent with dark foreground text (high contrast)
val AmberSecondaryLight = Color(0xFFFFB300)
val AmberOnSecondaryLight = Color(0xFF261900)
val AmberSecondaryContainerLight = Color(0xFFFFECB3)
val AmberOnSecondaryContainerLight = Color(0xFF3D2800)

// Fresh turquoise-cyan tertiary accent for playful balance
val AquaTertiaryLight = Color(0xFF00ACC1)
val AquaOnTertiaryLight = Color(0xFF002026)
val AquaTertiaryContainerLight = Color(0xFFC7F2F8)
val AquaOnTertiaryContainerLight = Color(0xFF00363E)

val BackgroundLight = Color(0xFFFFF7FA)
val OnBackgroundLight = Color(0xFF2A1821)
val SurfaceLight = Color(0xFFFFFFFF)
val OnSurfaceLight = Color(0xFF2A1821)
val SurfaceVariantLight = Color(0xFFF6E0EA)
val OnSurfaceVariantLight = Color(0xFF5D4752)

val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
val SurfaceContainerLowLight = Color(0xFFFFF0F5)
val SurfaceContainerLight = Color(0xFFFCE8F0)
val SurfaceContainerHighLight = Color(0xFFF8DCE7)
val SurfaceContainerHighestLight = Color(0xFFF2CFE0)

val OutlineLight = Color(0xFF8C7280)
val OutlineVariantLight = Color(0xFFEBD2DC)

val ErrorLight = Color(0xFFBA1A1A)
val OnErrorLight = Color(0xFFFFFFFF)
val ErrorContainerLight = Color(0xFFFFDAD6)
val OnErrorContainerLight = Color(0xFF410002)

// Genuine dark berry-pink palette
val PinkPrimaryDark = Color(0xFFFF8BB2)
val PinkOnPrimaryDark = Color(0xFF540028)
val PinkPrimaryContainerDark = Color(0xFF542338)
val PinkOnPrimaryContainerDark = Color(0xFFFFD9E4)

val AmberSecondaryDark = Color(0xFFFFD54F)
val AmberOnSecondaryDark = Color(0xFF3A2700)
val AmberSecondaryContainerDark = Color(0xFF593E00)
val AmberOnSecondaryContainerDark = Color(0xFFFFECB3)

val AquaTertiaryDark = Color(0xFF6EE2F0)
val AquaOnTertiaryDark = Color(0xFF00363D)
val AquaTertiaryContainerDark = Color(0xFF004F59)
val AquaOnTertiaryContainerDark = Color(0xFFC7F2F8)

val BackgroundDark = Color(0xFF1A1015)
val OnBackgroundDark = Color(0xFFF7EAF0)
val SurfaceDark = Color(0xFF2A1C23)
val OnSurfaceDark = Color(0xFFF7EAF0)
val SurfaceVariantDark = Color(0xFF3D2B34)
val OnSurfaceVariantDark = Color(0xFFD2BAC5)

val SurfaceContainerLowestDark = Color(0xFF140B10)
val SurfaceContainerLowDark = Color(0xFF23171D)
val SurfaceContainerDark = Color(0xFF2A1C23)
val SurfaceContainerHighDark = Color(0xFF34242C)
val SurfaceContainerHighestDark = Color(0xFF3F2E37)

val OutlineDark = Color(0xFF9D8490)
val OutlineVariantDark = Color(0xFF513C46)

val ErrorDark = Color(0xFFFFB4AB)
val OnErrorDark = Color(0xFF690005)
val ErrorContainerDark = Color(0xFF93000A)
val OnErrorContainerDark = Color(0xFFFFDAD6)

// Tonal swatch pair for cheerful category icon containers
data class TonalSwatch(
    val lightContainer: Color,
    val lightContent: Color,
    val darkContainer: Color,
    val darkContent: Color
) {
    fun container(isDark: Boolean): Color = if (isDark) darkContainer else lightContainer
    fun content(isDark: Boolean): Color = if (isDark) darkContent else lightContent
}
