package com.r.m.f.r.feature.reference.polygons

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Hexagon
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PolygonPropertiesScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current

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
