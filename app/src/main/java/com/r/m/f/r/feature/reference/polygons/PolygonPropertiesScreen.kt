package com.r.m.f.r.feature.reference.polygons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Hexagon
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.Batch3MathEngine
import com.r.m.f.r.core.math.PolygonPropertiesResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PolygonPropertiesScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    val tabs = listOf(
        "ماشین‌حساب چندضلعی",
        "دسته‌بندی و ویژگی‌ها",
        "مقایسه و تشخیص",
        "تمرین"
    )
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    var sidesInput by rememberSaveable { mutableStateOf("6") }
    var submittedSides by rememberSaveable { mutableStateOf("6") }

    val result = Batch3MathEngine.calculatePolygonProperties(submittedSides)
    val errorText = (result as? PolygonPropertiesResult.Error)?.messageFa
    val success = result as? PolygonPropertiesResult.Success

    val quickSamples = listOf("3", "4", "5", "6", "8", "12")

    EducationalPageScaffold(
        title = stringResource(R.string.polygon_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab.coerceIn(0, tabs.lastIndex),
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary,
                edgePadding = Spacing.sm
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, maxLines = 1) },
                        modifier = Modifier.testTag("polygon_tab_$index")
                    )
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("polygon_list"),
                            contentPadding = PaddingValues(Spacing.md),
                            verticalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            item(key = "header") {
                                EducationalSectionHeader(
                                    title = stringResource(R.string.polygon_title),
                                    subtitle = stringResource(R.string.polygon_subtitle),
                                    icon = Icons.Rounded.Hexagon
                                )
                            }

                            item(key = "input") {
                                EducationalContentCard {
                                    NumericInputField(
                                        value = sidesInput,
                                        onValueChange = { sidesInput = it },
                                        label = stringResource(R.string.polygon_input_label),
                                        keyboardType = KeyboardType.Number,
                                        isError = errorText != null,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("polygon_sides_input")
                                    )

                                    errorText?.let { err ->
                                        Text(
                                            text = err,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.testTag("polygon_error_text")
                                        )
                                    }

                                    Button(
                                        onClick = { submittedSides = sidesInput },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = Spacing.minTouchTarget)
                                            .testTag("polygon_calculate_button")
                                    ) {
                                        Text(
                                            text = stringResource(R.string.polygon_calculate_button),
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                                        )
                                    }

                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        quickSamples.forEach { sample ->
                                            FilterChip(
                                                selected = submittedSides == sample,
                                                onClick = {
                                                    sidesInput = sample
                                                    submittedSides = sample
                                                },
                                                label = {
                                                    Text(
                                                        text = "${NumberFormatter.formatDigits(sample, numberStyle)} ضلعی",
                                                        style = MaterialTheme.typography.labelLarge
                                                    )
                                                },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                                ),
                                                modifier = Modifier
                                                    .heightIn(min = Spacing.minTouchTarget)
                                                    .testTag("polygon_sample_$sample")
                                            )
                                        }
                                    }
                                }
                            }

                            success?.let { res ->
                                item(key = "diagram") {
                                    EducationalContentCard {
                                        PolygonDiagram(
                                            sides = res.sides,
                                            polygonNameFa = res.nameFa,
                                            modifier = Modifier.testTag("polygon_diagram")
                                        )
                                    }
                                }

                                item(key = "results") {
                                    val diagonalsCount = if (res.sides in 3L..10_000_000L) {
                                        (res.sides * (res.sides - 3L)) / 2L
                                    } else {
                                        null
                                    }
                                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        EducationalResultCard(
                                            label = stringResource(R.string.polygon_sum_interior),
                                            result = "${res.sumInteriorDegrees}°",
                                            subtitle = "(${res.sides} - 2) × 180° = ${res.sumInteriorDegrees}°",
                                            modifier = Modifier.testTag("polygon_sum_interior_card")
                                        )
                                        EducationalResultCard(
                                            label = stringResource(R.string.polygon_sum_exterior),
                                            result = "${res.sumExteriorDegrees}°",
                                            subtitle = "مجموع زوایای خارجی هر چندضلعی محدب همیشه ثابت است.",
                                            modifier = Modifier.testTag("polygon_sum_exterior_card")
                                        )
                                        EducationalResultCard(
                                            label = stringResource(R.string.polygon_sum_total),
                                            result = "${res.totalInteriorAndExteriorDegrees}°",
                                            subtitle = "${res.sumInteriorDegrees}° + 360° = ${res.totalInteriorAndExteriorDegrees}°",
                                            modifier = Modifier.testTag("polygon_sum_total_card")
                                        )
                                        EducationalResultCard(
                                            label = stringResource(R.string.polygon_each_interior),
                                            result = if (res.eachRegularInteriorExact) {
                                                "${res.eachRegularInteriorAngle}°"
                                            } else {
                                                "≈ ${res.eachRegularInteriorAngle}°"
                                            },
                                            subtitle = if (res.eachRegularInteriorExact) {
                                                "${res.sumInteriorDegrees}° ÷ ${res.sides} = ${res.eachRegularInteriorAngle}°"
                                            } else {
                                                "مقدار دقیق به‌صورت تقریبی تا ۲ رقم اعشار گرد شده است."
                                            },
                                            modifier = Modifier.testTag("polygon_each_interior_card")
                                        )
                                        diagonalsCount?.let { d ->
                                            EducationalResultCard(
                                                label = "تعداد کل قطرها و محور تقارن (حالت منتظم)",
                                                result = "$d قطر  |  ${res.sides} محور تقارن",
                                                subtitle = "D = n(n − 3) ÷ 2 = ${res.sides}(${res.sides} − 3) ÷ 2 = $d"
                                            )
                                        }
                                    }
                                }
                            }

                            item(key = "formulas") {
                                EducationalContentCard {
                                    Text(
                                        text = stringResource(R.string.polygon_formulas_title),
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )

                                    FormulaRow(
                                        label = stringResource(R.string.polygon_sum_interior),
                                        expression = "(n - 2) × 180°"
                                    )
                                    FormulaRow(
                                        label = stringResource(R.string.polygon_sum_exterior),
                                        expression = "360°"
                                    )
                                    FormulaRow(
                                        label = stringResource(R.string.polygon_sum_total),
                                        expression = "(n - 2) × 180° + 360°"
                                    )
                                    FormulaRow(
                                        label = stringResource(R.string.polygon_each_interior),
                                        expression = "((n - 2) × 180°) ÷ n"
                                    )
                                    FormulaRow(
                                        label = "تعداد کل قطرهای چندضلعی",
                                        expression = "n(n - 3) ÷ 2"
                                    )
                                }
                            }

                            item(key = "tip") {
                                EducationalHintCard(
                                    title = stringResource(R.string.polygon_tip_title),
                                    text = stringResource(R.string.polygon_tip_body),
                                    icon = Icons.Rounded.Lightbulb,
                                    useSecondaryTone = true
                                )
                            }
                        }
                    }

                    1 -> {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("properties_catalog_list"),
                            contentPadding = PaddingValues(Spacing.md),
                            verticalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            item(key = "convex_concave") {
                                ConvexVsConcaveCard()
                            }

                            item(key = "polygons_table_header") {
                                EducationalSectionHeader(
                                    title = "جدول کامل چندضلعی‌ها (۳ تا ۱۲ ضلعی)",
                                    subtitle = "مجموع زوایا، زاویه منتظم، تعداد قطرها و محور تقارن",
                                    icon = Icons.Rounded.Hexagon
                                )
                            }

                            items(ShapePropertiesCatalog.polygonsList, key = { "poly_${it.sides}" }) { poly ->
                                EducationalContentCard {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${poly.nameFa} (${poly.nameEn})",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Surface(
                                            shape = MaterialTheme.shapes.small,
                                            color = MaterialTheme.colorScheme.primaryContainer
                                        ) {
                                            Text(
                                                text = NumberFormatter.formatDigits("${poly.sides} ضلع", numberStyle),
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = NumberFormatter.formatDigits(
                                            "مجموع زوایای داخلی: ${poly.interiorSumDeg}°   •   تعداد قطرها: ${poly.diagonalsCount}   •   محور تقارن (منتظم): ${poly.regularSymmetryAxes}",
                                            numberStyle
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = NumberFormatter.formatDigits(
                                            "هر زاویه منتظم: داخلی ${poly.regularEachInteriorText}  |  خارجی ${poly.regularEachExteriorText}",
                                            numberStyle
                                        ),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = semantic.primaryText
                                    )
                                }
                            }

                            item(key = "quad_venn") {
                                QuadrilateralVennHierarchyCard()
                            }

                            items(ShapePropertiesCatalog.quadrilateralHierarchy, key = { "quad_${it.id}" }) { quad ->
                                EducationalContentCard {
                                    Text(
                                        text = "${quad.nameFa} (${quad.nameEn})",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = NumberFormatter.formatDigits(quad.definitionFa, numberStyle),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = NumberFormatter.formatDigits(quad.includesFa, numberStyle),
                                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                                        color = semantic.primaryText
                                    )
                                    quad.keyProperties.forEach { prop ->
                                        Text(
                                            text = "• ${NumberFormatter.formatDigits(prop, numberStyle)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(
                                        text = NumberFormatter.formatDigits("تقارن: ${quad.symmetryAxes}", numberStyle),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    quad.noteFa?.let { note ->
                                        EducationalHintCard(text = note, useSecondaryTone = true)
                                    }
                                }
                            }

                            item(key = "solids_header") {
                                EducationalSectionHeader(
                                    title = "ویژگی اجسام سه‌بعدی، گسترده و رابطه تکمیلی اویلر",
                                    subtitle = "وجه (F)، یال (E)، رأس (V)، مقطع‌ها و گسترده‌ها",
                                    icon = Icons.Rounded.ViewInAr
                                )
                            }

                            item(key = "solid_nets") {
                                SolidNetsDiagramCard()
                            }

                            items(ShapePropertiesCatalog.solidsList, key = { "solid_${it.id}" }) { solid ->
                                EducationalContentCard {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${solid.nameFa} (${solid.nameEn})",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Surface(
                                            shape = MaterialTheme.shapes.small,
                                            color = if (solid.isPolyhedron) semantic.infoContainer else MaterialTheme.colorScheme.secondaryContainer
                                        ) {
                                            Text(
                                                text = if (solid.isPolyhedron) "چندوجهی (اویلر تکمیلی)" else "دارای سطح خمیده",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (solid.isPolyhedron) semantic.onInfoContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                    if (solid.isPolyhedron) {
                                        Text(
                                            text = NumberFormatter.formatDigits(
                                                "وجه‌ها (F): ${solid.facesCount}   •   یال‌ها (E): ${solid.edgesCount}   •   رأس‌ها (V): ${solid.verticesCount}",
                                                numberStyle
                                            ),
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = semantic.primaryText
                                        )
                                    } else {
                                        Text(
                                            text = NumberFormatter.formatDigits(
                                                "قاعده/وجه تخت: ${solid.flatFacesCount}   •   سطح خمیده: ${solid.curvedSurfacesCount}   •   رأس: ${solid.verticesCount}",
                                                numberStyle
                                            ),
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = semantic.primaryText
                                        )
                                    }
                                    Text(
                                        text = "قاعده: ${solid.baseShapeFa}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "گسترده (Net): ${solid.netDescriptionFa}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "مقطع‌های صفحه‌ای: ${solid.crossSectionsFa}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    MathFormulaContainer(
                                        expression = solid.eulerCheckText,
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                        contentColor = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    2 -> {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("properties_comparison_list"),
                            contentPadding = PaddingValues(Spacing.md),
                            verticalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            item(key = "identifier") {
                                InteractiveShapeIdentifierCard()
                            }

                            item(key = "cmp_header") {
                                Text(
                                    text = "۶ مقایسه کلیدی شکل‌های هندسی",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            items(ShapePropertiesCatalog.comparisons, key = { it.id }) { cmp ->
                                EducationalContentCard {
                                    Text(
                                        text = cmp.titleFa,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "شباهت‌ها (${cmp.leftNameFa} و ${cmp.rightNameFa}):",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = semantic.success
                                    )
                                    cmp.similarities.forEach { sim ->
                                        Text(
                                            text = "✓ ${NumberFormatter.formatDigits(sim, numberStyle)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Text(
                                        text = "تفاوت‌ها:",
                                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                        color = semantic.primaryText,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                    cmp.differences.forEach { (aspect, detail) ->
                                        Surface(
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = MaterialTheme.shapes.small,
                                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                        ) {
                                            Column(modifier = Modifier.padding(8.dp)) {
                                                Text(
                                                    text = aspect,
                                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = NumberFormatter.formatDigits(detail, numberStyle),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                    EducationalHintCard(
                                        text = cmp.keyTakeawayFa,
                                        useSecondaryTone = true
                                    )
                                }
                            }
                        }
                    }

                    3 -> {
                        SharedDynamicPracticeList(
                            moduleKey = ShapePropertiesTemplates.MODULE_KEY,
                            templates = ShapePropertiesTemplates.templates
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FormulaRow(
    label: String,
    expression: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            MathFormulaContainer(
                expression = expression,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            )
        }
    }
}
