package com.r.m.f.r.feature.reference.units

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.SyncAlt
import androidx.compose.material3.FilterChip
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
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.MeasurementDimension
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalIsDarkTheme
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList

@Composable
fun MeasurementUnitsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf("مرجع یکاها", "مبدل دقیق", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var converterDimension by rememberSaveable { mutableStateOf(MeasurementDimension.LENGTH) }
    var selectedTier by rememberSaveable { mutableStateOf<ReferenceTier?>(null) }

    val visibleCategories = remember(selectedTier) {
        if (selectedTier == null) {
            ExpandedUnitsCatalog.categories
        } else {
            ExpandedUnitsCatalog.categories.filter { it.tier == selectedTier }
        }
    }

    EducationalPageScaffold(
        title = stringResource(R.string.units_title),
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
                        modifier = Modifier.testTag("units_tab_$index")
                    )
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> {
                        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                            val columnCount = when {
                                maxWidth >= 900.dp -> 2
                                else -> 1
                            }

                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .testTag("units_list"),
                                contentPadding = PaddingValues(Spacing.md),
                                verticalArrangement = Arrangement.spacedBy(Spacing.md)
                            ) {
                                item(key = "header") {
                                    EducationalSectionHeader(
                                        title = stringResource(R.string.units_title),
                                        subtitle = stringResource(R.string.units_subtitle),
                                        icon = Icons.Rounded.Straighten,
                                        badgeText = "${ExpandedUnitsCatalog.categories.size} کمیت کامل"
                                    )
                                }

                                item(key = "tier_filter") {
                                    Row(
                                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                                    ) {
                                        FilterChip(
                                            selected = selectedTier == null,
                                            onClick = { selectedTier = null },
                                            label = { Text("همه سطوح (${ExpandedUnitsCatalog.categories.size})") },
                                            modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                                        )
                                        ReferenceTier.entries.forEach { tier ->
                                            FilterChip(
                                                selected = selectedTier == tier,
                                                onClick = {
                                                    selectedTier = if (selectedTier == tier) null else tier
                                                },
                                                label = { Text(tier.titleFa) },
                                                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                                            )
                                        }
                                    }
                                }

                                if (columnCount > 1) {
                                    val rows = visibleCategories.chunked(columnCount)
                                    items(rows, key = { row -> row.joinToString("_") { it.id } }) { rowItems ->
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                                        ) {
                                            rowItems.forEach { category ->
                                                ExpandedUnitCategoryCard(
                                                    category = category,
                                                    onOpenConverter = { dim ->
                                                        converterDimension = dim
                                                        selectedTab = 1
                                                    },
                                                    modifier = Modifier
                                                        .weight(1f)
                                                        .testTag("unit_card_${category.id}")
                                                )
                                            }
                                            repeat(columnCount - rowItems.size) {
                                                Column(modifier = Modifier.weight(1f)) {}
                                            }
                                        }
                                    }
                                } else {
                                    items(visibleCategories, key = { it.id }) { category ->
                                        ExpandedUnitCategoryCard(
                                            category = category,
                                            onOpenConverter = { dim ->
                                                converterDimension = dim
                                                selectedTab = 1
                                            },
                                            modifier = Modifier.testTag("unit_card_${category.id}")
                                        )
                                    }
                                }

                                item(key = "comparison_tip") {
                                    EducationalHintCard(
                                        title = stringResource(R.string.units_tip_title),
                                        text = stringResource(R.string.units_tip_body),
                                        icon = Icons.Rounded.Lightbulb
                                    )
                                }
                            }
                        }
                    }

                    1 -> {
                        MeasurementConverterTab(
                            initialDimension = converterDimension
                        )
                    }

                    2 -> {
                        SharedDynamicPracticeList(
                            moduleKey = MeasurementPracticeTemplates.MODULE_KEY,
                            templates = MeasurementPracticeTemplates.templates
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExpandedUnitCategoryCard(
    category: ExpandedMeasurementCategory,
    onOpenConverter: (MeasurementDimension) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    EducationalContentCard(
        modifier = modifier,
        borderColor = category.swatch.content(isDark).copy(alpha = 0.35f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = category.swatch.container(isDark)
                ) {
                    Icon(
                        imageVector = category.icon,
                        contentDescription = null,
                        tint = category.swatch.content(isDark),
                        modifier = Modifier
                            .padding(8.dp)
                            .size(22.dp)
                    )
                }
                Text(
                    text = category.titleFa,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Text(
                    text = category.tier.badgeFa,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }

        Text(
            text = NumberFormatter.formatDigits(category.baseUnitNoteFa, numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = semantic.primaryText
        )

        MathFormulaContainer(
            expression = category.ladderStepsSummary,
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.primary
        )

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            category.unitsOrdered.forEachIndexed { idx, row ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = Spacing.sm, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = NumberFormatter.formatDigits("${idx + 1}. ${row.nameFa} (${row.symbol})", numberStyle),
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = NumberFormatter.formatDigits(row.relationToNextOrBase, numberStyle),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = "مثال لمسی: ${NumberFormatter.formatDigits(row.everydayExampleFa, numberStyle)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        EducationalHintCard(
            title = "اشتباه رایج",
            text = category.commonMistakeFa,
            useSecondaryTone = true
        )

        category.precisionNoteFa?.let { note ->
            EducationalHintCard(
                title = "نکته دقت",
                text = note
            )
        }

        OutlinedButton(
            onClick = { onOpenConverter(category.converterDimension) },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = Spacing.minTouchTarget)
        ) {
            Icon(Icons.Rounded.SyncAlt, contentDescription = null, modifier = Modifier.size(18.dp))
            Text(
                text = "تبدیل سریع در مبدل دقیق",
                modifier = Modifier.padding(start = 6.dp)
            )
        }
    }
}
