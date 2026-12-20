package com.r.m.f.r.feature.reference.geometry

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.r.m.f.r.core.math.ExplorerShapeId
import com.r.m.f.r.core.theme.LocalIsDarkTheme
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.core.theme.TonalSwatch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Unified, theme-aware Compose Canvas renderer for all 2D, Circle/Sector, 3D Solid,
 * and Composite Geometry diagrams (shared across Reference Cards and Interactive Explorer).
 */
@Composable
fun UnifiedGeometryDiagram(
    shapeKey: String,
    shapeName: String,
    swatch: TonalSwatch,
    modifier: Modifier = Modifier
) {
    val isDark = LocalIsDarkTheme.current
    val fillColor = swatch.container(isDark)
    val strokeColor = swatch.content(isDark)
    val accentColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.onSurfaceVariant
    val labelBg = MaterialTheme.colorScheme.surface
    val textMeasurer = rememberTextMeasurer()

    val labelStyle = TextStyle(
        fontFamily = MathFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 12.5.sp,
        color = strokeColor,
        textDirection = TextDirection.Ltr
    )
    val accentLabelStyle = labelStyle.copy(color = accentColor)
    val secondaryLabelStyle = labelStyle.copy(color = secondaryColor)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Canvas(
            modifier = modifier
                .fillMaxWidth()
                .height(164.dp)
                .semantics { contentDescription = "نمودار هندسی $shapeName" }
        ) {
            when (shapeKey) {
                "circle" -> GeometryShapeType.CIRCLE.let {
                    drawCircleDiagramUnified(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                }
                "triangle_general", "triangle_heron" -> drawGeneralTriangle(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle, secondaryLabelStyle)
                "triangle_equilateral" -> drawEquilateralTriangle(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "triangle_isosceles" -> drawIsoscelesTriangle(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "triangle_right" -> drawRightTriangle(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "square" -> drawSquareDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "rectangle" -> drawRectDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "parallelogram" -> drawParallelogramUnified(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "rhombus" -> drawRhombusUnified(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle, secondaryLabelStyle)
                "trapezoid" -> drawTrapezoidDiagram(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "kite" -> drawKiteDiagram(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "regular_polygon" -> drawRegularPolygonDiagram(6, fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "semicircle" -> drawSemicircleDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "quarter_circle" -> drawQuarterCircleDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "sector_arc", "sector" -> drawSectorDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "cube" -> drawCubeDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle)
                "cuboid" -> drawCuboidDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "right_prism" -> drawTriangularPrismDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "cylinder" -> drawCylinderDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "cone" -> drawConeDiagram(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle, secondaryLabelStyle)
                "sphere" -> drawSphereUnified(fillColor, strokeColor, accentColor, labelBg, textMeasurer, accentLabelStyle)
                "hemisphere" -> drawHemisphereDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, accentLabelStyle)
                "pyramid", "square_pyramid" -> drawPyramidDiagram(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                "composite_l" -> drawCompositeLDiagram(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle, secondaryLabelStyle)
                "composite_rect_semi" -> drawCompositeRectSemiDiagram(fillColor, strokeColor, accentColor, secondaryColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
                else -> drawSquareDiagram(fillColor, strokeColor, accentColor, labelBg, textMeasurer, labelStyle, accentLabelStyle)
            }
        }
    }
}

fun ExplorerShapeId.diagramKey(): String = when (this) {
    ExplorerShapeId.SQUARE -> "square"
    ExplorerShapeId.RECTANGLE -> "rectangle"
    ExplorerShapeId.TRIANGLE_BASE_HEIGHT,
    ExplorerShapeId.TRIANGLE_THREE_SIDES -> "triangle_general"
    ExplorerShapeId.RIGHT_TRIANGLE -> "triangle_right"
    ExplorerShapeId.PARALLELOGRAM -> "parallelogram"
    ExplorerShapeId.RHOMBUS_DIAGONALS -> "rhombus"
    ExplorerShapeId.TRAPEZOID -> "trapezoid"
    ExplorerShapeId.KITE -> "kite"
    ExplorerShapeId.REGULAR_POLYGON -> "regular_polygon"
    ExplorerShapeId.CIRCLE -> "circle"
    ExplorerShapeId.SEMICIRCLE -> "semicircle"
    ExplorerShapeId.QUARTER_CIRCLE -> "quarter_circle"
    ExplorerShapeId.SECTOR -> "sector"
    ExplorerShapeId.CUBE -> "cube"
    ExplorerShapeId.CUBOID -> "cuboid"
    ExplorerShapeId.CYLINDER -> "cylinder"
    ExplorerShapeId.CONE -> "cone"
    ExplorerShapeId.SPHERE -> "sphere"
    ExplorerShapeId.HEMISPHERE -> "hemisphere"
    ExplorerShapeId.SQUARE_PYRAMID -> "square_pyramid"
    ExplorerShapeId.COMPOSITE_L_SHAPE -> "composite_l"
    ExplorerShapeId.COMPOSITE_RECT_SEMICIRCLE -> "composite_rect_semi"
}

private fun DrawScope.badge(
    tm: TextMeasurer,
    text: String,
    center: Offset,
    style: TextStyle,
    bg: Color
) {
    val res = tm.measure(text, style)
    val px = 5.dp.toPx()
    val py = 2.dp.toPx()
    val w = res.size.width + px * 2
    val h = res.size.height + py * 2
    drawRoundRect(
        color = bg.copy(alpha = 0.92f),
        topLeft = Offset(center.x - w / 2f, center.y - h / 2f),
        size = Size(w, h),
        cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
    )
    drawText(res, topLeft = Offset(center.x - res.size.width / 2f, center.y - res.size.height / 2f))
}

private fun DrawScope.drawSquareDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val side = min(size.width * 0.44f, size.height * 0.64f)
    val l = (size.width - side) / 2f
    val t = (size.height - side) / 2f - 4.dp.toPx()
    drawRect(fill, Offset(l, t), Size(side, side))
    drawRect(stroke, Offset(l, t), Size(side, side), style = Stroke(2.5.dp.toPx()))
    drawLine(accent, Offset(l, t + side), Offset(l + side, t), 1.8.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f)))
    val sq = 9.dp.toPx()
    drawLine(accent, Offset(l + sq, t + side), Offset(l + sq, t + side - sq), 1.6.dp.toPx())
    drawLine(accent, Offset(l + sq, t + side - sq), Offset(l, t + side - sq), 1.6.dp.toPx())
    badge(tm, "a", Offset(l + side / 2f, t + side + 14.dp.toPx()), st, bg)
    badge(tm, "a", Offset(l + side + 14.dp.toPx(), t + side / 2f), st, bg)
    badge(tm, "d", Offset(l + side * 0.56f, t + side * 0.44f), ac, bg)
}

private fun DrawScope.drawRectDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val w = min(size.width * 0.60f, 196.dp.toPx())
    val h = size.height * 0.54f
    val l = (size.width - w) / 2f
    val t = (size.height - h) / 2f - 4.dp.toPx()
    drawRect(fill, Offset(l, t), Size(w, h))
    drawRect(stroke, Offset(l, t), Size(w, h), style = Stroke(2.5.dp.toPx()))
    val sq = 9.dp.toPx()
    drawLine(accent, Offset(l + sq, t + h), Offset(l + sq, t + h - sq), 1.6.dp.toPx())
    drawLine(accent, Offset(l + sq, t + h - sq), Offset(l, t + h - sq), 1.6.dp.toPx())
    badge(tm, "l", Offset(l + w / 2f, t + h + 14.dp.toPx()), st, bg)
    badge(tm, "w", Offset(l + w + 15.dp.toPx(), t + h / 2f), ac, bg)
}

private fun DrawScope.drawGeneralTriangle(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle, ss: TextStyle
) {
    val cx = size.width / 2f
    val by = size.height * 0.78f
    val ty = size.height * 0.16f
    val hb = min(size.width * 0.34f, 114.dp.toPx())
    val top = Offset(cx - hb * 0.22f, ty)
    val left = Offset(cx - hb, by)
    val right = Offset(cx + hb, by)
    val foot = Offset(top.x, by)
    val p = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(left.x, left.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    drawLine(accent, top, foot, 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f)))
    val sq = 8.dp.toPx()
    drawLine(sec, Offset(foot.x, foot.y - sq), Offset(foot.x + sq, foot.y - sq), 1.5.dp.toPx())
    drawLine(sec, Offset(foot.x + sq, foot.y - sq), Offset(foot.x + sq, foot.y), 1.5.dp.toPx())
    badge(tm, "h", Offset(foot.x + 14.dp.toPx(), (ty + by) / 2f), ac, bg)
    badge(tm, "b", Offset(cx, by + 14.dp.toPx()), st, bg)
    badge(tm, "a", Offset((top.x + left.x) / 2f - 14.dp.toPx(), (ty + by) / 2f), ss, bg)
    badge(tm, "c", Offset((top.x + right.x) / 2f + 14.dp.toPx(), (ty + by) / 2f), ss, bg)
}

private fun DrawScope.drawEquilateralTriangle(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val by = size.height * 0.80f
    val side = min(size.width * 0.44f, size.height * 0.72f)
    val h = side * 0.866f
    val top = Offset(cx, by - h)
    val left = Offset(cx - side / 2f, by)
    val right = Offset(cx + side / 2f, by)
    val p = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(left.x, left.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    drawLine(accent, top, Offset(cx, by), 1.8.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    badge(tm, "60°", Offset(cx, top.y + 22.dp.toPx()), ac, bg)
    badge(tm, "a", Offset(cx, by + 13.dp.toPx()), st, bg)
    badge(tm, "a", Offset((top.x + left.x) / 2f - 13.dp.toPx(), (top.y + left.y) / 2f), st, bg)
    badge(tm, "a", Offset((top.x + right.x) / 2f + 13.dp.toPx(), (top.y + right.y) / 2f), st, bg)
}

private fun DrawScope.drawIsoscelesTriangle(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val by = size.height * 0.80f
    val ty = size.height * 0.14f
    val hb = min(size.width * 0.25f, 84.dp.toPx())
    val top = Offset(cx, ty)
    val left = Offset(cx - hb, by)
    val right = Offset(cx + hb, by)
    val p = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(left.x, left.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    drawLine(accent, top, Offset(cx, by), 1.8.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f)))
    val sq = 8.dp.toPx()
    drawLine(sec, Offset(cx, by - sq), Offset(cx + sq, by - sq), 1.5.dp.toPx())
    drawLine(sec, Offset(cx + sq, by - sq), Offset(cx + sq, by), 1.5.dp.toPx())
    badge(tm, "h", Offset(cx + 13.dp.toPx(), (ty + by) / 2f), ac, bg)
    badge(tm, "b", Offset(cx, by + 13.dp.toPx()), st, bg)
    badge(tm, "a", Offset((top.x + left.x) / 2f - 13.dp.toPx(), (ty + by) / 2f), st, bg)
    badge(tm, "a", Offset((top.x + right.x) / 2f + 13.dp.toPx(), (ty + by) / 2f), st, bg)
}

private fun DrawScope.drawRightTriangle(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val w = min(size.width * 0.48f, 154.dp.toPx())
    val h = size.height * 0.62f
    val leftX = (size.width - w) / 2f
    val topY = size.height * 0.16f
    val bottomY = topY + h
    val top = Offset(leftX, topY)
    val corner = Offset(leftX, bottomY)
    val right = Offset(leftX + w, bottomY)
    val p = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(corner.x, corner.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    val sq = 11.dp.toPx()
    drawLine(accent, Offset(leftX, bottomY - sq), Offset(leftX + sq, bottomY - sq), 1.8.dp.toPx())
    drawLine(accent, Offset(leftX + sq, bottomY - sq), Offset(leftX + sq, bottomY), 1.8.dp.toPx())
    badge(tm, "a", Offset(leftX - 14.dp.toPx(), (topY + bottomY) / 2f), st, bg)
    badge(tm, "b", Offset(leftX + w / 2f, bottomY + 14.dp.toPx()), st, bg)
    badge(tm, "c (وتر)", Offset((top.x + right.x) / 2f + 18.dp.toPx(), (top.y + right.y) / 2f - 8.dp.toPx()), ac, bg)
}

private fun DrawScope.drawParallelogramUnified(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val ty = size.height * 0.20f
    val by = size.height * 0.76f
    val bw = min(size.width * 0.54f, 174.dp.toPx())
    val skew = min(size.width * 0.14f, 40.dp.toPx())
    val tl = Offset(cx - bw / 2f + skew * 0.5f, ty)
    val tr = Offset(cx + bw / 2f + skew * 0.5f, ty)
    val br = Offset(cx + bw / 2f - skew * 0.5f, by)
    val bl = Offset(cx - bw / 2f - skew * 0.5f, by)
    val p = Path().apply { moveTo(tl.x, tl.y); lineTo(tr.x, tr.y); lineTo(br.x, br.y); lineTo(bl.x, bl.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    val foot = Offset(tl.x, by)
    drawLine(accent, tl, foot, 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f)))
    val sq = 8.dp.toPx()
    drawLine(sec, Offset(foot.x, by - sq), Offset(foot.x + sq, by - sq), 1.5.dp.toPx())
    drawLine(sec, Offset(foot.x + sq, by - sq), Offset(foot.x + sq, by), 1.5.dp.toPx())
    badge(tm, "h", Offset(foot.x + 14.dp.toPx(), (ty + by) / 2f), ac, bg)
    badge(tm, "b", Offset((bl.x + br.x) / 2f, by + 14.dp.toPx()), st, bg)
    badge(tm, "a", Offset((tr.x + br.x) / 2f + 15.dp.toPx(), (ty + by) / 2f), st, bg)
}

private fun DrawScope.drawRhombusUnified(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle, ss: TextStyle
) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val hD = size.height * 0.40f
    val hd = min(size.width * 0.25f, 82.dp.toPx())
    val top = Offset(cx, cy - hD)
    val right = Offset(cx + hd, cy)
    val bottom = Offset(cx, cy + hD)
    val left = Offset(cx - hd, cy)
    val p = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(bottom.x, bottom.y); lineTo(left.x, left.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    val dash = PathEffect.dashPathEffect(floatArrayOf(9f, 7f))
    drawLine(accent, top, bottom, 2.dp.toPx(), pathEffect = dash)
    drawLine(sec, left, right, 2.dp.toPx(), pathEffect = dash)
    badge(tm, "D", Offset(cx - 14.dp.toPx(), cy - hD * 0.48f), ac, bg)
    badge(tm, "d", Offset(cx + hd * 0.50f, cy + 14.dp.toPx()), ss, bg)
    badge(tm, "a", Offset((top.x + right.x) / 2f + 12.dp.toPx(), (top.y + right.y) / 2f - 4.dp.toPx()), st, bg)
}

private fun DrawScope.drawTrapezoidDiagram(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val ty = size.height * 0.20f
    val by = size.height * 0.78f
    val bTop = min(size.width * 0.34f, 112.dp.toPx())
    val bBot = min(size.width * 0.62f, 200.dp.toPx())
    val tl = Offset(cx - bTop / 2f, ty)
    val tr = Offset(cx + bTop / 2f, ty)
    val br = Offset(cx + bBot / 2f, by)
    val bl = Offset(cx - bBot / 2f, by)
    val p = Path().apply { moveTo(tl.x, tl.y); lineTo(tr.x, tr.y); lineTo(br.x, br.y); lineTo(bl.x, bl.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    val foot = Offset(tl.x, by)
    drawLine(accent, tl, foot, 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f)))
    val sq = 8.dp.toPx()
    drawLine(sec, Offset(foot.x, by - sq), Offset(foot.x + sq, by - sq), 1.5.dp.toPx())
    drawLine(sec, Offset(foot.x + sq, by - sq), Offset(foot.x + sq, by), 1.5.dp.toPx())
    badge(tm, "b", Offset(cx, ty - 11.dp.toPx()), st, bg)
    badge(tm, "B", Offset(cx, by + 14.dp.toPx()), st, bg)
    badge(tm, "h", Offset(foot.x + 13.dp.toPx(), (ty + by) / 2f), ac, bg)
}

private fun DrawScope.drawKiteDiagram(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val top = Offset(cx, size.height * 0.10f)
    val midY = size.height * 0.40f
    val bottom = Offset(cx, size.height * 0.88f)
    val hw = min(size.width * 0.25f, 82.dp.toPx())
    val left = Offset(cx - hw, midY)
    val right = Offset(cx + hw, midY)
    val p = Path().apply { moveTo(top.x, top.y); lineTo(right.x, right.y); lineTo(bottom.x, bottom.y); lineTo(left.x, left.y); close() }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    drawLine(accent, top, bottom, 1.8.dp.toPx(), pathEffect = dash)
    drawLine(sec, left, right, 1.8.dp.toPx(), pathEffect = dash)
    badge(tm, "a", Offset((top.x + right.x) / 2f + 13.dp.toPx(), (top.y + right.y) / 2f - 4.dp.toPx()), st, bg)
    badge(tm, "b", Offset((bottom.x + right.x) / 2f + 14.dp.toPx(), (bottom.y + right.y) / 2f), st, bg)
    badge(tm, "D", Offset(cx - 12.dp.toPx(), midY + 26.dp.toPx()), ac, bg)
}

private fun DrawScope.drawRegularPolygonDiagram(
    sides: Int, fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val rad = min(size.width, size.height) * 0.37f
    val pts = (0 until sides).map { i ->
        val angle = -PI / 2.0 + i * 2.0 * PI / sides
        Offset(cx + (rad * cos(angle)).toFloat(), cy + (rad * sin(angle)).toFloat())
    }
    val p = Path().apply {
        moveTo(pts.first().x, pts.first().y)
        pts.drop(1).forEach { lineTo(it.x, it.y) }
        close()
    }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.5.dp.toPx(), join = StrokeJoin.Round))
    val midEdge = Offset((pts[2].x + pts[3].x) / 2f, (pts[2].y + pts[3].y) / 2f)
    drawCircle(accent, 3.5.dp.toPx(), Offset(cx, cy))
    drawLine(accent, Offset(cx, cy), midEdge, 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    badge(tm, "a", Offset((pts[1].x + pts[2].x) / 2f + 14.dp.toPx(), (pts[1].y + pts[2].y) / 2f), st, bg)
    badge(tm, "apothem", Offset(cx + 22.dp.toPx(), (cy + midEdge.y) / 2f), ac, bg)
}

private fun DrawScope.drawCircleDiagramUnified(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val radius = min(size.width, size.height) * 0.37f
    val center = Offset(size.width / 2f, size.height / 2f)
    drawCircle(fill, radius, center)
    drawCircle(stroke, radius, center, style = Stroke(2.5.dp.toPx()))
    drawLine(sec, Offset(center.x - radius, center.y), Offset(center.x + radius, center.y), 1.8.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 7f)))
    val rEnd = Offset(center.x + radius * 0.72f, center.y - radius * 0.69f)
    drawLine(accent, center, rEnd, 2.4.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(accent, 3.5.dp.toPx(), center)
    badge(tm, "d", Offset(center.x - radius * 0.45f, center.y + 14.dp.toPx()), st, bg)
    badge(tm, "r", Offset((center.x + rEnd.x) / 2f - 9.dp.toPx(), (center.y + rEnd.y) / 2f - 8.dp.toPx()), ac, bg)
}

private fun DrawScope.drawSemicircleDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val r = min(size.width * 0.34f, size.height * 0.60f)
    val cx = size.width / 2f
    val baseY = size.height * 0.74f
    val topLeft = Offset(cx - r, baseY - r)
    val ovalSize = Size(r * 2f, r * 2f)
    drawArc(fill, startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = topLeft, size = ovalSize)
    drawArc(stroke, startAngle = 180f, sweepAngle = 180f, useCenter = true, topLeft = topLeft, size = ovalSize, style = Stroke(2.5.dp.toPx()))
    drawCircle(accent, 3.5.dp.toPx(), Offset(cx, baseY))
    drawLine(accent, Offset(cx, baseY), Offset(cx, baseY - r), 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    badge(tm, "r", Offset(cx + 12.dp.toPx(), baseY - r * 0.5f), ac, bg)
    badge(tm, "d = 2r", Offset(cx, baseY + 15.dp.toPx()), st, bg)
}

private fun DrawScope.drawQuarterCircleDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val r = min(size.width * 0.38f, size.height * 0.68f)
    val origin = Offset(size.width / 2f - r * 0.45f, size.height * 0.80f)
    val topLeft = Offset(origin.x - r, origin.y - r)
    val ovalSize = Size(r * 2f, r * 2f)
    drawArc(fill, startAngle = 270f, sweepAngle = 90f, useCenter = true, topLeft = topLeft, size = ovalSize)
    drawArc(stroke, startAngle = 270f, sweepAngle = 90f, useCenter = true, topLeft = topLeft, size = ovalSize, style = Stroke(2.5.dp.toPx()))
    val sq = 10.dp.toPx()
    drawLine(accent, Offset(origin.x, origin.y - sq), Offset(origin.x + sq, origin.y - sq), 1.6.dp.toPx())
    drawLine(accent, Offset(origin.x + sq, origin.y - sq), Offset(origin.x + sq, origin.y), 1.6.dp.toPx())
    badge(tm, "r", Offset(origin.x + r * 0.5f, origin.y + 13.dp.toPx()), st, bg)
    badge(tm, "r", Offset(origin.x - 13.dp.toPx(), origin.y - r * 0.5f), st, bg)
    badge(tm, "90°", Offset(origin.x + 22.dp.toPx(), origin.y - 20.dp.toPx()), ac, bg)
}

private fun DrawScope.drawSectorDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val r = min(size.width * 0.38f, size.height * 0.44f)
    val center = Offset(size.width / 2f, size.height * 0.64f)
    val tl = Offset(center.x - r, center.y - r)
    val sz = Size(r * 2f, r * 2f)
    drawCircle(fill.copy(alpha = 0.25f), r * 0.92f, center, style = Stroke(1.4.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f))))
    drawArc(fill, startAngle = -125f, sweepAngle = 70f, useCenter = true, topLeft = tl, size = sz)
    drawArc(stroke, startAngle = -125f, sweepAngle = 70f, useCenter = true, topLeft = tl, size = sz, style = Stroke(2.5.dp.toPx()))
    badge(tm, "θ°", Offset(center.x, center.y - r * 0.36f), ac, bg)
    badge(tm, "r", Offset(center.x + r * 0.42f, center.y - r * 0.52f), st, bg)
    badge(tm, "L", Offset(center.x, center.y - r - 12.dp.toPx()), ac, bg)
}

