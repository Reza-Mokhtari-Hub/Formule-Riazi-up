package com.r.m.f.r.feature.reference.units

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MeasurementUnitCard
import com.r.m.f.r.core.design.Spacing

@Composable
fun MeasurementUnitsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = MeasurementUnitsCatalog.categories
    val orderLabel = stringResource(R.string.units_order_hint)

    EducationalPageScaffold(
        title = stringResource(R.string.units_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val columnCount = when {
                maxWidth >= 900.dp -> 3
                maxWidth >= 600.dp -> 2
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
                        badgeText = "6 کمیت"
                    )
                }

                if (columnCount > 1) {
                    val rows = categories.chunked(columnCount)
                    items(rows, key = { row -> row.joinToString("_") { it.id } }) { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                        ) {
                            rowItems.forEach { category ->
                                MeasurementUnitCard(
                                    categoryTitle = category.titleFa,
                                    icon = category.icon,
                                    units = category.unitsSmallestToLargest,
                                    orderLabel = orderLabel,
                                    swatch = category.swatch,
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
                    items(categories, key = { it.id }) { category ->
                        MeasurementUnitCard(
                            categoryTitle = category.titleFa,
                            icon = category.icon,
                            units = category.unitsSmallestToLargest,
                            orderLabel = orderLabel,
                            swatch = category.swatch,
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
}
