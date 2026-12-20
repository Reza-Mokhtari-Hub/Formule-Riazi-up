package com.r.m.f.r.feature.reference.polygons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.theme.LocalSemanticColors

@Composable
fun ConvexVsConcaveCard(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme
    val semantic = LocalSemanticColors.current

    EducationalContentCard(modifier = modifier) {
        Text(
            text = "تفاوت چندضلعی محدب (Convex) و مقعر (Concave)",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = colorScheme.onSurface
        )
        Text(
            text = "در چندضلعی محدب تمام زوایای داخلی کمتر از 180° است و همه قطرها داخل شکل می‌افتند. در چندضلعی مقعر حداقل یک زاویه داخلی بزرگ‌تر از 180° است و بخشی از یک قطر بیرون شکل می‌افتد.",
            style = MaterialTheme.typography.bodySmall,
            color = colorScheme.onSurfaceVariant
        )

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(144.dp)
                    .semantics { contentDescription = "مقایسه چندضلعی محدب و مقعر" }
            ) {
                val leftCx = size.width * 0.27f
                val rightCx = size.width * 0.73f
                val cy = size.height * 0.50f
                val r = minOf(size.width * 0.19f, size.height * 0.36f)

                // Convex pentagon on left
                val cPts = listOf(
                    Offset(leftCx, cy - r),
                    Offset(leftCx + r * 0.95f, cy - r * 0.25f),
                    Offset(leftCx + r * 0.62f, cy + r * 0.85f),
                    Offset(leftCx - r * 0.62f, cy + r * 0.85f),
                    Offset(leftCx - r * 0.95f, cy - r * 0.25f)
                )
                val cPath = Path().apply {
                    moveTo(cPts[0].x, cPts[0].y)
                    cPts.drop(1).forEach { lineTo(it.x, it.y) }
                    close()
                }
                drawPath(cPath, semantic.successContainer)
                drawPath(cPath, semantic.success, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
                // Internal diagonal stays inside
                drawLine(semantic.success, cPts[4], cPts[1], 1.8.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))

                // Concave arrow-like pentagon on right
                val vPts = listOf(
                    Offset(rightCx, cy - r),
                    Offset(rightCx + r * 0.95f, cy - r * 0.30f),
                    Offset(rightCx + r * 0.15f, cy + r * 0.05f), // indented >180° vertex
                    Offset(rightCx + r * 0.65f, cy + r * 0.90f),
                    Offset(rightCx - r * 0.85f, cy + r * 0.45f)
                )
                val vPath = Path().apply {
                    moveTo(vPts[0].x, vPts[0].y)
                    vPts.drop(1).forEach { lineTo(it.x, it.y) }
                    close()
                }
                drawPath(vPath, colorScheme.errorContainer)
                drawPath(vPath, colorScheme.error, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
                // Diagonal passing OUTSIDE between vertex 1 and 3!
                drawLine(colorScheme.error, vPts[1], vPts[3], 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
                drawCircle(colorScheme.error, 4.dp.toPx(), vPts[2])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "چپ: محدب (قطرها داخل)",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = semantic.success
            )
            Text(
                text = "راست: مقعر (قطرِ خط‌چین بیرون)",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = colorScheme.error
            )
        }
    }
}

