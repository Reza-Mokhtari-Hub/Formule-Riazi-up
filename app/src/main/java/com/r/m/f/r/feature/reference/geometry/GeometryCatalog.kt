package com.r.m.f.r.feature.reference.geometry

import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch

enum class GeometryShapeType {
    CIRCLE,
    TRIANGLE,
    PARALLELOGRAM,
    RECTANGLE,
    RHOMBUS,
    SPHERE
}

data class GeometryFormulaSpec(
    val persianFormula: String,
    val symbolicFormula: String
)

data class GeometryShapeSpec(
    val id: String,
    val type: GeometryShapeType,
    val nameFa: String,
    val isThreeDimensional: Boolean,
    val dimensionLabel: String,
    val swatch: TonalSwatch,
    val legendItems: List<Pair<String, String>>,
    val perimeter: GeometryFormulaSpec?,
    val area: GeometryFormulaSpec?,
    val areaLabelOverride: String? = null,
    val volume: GeometryFormulaSpec?,
    val note: String? = null
)

/**
 * Exact six shapes and formulas preserved from original level1.xml.
 * Two-dimensional shapes never expose volume; the sphere distinguishes
 * surface area ("مساحت رویه") from 2D area and omits linear perimeter.
 */
object GeometryCatalog {
    val shapes: List<GeometryShapeSpec> = listOf(
        GeometryShapeSpec(
            id = "circle",
            type = GeometryShapeType.CIRCLE,
            nameFa = "دایره",
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Rose,
            legendItems = listOf(
                "r" to "شعاع",
                "d" to "قطر",
                "π" to "عدد پی ≈ 3.14"
            ),
            perimeter = GeometryFormulaSpec(
                persianFormula = "3.14 × قطر",
                symbolicFormula = "P = π × d ≈ 3.14 × d"
            ),
            area = GeometryFormulaSpec(
                persianFormula = "3.14 × شعاع²",
                symbolicFormula = "A = πr² ≈ 3.14 × r²"
            ),
            volume = null
        ),
        GeometryShapeSpec(
            id = "triangle",
            type = GeometryShapeType.TRIANGLE,
            nameFa = "مثلث",
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Plum,
            legendItems = listOf(
                "a, b, c" to "ضلع‌ها",
                "b" to "قاعده",
                "h" to "ارتفاع"
            ),
            perimeter = GeometryFormulaSpec(
                persianFormula = "مجموع اضلاع",
                symbolicFormula = "P = a + b + c"
            ),
            area = GeometryFormulaSpec(
                persianFormula = "(قاعده × ارتفاع) / 2",
                symbolicFormula = "A = (b × h) / 2"
            ),
            volume = null
        ),
        GeometryShapeSpec(
            id = "parallelogram",
            type = GeometryShapeType.PARALLELOGRAM,
            nameFa = "متوازی‌الاضلاع",
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Teal,
            legendItems = listOf(
                "a" to "ضلع مایل",
                "b" to "قاعده",
                "h" to "ارتفاع"
            ),
            perimeter = GeometryFormulaSpec(
                persianFormula = "مجموع اضلاع",
                symbolicFormula = "P = 2(a + b)"
            ),
            area = GeometryFormulaSpec(
                persianFormula = "قاعده × ارتفاع",
                symbolicFormula = "A = b × h"
            ),
            volume = null
        ),
        GeometryShapeSpec(
            id = "rectangle",
            type = GeometryShapeType.RECTANGLE,
            nameFa = "مستطیل",
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Amber,
            legendItems = listOf(
                "l" to "طول",
                "w" to "عرض"
            ),
            perimeter = GeometryFormulaSpec(
                persianFormula = "2 × (طول + عرض)",
                symbolicFormula = "P = 2(l + w)"
            ),
            area = GeometryFormulaSpec(
                persianFormula = "طول × عرض",
                symbolicFormula = "A = l × w"
            ),
            volume = null
        ),
        GeometryShapeSpec(
            id = "rhombus",
            type = GeometryShapeType.RHOMBUS,
            nameFa = "لوزی",
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Coral,
            legendItems = listOf(
                "a" to "ضلع",
                "D" to "قطر بزرگ",
                "d" to "قطر کوچک"
            ),
            perimeter = GeometryFormulaSpec(
                persianFormula = "4 × ضلع",
                symbolicFormula = "P = 4 × a"
            ),
            area = GeometryFormulaSpec(
                persianFormula = "(قطر بزرگ × قطر کوچک) / 2",
                symbolicFormula = "A = (D × d) / 2"
            ),
            volume = null
        ),
        GeometryShapeSpec(
            id = "sphere",
            type = GeometryShapeType.SPHERE,
            nameFa = "کره",
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Rose,
            legendItems = listOf(
                "r" to "شعاع",
                "π" to "عدد پی ≈ 3.14"
            ),
            perimeter = null,
            area = GeometryFormulaSpec(
                persianFormula = "4 × 3.14 × شعاع²",
                symbolicFormula = "S = 4πr² ≈ 4 × 3.14 × r²"
            ),
            areaLabelOverride = "مساحت رویه (سطح کره)",
            volume = GeometryFormulaSpec(
                persianFormula = "(4/3) × 3.14 × شعاع³",
                symbolicFormula = "V = (4/3)πr³ ≈ (4/3) × 3.14 × r³"
            ),
            note = "کره یک جسم سه‌بعدی است؛ بنابراین به‌جای محیط و مساحت دوبعدی، دارای «مساحت رویه» و «حجم» است."
        )
    )
}
