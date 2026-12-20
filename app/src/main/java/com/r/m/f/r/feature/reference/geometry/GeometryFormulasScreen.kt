package com.r.m.f.r.feature.reference.geometry

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.FormulaDisplayCard
import com.r.m.f.r.core.components.GeometryDiagramCard
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.ExplorerShapeId
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GeometryFormulasScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf("فرمول‌ها و شکل‌ها", "کاوشگر تعاملی", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var explorerTargetShape by rememberSaveable { mutableStateOf(ExplorerShapeId.SQUARE) }

    val allShapes = ExpandedGeometryCatalog.allShapes
    var selectedGroup by rememberSaveable { mutableStateOf<GeometryGroup?>(null) }
    var selectedShapeId by rememberSaveable { mutableStateOf<String?>(null) }

    val groupFiltered = remember(selectedGroup) {
        if (selectedGroup == null) allShapes else allShapes.filter { it.group == selectedGroup }
    }
    val visibleShapes = remember(groupFiltered, selectedShapeId) {
        if (selectedShapeId == null) groupFiltered else groupFiltered.filter { it.id == selectedShapeId }
    }

    EducationalPageScaffold(
        title = stringResource(R.string.geometry_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TabRow(
                selectedTabIndex = selectedTab.coerceIn(0, tabs.lastIndex),
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, maxLines = 1) },
                        modifier = Modifier.testTag("geometry_tab_$index")
                    )
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> {
                        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                            val useTwoColumns = maxWidth >= 700.dp && visibleShapes.size > 1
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
                                        badgeText = "${allShapes.size} شکل کامل"
                                    )
                                }

                                item(key = "group_filter") {
                                    Row(
                                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                                    ) {
                                        FilterChip(
                                            selected = selectedGroup == null,
                                            onClick = {
                                                selectedGroup = null
                                                selectedShapeId = null
                                            },
                                            label = { Text("همه گروه‌ها") },
                                            modifier = Modifier
                                                .heightIn(min = Spacing.minTouchTarget)
                                                .testTag("geometry_group_all")
                                        )
                                        GeometryGroup.entries.forEach { group ->
                                            FilterChip(
                                                selected = selectedGroup == group,
                                                onClick = {
                                                    selectedGroup = if (selectedGroup == group) null else group
                                                    selectedShapeId = null
                                                },
                                                label = { Text(group.titleFa) },
                                                modifier = Modifier
                                                    .heightIn(min = Spacing.minTouchTarget)
                                                    .testTag("geometry_group_${group.name.lowercase()}")
                                            )
                                        }
                                    }
                                }

                                item(key = "shape_chips") {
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
                                        groupFiltered.forEach { shape ->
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
                                                RichShapeFormulaCard(
                                                    shape = shape,
                                                    onOpenExplorer = { target ->
                                                        explorerTargetShape = target
                                                        selectedTab = 1
                                                    },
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
                                        RichShapeFormulaCard(
                                            shape = shape,
                                            onOpenExplorer = { target ->
                                                explorerTargetShape = target
                                                selectedTab = 1
                                            }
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

                    1 -> {
                        GeometryExplorerTab(
                            initialShape = explorerTargetShape
                        )
                    }

                    2 -> {
                        SharedDynamicPracticeList(
                            moduleKey = GeometryPracticeTemplates.MODULE_KEY,
                            templates = GeometryPracticeTemplates.templates
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RichShapeFormulaCard(
    shape: RichGeometryShapeSpec,
    onOpenExplorer: (ExplorerShapeId) -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    GeometryDiagramCard(
        title = "${shape.nameFa} (${shape.nameEn})",
        dimensionLabel = shape.dimensionLabel,
        swatch = shape.swatch,
        legendItems = shape.legendItems,
        modifier = modifier.testTag("geometry_card_${shape.id}"),
        diagram = {
            UnifiedGeometryDiagram(
                shapeKey = shape.id,
                shapeName = shape.nameFa,
                swatch = shape.swatch
            )
        },
        formulas = {
            Text(
                text = NumberFormatter.formatDigits(shape.definitionFa, numberStyle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            shape.formulas.forEach { formula ->
                FormulaDisplayCard(
                    label = "${formula.labelFa}  •  ${formula.unitTag}",
                    persianFormula = formula.persianFormula,
                    symbolicFormula = formula.symbolicFormula,
                    swatch = formula.swatch
                )
            }

            if (shape.propertiesFa.isNotEmpty()) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.sm),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "ویژگی‌های کلیدی:",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = semantic.primaryText
                        )
                        shape.propertiesFa.forEach { prop ->
                            Text(
                                text = "• ${NumberFormatter.formatDigits(prop, numberStyle)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            EducationalHintCard(
                title = "مثال حل‌شده",
                text = shape.solvedExampleFa
            )

            EducationalHintCard(
                title = "خطای رایج",
                text = shape.commonMistakeFa,
                useSecondaryTone = true
            )

            shape.extraNoteFa?.let { note ->
                EducationalHintCard(text = note)
            }

            shape.explorerShapeId?.let { explorerId ->
                OutlinedButton(
                    onClick = { onOpenExplorer(explorerId) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = Spacing.minTouchTarget)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Calculate,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "محاسبه با اعداد دلخواه در کاوشگر",
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }
    )
}
