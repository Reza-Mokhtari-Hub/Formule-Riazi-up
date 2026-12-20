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
import com.r.m.f.r.core.theme.LocalIsDarkTheme
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.core.theme.TonalSwatch
import kotlin.math.min

/**
 * Accurate theme-aware vector diagrams for all six original geometry shapes.
 * Drawn strictly in LTR coordinate space so algebraic quantity labels never invert.
 */
@Composable
fun GeometryShapeDiagram(
    shapeType: GeometryShapeType,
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
        fontSize = 13.sp,
        color = strokeColor,
        textDirection = TextDirection.Ltr
    )
    val secondaryLabelStyle = labelStyle.copy(color = secondaryColor)
    val accentLabelStyle = labelStyle.copy(color = accentColor)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Canvas(
            modifier = modifier
                .fillMaxWidth()
                .height(152.dp)
                .semantics { contentDescription = "نمودار هندسی $shapeName" }
        ) {
            when (shapeType) {
                GeometryShapeType.CIRCLE -> drawCircleDiagram(
                    fillColor = fillColor,
                    strokeColor = strokeColor,
                    accentColor = accentColor,
                    secondaryColor = secondaryColor,
                    labelBg = labelBg,
                    textMeasurer = textMeasurer,
                    labelStyle = labelStyle,
                    accentLabelStyle = accentLabelStyle
                )

                GeometryShapeType.TRIANGLE -> drawTriangleDiagram(
                    fillColor = fillColor,
                    strokeColor = strokeColor,
                    accentColor = accentColor,
                    secondaryColor = secondaryColor,
                    labelBg = labelBg,
                    textMeasurer = textMeasurer,
                    labelStyle = labelStyle,
                    accentLabelStyle = accentLabelStyle,
                    secondaryLabelStyle = secondaryLabelStyle
                )

                GeometryShapeType.PARALLELOGRAM -> drawParallelogramDiagram(
                    fillColor = fillColor,
                    strokeColor = strokeColor,
                    accentColor = accentColor,
                    secondaryColor = secondaryColor,
                    labelBg = labelBg,
                    textMeasurer = textMeasurer,
                    labelStyle = labelStyle,
                    accentLabelStyle = accentLabelStyle
                )

                GeometryShapeType.RECTANGLE -> drawRectangleDiagram(
                    fillColor = fillColor,
                    strokeColor = strokeColor,
                    accentColor = accentColor,
                    labelBg = labelBg,
                    textMeasurer = textMeasurer,
                    labelStyle = labelStyle,
                    accentLabelStyle = accentLabelStyle
                )

                GeometryShapeType.RHOMBUS -> drawRhombusDiagram(
                    fillColor = fillColor,
                    strokeColor = strokeColor,
                    accentColor = accentColor,
                    secondaryColor = secondaryColor,
                    labelBg = labelBg,
                    textMeasurer = textMeasurer,
                    labelStyle = labelStyle,
                    accentLabelStyle = accentLabelStyle,
                    secondaryLabelStyle = secondaryLabelStyle
                )

                GeometryShapeType.SPHERE -> drawSphereDiagram(
                    fillColor = fillColor,
                    strokeColor = strokeColor,
                    accentColor = accentColor,
                    labelBg = labelBg,
                    textMeasurer = textMeasurer,
                    accentLabelStyle = accentLabelStyle
                )
            }
        }
    }
}

private fun DrawScope.drawBadgeLabel(
    textMeasurer: TextMeasurer,
    text: String,
    center: Offset,
    style: TextStyle,
    bgColor: Color
) {
    val result = textMeasurer.measure(text, style)
    val padX = 6.dp.toPx()
    val padY = 2.dp.toPx()
    val boxW = result.size.width + padX * 2
    val boxH = result.size.height + padY * 2
    drawRoundRect(
        color = bgColor.copy(alpha = 0.92f),
        topLeft = Offset(center.x - boxW / 2f, center.y - boxH / 2f),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
    )
    drawText(
        textLayoutResult = result,
        topLeft = Offset(center.x - result.size.width / 2f, center.y - result.size.height / 2f)
    )
}

