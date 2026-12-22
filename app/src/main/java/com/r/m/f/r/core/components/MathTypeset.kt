package com.r.m.f.r.core.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.r.m.f.r.core.settings.DecimalSeparator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.theme.LocalDecimalSeparator
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily

/**
 * Abstract syntax tree for lightweight mathematical markup rendered natively in Compose.
 *
 * Supported tags (fully nestable):
 * - `{frac:num|den}`      -> stacked fraction
 * - `{mixed:whole|n|d}`   -> mixed number
 * - `{pow:base|exp}`      -> superscript exponent
 * - `{sub:base|idx}`      -> subscript index
 * - `{sqrt:expr}`         -> radical with adaptive overline bar
 * - `{abs:expr}`          -> absolute value bars
 * - `{sys:eq1|eq2|...}`   -> system of equations with left curly brace
 */
sealed interface MathNode {
    data class Text(val value: String) : MathNode
    data class Fraction(val numerator: List<MathNode>, val denominator: List<MathNode>) : MathNode
    data class Mixed(
        val whole: List<MathNode>,
        val numerator: List<MathNode>,
        val denominator: List<MathNode>
    ) : MathNode
    data class Power(val base: List<MathNode>, val exponent: List<MathNode>) : MathNode
    data class Subscript(val base: List<MathNode>, val index: List<MathNode>) : MathNode
    data class Radical(val radicand: List<MathNode>) : MathNode
    data class Abs(val content: List<MathNode>) : MathNode
    data class System(val rows: List<List<MathNode>>) : MathNode
}

/**
 * Pure Kotlin recursive-descent parser for lightweight math markup.
 * Falls back safely to literal text on malformed/unclosed tags.
 */
object MathMarkupParser {

    fun parse(input: String): List<MathNode> {
        if (input.isEmpty()) return emptyList()
        val nodes = mutableListOf<MathNode>()
        val textBuf = StringBuilder()
        var i = 0

        fun flushText() {
            if (textBuf.isNotEmpty()) {
                nodes.add(MathNode.Text(textBuf.toString()))
                textBuf.setLength(0)
            }
        }

        while (i < input.length) {
            val ch = input[i]
            if (ch == '{') {
                val closeIdx = findMatchingBrace(input, i)
                if (closeIdx > i + 1) {
                    val body = input.substring(i + 1, closeIdx)
                    val colonIdx = findTopLevelChar(body, ':')
                    if (colonIdx > 0) {
                        val tag = body.substring(0, colonIdx).trim()
                        val payload = body.substring(colonIdx + 1)
                        val parsed = parseTag(tag, payload)
                        if (parsed != null) {
                            flushText()
                            nodes.add(parsed)
                            i = closeIdx + 1
                            continue
                        }
                    }
                }
            }
            textBuf.append(ch)
            i++
        }
        flushText()
        return nodes
    }

    /**
     * Checks whether [input] contains any supported MathTypeset markup tag.
     */
    fun hasMarkup(input: String): Boolean =
        input.contains("{frac:") ||
            input.contains("{mixed:") ||
            input.contains("{pow:") ||
            input.contains("{sub:") ||
            input.contains("{sqrt:") ||
            input.contains("{abs:") ||
            input.contains("{sys:")

    /**
     * Formats digits and decimal points strictly between digits (e.g. `3.14`) according
     * to the user's [NumberStyle] and [DecimalSeparator].
     */
    fun formatMathText(
        raw: String,
        numberStyle: NumberStyle,
        decimalSeparator: DecimalSeparator
    ): String {
        val withSep = if (decimalSeparator == DecimalSeparator.SLASH) {
            raw.replace(Regex("(?<=\\d)\\.(?=\\d)"), "/")
        } else {
            raw
        }
        return NumberFormatter.formatDigits(withSep, numberStyle)
    }

    private fun parseTag(tag: String, payload: String): MathNode? {
        val args = splitTopLevelPipe(payload)
        return when (tag) {
            "frac" -> if (args.size == 2) MathNode.Fraction(parse(args[0].trim()), parse(args[1].trim())) else null
            "mixed" -> if (args.size == 3) {
                MathNode.Mixed(parse(args[0].trim()), parse(args[1].trim()), parse(args[2].trim()))
            } else null
            "pow" -> if (args.size == 2) MathNode.Power(parse(args[0].trim()), parse(args[1].trim())) else null
            "sub" -> if (args.size == 2) MathNode.Subscript(parse(args[0].trim()), parse(args[1].trim())) else null
            "sqrt" -> if (args.size == 1 && args[0].isNotBlank()) MathNode.Radical(parse(args[0].trim())) else null
            "abs" -> if (args.size == 1 && args[0].isNotBlank()) MathNode.Abs(parse(args[0].trim())) else null
            "sys" -> if (args.size >= 2) MathNode.System(args.map { parse(it.trim()) }) else null
            else -> null
        }
    }

