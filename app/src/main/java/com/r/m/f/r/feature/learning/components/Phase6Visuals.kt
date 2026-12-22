package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
private fun Phase6VisualFrame(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (title.isNotBlank()) {
                Text(
                    text = NumberFormatter.formatDigits(title, numberStyle),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
            }
            content()
        }
    }
}

@Composable
fun AnalogClockDiagram(spec: VisualSpec.AnalogClockSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val faceColor = MaterialTheme.colorScheme.surface
    val borderColor = MaterialTheme.colorScheme.primary
    val tickColor = MaterialTheme.colorScheme.onSurfaceVariant
    val hourHandColor = MaterialTheme.colorScheme.onSurface
    val minHandColor = MaterialTheme.colorScheme.tertiary
    val h = ((spec.hour % 12) + 12) % 12
    val m = spec.minute.coerceIn(0, 59)
    val hh = if (h == 0) 12 else h
    val mStr = m.toString().padStart(2, '0')

    Phase6VisualFrame(spec.label.ifBlank { "ساعت $hh:$mStr" }, modifier) {
        Canvas(modifier = Modifier.size(152.dp)) {
            val r = min(size.width, size.height) * 0.44f
            val c = Offset(size.width / 2f, size.height / 2f)
            drawCircle(faceColor, r, c)
            drawCircle(borderColor, r, c, style = Stroke(width = 6f))
            for (i in 0 until 60) {
                val angle = (-PI / 2.0) + i * (2.0 * PI / 60.0)
                val isHour = i % 5 == 0
                val inner = r * if (isHour) 0.80f else 0.90f
                val outer = r * 0.96f
                drawLine(
                    color = if (isHour) borderColor else tickColor.copy(alpha = 0.5f),
                    start = Offset(c.x + (cos(angle) * inner).toFloat(), c.y + (sin(angle) * inner).toFloat()),
                    end = Offset(c.x + (cos(angle) * outer).toFloat(), c.y + (sin(angle) * outer).toFloat()),
                    strokeWidth = if (isHour) 4.5f else 1.5f,
                    cap = StrokeCap.Round
                )
            }
            val minAngle = (-PI / 2.0) + m * (2.0 * PI / 60.0)
            val hrAngle = (-PI / 2.0) + (h + m / 60.0) * (2.0 * PI / 12.0)
            drawLine(
                color = minHandColor,
                start = c,
                end = Offset(c.x + (cos(minAngle) * r * 0.72f).toFloat(), c.y + (sin(minAngle) * r * 0.72f).toFloat()),
                strokeWidth = 5.5f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = hourHandColor,
                start = c,
                end = Offset(c.x + (cos(hrAngle) * r * 0.48f).toFloat(), c.y + (sin(hrAngle) * r * 0.48f).toFloat()),
                strokeWidth = 8.5f,
                cap = StrokeCap.Round
            )
            drawCircle(borderColor, 7f, c)
        }
        Text(
            text = NumberFormatter.formatDigits("$hh:$mStr", numberStyle),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CoinBagDiagram(spec: VisualSpec.CoinBagSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val total = spec.amounts.sum()
    val coinColor = MaterialTheme.colorScheme.tertiaryContainer
    val billColor = MaterialTheme.colorScheme.primaryContainer
    val onCoin = MaterialTheme.colorScheme.onTertiaryContainer
    val onBill = MaterialTheme.colorScheme.onPrimaryContainer

    Phase6VisualFrame(spec.label.ifBlank { "مجموع پول: $total تومان" }, modifier) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            spec.amounts.forEach { amt ->
                val isBill = amt >= 50
                Surface(
                    shape = if (isBill) RoundedCornerShape(8.dp) else CircleShape,
                    color = if (isBill) billColor else coinColor,
                    border = BorderStroke(
                        1.5.dp,
                        if (isBill) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
                    )
                ) {
                    Text(
                        text = NumberFormatter.formatInt(amt, numberStyle),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = if (isBill) onBill else onCoin,
                        modifier = Modifier.padding(horizontal = if (isBill) 12.dp else 10.dp, vertical = 8.dp)
                    )
                }
            }
        }
        Text(
            text = NumberFormatter.formatDigits("جمع کل: $total تومان", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun ShapeSymmetryDiagram(spec: VisualSpec.ShapeSymmetrySpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val fill = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
    val stroke = MaterialTheme.colorScheme.primary
    val sym = MaterialTheme.colorScheme.tertiary
    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)

    Phase6VisualFrame(spec.label.ifBlank { "تقارن شکل" }, modifier) {
        Canvas(modifier = Modifier.size(140.dp)) {
            val c = Offset(size.width / 2f, size.height / 2f)
            val r = min(size.width, size.height) * 0.38f
            when (spec.shapeKind) {
                "triangle" -> {
                    val p = Path().apply {
                        moveTo(c.x, c.y - r)
                        lineTo(c.x - r, c.y + r * 0.85f)
                        lineTo(c.x + r, c.y + r * 0.85f)
                        close()
                    }
                    drawPath(p, fill)
                    drawPath(p, stroke, style = Stroke(4f))
                    if (spec.symmetryLines >= 1) {
                        drawLine(sym, Offset(c.x, c.y - r * 1.15f), Offset(c.x, c.y + r), strokeWidth = 3f, pathEffect = dash)
                    }
                }
                "rectangle" -> {
                    drawRoundRect(
                        fill,
                        topLeft = Offset(c.x - r * 1.15f, c.y - r * 0.72f),
                        size = Size(r * 2.3f, r * 1.44f),
                        cornerRadius = CornerRadius(4f)
                    )
                    drawRoundRect(
                        stroke,
                        topLeft = Offset(c.x - r * 1.15f, c.y - r * 0.72f),
                        size = Size(r * 2.3f, r * 1.44f),
                        cornerRadius = CornerRadius(4f),
                        style = Stroke(4f)
                    )
                    if (spec.symmetryLines >= 1) {
                        drawLine(sym, Offset(c.x, c.y - r * 0.95f), Offset(c.x, c.y + r * 0.95f), 3f, pathEffect = dash)
                    }
                    if (spec.symmetryLines >= 2) {
                        drawLine(sym, Offset(c.x - r * 1.3f, c.y), Offset(c.x + r * 1.3f, c.y), 3f, pathEffect = dash)
                    }
                }
                "circle" -> {
                    drawCircle(fill, r, c)
                    drawCircle(stroke, r, c, style = Stroke(4f))
                    for (k in 0 until 4) {
                        val a = k * PI / 4.0
                        drawLine(
                            sym,
                            Offset(c.x - (cos(a) * r * 1.15f).toFloat(), c.y - (sin(a) * r * 1.15f).toFloat()),
                            Offset(c.x + (cos(a) * r * 1.15f).toFloat(), c.y + (sin(a) * r * 1.15f).toFloat()),
                            2.5f,
                            pathEffect = dash
                        )
                    }
                }
                else -> { // square
                    drawRect(fill, topLeft = Offset(c.x - r, c.y - r), size = Size(r * 2f, r * 2f))
                    drawRect(stroke, topLeft = Offset(c.x - r, c.y - r), size = Size(r * 2f, r * 2f), style = Stroke(4f))
                    if (spec.symmetryLines >= 1) {
                        drawLine(sym, Offset(c.x, c.y - r * 1.15f), Offset(c.x, c.y + r * 1.15f), 3f, pathEffect = dash)
                    }
                    if (spec.symmetryLines >= 2) {
                        drawLine(sym, Offset(c.x - r * 1.15f, c.y), Offset(c.x + r * 1.15f, c.y), 3f, pathEffect = dash)
                    }
                    if (spec.symmetryLines >= 4) {
                        drawLine(sym, Offset(c.x - r * 1.1f, c.y - r * 1.1f), Offset(c.x + r * 1.1f, c.y + r * 1.1f), 2.5f, pathEffect = dash)
                        drawLine(sym, Offset(c.x + r * 1.1f, c.y - r * 1.1f), Offset(c.x - r * 1.1f, c.y + r * 1.1f), 2.5f, pathEffect = dash)
                    }
                }
            }
        }
        val lineText = if (spec.shapeKind == "circle") "بی‌شمار محور تقارن" else "${spec.symmetryLines} محور تقارن"
        Text(
            text = NumberFormatter.formatDigits(lineText, numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun RulerMeasureDiagram(spec: VisualSpec.RulerMeasureSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val maxCm = spec.maxCm.coerceIn(5, 20)
    val valCm = spec.valueCm.coerceIn(0.0, maxCm.toDouble())
    val rulerBg = MaterialTheme.colorScheme.secondaryContainer
    val tick = MaterialTheme.colorScheme.onSecondaryContainer
    val barColor = MaterialTheme.colorScheme.primary

    Phase6VisualFrame(spec.label.ifBlank { "اندازه‌گیری با خط‌کش" }, modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(78.dp)
                    .padding(horizontal = 8.dp)
            ) {
                val pad = 12f
                val w = (size.width - pad * 2f).coerceAtLeast(1f)
                val barLen = (valCm.toFloat() / maxCm.toFloat()) * w
                // Object bar above ruler
                drawRoundRect(
                    color = barColor,
                    topLeft = Offset(pad, 10f),
                    size = Size(barLen.coerceAtLeast(4f), 22f),
                    cornerRadius = CornerRadius(6f)
                )
                // Ruler body
                drawRoundRect(
                    color = rulerBg,
                    topLeft = Offset(pad, 40f),
                    size = Size(w, 30f),
                    cornerRadius = CornerRadius(4f)
                )
                for (i in 0..maxCm) {
                    val x = pad + (i.toFloat() / maxCm.toFloat()) * w
                    drawLine(tick, Offset(x, 40f), Offset(x, 58f), 2.5f)
                    if (i < maxCm) {
                        val half = pad + ((i + 0.5f) / maxCm.toFloat()) * w
                        drawLine(tick.copy(alpha = 0.6f), Offset(half, 40f), Offset(half, 50f), 1.5f)
                    }
                }
            }
        }
        val cleanVal = if (valCm % 1.0 == 0.0) valCm.toInt().toString() else valCm.toString()
        Text(
            text = NumberFormatter.formatDigits("طول = $cleanVal سانتی‌متر", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun RectangleGridAreaDiagram(spec: VisualSpec.RectangleGridAreaSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val wUnits = spec.width.coerceIn(1, 10)
    val hUnits = spec.height.coerceIn(1, 8)
    val area = wUnits * hUnits
    val perim = 2 * (wUnits + hUnits)
    val cellFill = MaterialTheme.colorScheme.primaryContainer
    val border = MaterialTheme.colorScheme.primary
    val perimColor = MaterialTheme.colorScheme.tertiary

    Phase6VisualFrame(spec.label.ifBlank { "مستطیل $wUnits در $hUnits" }, modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp)
                    .padding(horizontal = 24.dp, vertical = 6.dp)
            ) {
                val cellSize = min(size.width / wUnits, size.height / hUnits)
                val gridW = cellSize * wUnits
                val gridH = cellSize * hUnits
                val startX = (size.width - gridW) / 2f
                val startY = (size.height - gridH) / 2f
                drawRect(cellFill, Offset(startX, startY), Size(gridW, gridH))
                for (c in 0..wUnits) {
                    val x = startX + c * cellSize
                    drawLine(border.copy(alpha = 0.55f), Offset(x, startY), Offset(x, startY + gridH), 1.5f)
                }
                for (r in 0..hUnits) {
                    val y = startY + r * cellSize
                    drawLine(border.copy(alpha = 0.55f), Offset(startX, y), Offset(startX + gridW, y), 1.5f)
                }
                drawRect(
                    if (spec.showPerimeter) perimColor else border,
                    Offset(startX, startY),
                    Size(gridW, gridH),
                    style = Stroke(width = if (spec.showPerimeter) 5f else 3f)
                )
            }
        }
        val text = if (spec.showPerimeter) {
            "مساحت = $area مربع | محیط = $perim واحد"
        } else {
            "مساحت = $wUnits × $hUnits = $area مربع واحد"
        }
        Text(
            text = NumberFormatter.formatDigits(text, numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun VectorArrowDiagram(spec: VisualSpec.VectorArrowSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val gridColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val vecColor = MaterialTheme.colorScheme.primary
    val startDotColor = MaterialTheme.colorScheme.tertiary

    Phase6VisualFrame(spec.label.ifBlank { "بردار (${spec.dx} , ${spec.dy})" }, modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(modifier = Modifier.size(164.dp)) {
                val range = 5
                val step = size.width / (range * 2f)
                fun px(x: Int) = size.width / 2f + x * step
                fun py(y: Int) = size.height / 2f - y * step
                for (i in -range..range) {
                    drawLine(gridColor, Offset(px(i), 0f), Offset(px(i), size.height), 1f)
                    drawLine(gridColor, Offset(0f, py(i)), Offset(size.width, py(i)), 1f)
                }
                drawLine(axisColor, Offset(0f, py(0)), Offset(size.width, py(0)), 2.5f)
                drawLine(axisColor, Offset(px(0), 0f), Offset(px(0), size.height), 2.5f)

                val sx = px(spec.startX.coerceIn(-4, 4))
                val sy = py(spec.startY.coerceIn(-4, 4))
                val ex = px((spec.startX + spec.dx).coerceIn(-5, 5))
                val ey = py((spec.startY + spec.dy).coerceIn(-5, 5))
                drawLine(vecColor, Offset(sx, sy), Offset(ex, ey), strokeWidth = 5f, cap = StrokeCap.Round)
                drawCircle(vecColor, 6f, Offset(ex, ey))
                drawCircle(startDotColor, 5f, Offset(sx, sy))
            }
        }
        Text(
            text = NumberFormatter.formatDigits("بردار: (${spec.dx} , ${spec.dy})", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = vecColor
        )
    }
}

@Composable
fun CircleArcAngleDiagram(spec: VisualSpec.CircleArcAngleSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val cDeg = spec.centralDegrees.coerceIn(20, 170)
    val iDeg = cDeg / 2
    val circleColor = MaterialTheme.colorScheme.primary
    val centralColor = MaterialTheme.colorScheme.tertiary
    val inscribedColor = LocalSemanticColors.current.success

    Phase6VisualFrame(spec.label.ifBlank { "زاویهٔ مرکزی $cDeg درجه و محاطی $iDeg درجه" }, modifier) {
        Canvas(modifier = Modifier.size(152.dp)) {
            val r = min(size.width, size.height) * 0.42f
            val c = Offset(size.width / 2f, size.height / 2f)
            drawCircle(circleColor.copy(alpha = 0.08f), r, c)
            drawCircle(circleColor, r, c, style = Stroke(3.5f))
            val a1 = -PI / 2.0 - Math.toRadians(cDeg / 2.0)
            val a2 = -PI / 2.0 + Math.toRadians(cDeg / 2.0)
            val p1 = Offset(c.x + (cos(a1) * r).toFloat(), c.y + (sin(a1) * r).toFloat())
            val p2 = Offset(c.x + (cos(a2) * r).toFloat(), c.y + (sin(a2) * r).toFloat())
            val pTop = Offset(c.x, c.y + r)
            // Central angle
            drawLine(centralColor, c, p1, 3.5f)
            drawLine(centralColor, c, p2, 3.5f)
            drawCircle(centralColor, 5f, c)
            if (spec.showInscribed) {
                drawLine(inscribedColor, pTop, p1, 3f)
                drawLine(inscribedColor, pTop, p2, 3f)
                drawCircle(inscribedColor, 5f, pTop)
            }
            drawCircle(circleColor, 5f, p1)
            drawCircle(circleColor, 5f, p2)
        }
        val text = if (spec.showInscribed) {
            "مرکزی: $cDeg° | محاطی: $iDeg°"
        } else {
            "زاویهٔ مرکزی: $cDeg°"
        }
        Text(
            text = NumberFormatter.formatDigits(text, numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun IntervalLineDiagram(spec: VisualSpec.IntervalLineSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val activeColor = MaterialTheme.colorScheme.primary
    val bg = MaterialTheme.colorScheme.surfaceContainerLow

    val lo = minOf(spec.minBound, spec.maxBound)
    val hi = maxOf(spec.minBound, spec.maxBound)
    val viewMin = lo - 2
    val viewMax = hi + 2
    val span = (viewMax - viewMin).coerceAtLeast(1)
    val notation = "${if (spec.includeMin) "[" else "("}$lo , $hi${if (spec.includeMax) "]" else ")"}"

    Phase6VisualFrame(spec.label.ifBlank { "نمایش بازه $notation" }, modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .padding(horizontal = 16.dp)
            ) {
                fun xOf(v: Int): Float = ((v - viewMin).toFloat() / span.toFloat()) * size.width
                val y = size.height / 2f
                drawLine(axisColor, Offset(0f, y), Offset(size.width, y), 2.5f)
                for (i in viewMin..viewMax) {
                    val tx = xOf(i)
                    drawLine(axisColor, Offset(tx, y - 6f), Offset(tx, y + 6f), 1.5f)
                }
                val x1 = xOf(lo)
                val x2 = xOf(hi)
                drawLine(activeColor, Offset(x1, y), Offset(x2, y), 9f, cap = StrokeCap.Round)
                // Endpoints
                drawCircle(if (spec.includeMin) activeColor else bg, 9f, Offset(x1, y))
                if (!spec.includeMin) drawCircle(activeColor, 9f, Offset(x1, y), style = Stroke(3.5f))
                drawCircle(if (spec.includeMax) activeColor else bg, 9f, Offset(x2, y))
                if (!spec.includeMax) drawCircle(activeColor, 9f, Offset(x2, y), style = Stroke(3.5f))
            }
        }
        Text(
            text = NumberFormatter.formatDigits("بازه: $notation", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = activeColor
        )
    }
}

@Composable
fun SolidShapeDiagram(spec: VisualSpec.SolidShapeSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val fill = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
    val stroke = MaterialTheme.colorScheme.primary
    val top = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)

    Phase6VisualFrame(spec.label.ifBlank { "شکل فضایی" }, modifier) {
        Canvas(modifier = Modifier.size(140.dp, 120.dp)) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            when (spec.solidKind) {
                "cylinder" -> {
                    val rx = 42f
                    val ry = 14f
                    val h = 64f
                    drawRect(fill, Offset(cx - rx, cy - h / 2f), Size(rx * 2f, h))
                    drawOval(top, Offset(cx - rx, cy - h / 2f - ry), Size(rx * 2f, ry * 2f))
                    drawOval(stroke, Offset(cx - rx, cy - h / 2f - ry), Size(rx * 2f, ry * 2f), style = Stroke(3.5f))
                    drawLine(stroke, Offset(cx - rx, cy - h / 2f), Offset(cx - rx, cy + h / 2f), 3.5f)
                    drawLine(stroke, Offset(cx + rx, cy - h / 2f), Offset(cx + rx, cy + h / 2f), 3.5f)
                    drawOval(fill, Offset(cx - rx, cy + h / 2f - ry), Size(rx * 2f, ry * 2f))
                    drawOval(stroke, Offset(cx - rx, cy + h / 2f - ry), Size(rx * 2f, ry * 2f), style = Stroke(3.5f))
                }
                "cone" -> {
                    val rx = 44f
                    val ry = 13f
                    val apex = Offset(cx, 16f)
                    val baseY = size.height - 24f
                    val conePath = Path().apply {
                        moveTo(apex.x, apex.y)
                        lineTo(cx - rx, baseY)
                        lineTo(cx + rx, baseY)
                        close()
                    }
                    drawPath(conePath, fill)
                    drawPath(conePath, stroke, style = Stroke(3.5f))
                    drawOval(top, Offset(cx - rx, baseY - ry), Size(rx * 2f, ry * 2f))
                    drawOval(stroke, Offset(cx - rx, baseY - ry), Size(rx * 2f, ry * 2f), style = Stroke(3.5f))
                }
                else -> { // cube / prism
                    val w = 68f
                    val h = 58f
                    val d = 24f
                    val x = cx - w / 2f - d / 3f
                    val y = cy - h / 2f + d / 3f
                    val topFace = Path().apply {
                        moveTo(x, y)
                        lineTo(x + d, y - d)
                        lineTo(x + w + d, y - d)
                        lineTo(x + w, y)
                        close()
                    }
                    val sideFace = Path().apply {
                        moveTo(x + w, y)
                        lineTo(x + w + d, y - d)
                        lineTo(x + w + d, y + h - d)
                        lineTo(x + w, y + h)
                        close()
                    }
                    drawRect(fill, Offset(x, y), Size(w, h))
                    drawPath(topFace, top)
                    drawPath(sideFace, fill.copy(alpha = 0.85f))
                    drawRect(stroke, Offset(x, y), Size(w, h), style = Stroke(3.5f))
                    drawPath(topFace, stroke, style = Stroke(3.5f))
                    drawPath(sideFace, stroke, style = Stroke(3.5f))
                }
            }
        }
        val dimsText = if (spec.dimC > 0) "${spec.dimA} × ${spec.dimB} × ${spec.dimC}" else "${spec.dimA} , ${spec.dimB}"
        Text(
            text = NumberFormatter.formatDigits("ابعاد: $dimsText", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun DualLineSystemDiagram(spec: VisualSpec.DualLineSystemSpec, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    val gridColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val l1Color = MaterialTheme.colorScheme.primary
    val l2Color = MaterialTheme.colorScheme.tertiary
    val ptColor = LocalSemanticColors.current.success

    Phase6VisualFrame(spec.label.ifBlank { "تقاطع دو خط در (${spec.intersectX} , ${spec.intersectY})" }, modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(modifier = Modifier.size(164.dp)) {
                val range = 5
                val step = size.width / (range * 2f)
                fun px(x: Float) = size.width / 2f + x * step
                fun py(y: Float) = size.height / 2f - y * step
                for (i in -range..range) {
                    drawLine(gridColor, Offset(px(i.toFloat()), 0f), Offset(px(i.toFloat()), size.height), 1f)
                    drawLine(gridColor, Offset(0f, py(i.toFloat())), Offset(size.width, py(i.toFloat())), 1f)
                }
                drawLine(axisColor, Offset(0f, py(0f)), Offset(size.width, py(0f)), 2f)
                drawLine(axisColor, Offset(px(0f), 0f), Offset(px(0f), size.height), 2f)

                fun drawEq(a: Int, b: Int, c: Int, col: Color) {
                    if (b != 0) {
                        val yL = (c - a * (-range)) / b.toFloat()
                        val yR = (c - a * range) / b.toFloat()
                        drawLine(col, Offset(px(-range.toFloat()), py(yL)), Offset(px(range.toFloat()), py(yR)), 3.5f)
                    } else if (a != 0) {
                        val x = c / a.toFloat()
                        drawLine(col, Offset(px(x), 0f), Offset(px(x), size.height), 3.5f)
                    }
                }
                drawEq(spec.a1, spec.b1, spec.c1, l1Color)
                drawEq(spec.a2, spec.b2, spec.c2, l2Color)
                drawCircle(ptColor, 7f, Offset(px(spec.intersectX.toFloat()), py(spec.intersectY.toFloat())))
            }
        }
        Text(
            text = NumberFormatter.formatDigits("جواب دستگاه: (${spec.intersectX} , ${spec.intersectY})", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = ptColor
        )
    }
}
