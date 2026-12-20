package com.r.m.f.r.feature.reference.absolutevalue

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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Adaptive LTR number line illustrating absolute value as distance from zero.
 * Scales smoothly for small integers, negative values, zero, and large/decimal BigDecimals
 * without misleading tick placement.
 */
@Composable
fun AbsoluteValueNumberLine(
    inputValue: BigDecimal?,
    inputDisplay: String?,
    distanceDisplay: String?,
    isNegative: Boolean,
    isZero: Boolean,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val axisColor = MaterialTheme.colorScheme.outline
    val tickLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
    val primaryColor = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val zeroColor = MaterialTheme.colorScheme.onSurface
    val surfaceColor = MaterialTheme.colorScheme.surface
    val textMeasurer = rememberTextMeasurer()

    val tickStyle = TextStyle(
        fontFamily = MathFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        color = tickLabelColor,
        textDirection = TextDirection.Ltr
    )
    val zeroStyle = tickStyle.copy(fontWeight = FontWeight.Bold, color = zeroColor, fontSize = 12.sp)
    val badgeStyle = tickStyle.copy(fontWeight = FontWeight.Bold, color = onPrimaryContainer, fontSize = 12.sp)

    // Compute exact normalized visual coordinate in [-1f, +1f] using BigDecimal division only
    val hasValidMagnitude = inputValue != null && inputDisplay != null && distanceDisplay != null
    val absMagnitude = inputValue?.abs()
    val useCompactSchematic = hasValidMagnitude &&
        (absMagnitude!! > BigDecimal("1000000") || (absMagnitude > BigDecimal.ZERO && absMagnitude < BigDecimal("0.01")))

    // Display scale for tick labels when value is reasonable; schematic symmetric ticks otherwise
    val axisMaxLabel: String = when {
        !hasValidMagnitude || isZero -> "5"
        useCompactSchematic -> distanceDisplay!!
        else -> {
            val rounded = absMagnitude!!.setScale(0, RoundingMode.CEILING)
            maxOf(rounded, BigDecimal.valueOf(5)).toPlainString()
        }
    }

    val normalizedX: Float = when {
        !hasValidMagnitude || isZero -> 0f
        useCompactSchematic -> if (isNegative) -0.78f else 0.78f
        else -> {
            val maxDec = BigDecimal(axisMaxLabel)
            val fraction = absMagnitude!!.divide(maxDec, 6, RoundingMode.HALF_UP).toFloat().coerceIn(0f, 1f)
            if (isNegative) -fraction * 0.85f else fraction * 0.85f
        }
    }

    val description = if (hasValidMagnitude) {
        "محور اعداد: فاصلهٔ $inputDisplay تا صفر برابر است با $distanceDisplay"
    } else {
        "محور اعداد حقیقی با مرکز صفر"
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Canvas(
            modifier = modifier
                .fillMaxWidth()
                .height(140.dp)
                .semantics { contentDescription = description }
        ) {
            val padX = 24.dp.toPx()
            val axisY = size.height * 0.62f
            val leftX = padX
            val rightX = size.width - padX
            val centerX = (leftX + rightX) / 2f
            val halfSpan = (rightX - leftX) / 2f
            val arrow = 7.dp.toPx()

            // Main horizontal axis
            drawLine(
                color = axisColor,
                start = Offset(leftX, axisY),
                end = Offset(rightX, axisY),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
            // Left arrow head
            val leftArrow = Path().apply {
                moveTo(leftX + arrow, axisY - arrow * 0.6f)
                lineTo(leftX, axisY)
                lineTo(leftX + arrow, axisY + arrow * 0.6f)
            }
            drawPath(leftArrow, color = axisColor, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
            // Right arrow head
            val rightArrow = Path().apply {
                moveTo(rightX - arrow, axisY - arrow * 0.6f)
                lineTo(rightX, axisY)
                lineTo(rightX - arrow, axisY + arrow * 0.6f)
            }
            drawPath(rightArrow, color = axisColor, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))

            // Symmetric minor ticks
            val tickPositions = listOf(-0.85f, -0.425f, 0f, 0.425f, 0.85f)
            tickPositions.forEach { t ->
                val x = centerX + t * halfSpan
                val isCenter = t == 0f
                val tickH = if (isCenter) 10.dp.toPx() else 5.dp.toPx()
                drawLine(
                    color = if (isCenter) zeroColor else axisColor,
                    start = Offset(x, axisY - tickH),
                    end = Offset(x, axisY + tickH),
                    strokeWidth = if (isCenter) 2.2.dp.toPx() else 1.5.dp.toPx()
                )
            }

            // Label zero
            val zeroLabel = textMeasurer.measure(NumberFormatter.formatDigits("0", numberStyle), zeroStyle)
            drawText(
                textLayoutResult = zeroLabel,
                topLeft = Offset(centerX - zeroLabel.size.width / 2f, axisY + 14.dp.toPx())
            )

            // Endpoint labels (-M and +M)
            val negLabelText = NumberFormatter.formatDigits("-$axisMaxLabel", numberStyle)
            val posLabelText = NumberFormatter.formatDigits("+$axisMaxLabel", numberStyle)
            val negMeasured = textMeasurer.measure(negLabelText, tickStyle)
            val posMeasured = textMeasurer.measure(posLabelText, tickStyle)
            val negX = (centerX - 0.85f * halfSpan - negMeasured.size.width / 2f).coerceAtLeast(leftX)
            val posX = (centerX + 0.85f * halfSpan - posMeasured.size.width / 2f).coerceAtMost(rightX - posMeasured.size.width)
            drawText(negMeasured, topLeft = Offset(negX, axisY + 14.dp.toPx()))
            drawText(posMeasured, topLeft = Offset(posX, axisY + 14.dp.toPx()))

            // If we have a valid number, highlight distance arc/segment from 0 to point
            if (hasValidMagnitude) {
                val pointX = centerX + normalizedX * halfSpan

                if (!isZero) {
                    // Highlighted segment on the axis
                    drawLine(
                        color = primaryColor,
                        start = Offset(centerX, axisY),
                        end = Offset(pointX, axisY),
                        strokeWidth = 5.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    // Subtle distance bracket arc above axis
                    val arcTop = axisY - 38.dp.toPx()
                    val startX = minOf(centerX, pointX)
                    val endX = maxOf(centerX, pointX)
                    drawLine(primaryColor, Offset(startX, arcTop), Offset(endX, arcTop), strokeWidth = 1.8.dp.toPx())
                    drawLine(primaryColor, Offset(startX, arcTop), Offset(startX, axisY - 12.dp.toPx()), strokeWidth = 1.4.dp.toPx())
                    drawLine(primaryColor, Offset(endX, arcTop), Offset(endX, axisY - 12.dp.toPx()), strokeWidth = 1.4.dp.toPx())

                    // Distance label pill above bracket
                    val distText = NumberFormatter.formatDigits(distanceDisplay!!, numberStyle)
                    val distMeasured = textMeasurer.measure(distText, badgeStyle)
                    val pillW = distMeasured.size.width + 14.dp.toPx()
                    val pillH = distMeasured.size.height + 6.dp.toPx()
                    val pillCenterX = ((startX + endX) / 2f).coerceIn(leftX + pillW / 2f, rightX - pillW / 2f)
                    val pillTop = (arcTop - pillH / 2f).coerceAtLeast(4.dp.toPx())
                    drawRoundRect(
                        color = primaryContainer,
                        topLeft = Offset(pillCenterX - pillW / 2f, pillTop),
                        size = Size(pillW, pillH),
                        cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                    )
                    drawText(
                        textLayoutResult = distMeasured,
                        topLeft = Offset(pillCenterX - distMeasured.size.width / 2f, pillTop + 3.dp.toPx())
                    )
                } else {
                    val zeroDistText = NumberFormatter.formatDigits("0", numberStyle)
                    val zeroDistMeasured = textMeasurer.measure(zeroDistText, badgeStyle)
                    val pillW = zeroDistMeasured.size.width + 14.dp.toPx()
                    val pillH = zeroDistMeasured.size.height + 6.dp.toPx()
                    drawRoundRect(
                        color = primaryContainer,
                        topLeft = Offset(centerX - pillW / 2f, axisY - 46.dp.toPx()),
                        size = Size(pillW, pillH),
                        cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
                    )
                    drawText(
                        textLayoutResult = zeroDistMeasured,
                        topLeft = Offset(centerX - zeroDistMeasured.size.width / 2f, axisY - 43.dp.toPx())
                    )
                }

                // Point dot + surface halo
                drawCircle(color = surfaceColor, radius = 9.dp.toPx(), center = Offset(pointX, axisY))
                drawCircle(color = primaryColor, radius = 6.5.dp.toPx(), center = Offset(pointX, axisY))

                // Origin marker dot
                if (!isZero) {
                    drawCircle(color = zeroColor, radius = 3.5.dp.toPx(), center = Offset(centerX, axisY))
                }
            }
        }
    }
}
