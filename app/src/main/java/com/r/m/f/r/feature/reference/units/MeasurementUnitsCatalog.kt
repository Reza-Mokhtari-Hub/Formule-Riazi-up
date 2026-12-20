package com.r.m.f.r.feature.reference.units

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.RotateRight
import androidx.compose.material.icons.rounded.CropSquare
import androidx.compose.material.icons.rounded.Scale
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.ui.graphics.vector.ImageVector
import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch

data class MeasurementCategorySpec(
    val id: String,
    val titleFa: String,
    val icon: ImageVector,
    val swatch: TonalSwatch,
    val unitsSmallestToLargest: List<String>
)

/**
 * Exact six original measurement categories and ordered units from level3.xml
 * (ordered strictly from smallest to largest).
 */
object MeasurementUnitsCatalog {
    val categories: List<MeasurementCategorySpec> = listOf(
        MeasurementCategorySpec(
            id = "length",
            titleFa = "طول",
            icon = Icons.Rounded.Straighten,
            swatch = CategorySwatches.Rose,
            unitsSmallestToLargest = listOf(
                "نانومتر",
                "میکرون",
                "میلی‌متر",
                "سانتی‌متر",
                "متر",
                "کیلومتر"
            )
        ),
        MeasurementCategorySpec(
            id = "time",
            titleFa = "زمان",
            icon = Icons.Rounded.Schedule,
            swatch = CategorySwatches.Plum,
            unitsSmallestToLargest = listOf(
                "ثانیه",
                "دقیقه",
                "ساعت",
                "روز",
                "هفته",
                "ماه",
                "سال"
            )
        ),
        MeasurementCategorySpec(
            id = "mass",
            titleFa = "جرم",
            icon = Icons.Rounded.Scale,
            swatch = CategorySwatches.Amber,
            unitsSmallestToLargest = listOf(
                "میلی‌گرم",
                "گرم",
                "کیلوگرم",
                "تن"
            )
        ),
        MeasurementCategorySpec(
            id = "area",
            titleFa = "سطح",
            icon = Icons.Rounded.CropSquare,
            swatch = CategorySwatches.Teal,
            unitsSmallestToLargest = listOf(
                "میلی‌متر مربع",
                "سانتی‌متر مربع",
                "متر مربع",
                "هکتار"
            )
        ),
        MeasurementCategorySpec(
            id = "angle",
            titleFa = "زاویه",
            icon = Icons.AutoMirrored.Rounded.RotateRight,
            swatch = CategorySwatches.Coral,
            unitsSmallestToLargest = listOf(
                "درجه",
                "گراد",
                "رادیان"
            )
        ),
        MeasurementCategorySpec(
            id = "volume",
            titleFa = "حجم",
            icon = Icons.Rounded.ViewInAr,
            swatch = CategorySwatches.Rose,
            unitsSmallestToLargest = listOf(
                "سی‌سی",
                "لیتر",
                "متر مکعب"
            )
        )
    )
}