    private fun findMatchingBrace(input: String, startIdx: Int): Int {
        var depth = 0
        for (i in startIdx until input.length) {
            when (input[i]) {
                '{' -> depth++
                '}' -> {
                    depth--
                    if (depth == 0) return i
                }
            }
        }
        return -1
    }

    private fun findTopLevelChar(input: String, target: Char): Int {
        var depth = 0
        for (i in input.indices) {
            when (input[i]) {
                '{' -> depth++
                '}' -> depth--
                target -> if (depth == 0) return i
            }
        }
        return -1
    }

    private fun splitTopLevelPipe(input: String): List<String> {
        val parts = mutableListOf<String>()
        var depth = 0
        var start = 0
        for (i in input.indices) {
            when (input[i]) {
                '{' -> depth++
                '}' -> depth--
                '|' -> if (depth == 0) {
                    parts.add(input.substring(start, i))
                    start = i + 1
                }
            }
        }
        parts.add(input.substring(start))
        return parts
    }
}

/**
 * Renders mathematical expressions with native stacked fractions, mixed numbers,
 * roots with adaptive overline, powers, subscripts, absolute values, and equation systems.
 * Always forces LTR layout inside Persian RTL UI and honors user digit/decimal/theme/font scale settings.
 */
@Composable
fun MathTypeset(
    expression: String,
    modifier: Modifier = Modifier,
    color: Color = LocalContentColor.current,
    fontSize: TextUnit = 16.sp,
    fontWeight: FontWeight = FontWeight.SemiBold,
    scrollable: Boolean = true
) {
    val numberStyle = LocalNumberStyle.current
    val decimalSeparator = LocalDecimalSeparator.current
    val nodes = remember(expression) { MathMarkupParser.parse(expression) }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        val rowMod = if (scrollable) {
            modifier.horizontalScroll(rememberScrollState())
        } else {
            modifier
        }
        Row(
            modifier = rowMod,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterHorizontally)
        ) {
            MathNodeList(
                nodes = nodes,
                color = color,
                fontSize = fontSize,
                fontWeight = fontWeight,
                numberStyle = numberStyle,
                decimalSeparator = decimalSeparator
            )
        }
    }
}

@Composable
private fun MathNodeList(
    nodes: List<MathNode>,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    numberStyle: NumberStyle,
    decimalSeparator: DecimalSeparator
) {
    nodes.forEach { node ->
        when (node) {
            is MathNode.Text -> {
                val formatted = MathMarkupParser.formatMathText(node.value, numberStyle, decimalSeparator)
                val styled = buildMathAnnotatedString(formatted)
                Text(
                    text = styled,
                    color = color,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = MathFontFamily,
                        fontWeight = fontWeight,
                        fontSize = fontSize,
                        lineHeight = fontSize * 1.35f,
                        textDirection = TextDirection.Ltr
                    )
                )
            }

            is MathNode.Fraction -> {
                StackedFraction(
                    numerator = node.numerator,
                    denominator = node.denominator,
                    color = color,
                    fontSize = fontSize * 0.86f,
                    fontWeight = fontWeight,
                    numberStyle = numberStyle,
                    decimalSeparator = decimalSeparator
                )
            }

            is MathNode.Mixed -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    modifier = Modifier.padding(horizontal = 2.dp)
                ) {
                    MathNodeList(node.whole, color, fontSize, fontWeight, numberStyle, decimalSeparator)
                    StackedFraction(
                        numerator = node.numerator,
                        denominator = node.denominator,
                        color = color,
                        fontSize = fontSize * 0.80f,
                        fontWeight = fontWeight,
                        numberStyle = numberStyle,
                        decimalSeparator = decimalSeparator
                    )
                }
            }

            is MathNode.Power -> {
                Row(verticalAlignment = Alignment.Top) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 3.dp)
                    ) {
                        MathNodeList(node.base, color, fontSize, fontWeight, numberStyle, decimalSeparator)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 1.dp)
                    ) {
                        MathNodeList(node.exponent, color, fontSize * 0.68f, fontWeight, numberStyle, decimalSeparator)
                    }
                }
            }

            is MathNode.Subscript -> {
                Row(verticalAlignment = Alignment.Bottom) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(bottom = 3.dp)
                    ) {
                        MathNodeList(node.base, color, fontSize, fontWeight, numberStyle, decimalSeparator)
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 1.dp)
                    ) {
                        MathNodeList(node.index, color, fontSize * 0.68f, fontWeight, numberStyle, decimalSeparator)
                    }
                }
            }

            is MathNode.Radical -> {
                RadicalView(
                    radicand = node.radicand,
                    color = color,
                    fontSize = fontSize,
                    fontWeight = fontWeight,
                    numberStyle = numberStyle,
                    decimalSeparator = decimalSeparator
                )
            }

            is MathNode.Abs -> {
                AbsoluteValueView(
                    content = node.content,
                    color = color,
                    fontSize = fontSize,
                    fontWeight = fontWeight,
                    numberStyle = numberStyle,
                    decimalSeparator = decimalSeparator
                )
            }

            is MathNode.System -> {
                EquationSystemView(
                    rows = node.rows,
                    color = color,
                    fontSize = fontSize * 0.92f,
                    fontWeight = fontWeight,
                    numberStyle = numberStyle,
                    decimalSeparator = decimalSeparator
                )
            }
        }
    }
}

