package com.r.m.f.r.feature.reference.units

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.SyncAlt
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.MeasurementConversionResult
import com.r.m.f.r.core.math.MeasurementConverterEngine
import com.r.m.f.r.core.math.MeasurementDimension
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors

private data class QuickConversionPreset(
    val dimension: MeasurementDimension,
    val fromId: String,
    val toId: String,
    val value: String,
    val labelFa: String
)

private val QUICK_CONVERSION_PRESETS = listOf(
    QuickConversionPreset(MeasurementDimension.LENGTH, "km", "m", "2.5", "2.5 km → m"),
    QuickConversionPreset(MeasurementDimension.MASS, "kg", "g", "1.75", "1.75 kg → g"),
    QuickConversionPreset(MeasurementDimension.TIME, "h", "s", "1.5", "1.5 ساعت → ثانیه"),
    QuickConversionPreset(MeasurementDimension.AREA, "hectare", "m2", "2", "2 هکتار → m²"),
    QuickConversionPreset(MeasurementDimension.VOLUME_CAPACITY, "m3", "L", "1.2", "1.2 m³ → لیتر"),
    QuickConversionPreset(MeasurementDimension.ANGLE, "deg", "rad", "180", "180° → رادیان"),
    QuickConversionPreset(MeasurementDimension.TEMPERATURE, "C", "F", "100", "100°C → °F"),
    QuickConversionPreset(MeasurementDimension.SPEED, "km_h", "m_s", "72", "72 km/h → m/s"),
    QuickConversionPreset(MeasurementDimension.DENSITY, "g_cm3", "kg_m3", "1", "1 g/cm³ → kg/m³")
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MeasurementConverterTab(
    initialDimension: MeasurementDimension = MeasurementDimension.LENGTH,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    var selectedDimension by rememberSaveable { mutableStateOf(initialDimension) }
    val unitsInDimension = remember(selectedDimension) { MeasurementConverterEngine.unitsFor(selectedDimension) }

    var fromUnitId by rememberSaveable { mutableStateOf(unitsInDimension.getOrNull(unitsInDimension.size - 2)?.id ?: unitsInDimension.first().id) }
    var toUnitId by rememberSaveable { mutableStateOf(unitsInDimension.last().id) }
    var inputText by rememberSaveable { mutableStateOf("1") }

    // Ensure valid unit IDs when switching dimension
    if (unitsInDimension.none { it.id == fromUnitId }) {
        fromUnitId = unitsInDimension.first().id
    }
    if (unitsInDimension.none { it.id == toUnitId }) {
        toUnitId = unitsInDimension.getOrNull(1)?.id ?: unitsInDimension.first().id
    }

    val result = remember(inputText, fromUnitId, toUnitId) {
        MeasurementConverterEngine.convert(inputText, fromUnitId, toUnitId)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("unit_converter_list"),
        contentPadding = PaddingValues(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        item(key = "conv_header") {
            EducationalSectionHeader(
                title = "مبدل دقیق و کاملاً آفلاین یکاها",
                subtitle = "تبدیل دقیق با نمایش فرمول و ضریب؛ تبدیل بین دو کمیت ناسازگار (مانند متر به کیلوگرم) مسدود می‌شود.",
                icon = Icons.Rounded.SyncAlt
            )
        }

        item(key = "quick_presets") {
            EducationalContentCard {
                Text(
                    text = "نمونه‌های سریع آماده",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    QUICK_CONVERSION_PRESETS.forEach { preset ->
                        FilterChip(
                            selected = selectedDimension == preset.dimension &&
                                fromUnitId == preset.fromId &&
                                toUnitId == preset.toId &&
                                inputText == preset.value,
                            onClick = {
                                selectedDimension = preset.dimension
                                fromUnitId = preset.fromId
                                toUnitId = preset.toId
                                inputText = preset.value
                            },
                            label = { Text(NumberFormatter.formatDigits(preset.labelFa, numberStyle)) },
                            modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                        )
                    }
                }
            }
        }

        item(key = "dimension_selector") {
            EducationalContentCard {
                Text(
                    text = "۱. انتخاب کمیت فیزیکی",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MeasurementDimension.entries.forEach { dim ->
                        FilterChip(
                            selected = selectedDimension == dim,
                            onClick = {
                                selectedDimension = dim
                                val nextUnits = MeasurementConverterEngine.unitsFor(dim)
                                fromUnitId = nextUnits.first().id
                                toUnitId = nextUnits.getOrNull(1)?.id ?: nextUnits.first().id
                                inputText = if (dim == MeasurementDimension.TEMPERATURE) "25" else "1"
                            },
                            label = { Text(dim.titleFa) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("conv_dim_${dim.id}")
                        )
                    }
                }
            }
        }

        item(key = "unit_pickers_and_input") {
            EducationalContentCard {
                Text(
                    text = "۲. مقدار و یکاهای مبدأ / مقصد",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )

                NumericInputField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    label = if (selectedDimension == MeasurementDimension.TEMPERATURE) {
                        "مقدار عددی دما (اعداد منفی تا صفر مطلق مجاز است)"
                    } else {
                        "مقدار عددی (مثبت یا صفر، فارسی یا انگلیسی)"
                    },
                    keyboardType = if (selectedDimension == MeasurementDimension.TEMPERATURE) {
                        KeyboardType.Text
                    } else {
                        KeyboardType.Decimal
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("unit_converter_input")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    if (selectedDimension == MeasurementDimension.TEMPERATURE) {
                        OutlinedButton(
                            onClick = {
                                inputText = if (inputText.startsWith("-")) inputText.drop(1) else "-$inputText"
                            },
                            modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                        ) {
                            Text("علامت ±")
                        }
                    }
                    Button(
                        onClick = {
                            val oldFrom = fromUnitId
                            fromUnitId = toUnitId
                            toUnitId = oldFrom
                        },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("unit_converter_swap")
                    ) {
                        Icon(Icons.Rounded.SwapHoriz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Text("جابه‌جایی دو یکا", modifier = Modifier.padding(start = 6.dp))
                    }
                    OutlinedButton(
                        onClick = { inputText = "" },
                        modifier = Modifier
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("unit_converter_clear")
                    ) {
                        Icon(Icons.Rounded.Clear, contentDescription = "پاک کردن", modifier = Modifier.size(18.dp))
                    }
                }

                Text(
                    text = "از یکای مبدأ:",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    unitsInDimension.forEach { u ->
                        FilterChip(
                            selected = fromUnitId == u.id,
                            onClick = { fromUnitId = u.id },
                            label = { Text("${u.nameFa} (${u.symbol})") },
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("conv_from_${u.id}")
                        )
                    }
                }

                Text(
                    text = "به یکای مقصد:",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    unitsInDimension.forEach { u ->
                        FilterChip(
                            selected = toUnitId == u.id,
                            onClick = { toUnitId = u.id },
                            label = { Text("${u.nameFa} (${u.symbol})") },
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("conv_to_${u.id}")
                        )
                    }
                }
            }
        }

        item(key = "conv_result") {
            when (result) {
                is MeasurementConversionResult.Error -> {
                    EducationalHintCard(
                        title = "ورودی نامعتبر",
                        text = result.messageFa,
                        icon = Icons.Rounded.Info
                    )
                }
                is MeasurementConversionResult.Success -> {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        EducationalResultCard(
                            label = "نتیجه تبدیل دقیق",
                            result = "${result.outputFormatted} ${result.toUnit.symbol}",
                            subtitle = "${result.inputFormatted} ${result.fromUnit.symbol} = ${result.outputFormatted} ${result.toUnit.symbol}",
                            modifier = Modifier.testTag("unit_converter_result")
                        )
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(Spacing.md),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "فرمول و توضیح تبدیل:",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                MathFormulaContainer(expression = result.formulaLtr)
                                Text(
                                    text = NumberFormatter.formatDigits(result.stepExplanationFa, numberStyle),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        result.educationalWarningFa?.let { warn ->
                            EducationalHintCard(
                                title = "نکته دقت علمی / تقویمی",
                                text = warn,
                                useSecondaryTone = true
                            )
                        }
                    }
                }
            }
        }
    }
}