private fun DrawScope.drawCubeDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle
) {
    val s = min(size.width * 0.28f, size.height * 0.48f)
    val dx = s * 0.42f
    val dy = s * 0.34f
    val l = size.width / 2f - s * 0.65f
    val t = size.height / 2f - s * 0.32f
    // Back dashed edges
    val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 6f))
    drawLine(stroke.copy(alpha = 0.55f), Offset(l + dx, t - dy), Offset(l + dx, t - dy + s), 1.6.dp.toPx(), pathEffect = dash)
    drawLine(stroke.copy(alpha = 0.55f), Offset(l + dx, t - dy + s), Offset(l, t + s), 1.6.dp.toPx(), pathEffect = dash)
    drawLine(stroke.copy(alpha = 0.55f), Offset(l + dx, t - dy + s), Offset(l + s + dx, t - dy + s), 1.6.dp.toPx(), pathEffect = dash)
    // Front face
    drawRect(fill, Offset(l, t), Size(s, s))
    // Top face
    val topFace = Path().apply {
        moveTo(l, t); lineTo(l + dx, t - dy); lineTo(l + s + dx, t - dy); lineTo(l + s, t); close()
    }
    drawPath(topFace, fill.copy(alpha = 0.85f))
    // Right face
    val rightFace = Path().apply {
        moveTo(l + s, t); lineTo(l + s + dx, t - dy); lineTo(l + s + dx, t - dy + s); lineTo(l + s, t + s); close()
    }
    drawPath(rightFace, accent.copy(alpha = 0.18f))
    // Strokes
    drawRect(stroke, Offset(l, t), Size(s, s), style = Stroke(2.2.dp.toPx()))
    drawPath(topFace, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    drawPath(rightFace, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    badge(tm, "a", Offset(l + s / 2f, t + s + 13.dp.toPx()), st, bg)
    badge(tm, "a", Offset(l - 12.dp.toPx(), t + s / 2f), st, bg)
}

private fun DrawScope.drawCuboidDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val w = min(size.width * 0.42f, 138.dp.toPx())
    val h = size.height * 0.40f
    val dx = 32.dp.toPx()
    val dy = 22.dp.toPx()
    val l = size.width / 2f - w / 2f - dx * 0.4f
    val t = size.height / 2f - h * 0.32f
    drawRect(fill, Offset(l, t), Size(w, h))
    val topFace = Path().apply {
        moveTo(l, t); lineTo(l + dx, t - dy); lineTo(l + w + dx, t - dy); lineTo(l + w, t); close()
    }
    val rightFace = Path().apply {
        moveTo(l + w, t); lineTo(l + w + dx, t - dy); lineTo(l + w + dx, t - dy + h); lineTo(l + w, t + h); close()
    }
    drawPath(topFace, fill.copy(alpha = 0.85f))
    drawPath(rightFace, accent.copy(alpha = 0.18f))
    drawRect(stroke, Offset(l, t), Size(w, h), style = Stroke(2.2.dp.toPx()))
    drawPath(topFace, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    drawPath(rightFace, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    badge(tm, "l", Offset(l + w / 2f, t + h + 13.dp.toPx()), st, bg)
    badge(tm, "h", Offset(l - 13.dp.toPx(), t + h / 2f), ac, bg)
    badge(tm, "w", Offset(l + w + dx * 0.65f + 12.dp.toPx(), t + h - dy * 0.25f), st, bg)
}

private fun DrawScope.drawTriangularPrismDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val triW = 64.dp.toPx()
    val triH = 54.dp.toPx()
    val depthX = 68.dp.toPx()
    val depthY = -20.dp.toPx()
    val p1 = Offset(cx - triW, size.height * 0.74f)
    val p2 = Offset(cx - triW + triW, size.height * 0.74f)
    val p3 = Offset(cx - triW * 0.5f, size.height * 0.74f - triH)
    val q1 = Offset(p1.x + depthX, p1.y + depthY)
    val q2 = Offset(p2.x + depthX, p2.y + depthY)
    val q3 = Offset(p3.x + depthX, p3.y + depthY)
    val front = Path().apply { moveTo(p1.x, p1.y); lineTo(p2.x, p2.y); lineTo(p3.x, p3.y); close() }
    val side = Path().apply { moveTo(p2.x, p2.y); lineTo(q2.x, q2.y); lineTo(q3.x, q3.y); lineTo(p3.x, p3.y); close() }
    drawPath(front, fill)
    drawPath(side, accent.copy(alpha = 0.16f))
    drawLine(stroke.copy(alpha = 0.45f), p1, q1, 1.6.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawLine(stroke.copy(alpha = 0.45f), q1, q2, 1.6.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawLine(stroke.copy(alpha = 0.45f), q1, q3, 1.6.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawPath(front, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    drawPath(side, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    badge(tm, "A_base", Offset(cx - triW * 0.5f, size.height * 0.85f), st, bg)
    badge(tm, "H", Offset((p2.x + q2.x) / 2f + 10.dp.toPx(), (p2.y + q2.y) / 2f + 12.dp.toPx()), ac, bg)
}

private fun DrawScope.drawCylinderDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val rx = min(size.width * 0.18f, 54.dp.toPx())
    val ry = 16.dp.toPx()
    val topY = size.height * 0.24f
    val botY = size.height * 0.78f
    drawRect(fill, Offset(cx - rx, topY), Size(rx * 2f, botY - topY))
    drawOval(fill.copy(alpha = 0.9f), Offset(cx - rx, topY - ry), Size(rx * 2f, ry * 2f))
    drawOval(fill, Offset(cx - rx, botY - ry), Size(rx * 2f, ry * 2f))
    drawOval(stroke, Offset(cx - rx, topY - ry), Size(rx * 2f, ry * 2f), style = Stroke(2.2.dp.toPx()))
    drawArc(stroke, 0f, 180f, false, Offset(cx - rx, botY - ry), Size(rx * 2f, ry * 2f), style = Stroke(2.2.dp.toPx()))
    drawArc(stroke.copy(alpha = 0.45f), 180f, 180f, false, Offset(cx - rx, botY - ry), Size(rx * 2f, ry * 2f), style = Stroke(1.6.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 6f))))
    drawLine(stroke, Offset(cx - rx, topY), Offset(cx - rx, botY), 2.2.dp.toPx())
    drawLine(stroke, Offset(cx + rx, topY), Offset(cx + rx, botY), 2.2.dp.toPx())
    drawLine(accent, Offset(cx, topY), Offset(cx + rx, topY), 2.2.dp.toPx())
    drawCircle(accent, 3.dp.toPx(), Offset(cx, topY))
    badge(tm, "r", Offset(cx + rx * 0.5f, topY - 12.dp.toPx()), ac, bg)
    badge(tm, "h", Offset(cx + rx + 15.dp.toPx(), (topY + botY) / 2f), st, bg)
}

private fun DrawScope.drawConeDiagram(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle, ss: TextStyle
) {
    val cx = size.width / 2f
    val rx = min(size.width * 0.22f, 64.dp.toPx())
    val ry = 16.dp.toPx()
    val apex = Offset(cx, size.height * 0.14f)
    val botY = size.height * 0.78f
    val body = Path().apply { moveTo(apex.x, apex.y); lineTo(cx + rx, botY); lineTo(cx - rx, botY); close() }
    drawPath(body, fill)
    drawOval(fill, Offset(cx - rx, botY - ry), Size(rx * 2f, ry * 2f))
    drawLine(stroke, apex, Offset(cx - rx, botY), 2.2.dp.toPx())
    drawLine(stroke, apex, Offset(cx + rx, botY), 2.2.dp.toPx())
    drawArc(stroke, 0f, 180f, false, Offset(cx - rx, botY - ry), Size(rx * 2f, ry * 2f), style = Stroke(2.2.dp.toPx()))
    drawArc(stroke.copy(alpha = 0.45f), 180f, 180f, false, Offset(cx - rx, botY - ry), Size(rx * 2f, ry * 2f), style = Stroke(1.6.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(7f, 6f))))
    drawLine(accent, apex, Offset(cx, botY), 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    drawLine(sec, Offset(cx, botY), Offset(cx + rx, botY), 2.dp.toPx())
    badge(tm, "h", Offset(cx - 12.dp.toPx(), (apex.y + botY) / 2f), ac, bg)
    badge(tm, "r", Offset(cx + rx * 0.5f, botY + 12.dp.toPx()), ss, bg)
    badge(tm, "l", Offset((apex.x + cx + rx) / 2f + 13.dp.toPx(), (apex.y + botY) / 2f - 4.dp.toPx()), st, bg)
}

private fun DrawScope.drawSphereUnified(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, ac: TextStyle
) {
    val radius = min(size.width, size.height) * 0.39f
    val center = Offset(size.width / 2f, size.height / 2f)
    val sphereBrush = Brush.radialGradient(
        colors = listOf(bg.copy(alpha = 0.85f), fill, stroke.copy(alpha = 0.25f)),
        center = Offset(center.x - radius * 0.32f, center.y - radius * 0.32f),
        radius = radius * 1.45f
    )
    drawCircle(sphereBrush, radius, center)
    drawCircle(stroke, radius, center, style = Stroke(2.4.dp.toPx()))
    val ovalTL = Offset(center.x - radius, center.y - radius * 0.30f)
    val ovalSz = Size(radius * 2f, radius * 0.60f)
    drawArc(stroke.copy(alpha = 0.45f), 180f, 180f, false, ovalTL, ovalSz, style = Stroke(1.6.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 7f))))
    drawArc(stroke.copy(alpha = 0.78f), 0f, 180f, false, ovalTL, ovalSz, style = Stroke(1.8.dp.toPx()))
    val rEnd = Offset(center.x + radius * 0.80f, center.y - radius * 0.45f)
    drawLine(accent, center, rEnd, 2.5.dp.toPx(), cap = StrokeCap.Round)
    drawCircle(accent, 3.5.dp.toPx(), center)
    badge(tm, "r", Offset((center.x + rEnd.x) / 2f - 6.dp.toPx(), (center.y + rEnd.y) / 2f - 12.dp.toPx()), ac, bg)
}

private fun DrawScope.drawHemisphereDiagram(
    fill: Color, stroke: Color, accent: Color, bg: Color, tm: TextMeasurer, ac: TextStyle
) {
    val r = min(size.width * 0.32f, size.height * 0.56f)
    val cx = size.width / 2f
    val baseY = size.height * 0.70f
    val domeTL = Offset(cx - r, baseY - r)
    drawArc(fill, 180f, 180f, true, domeTL, Size(r * 2f, r * 2f))
    drawOval(fill.copy(alpha = 0.9f), Offset(cx - r, baseY - r * 0.28f), Size(r * 2f, r * 0.56f))
    drawArc(stroke, 180f, 180f, false, domeTL, Size(r * 2f, r * 2f), style = Stroke(2.4.dp.toPx()))
    drawOval(stroke, Offset(cx - r, baseY - r * 0.28f), Size(r * 2f, r * 0.56f), style = Stroke(2.dp.toPx()))
    drawLine(accent, Offset(cx, baseY), Offset(cx + r, baseY), 2.3.dp.toPx())
    drawCircle(accent, 3.5.dp.toPx(), Offset(cx, baseY))
    badge(tm, "r", Offset(cx + r * 0.5f, baseY + 16.dp.toPx()), ac, bg)
}

private fun DrawScope.drawPyramidDiagram(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val cx = size.width / 2f
    val apex = Offset(cx, size.height * 0.14f)
    val bl = Offset(cx - 64.dp.toPx(), size.height * 0.80f)
    val br = Offset(cx + 38.dp.toPx(), size.height * 0.84f)
    val tr = Offset(cx + 76.dp.toPx(), size.height * 0.64f)
    val tl = Offset(cx - 26.dp.toPx(), size.height * 0.60f)
    val centerBase = Offset((bl.x + tr.x) / 2f, (bl.y + tr.y) / 2f)
    val f1 = Path().apply { moveTo(apex.x, apex.y); lineTo(bl.x, bl.y); lineTo(br.x, br.y); close() }
    val f2 = Path().apply { moveTo(apex.x, apex.y); lineTo(br.x, br.y); lineTo(tr.x, tr.y); close() }
    drawPath(f1, fill)
    drawPath(f2, accent.copy(alpha = 0.18f))
    drawLine(sec.copy(alpha = 0.5f), bl, tl, 1.5.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawLine(sec.copy(alpha = 0.5f), tl, tr, 1.5.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawLine(sec.copy(alpha = 0.5f), tl, apex, 1.5.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)))
    drawPath(f1, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    drawPath(f2, stroke, style = Stroke(2.2.dp.toPx(), join = StrokeJoin.Round))
    drawLine(accent, apex, centerBase, 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    badge(tm, "h", Offset(centerBase.x - 11.dp.toPx(), (apex.y + centerBase.y) / 2f), ac, bg)
    badge(tm, "a", Offset((bl.x + br.x) / 2f, br.y + 12.dp.toPx()), st, bg)
}

private fun DrawScope.drawCompositeLDiagram(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle, ss: TextStyle
) {
    val wBig = min(size.width * 0.52f, 168.dp.toPx())
    val hBig = size.height * 0.64f
    val wCut = wBig * 0.42f
    val hCut = hBig * 0.42f
    val l = (size.width - wBig) / 2f
    val t = (size.height - hBig) / 2f - 4.dp.toPx()
    val p = Path().apply {
        moveTo(l, t)
        lineTo(l + wBig - wCut, t)
        lineTo(l + wBig - wCut, t + hCut)
        lineTo(l + wBig, t + hCut)
        lineTo(l + wBig, t + hBig)
        lineTo(l, t + hBig)
        close()
    }
    drawPath(p, fill)
    drawPath(p, stroke, style = Stroke(2.4.dp.toPx(), join = StrokeJoin.Round))
    val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 6f))
    drawLine(accent, Offset(l + wBig - wCut, t), Offset(l + wBig, t), 1.6.dp.toPx(), pathEffect = dash)
    drawLine(accent, Offset(l + wBig, t), Offset(l + wBig, t + hCut), 1.6.dp.toPx(), pathEffect = dash)
    badge(tm, "W", Offset(l + wBig / 2f, t + hBig + 13.dp.toPx()), st, bg)
    badge(tm, "H", Offset(l - 13.dp.toPx(), t + hBig / 2f), st, bg)
    badge(tm, "w", Offset(l + wBig - wCut / 2f, t + hCut + 12.dp.toPx()), ac, bg)
    badge(tm, "h", Offset(l + wBig - wCut - 12.dp.toPx(), t + hCut / 2f), ss, bg)
}

private fun DrawScope.drawCompositeRectSemiDiagram(
    fill: Color, stroke: Color, accent: Color, sec: Color, bg: Color, tm: TextMeasurer, st: TextStyle, ac: TextStyle
) {
    val rectW = min(size.width * 0.36f, 118.dp.toPx())
    val rectH = size.height * 0.56f
    val r = rectH / 2f
    val totalW = rectW + r
    val l = (size.width - totalW) / 2f
    val t = (size.height - rectH) / 2f - 4.dp.toPx()
    drawRect(fill, Offset(l, t), Size(rectW, rectH))
    drawArc(fill, -90f, 180f, true, Offset(l + rectW - r, t), Size(rectH, rectH))
    // Outer boundary only solid; internal shared seam dashed!
    drawLine(stroke, Offset(l, t), Offset(l + rectW, t), 2.4.dp.toPx())
    drawLine(stroke, Offset(l, t), Offset(l, t + rectH), 2.4.dp.toPx())
    drawLine(stroke, Offset(l, t + rectH), Offset(l + rectW, t + rectH), 2.4.dp.toPx())
    drawArc(stroke, -90f, 180f, false, Offset(l + rectW - r, t), Size(rectH, rectH), style = Stroke(2.4.dp.toPx()))
    drawLine(sec, Offset(l + rectW, t), Offset(l + rectW, t + rectH), 1.8.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)))
    badge(tm, "l", Offset(l + rectW / 2f, t + rectH + 13.dp.toPx()), st, bg)
    badge(tm, "w", Offset(l - 13.dp.toPx(), t + rectH / 2f), ac, bg)
    badge(tm, "r=w/2", Offset(l + rectW + r * 0.45f, t + rectH / 2f), ac, bg)
}