@Composable
fun StackedFraction(
    numerator: List<MathNode>,
    denominator: List<MathNode>,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    numberStyle: NumberStyle,
    decimalSeparator: DecimalSeparator,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(IntrinsicSize.Max)
            .padding(horizontal = 3.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
        ) {
            MathNodeList(numerator, color, fontSize, fontWeight, numberStyle, decimalSeparator)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.6.dp)
                .drawBehind {
                    drawLine(
                        color = color,
                        start = Offset(0f, size.height / 2f),
                        end = Offset(size.width, size.height / 2f),
                        strokeWidth = size.height,
                        cap = StrokeCap.Round
                    )
                }
        )
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 3.dp, vertical = 1.dp)
        ) {
            MathNodeList(denominator, color, fontSize, fontWeight, numberStyle, decimalSeparator)
        }
    }
}

/**
 * Convenience composable for direct numeric/text stacked fractions in custom UI cards.
 */
@Composable
fun StackedFraction(
    numerator: String,
    denominator: String,
    modifier: Modifier = Modifier,
    color: Color = LocalContentColor.current,
    fontSize: TextUnit = 15.sp,
    fontWeight: FontWeight = FontWeight.SemiBold
) {
    MathTypeset(
        expression = "{frac:$numerator|$denominator}",
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontWeight = fontWeight,
        scrollable = false
    )
}

@Composable
private fun RadicalView(
    radicand: List<MathNode>,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    numberStyle: NumberStyle,
    decimalSeparator: DecimalSeparator
) {
    Row(
        modifier = Modifier
            .height(IntrinsicSize.Min)
            .padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Canvas(
            modifier = Modifier
                .width(12.dp)
                .fillMaxHeight()
        ) {
            val stroke = 1.7.dp.toPx()
            val path = Path().apply {
                moveTo(size.width * 0.08f, size.height * 0.62f)
                lineTo(size.width * 0.36f, size.height * 0.56f)
                lineTo(size.width * 0.56f, size.height * 0.90f)
                lineTo(size.width, stroke)
            }
            drawPath(
                path = path,
                color = color,
                style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
        Row(
            modifier = Modifier
                .drawBehind {
                    val stroke = 1.7.dp.toPx()
                    drawLine(
                        color = color,
                        start = Offset(0f, stroke),
                        end = Offset(size.width, stroke),
                        strokeWidth = stroke,
                        cap = StrokeCap.Round
                    )
                }
                .padding(start = 2.dp, end = 4.dp, top = 3.dp, bottom = 1.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MathNodeList(radicand, color, fontSize, fontWeight, numberStyle, decimalSeparator)
        }
    }
}

@Composable
private fun AbsoluteValueView(
    content: List<MathNode>,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    numberStyle: NumberStyle,
    decimalSeparator: DecimalSeparator
) {
    Row(
        modifier = Modifier
            .height(IntrinsicSize.Min)
            .padding(horizontal = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        VerticalBar(color = color)
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MathNodeList(content, color, fontSize, fontWeight, numberStyle, decimalSeparator)
        }
        VerticalBar(color = color)
    }
}

@Composable
private fun VerticalBar(color: Color) {
    Box(
        modifier = Modifier
            .width(1.6.dp)
            .fillMaxHeight()
            .padding(vertical = 1.dp)
            .drawBehind {
                drawLine(
                    color = color,
                    start = Offset(size.width / 2f, 0f),
                    end = Offset(size.width / 2f, size.height),
                    strokeWidth = size.width,
                    cap = StrokeCap.Round
                )
            }
    )
}

@Composable
private fun EquationSystemView(
    rows: List<List<MathNode>>,
    color: Color,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    numberStyle: NumberStyle,
    decimalSeparator: DecimalSeparator
) {
    Row(
        modifier = Modifier
            .height(IntrinsicSize.Min)
            .padding(horizontal = 4.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Canvas(
            modifier = Modifier
                .width(14.dp)
                .fillMaxHeight()
        ) {
            val w = size.width
            val h = size.height
            val midY = h / 2f
            val path = Path().apply {
                moveTo(w * 0.85f, 2f)
                cubicTo(w * 0.35f, 2f, w * 0.55f, midY * 0.72f, w * 0.12f, midY)
                cubicTo(w * 0.55f, h - midY * 0.72f, w * 0.35f, h - 2f, w * 0.85f, h - 2f)
            }
            drawPath(
                path = path,
                color = color,
                style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
        Column(
            modifier = Modifier.padding(start = 6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.Start
        ) {
            rows.forEach { rowNodes ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    MathNodeList(rowNodes, color, fontSize, fontWeight, numberStyle, decimalSeparator)
                }
            }
        }
    }
}
