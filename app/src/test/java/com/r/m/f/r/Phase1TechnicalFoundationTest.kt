package com.r.m.f.r

import com.r.m.f.r.core.components.splitMathFontRuns
import com.r.m.f.r.core.settings.AppSettings
import com.r.m.f.r.core.settings.FontScaleOption
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.settings.SettingsCodec
import com.r.m.f.r.core.settings.ThemeMode
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.reference.ReferenceSectionId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Phase1TechnicalFoundationTest {

    @Test
    fun learningModuleWireIdsDoNotSilentlyFallbackToFractions() {
        assertNull(LearningModuleId.fromWireId(null))
        assertNull(LearningModuleId.fromWireId(""))
        assertNull(LearningModuleId.fromWireId("unknown_module"))

        LearningModuleId.entries.forEach { moduleId ->
            assertEquals(moduleId, LearningModuleId.fromWireId(moduleId.wireId))
        }
    }

    @Test
    fun referenceSectionWireIdsRejectUnknownWithoutFallback() {
        assertNull(ReferenceSectionId.fromWireId(null))
        assertNull(ReferenceSectionId.fromWireId(""))
        assertNull(ReferenceSectionId.fromWireId("level_99"))

        ReferenceSectionId.entries.forEach { refId ->
            assertEquals(refId, ReferenceSectionId.fromWireId(refId.wireId))
        }
    }

    @Test
    fun settingsCodecDecodesValidAndCorruptMirrorKeysSafely() {
        val defaults = SettingsCodec.decode(null, null, null)
        assertEquals(AppSettings(), defaults)

        val custom = SettingsCodec.decode("dark", "large", "english")
        assertEquals(ThemeMode.DARK, custom.themeMode)
        assertEquals(FontScaleOption.LARGE, custom.fontScale)
        assertEquals(NumberStyle.ENGLISH, custom.numberStyle)

        val corrupted = SettingsCodec.decode("bogus", "huge", "arabic")
        assertEquals(AppSettings(), corrupted)
    }

    @Test
    fun mathFontRunSplitterRoutesPersianDigitsToVazirmatnAndMathSymbolsToMono() {
        val mixed = splitMathFontRuns("A = πr² ≈ ۳.۱۴ × r²")
        assertTrue(mixed.any { it.usePersianFont && it.text == "۳" })
        assertTrue(mixed.any { it.usePersianFont && it.text == "۱۴" })
        assertTrue(mixed.any { !it.usePersianFont && it.text.contains("πr²") })
        assertTrue(mixed.all { it.text.isNotEmpty() })

        val pureEnglish = splitMathFontRuns("3/4 + 1/2 = 5/4")
        assertEquals(1, pureEnglish.size)
        assertFalse(pureEnglish.first().usePersianFont)

        val withUnit = splitMathFontRuns("۱۲ سانتی‌متر")
        assertTrue(withUnit.all { it.usePersianFont || it.text == " " })
    }
}