private fun DrawScope.drawCircleDiagram(
    fillColor: Color,
    strokeColor: Color,
    accentColor: Color,
    secondaryColor: Color,
    labelBg: Color,
    textMeasurer: TextMeasurer,
    labelStyle: TextStyle,
    accentLabelStyle: TextStyle
) {
    val radius = min(size.width, size.height) * 0.37f
    val center = Offset(size.width / 2f, size.height / 2f)
    val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 9f), 0f)

    drawCircle(color = fillColor, radius = radius, center = center)
    drawCircle(color = strokeColor, radius = radius, center = center, style = Stroke(width = 2.5.dp.toPx()))

    // Horizontal diameter (d)
    drawLine(
        color = secondaryColor,
        start = Offset(center.x - radius, center.y),
        end = Offset(center.x + radius, center.y),
        strokeWidth = 2.dp.toPx(),
        pathEffect = dash
    )
    drawBadgeLabel(
        textMeasurer = textMeasurer,
        text = "d",
        center = Offset(center.x - radius * 0.48f, center.y + 15.dp.toPx()),
        style = labelStyle,
        bgColor = labelBg
    )

    // Radius (r) going upper-right
    val rEnd = Offset(center.x + radius * 0.72f, center.y - radius * 0.69f)
    drawLine(
        color = accentColor,
        start = center,
        end = rEnd,
        strokeWidth = 2.6.dp.toPx(),
        cap = StrokeCap.Round
    )
    drawCircle(color = accentColor, radius = 4.dp.toPx(), center = center)
    drawBadgeLabel(
        textMeasurer = textMeasurer,
        text = "r",
        center = Offset((center.x + rEnd.x) / 2f - 10.dp.toPx(), (center.y + rEnd.y) / 2f - 8.dp.toPx()),
        style = accentLabelStyle,
        bgColor = labelBg
    )
}

private fun DrawScope.drawTriangleDiagram(
    fillColor: Color,
    strokeColor: Color,
    accentColor: Color,
    secondaryColor: Color,
    labelBg: Color,
    textMeasurer: TextMeasurer,
    labelStyle: TextStyle,
    accentLabelStyle: TextStyle,
    secondaryLabelStyle: TextStyle
) {
    val cx = size.width / 2f
    val bottomY = size.height * 0.79f
    val topY = size.height * 0.16f
    val halfBase = min(size.width * 0.34f, 118.dp.toPx())

    val top = Offset(cx - halfBase * 0.22f, topY)
    val left = Offset(cx - halfBase, bottomY)
    val right = Offset(cx + halfBase, bottomY)
    val foot = Offset(top.x, bottomY)

    val path = Path().apply {
        moveTo(top.x, top.y)
        lineTo(right.x, right.y)
        lineTo(left.x, left.y)
        close()
    }
    drawPath(path, color = fillColor)
    drawPath(
        path,
        color = strokeColor,
        style = Stroke(width = 2.5.dp.toPx(), join = StrokeJoin.Round)
    )

    // Altitude h
    drawLine(
        color = accentColor,
        start = top,
        end = foot,
        strokeWidth = 2.2.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
    )
    val sq = 9.dp.toPx()
    drawLine(secondaryColor, Offset(foot.x, foot.y - sq), Offset(foot.x + sq, foot.y - sq), 1.5.dp.toPx())
    drawLine(secondaryColor, Offset(foot.x + sq, foot.y - sq), Offset(foot.x + sq, foot.y), 1.5.dp.toPx())

    drawBadgeLabel(textMeasurer, "h", Offset(foot.x + 15.dp.toPx(), (top.y + foot.y) / 2f), accentLabelStyle, labelBg)
    drawBadgeLabel(textMeasurer, "b", Offset(cx, bottomY + 15.dp.toPx()), labelStyle, labelBg)
    drawBadgeLabel(
        textMeasurer,
        "a",
        Offset((top.x + left.x) / 2f - 15.dp.toPx(), (top.y + left.y) / 2f),
        secondaryLabelStyle,
        labelBg
    )
    drawBadgeLabel(
        textMeasurer,
        "c",
        Offset((top.x + right.x) / 2f + 15.dp.toPx(), (top.y + right.y) / 2f),
        secondaryLabelStyle,
        labelBg
    )
}

