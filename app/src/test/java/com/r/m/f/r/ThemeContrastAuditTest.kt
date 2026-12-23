package com.r.m.f.r

import com.r.m.f.r.core.theme.AmberOnSecondaryContainerDark
import com.r.m.f.r.core.theme.AmberOnSecondaryContainerLight
import com.r.m.f.r.core.theme.AmberOnSecondaryDark
import com.r.m.f.r.core.theme.AmberOnSecondaryLight
import com.r.m.f.r.core.theme.AmberSecondaryContainerDark
import com.r.m.f.r.core.theme.AmberSecondaryContainerLight
import com.r.m.f.r.core.theme.AmberSecondaryDark
import com.r.m.f.r.core.theme.AmberSecondaryLight
import com.r.m.f.r.core.theme.BackgroundDark
import com.r.m.f.r.core.theme.BackgroundLight
import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.DarkSemanticColors
import com.r.m.f.r.core.theme.ErrorContainerDark
import com.r.m.f.r.core.theme.ErrorContainerLight
import com.r.m.f.r.core.theme.ErrorDark
import com.r.m.f.r.core.theme.ErrorLight
import com.r.m.f.r.core.theme.LightSemanticColors
import com.r.m.f.r.core.theme.OnBackgroundDark
import com.r.m.f.r.core.theme.OnBackgroundLight
import com.r.m.f.r.core.theme.OnErrorContainerDark
import com.r.m.f.r.core.theme.OnErrorContainerLight
import com.r.m.f.r.core.theme.OnErrorDark
import com.r.m.f.r.core.theme.OnErrorLight
import com.r.m.f.r.core.theme.OnSurfaceDark
import com.r.m.f.r.core.theme.OnSurfaceLight
import com.r.m.f.r.core.theme.OnSurfaceVariantDark
import com.r.m.f.r.core.theme.OnSurfaceVariantLight
import com.r.m.f.r.core.theme.OutlineDark
import com.r.m.f.r.core.theme.OutlineLight
import com.r.m.f.r.core.theme.PinkOnPrimaryContainerDark
import com.r.m.f.r.core.theme.PinkOnPrimaryContainerLight
import com.r.m.f.r.core.theme.PinkOnPrimaryDark
import com.r.m.f.r.core.theme.PinkOnPrimaryLight
import com.r.m.f.r.core.theme.PinkPrimaryContainerDark
import com.r.m.f.r.core.theme.PinkPrimaryContainerLight
import com.r.m.f.r.core.theme.PinkPrimaryDark
import com.r.m.f.r.core.theme.PinkPrimaryLight
import com.r.m.f.r.core.theme.PlumOnTertiaryContainerDark
import com.r.m.f.r.core.theme.PlumOnTertiaryContainerLight
import com.r.m.f.r.core.theme.PlumOnTertiaryDark
import com.r.m.f.r.core.theme.PlumOnTertiaryLight
import com.r.m.f.r.core.theme.PlumTertiaryContainerDark
import com.r.m.f.r.core.theme.PlumTertiaryContainerLight
import com.r.m.f.r.core.theme.PlumTertiaryDark
import com.r.m.f.r.core.theme.PlumTertiaryLight
import com.r.m.f.r.core.theme.SurfaceContainerDark
import com.r.m.f.r.core.theme.SurfaceContainerLight
import com.r.m.f.r.core.theme.SurfaceDark
import com.r.m.f.r.core.theme.SurfaceLight
import com.r.m.f.r.core.theme.SurfaceVariantDark
import com.r.m.f.r.core.theme.SurfaceVariantLight
import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

class ThemeContrastAuditTest {

    private fun linearize(channel: Float): Double {
        val c = channel.toDouble()
        return if (c <= 0.03928) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
    }

    private fun luminance(color: Color): Double {
        return 0.2126 * linearize(color.red) +
            0.7152 * linearize(color.green) +
            0.0722 * linearize(color.blue)
    }

    private fun contrastRatio(fg: Color, bg: Color): Double {
        val l1 = luminance(fg)
        val l2 = luminance(bg)
        return (max(l1, l2) + 0.05) / (min(l1, l2) + 0.05)
    }

    private fun assertContrast(label: String, fg: Color, bg: Color, minRatio: Double = 4.5) {
        val ratio = contrastRatio(fg, bg)
        assertTrue(
            "$label contrast ratio ${"%.2f".format(ratio)}:1 is below ${"%.2f".format(minRatio)}:1",
            ratio >= minRatio
        )
    }

    private fun resDir(): File {
        return listOf(File("src/main/res"), File("app/src/main/res")).first { it.isDirectory }
    }

    private fun parseColorXml(file: File): Map<String, String> {
        val regex = Regex("""<color\s+name="([^"]+)">([^<]+)</color>""")
        return regex.findAll(file.readText(Charsets.UTF_8))
            .associate { it.groupValues[1] to it.groupValues[2].trim() }
    }

