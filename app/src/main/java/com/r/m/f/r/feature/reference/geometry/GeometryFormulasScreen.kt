package com.r.m.f.r.feature.reference.geometry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.FormulaDisplayCard
import com.r.m.f.r.core.components.GeometryDiagramCard
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.theme.CategorySwatches

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GeometryFormulasScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allShapes = GeometryCatalog.shapes
    var selectedShapeId by rememberSaveable { mutableStateOf<String?>(null) }
    val visibleShapes = if (selectedShapeId == null) {
        allShapes
    } else {
        allShapes.filter { it.id == selectedShapeId }
    }

    val perimeterLabel = stringResource(R.string.geometry_perimeter_label)
    val areaLabel = stringResource(R.string.geometry_area_label)
    val surfaceAreaLabel = stringResource(R.string.geometry_surface_area_label)
    val volumeLabel = stringResource(R.string.geometry_volume_label)

    EducationalPageScaffold(
        title = stringResource(R.string.geometry_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useTwoColumns = maxWidth >= 680.dp && visibleShapes.size > 1
            val rows = if (useTwoColumns) visibleShapes.chunked(2) else emptyList()

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("geometry_list"),
                contentPadding = PaddingValues(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                item(key = "header") {
                    EducationalSectionHeader(
                        title = stringResource(R.string.geometry_title),
                        subtitle = stringResource(R.string.geometry_subtitle),
                        icon = Icons.Rounded.Category,
                        badgeText = "6 شکل"
                    )
                }

                item(key = "filter_chips") {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        FilterChip(
                            selected = selectedShapeId == null,
                            onClick = { selectedShapeId = null },
                            label = { Text(stringResource(R.string.geometry_all_shapes)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("geometry_filter_all")
                        )
                        allShapes.forEach { shape ->
                            FilterChip(
                                selected = selectedShapeId == shape.id,
                                onClick = {
                                    selectedShapeId = if (selectedShapeId == shape.id) null else shape.id
                                },
                                label = { Text(shape.nameFa) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier
                                    .heightIn(min = Spacing.minTouchTarget)
                                    .testTag("geometry_filter_${shape.id}")
                            )
                        }
                    }
                }

                if (useTwoColumns) {
                    items(rows, key = { row -> row.joinToString("_") { it.id } }) { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            pair.forEach { shape ->
                                ShapeFormulaCard(
                                    shape = shape,
                                    perimeterLabel = perimeterLabel,
                                    areaLabel = areaLabel,
                                    surfaceAreaLabel = surfaceAreaLabel,
                                    volumeLabel = volumeLabel,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Column(modifier = Modifier.weight(1f)) {}
                            }
                        }
                    }
                } else {
                    items(visibleShapes, key = { it.id }) { shape ->
                        ShapeFormulaCard(
                            shape = shape,
                            perimeterLabel = perimeterLabel,
                            areaLabel = areaLabel,
                            surfaceAreaLabel = surfaceAreaLabel,
                            volumeLabel = volumeLabel
                        )
                    }
                }

                item(key = "pi_hint") {
                    EducationalHintCard(
                        text = stringResource(R.string.geometry_pi_note),
                        icon = Icons.Rounded.Lightbulb,
                        useSecondaryTone = true
                    )
                }
            }
        }
    }
}

@Composable
private fun ShapeFormulaCard(
    shape: GeometryShapeSpec,
    perimeterLabel: String,
    areaLabel: String,
    surfaceAreaLabel: String,
    volumeLabel: String,
    modifier: Modifier = Modifier
) {
    GeometryDiagramCard(
        title = shape.nameFa,
        dimensionLabel = shape.dimensionLabel,
        swatch = shape.swatch,
        legendItems = shape.legendItems,
        modifier = modifier.testTag("geometry_card_${shape.id}"),
        diagram = {
            GeometryShapeDiagram(
                shapeType = shape.type,
                shapeName = shape.nameFa,
                swatch = shape.swatch
            )
        },
        formulas = {
            shape.perimeter?.let { perimeter ->
                FormulaDisplayCard(
                    label = perimeterLabel,
                    persianFormula = perimeter.persianFormula,
                    symbolicFormula = perimeter.symbolicFormula,
                    swatch = CategorySwatches.Rose
                )
            }
            shape.area?.let { area ->
                FormulaDisplayCard(
                    label = shape.areaLabelOverride ?: if (shape.isThreeDimensional) surfaceAreaLabel else areaLabel,
                    persianFormula = area.persianFormula,
                    symbolicFormula = area.symbolicFormula,
                    swatch = CategorySwatches.Teal
                )
            }
            shape.volume?.let { volume ->
                FormulaDisplayCard(
                    label = volumeLabel,
                    persianFormula = volume.persianFormula,
                    symbolicFormula = volume.symbolicFormula,
                    swatch = CategorySwatches.Plum
                )
            }
            shape.note?.let { note ->
                EducationalHintCard(
                    text = note,
                    modifier = Modifier
                )
            }
        }
    )
}
