package com.r.m.f.r.feature.reference.geometry

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.ExplorerShapeId
import com.r.m.f.r.core.math.GeometryCalcUnit
import com.r.m.f.r.core.math.GeometryCalculationResult
import com.r.m.f.r.core.math.GeometryMathEngine
import com.r.m.f.r.core.math.PiMode
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GeometryExplorerTab(
    initialShape: ExplorerShapeId = ExplorerShapeId.SQUARE,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    var selectedShape by rememberSaveable { mutableStateOf(initialShape) }
    var piMode by rememberSaveable { mutableStateOf(PiMode.SCHOOL_3_14) }
    var unit by rememberSaveable { mutableStateOf(GeometryCalcUnit.CM) }

    val inputSpecs = remember(selectedShape) { GeometryMathEngine.inputSpecsFor(selectedShape) }
    val rawInputs = remember(selectedShape) {
        mutableStateMapOf<String, String>().apply {
            inputSpecs.forEach { put(it.key, it.defaultValue) }
        }
    }
    var submittedVersion by remember(selectedShape) { mutableStateOf(0) }

    val result = remember(selectedShape, submittedVersion, piMode, unit) {
        GeometryMathEngine.calculate(selectedShape, rawInputs.toMap(), piMode, unit)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("geometry_explorer_list"),
        contentPadding = PaddingValues(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        item(key = "explorer_header") {
            EducationalSectionHeader(
                title = "کاوشگر و محاسبه‌گر تعاملی هندسه",
                subtitle = "شکل دوبعدی، سه‌بعدی یا مرکب را انتخاب کنید، اندازه‌ها را وارد نمایید و محیط، مساحت و حجم را با یکاهای دقیق ببینید.",
                icon = Icons.Rounded.Calculate,
                badgeText = "${ExplorerShapeId.entries.size} شکل"
            )
        }

        item(key = "shape_selector") {
            EducationalContentCard {
                Text(
                    text = "انتخاب شکل هندسی",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                val categories = ExplorerShapeId.entries.groupBy { it.categoryFa }
                categories.forEach { (category, shapesInCat) ->
                    Text(
                        text = category,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = semantic.primaryText,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        shapesInCat.forEach { shape ->
                            FilterChip(
                                selected = selectedShape == shape,
                                onClick = { selectedShape = shape },
                                label = { Text(shape.titleFa) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier
                                    .heightIn(min = Spacing.minTouchTarget)
                                    .testTag("explorer_shape_${shape.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        }

        item(key = "diagram_and_inputs") {
            EducationalContentCard {
                Text(
                    text = selectedShape.titleFa,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    UnifiedGeometryDiagram(
                        shapeKey = selectedShape.diagramKey(),
                        shapeName = selectedShape.titleFa,
                        swatch = CategorySwatches.Rose,
                        modifier = Modifier.padding(Spacing.xs)
                    )
                }

                // Unit selector
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "یکای اندازه:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    GeometryCalcUnit.entries.forEach { u ->
                        FilterChip(
                            selected = unit == u,
                            onClick = { unit = u },
                            label = { Text("${u.labelFa} (${u.symbolEn})") },
                            modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                        )
                    }
                }

                if (selectedShape.usesPi) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "مقدار π:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        PiMode.entries.forEach { mode ->
                            FilterChip(
                                selected = piMode == mode,
                                onClick = { piMode = mode },
                                label = { Text(NumberFormatter.formatDigits(mode.labelFa, numberStyle)) },
                                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                            )
                        }
                    }
                }

                inputSpecs.forEach { spec ->
                    NumericInputField(
                        value = rawInputs[spec.key].orEmpty(),
                        onValueChange = {
                            rawInputs[spec.key] = it
                            submittedVersion++
                        },
                        label = spec.labelFa,
                        keyboardType = KeyboardType.Decimal,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("explorer_input_${spec.key}")
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    Button(
                        onClick = { submittedVersion++ },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("explorer_calculate_button")
                    ) {
                        Text("محاسبه دقیق")
                    }
                    OutlinedButton(
                        onClick = {
                            inputSpecs.forEach { rawInputs[it.key] = it.defaultValue }
                            submittedVersion++
                        },
                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                    ) {
                        Text("مقادیر نمونه")
                    }
                }
            }
        }

        item(key = "results") {
            when (result) {
                is GeometryCalculationResult.Error -> {
                    EducationalHintCard(
                        title = "بررسی ورودی",
                        text = result.messageFa,
                        icon = Icons.Rounded.Info
                    )
                }
                is GeometryCalculationResult.Success -> {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        result.metrics.forEach { metric ->
                            val valueStr = "${metric.exactOrRoundedValue} ${metric.unitSuffix}"
                            EducationalResultCard(
                                label = metric.labelFa,
                                result = valueStr,
                                subtitle = "${metric.formulaLtr}   |   ${metric.stepNote}"
                            )
                        }
                        if (result.steps.isNotEmpty() || result.educationalNote != null) {
                            EducationalHintCard(
                                title = "توضیح و نکته آموزشی",
                                text = (result.steps + listOfNotNull(result.educationalNote)).joinToString("\n• ", prefix = "• "),
                                useSecondaryTone = true
                            )
                        }
                    }
                }
            }
        }
    }
}