    private fun toHex(color: Color): String {
        val r = (color.red * 255f + 0.5f).toInt().coerceIn(0, 255)
        val g = (color.green * 255f + 0.5f).toInt().coerceIn(0, 255)
        val b = (color.blue * 255f + 0.5f).toInt().coerceIn(0, 255)
        return String.format("#%02X%02X%02X", r, g, b)
    }

    @Test
    fun lightPaletteMeetsWcagAaContrast() {
        assertContrast("L primary/onPrimary", PinkOnPrimaryLight, PinkPrimaryLight)
        assertContrast("L primary/surface", PinkPrimaryLight, SurfaceLight)
        assertContrast("L primary/background", PinkPrimaryLight, BackgroundLight)
        assertContrast("L primary/surfaceContainer", PinkPrimaryLight, SurfaceContainerLight)
        assertContrast("L primaryText/surfaceVariant", LightSemanticColors.primaryText, SurfaceVariantLight)
        assertContrast("L primaryContainer/onPrimaryContainer", PinkOnPrimaryContainerLight, PinkPrimaryContainerLight)

        assertContrast("L secondary/onSecondary", AmberOnSecondaryLight, AmberSecondaryLight)
        assertContrast("L secondaryText/surface", LightSemanticColors.secondaryText, SurfaceLight)
        assertContrast("L secondaryText/background", LightSemanticColors.secondaryText, BackgroundLight)
        assertContrast("L secondaryContainer/onSecondaryContainer", AmberOnSecondaryContainerLight, AmberSecondaryContainerLight)

        assertContrast("L tertiary/onTertiary", PlumOnTertiaryLight, PlumTertiaryLight)
        assertContrast("L tertiaryContainer/onTertiaryContainer", PlumOnTertiaryContainerLight, PlumTertiaryContainerLight)

        assertContrast("L background/onBackground", OnBackgroundLight, BackgroundLight)
        assertContrast("L surface/onSurface", OnSurfaceLight, SurfaceLight)
        assertContrast("L surfaceVariant/onSurfaceVariant", OnSurfaceVariantLight, SurfaceVariantLight)
        assertContrast("L surface/onSurfaceVariant", OnSurfaceVariantLight, SurfaceLight)
        assertContrast("L surfaceContainer/onSurfaceVariant", OnSurfaceVariantLight, SurfaceContainerLight)

        assertContrast("L success/onSuccess", LightSemanticColors.onSuccess, LightSemanticColors.success)
        assertContrast("L successContainer/onSuccessContainer", LightSemanticColors.onSuccessContainer, LightSemanticColors.successContainer)
        assertContrast("L error/onError", OnErrorLight, ErrorLight)
        assertContrast("L errorContainer/onErrorContainer", OnErrorContainerLight, ErrorContainerLight)
        assertContrast("L info/onInfo", LightSemanticColors.onInfo, LightSemanticColors.info)
        assertContrast("L infoContainer/onInfoContainer", LightSemanticColors.onInfoContainer, LightSemanticColors.infoContainer)

        // UI component outlines require >= 3.0:1
        assertContrast("L outline/surface", OutlineLight, SurfaceLight, minRatio = 3.0)
    }

    @Test
    fun darkPaletteMeetsWcagAaContrast() {
        assertContrast("D primary/onPrimary", PinkOnPrimaryDark, PinkPrimaryDark)
        assertContrast("D primary/surface", PinkPrimaryDark, SurfaceDark)
        assertContrast("D primary/background", PinkPrimaryDark, BackgroundDark)
        assertContrast("D primary/surfaceContainer", PinkPrimaryDark, SurfaceContainerDark)
        assertContrast("D primaryText/surfaceVariant", DarkSemanticColors.primaryText, SurfaceVariantDark)
        assertContrast("D primaryContainer/onPrimaryContainer", PinkOnPrimaryContainerDark, PinkPrimaryContainerDark)

        assertContrast("D secondary/onSecondary", AmberOnSecondaryDark, AmberSecondaryDark)
        assertContrast("D secondaryText/surface", DarkSemanticColors.secondaryText, SurfaceDark)
        assertContrast("D secondaryContainer/onSecondaryContainer", AmberOnSecondaryContainerDark, AmberSecondaryContainerDark)

        assertContrast("D tertiary/onTertiary", PlumOnTertiaryDark, PlumTertiaryDark)
        assertContrast("D tertiaryContainer/onTertiaryContainer", PlumOnTertiaryContainerDark, PlumTertiaryContainerDark)

        assertContrast("D background/onBackground", OnBackgroundDark, BackgroundDark)
        assertContrast("D surface/onSurface", OnSurfaceDark, SurfaceDark)
        assertContrast("D surfaceVariant/onSurfaceVariant", OnSurfaceVariantDark, SurfaceVariantDark)
        assertContrast("D surface/onSurfaceVariant", OnSurfaceVariantDark, SurfaceDark)
        assertContrast("D surfaceContainer/onSurfaceVariant", OnSurfaceVariantDark, SurfaceContainerDark)

        assertContrast("D success/onSuccess", DarkSemanticColors.onSuccess, DarkSemanticColors.success)
        assertContrast("D successContainer/onSuccessContainer", DarkSemanticColors.onSuccessContainer, DarkSemanticColors.successContainer)
        assertContrast("D error/onError", OnErrorDark, ErrorDark)
        assertContrast("D errorContainer/onErrorContainer", OnErrorContainerDark, ErrorContainerDark)
        assertContrast("D info/onInfo", DarkSemanticColors.onInfo, DarkSemanticColors.info)
        assertContrast("D infoContainer/onInfoContainer", DarkSemanticColors.onInfoContainer, DarkSemanticColors.infoContainer)

        assertContrast("D outline/surface", OutlineDark, SurfaceDark, minRatio = 3.0)
    }