private fun DrawScope.drawParallelogramDiagram(
    fillColor: Color,
    strokeColor: Color,
    accentColor: Color,
    secondaryColor: Color,
    labelBg: Color,
    textMeasurer: TextMeasurer,
    labelStyle: TextStyle,
    accentLabelStyle: TextStyle
) {
    val cx = size.width / 2f
    val topY = size.height * 0.22f
    val bottomY = size.height * 0.76f
    val baseW = min(size.width * 0.56f, 180.dp.toPx())
    val skew = min(size.width * 0.14f, 44.dp.toPx())

    val topLeft = Offset(cx - baseW / 2f + skew * 0.5f, topY)
    val topRight = Offset(cx + baseW / 2f + skew * 0.5f, topY)
    val bottomRight = Offset(cx + baseW / 2f - skew * 0.5f, bottomY)
    val bottomLeft = Offset(cx - baseW / 2f - skew * 0.5f, bottomY)

    val path = Path().apply {
        moveTo(topLeft.x, topLeft.y)
        lineTo(topRight.x, topRight.y)
        lineTo(bottomRight.x, bottomRight.y)
        lineTo(bottomLeft.x, bottomLeft.y)
        close()
    }
    drawPath(path, color = fillColor)
    drawPath(path, color = strokeColor, style = Stroke(width = 2.5.dp.toPx(), join = StrokeJoin.Round))

    // Interior height h
    val foot = Offset(topLeft.x, bottomY)
    drawLine(
        color = accentColor,
        start = topLeft,
        end = foot,
        strokeWidth = 2.2.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
    )
    val sq = 9.dp.toPx()
    drawLine(secondaryColor, Offset(foot.x, foot.y - sq), Offset(foot.x + sq, foot.y - sq), 1.5.dp.toPx())
    drawLine(secondaryColor, Offset(foot.x + sq, foot.y - sq), Offset(foot.x + sq, foot.y), 1.5.dp.toPx())

    drawBadgeLabel(textMeasurer, "h", Offset(foot.x + 15.dp.toPx(), (topY + bottomY) / 2f), accentLabelStyle, labelBg)
    drawBadgeLabel(textMeasurer, "b", Offset((bottomLeft.x + bottomRight.x) / 2f, bottomY + 15.dp.toPx()), labelStyle, labelBg)
    drawBadgeLabel(
        textMeasurer,
        "a",
        Offset((topRight.x + bottomRight.x) / 2f + 16.dp.toPx(), (topY + bottomY) / 2f),
        labelStyle,
        labelBg
    )
}

private fun DrawScope.drawRectangleDiagram(
    fillColor: Color,
    strokeColor: Color,
    accentColor: Color,
    labelBg: Color,
    textMeasurer: TextMeasurer,
    labelStyle: TextStyle,
    accentLabelStyle: TextStyle
) {
    val rectW = min(size.width * 0.62f, 200.dp.toPx())
    val rectH = size.height * 0.54f
    val left = (size.width - rectW) / 2f
    val top = (size.height - rectH) / 2f - 4.dp.toPx()

    drawRoundRect(
        color = fillColor,
        topLeft = Offset(left, top),
        size = Size(rectW, rectH),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
    )
    drawRoundRect(
        color = strokeColor,
        topLeft = Offset(left, top),
        size = Size(rectW, rectH),
        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
        style = Stroke(width = 2.5.dp.toPx())
    )

    // Right angle indicator
    val sq = 10.dp.toPx()
    drawLine(accentColor, Offset(left + sq, top + rectH), Offset(left + sq, top + rectH - sq), 1.6.dp.toPx())
    drawLine(accentColor, Offset(left + sq, top + rectH - sq), Offset(left, top + rectH - sq), 1.6.dp.toPx())

    drawBadgeLabel(textMeasurer, "l", Offset(left + rectW / 2f, top + rectH + 15.dp.toPx()), labelStyle, labelBg)
    drawBadgeLabel(textMeasurer, "w", Offset(left + rectW + 16.dp.toPx(), top + rectH / 2f), accentLabelStyle, labelBg)
}

