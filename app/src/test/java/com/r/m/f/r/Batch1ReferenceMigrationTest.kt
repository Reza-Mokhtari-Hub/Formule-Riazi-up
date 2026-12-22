package com.r.m.f.r

import androidx.compose.ui.graphics.Color
import com.r.m.f.r.core.settings.FontScaleOption
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.reference.ReferenceSectionActivity
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.feature.reference.divisibility.DivisibilityCatalog
import com.r.m.f.r.feature.reference.geometry.GeometryCatalog
import com.r.m.f.r.feature.reference.geometry.GeometryShapeType
import com.r.m.f.r.feature.reference.units.MeasurementUnitsCatalog
import com.r.m.f.r.navigation.AppNavigator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

class Batch1ReferenceMigrationTest {

    private fun linearize(channel: Float): Double {
        val c = channel.toDouble()
        return if (c <= 0.03928) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
    }

    private fun contrastRatio(fg: Color, bg: Color): Double {
        val l1 = 0.2126 * linearize(fg.red) + 0.7152 * linearize(fg.green) + 0.0722 * linearize(fg.blue)
        val l2 = 0.2126 * linearize(bg.red) + 0.7152 * linearize(bg.green) + 0.0722 * linearize(bg.blue)
        return (max(l1, l2) + 0.05) / (min(l1, l2) + 0.05)
    }

    @Test
    fun referenceSectionIdsRoundTripAndMapExactlyFirstThreeSections() {
        assertEquals(16, ReferenceSectionId.entries.size)
        listOf(
            ReferenceSectionId.GEOMETRY_FORMULAS,
            ReferenceSectionId.DIVISIBILITY_RULES,
            ReferenceSectionId.MEASUREMENT_UNITS
        ).forEach { refId ->
            assertEquals(refId, ReferenceSectionId.fromWireId(refId.wireId))
            assertEquals(refId, ReferenceSectionId.fromSectionId(refId.sectionId))
            assertEquals(refId, AppNavigator.referenceSectionIdFor(refId.sectionId))
            assertEquals(ReferenceSectionActivity::class.java, AppNavigator.targetActivityFor(refId.sectionId))
        }
        assertNull(ReferenceSectionId.fromWireId("unknown"))
        assertNull(ReferenceSectionId.fromWireId(null))
        assertNull(ReferenceSectionId.fromSectionId(SectionId.LEVEL_17))
        assertNull(AppNavigator.learningModuleIdFor(SectionId.LEVEL_1))
        assertNull(AppNavigator.learningModuleIdFor(SectionId.LEVEL_2))
        assertNull(AppNavigator.learningModuleIdFor(SectionId.LEVEL_3))
    }

    @Test
    fun geometryCatalogPreservesExact6OriginalShapesAndDimensionRules() {
        val shapes = GeometryCatalog.shapes
        assertEquals(6, shapes.size)
        assertEquals(
            listOf("دایره", "مثلث", "متوازی‌الاضلاع", "مستطیل", "لوزی", "کره"),
            shapes.map { it.nameFa }
        )

        val twoDimensional = shapes.filterNot { it.isThreeDimensional }
        assertEquals(5, twoDimensional.size)
        twoDimensional.forEach { shape ->
            assertNotNull("${shape.nameFa} must have perimeter", shape.perimeter)
            assertNotNull("${shape.nameFa} must have area", shape.area)
            assertNull("${shape.nameFa} (2D) must not expose volume", shape.volume)
            assertTrue("${shape.nameFa} must define diagram legend", shape.legendItems.isNotEmpty())
        }

        val sphere = shapes.first { it.type == GeometryShapeType.SPHERE }
        assertTrue(sphere.isThreeDimensional)
        assertNull("Sphere must not expose linear perimeter", sphere.perimeter)
        assertNotNull("Sphere must expose surface area", sphere.area)
        assertNotNull("Sphere must distinguish surface area label", sphere.areaLabelOverride)
        assertTrue(sphere.areaLabelOverride!!.contains("رویه"))
        assertNotNull("Sphere must expose volume", sphere.volume)
        assertNotNull("Sphere must include explanatory note", sphere.note)
    }