    @Test
    fun categorySwatchesMeetWcagAaInLightAndDarkModes() {
        val families = listOf(
            "Rose" to CategorySwatches.Rose,
            "Plum" to CategorySwatches.Plum,
            "Coral" to CategorySwatches.Coral,
            "Amber" to CategorySwatches.Amber,
            "Teal" to CategorySwatches.Teal
        )
        families.forEach { (name, swatch) ->
            assertContrast("Light $name badge", swatch.lightContent, swatch.lightContainer)
            assertContrast("Dark $name badge", swatch.darkContent, swatch.darkContainer)
        }
    }

    @Test
    fun gradeBandPalettesMeetWcagAaInLightAndDarkModes() {
        val bands = listOf(
            "EarlyPrimary" to com.r.m.f.r.core.theme.GradeBandPalettes.EarlyPrimary,
            "UpperPrimary" to com.r.m.f.r.core.theme.GradeBandPalettes.UpperPrimary,
            "LowerSecondary" to com.r.m.f.r.core.theme.GradeBandPalettes.LowerSecondary
        )
        bands.forEach { (name, band) ->
            assertContrast("Light $name accent/onAccent", band.lightOnAccent, band.lightAccent)
            assertContrast("Light $name container/onContainer", band.lightOnContainer, band.lightContainer)
            assertContrast("Dark $name accent/onAccent", band.darkOnAccent, band.darkAccent)
            assertContrast("Dark $name container/onContainer", band.darkOnContainer, band.darkContainer)
        }
    }

    @Test
    fun xmlColorsStaySynchronizedWithComposeTokens() {
        val res = resDir()
        val lightXml = parseColorXml(File(res, "values/colors.xml"))
        val darkXml = parseColorXml(File(res, "values-night/colors.xml"))

        val lightKeys = lightXml.keys.filter { it.startsWith("app_") || it.startsWith("badge_") }.toSet()
        val darkKeys = darkXml.keys.filter { it.startsWith("app_") || it.startsWith("badge_") }.toSet()
        assertEquals("values/colors.xml and values-night/colors.xml keys must match", lightKeys, darkKeys)

        assertEquals(toHex(PinkPrimaryLight), lightXml["app_primary"])
        assertEquals(toHex(BackgroundLight), lightXml["app_background"])
        assertEquals(toHex(SurfaceLight), lightXml["app_surface"])
        assertEquals(toHex(SurfaceContainerLight), lightXml["app_surface_container"])
        assertEquals(toHex(PinkPrimaryDark), darkXml["app_primary"])
        assertEquals(toHex(BackgroundDark), darkXml["app_background"])
        assertEquals(toHex(SurfaceDark), darkXml["app_surface"])
        assertEquals(toHex(SurfaceContainerDark), darkXml["app_surface_container"])

        // Ensure obsolete singular night color file stays removed
        assertFalse(
            "Obsolete values-night/color.xml must not exist",
            File(res, "values-night/color.xml").exists()
        )
    }

    @Test
    fun legacyLayoutsAndStylesContainNoHardcodedHexColors() {
        val res = resDir()
        val hexRegex = Regex("""#[0-9a-fA-F]{3,8}\b""")
        val layoutFiles = File(res, "layout").listFiles { f -> f.extension == "xml" }.orEmpty().toList()
        val styleFiles = listOf(
            File(res, "values/styles.xml"),
            File(res, "values-v21/styles.xml")
        ).filter { it.exists() }
        val selectorFiles = File(res, "drawable")
            .listFiles { f -> f.name.startsWith("selector") && f.extension == "xml" }
            .orEmpty()
            .toList()

        val offenders = mutableListOf<String>()
        (layoutFiles + styleFiles + selectorFiles).forEach { file ->
            file.readLines(Charsets.UTF_8).forEachIndexed { idx, line ->
                val matches = hexRegex.findAll(line).map { it.value }.toList()
                if (matches.isNotEmpty()) {
                    offenders.add("${file.name}:${idx + 1} -> $matches")
                }
            }
        }
        assertTrue("Hardcoded hex colors found: $offenders", offenders.isEmpty())
    }
}