private fun DrawScope.drawRhombusDiagram(
    fillColor: Color,
    strokeColor: Color,
    accentColor: Color,
    secondaryColor: Color,
    labelBg: Color,
    textMeasurer: TextMeasurer,
    labelStyle: TextStyle,
    accentLabelStyle: TextStyle,
    secondaryLabelStyle: TextStyle
) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val halfD = size.height * 0.40f
    val halfd = min(size.width * 0.25f, 82.dp.toPx())

    val top = Offset(cx, cy - halfD)
    val right = Offset(cx + halfd, cy)
    val bottom = Offset(cx, cy + halfD)
    val left = Offset(cx - halfd, cy)

    val path = Path().apply {
        moveTo(top.x, top.y)
        lineTo(right.x, right.y)
        lineTo(bottom.x, bottom.y)
        lineTo(left.x, left.y)
        close()
    }
    drawPath(path, color = fillColor)
    drawPath(path, color = strokeColor, style = Stroke(width = 2.5.dp.toPx(), join = StrokeJoin.Round))

    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
    // Major diagonal D
    drawLine(accentColor, top, bottom, strokeWidth = 2.dp.toPx(), pathEffect = dash)
    // Minor diagonal d
    drawLine(secondaryColor, left, right, strokeWidth = 2.dp.toPx(), pathEffect = dash)

    // Right angle at intersection
    val sq = 8.dp.toPx()
    drawLine(secondaryColor, Offset(cx + sq, cy), Offset(cx + sq, cy - sq), 1.4.dp.toPx())
    drawLine(secondaryColor, Offset(cx + sq, cy - sq), Offset(cx, cy - sq), 1.4.dp.toPx())

    drawBadgeLabel(textMeasurer, "D", Offset(cx - 14.dp.toPx(), cy - halfD * 0.50f), accentLabelStyle, labelBg)
    drawBadgeLabel(textMeasurer, "d", Offset(cx + halfd * 0.52f, cy + 15.dp.toPx()), secondaryLabelStyle, labelBg)
    drawBadgeLabel(textMeasurer, "a", Offset((top.x + right.x) / 2f + 13.dp.toPx(), (top.y + right.y) / 2f - 4.dp.toPx()), labelStyle, labelBg)
}

private fun DrawScope.drawSphereDiagram(
    fillColor: Color,
    strokeColor: Color,
    accentColor: Color,
    labelBg: Color,
    textMeasurer: TextMeasurer,
    accentLabelStyle: TextStyle
) {
    val radius = min(size.width, size.height) * 0.39f
    val center = Offset(size.width / 2f, size.height / 2f)

    // Radial gradient strictly derived from theme tokens (no hardcoded colors)
    val sphereBrush = Brush.radialGradient(
        colors = listOf(labelBg.copy(alpha = 0.85f), fillColor, strokeColor.copy(alpha = 0.25f)),
        center = Offset(center.x - radius * 0.32f, center.y - radius * 0.32f),
        radius = radius * 1.45f
    )
    drawCircle(brush = sphereBrush, radius = radius, center = center)
    drawCircle(color = strokeColor, radius = radius, center = center, style = Stroke(width = 2.5.dp.toPx()))

    // Equator ellipse: dashed back arc + solid front arc
    val ovalTopLeft = Offset(center.x - radius, center.y - radius * 0.30f)
    val ovalSize = Size(radius * 2f, radius * 0.60f)
    drawArc(
        color = strokeColor.copy(alpha = 0.45f),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = ovalTopLeft,
        size = ovalSize,
        style = Stroke(
            width = 1.6.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 8f), 0f)
        )
    )
    drawArc(
        color = strokeColor.copy(alpha = 0.78f),
        startAngle = 0f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = ovalTopLeft,
        size = ovalSize,
        style = Stroke(width = 1.8.dp.toPx())
    )

    // Radius r
    val rEnd = Offset(center.x + radius * 0.80f, center.y - radius * 0.45f)
    drawLine(
        color = accentColor,
        start = center,
        end = rEnd,
        strokeWidth = 2.6.dp.toPx(),
        cap = StrokeCap.Round
    )
    drawCircle(color = accentColor, radius = 4.dp.toPx(), center = center)
    drawBadgeLabel(
        textMeasurer = textMeasurer,
        text = "r",
        center = Offset((center.x + rEnd.x) / 2f - 6.dp.toPx(), (center.y + rEnd.y) / 2f - 12.dp.toPx()),
        style = accentLabelStyle,
        bgColor = labelBg
    )
}