@Composable
fun QuadrilateralVennHierarchyCard(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme
    val semantic = LocalSemanticColors.current

    EducationalContentCard(modifier = modifier) {
        Text(
            text = "نمودار سلسله‌مراتب فراگیر چهارضلعی‌ها (بدون خطای انحصار)",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = colorScheme.onSurface
        )
        Text(
            text = "در هندسه استاندارد، مربع هم در خانواده مستطیل قرار دارد و هم در خانواده لوزی! هر خانواده پایین‌تر تمام ویژگی‌های خانواده‌های بالاتر را به ارث می‌برد.",
            style = MaterialTheme.typography.bodySmall,
            color = colorScheme.onSurfaceVariant
        )

        // Nested Venn-like visual hierarchy cards
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            color = colorScheme.surfaceContainerLow,
            border = BorderStroke(1.5.dp, colorScheme.outline)
        ) {
            Column(
                modifier = Modifier.padding(Spacing.sm),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "چهارضلعی (مجموع زوایا = 360°)",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = colorScheme.onSurface
                )
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = semantic.infoContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.2.dp, semantic.info)
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.sm),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "متوازی‌الاضلاع (۲ جفت ضلع موازی — زیرمجموعه ذوزنقه در تعریف فراگیر)",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = semantic.onInfoContainer
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.small,
                                color = colorScheme.primaryContainer,
                                border = BorderStroke(1.dp, colorScheme.primary)
                            ) {
                                Text(
                                    text = "مستطیل\n(۴ زاویه 90°)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.small,
                                color = colorScheme.secondaryContainer,
                                border = BorderStroke(1.dp, colorScheme.secondary)
                            ) {
                                Text(
                                    text = "لوزی\n(۴ ضلع برابر)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.small,
                            color = semantic.successContainer,
                            border = BorderStroke(1.5.dp, semantic.success)
                        ) {
                            Text(
                                text = "مربع (تلاقی مستطیل ∩ لوزی: هم ۴ ضلع برابر و هم ۴ زاویه 90°)",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = semantic.onSuccessContainer,
                                modifier = Modifier.padding(Spacing.xs)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SolidNetsDiagramCard(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme
    val primary = colorScheme.primary
    val fill = colorScheme.primaryContainer.copy(alpha = 0.55f)
    val secondaryFill = colorScheme.secondaryContainer.copy(alpha = 0.65f)
    val secondary = colorScheme.secondary

    EducationalContentCard(modifier = modifier) {
        Text(
            text = "نمودار گسترده (Net) اجسام سه‌بعدی",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = colorScheme.onSurface
        )
        Text(
            text = "چپ: گسترده مکعب (۶ مربع)  •  وسط: گسترده هرم مربع (۱ مربع + ۴ مثلث)  •  راست: گسترده استوانه (۱ مستطیل + ۲ دایره)",
            style = MaterialTheme.typography.bodySmall,
            color = colorScheme.onSurfaceVariant
        )
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp)
                    .semantics { contentDescription = "گسترده مکعب، هرم و استوانه" }
            ) {
                val cell = minOf(size.width * 0.06f, size.height * 0.22f)
                // 1. Cube cross net on left
                val cX = size.width * 0.16f
                val cY = size.height * 0.50f
                val offsets = listOf(0 to -1, -1 to 0, 0 to 0, 1 to 0, 0 to 1, 0 to 2)
                offsets.forEach { (ox, oy) ->
                    val tl = Offset(cX + ox * cell - cell / 2f, cY + oy * cell - cell / 2f)
                    drawRect(fill, tl, Size(cell, cell))
                    drawRect(primary, tl, Size(cell, cell), style = Stroke(1.6.dp.toPx()))
                }

                // 2. Square pyramid net in center
                val pX = size.width * 0.50f
                val pY = size.height * 0.50f
                val b = cell * 1.15f
                val half = b / 2f
                drawRect(fill, Offset(pX - half, pY - half), Size(b, b))
                drawRect(primary, Offset(pX - half, pY - half), Size(b, b), style = Stroke(1.6.dp.toPx()))
                val tip = cell * 1.05f
                val tris = listOf(
                    Triple(Offset(pX - half, pY - half), Offset(pX + half, pY - half), Offset(pX, pY - half - tip)),
                    Triple(Offset(pX + half, pY - half), Offset(pX + half, pY + half), Offset(pX + half + tip, pY)),
                    Triple(Offset(pX - half, pY + half), Offset(pX + half, pY + half), Offset(pX, pY + half + tip)),
                    Triple(Offset(pX - half, pY - half), Offset(pX - half, pY + half), Offset(pX - half - tip, pY))
                )
                tris.forEach { (a, bPt, c) ->
                    val path = Path().apply { moveTo(a.x, a.y); lineTo(bPt.x, bPt.y); lineTo(c.x, c.y); close() }
                    drawPath(path, secondaryFill)
                    drawPath(path, secondary, style = Stroke(1.6.dp.toPx(), join = StrokeJoin.Round))
                }

                // 3. Cylinder net on right
                val cyX = size.width * 0.83f
                val cyY = size.height * 0.50f
                val rw = cell * 2.2f
                val rh = cell * 1.25f
                drawRect(fill, Offset(cyX - rw / 2f, cyY - rh / 2f), Size(rw, rh))
                drawRect(primary, Offset(cyX - rw / 2f, cyY - rh / 2f), Size(rw, rh), style = Stroke(1.6.dp.toPx()))
                val cr = cell * 0.52f
                drawCircle(secondaryFill, cr, Offset(cyX, cyY - rh / 2f - cr - 3.dp.toPx()))
                drawCircle(secondary, cr, Offset(cyX, cyY - rh / 2f - cr - 3.dp.toPx()), style = Stroke(1.6.dp.toPx()))
                drawCircle(secondaryFill, cr, Offset(cyX, cyY + rh / 2f + cr + 3.dp.toPx()))
                drawCircle(secondary, cr, Offset(cyX, cyY + rh / 2f + cr + 3.dp.toPx()), style = Stroke(1.6.dp.toPx()))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InteractiveShapeIdentifierCard(modifier: Modifier = Modifier) {
    val colorScheme = MaterialTheme.colorScheme
    val semantic = LocalSemanticColors.current

    var dimFilter by rememberSaveable { mutableStateOf<Boolean?>(null) } // false = 2D, true = 3D
    var curvedFilter by rememberSaveable { mutableStateOf<Boolean?>(null) }
    var equalSidesFilter by rememberSaveable { mutableStateOf<Boolean?>(null) }
    var rightAngleFilter by rememberSaveable { mutableStateOf<Boolean?>(null) }
    var parallelFilter by rememberSaveable { mutableStateOf<Boolean?>(null) }

    val matching = remember(dimFilter, curvedFilter, equalSidesFilter, rightAngleFilter, parallelFilter) {
        ShapePropertiesCatalog.identifiableProfiles.filter { p ->
            (dimFilter == null || p.is3D == dimFilter) &&
                (curvedFilter == null || p.hasCurvedSurface == curvedFilter) &&
                (equalSidesFilter == null || p.allSidesEqual == equalSidesFilter) &&
                (rightAngleFilter == null || p.hasRightAngles == rightAngleFilter) &&
                (parallelFilter == null || p.twoPairsParallel == parallelFilter)
        }
    }

    EducationalContentCard(modifier = modifier.testTag("shape_identifier_card")) {
        Text(
            text = "تشخیص‌گر تعاملی شکل‌ها بر اساس ویژگی‌ها",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = colorScheme.onSurface
        )
        Text(
            text = "ویژگی‌های مورد نظر را انتخاب کنید تا تمام شکل‌های دارای آن مشخصات فوراً نمایش داده شوند:",
            style = MaterialTheme.typography.bodySmall,
            color = colorScheme.onSurfaceVariant
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            TriChip("همه ابعاد", dimFilter == null) { dimFilter = null }
            TriChip("دوبعدی (2D)", dimFilter == false) { dimFilter = if (dimFilter == false) null else false }
            TriChip("سه‌بعدی (3D)", dimFilter == true) { dimFilter = if (dimFilter == true) null else true }
            TriChip("سطح خمیده دارد", curvedFilter == true) { curvedFilter = if (curvedFilter == true) null else true }
            TriChip("بدون سطح خمیده", curvedFilter == false) { curvedFilter = if (curvedFilter == false) null else false }
            TriChip("همه ضلع‌ها برابر", equalSidesFilter == true) { equalSidesFilter = if (equalSidesFilter == true) null else true }
            TriChip("دارای زاویه 90°", rightAngleFilter == true) { rightAngleFilter = if (rightAngleFilter == true) null else true }
            TriChip("۲ جفت ضلع موازی", parallelFilter == true) { parallelFilter = if (parallelFilter == true) null else true }
        }

        if (matching.isEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                color = colorScheme.secondaryContainer
            ) {
                Text(
                    text = "شکل استانداردی با هم‌زمانی تمام این فیلترها وجود ندارد. یکی از فیلترها را آزاد کنید.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(Spacing.sm)
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                matching.forEach { shape ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.small,
                        color = semantic.infoContainer.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, semantic.info.copy(alpha = 0.25f))
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = Spacing.sm, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = "${shape.nameFa} (${if (shape.is3D) "سه‌بعدی" else "دوبعدی"})",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = semantic.onInfoContainer
                            )
                            Text(
                                text = shape.summaryFa,
                                style = MaterialTheme.typography.bodySmall,
                                color = semantic.onInfoContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TriChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
    )
}