    @Test
    fun geometrySymbolicFormulasStayStrictLtrWithoutBidiReversalMarks() {
        val forbiddenMarks = listOf('\u202E', '\u202B', '\u200F')
        val allExpressions = GeometryCatalog.shapes.flatMap { shape ->
            listOfNotNull(
                shape.perimeter?.symbolicFormula,
                shape.area?.symbolicFormula,
                shape.volume?.symbolicFormula
            )
        }
        assertTrue(allExpressions.isNotEmpty())
        allExpressions.forEach { expr ->
            assertFalse("Expression contains bidi reversal mark: $expr", expr.any { it in forbiddenMarks })
            assertTrue(
                "Symbolic formula must begin with Latin formula symbol: $expr",
                expr.startsWith("P =") || expr.startsWith("A =") || expr.startsWith("S =") || expr.startsWith("V =")
            )
        }

        val circle = GeometryCatalog.shapes.first { it.type == GeometryShapeType.CIRCLE }
        assertEquals("A = πr² ≈ 3.14 × r²", circle.area?.symbolicFormula)
        val rect = GeometryCatalog.shapes.first { it.type == GeometryShapeType.RECTANGLE }
        assertEquals("P = 2(l + w)", rect.perimeter?.symbolicFormula)
    }

    @Test
    fun divisibilityCatalogPreservesExact8OriginalRules() {
        val rules = DivisibilityCatalog.rules
        assertEquals(listOf(2, 3, 4, 5, 6, 9, 10, 15), rules.map { it.divisor })
        rules.forEach { rule ->
            assertTrue("Explanation empty for ${rule.divisor}", rule.explanation.isNotBlank())
            assertTrue("Criterion empty for ${rule.divisor}", rule.keyCriterion.isNotBlank())
        }
    }

    @Test
    fun measurementUnitsCatalogPreservesAll6CategoriesAndOrderedUnits() {
        val expected = mapOf(
            "طول" to listOf("نانومتر", "میکرون", "میلی‌متر", "سانتی‌متر", "متر", "کیلومتر"),
            "زمان" to listOf("ثانیه", "دقیقه", "ساعت", "روز", "هفته", "ماه", "سال"),
            "جرم" to listOf("میلی‌گرم", "گرم", "کیلوگرم", "تن"),
            "سطح" to listOf("میلی‌متر مربع", "سانتی‌متر مربع", "متر مربع", "هکتار"),
            "زاویه" to listOf("درجه", "گراد", "رادیان"),
            "حجم" to listOf("سی‌سی", "لیتر", "متر مکعب")
        )
        assertEquals(6, MeasurementUnitsCatalog.categories.size)
        assertEquals(expected.keys.toList(), MeasurementUnitsCatalog.categories.map { it.titleFa })
        MeasurementUnitsCatalog.categories.forEach { category ->
            assertEquals(expected[category.titleFa], category.unitsSmallestToLargest)
        }
    }

    @Test
    fun allBatch1SwatchesMeetWcagAaInLightAndDarkModes() {
        val swatches = (
            GeometryCatalog.shapes.map { "shape:${it.id}" to it.swatch } +
                DivisibilityCatalog.rules.map { "div:${it.divisor}" to it.swatch } +
                MeasurementUnitsCatalog.categories.map { "unit:${it.id}" to it.swatch }
            )
        swatches.forEach { (label, swatch) ->
            val lightRatio = contrastRatio(swatch.lightContent, swatch.lightContainer)
            val darkRatio = contrastRatio(swatch.darkContent, swatch.darkContainer)
            assertTrue("$label light contrast ${"%.2f".format(lightRatio)} < 4.5", lightRatio >= 4.5)
            assertTrue("$label dark contrast ${"%.2f".format(darkRatio)} < 4.5", darkRatio >= 4.5)
        }
    }

    @Test
    fun fontScaleAndDigitFormattingIntegrateCleanlyWithBatch1Content() {
        val factors = FontScaleOption.entries.map { it.factor }
        assertEquals(listOf(0.90f, 1.00f, 1.15f, 1.30f), factors)
        factors.forEach { factor ->
            val clamped = (1.0f * factor).coerceIn(0.70f, 2.60f)
            assertEquals(factor, clamped, 0.0001f)
        }

        assertEquals("۱۵", NumberFormatter.formatInt(15, NumberStyle.PERSIAN))
        assertEquals("15", NumberFormatter.formatInt(15, NumberStyle.ENGLISH))
        assertEquals(
            "A = πr² ≈ ۳.۱۴ × r²",
            NumberFormatter.formatDigits("A = πr² ≈ 3.14 × r²", NumberStyle.PERSIAN)
        )
        assertEquals(
            "A = πr² ≈ 3.14 × r²",
            NumberFormatter.formatDigits("A = πr² ≈ 3.14 × r²", NumberStyle.ENGLISH)
        )
    }
}
