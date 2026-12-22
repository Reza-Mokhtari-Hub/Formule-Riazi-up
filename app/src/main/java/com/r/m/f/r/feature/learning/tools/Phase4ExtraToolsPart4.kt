package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.CoordinatePointsDiagram
import com.r.m.f.r.feature.learning.components.LinearGraphDiagram
import com.r.m.f.r.feature.learning.components.ParallelTransversalDiagram
import com.r.m.f.r.feature.learning.components.RightTrianglePythagorasDiagram
import com.r.m.f.r.feature.learning.components.StepExplanationBox
import kotlin.math.roundToInt
import kotlin.math.sqrt

@Composable
private fun GeomExtraToolShell(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = LocalSemanticColors.current.primaryText
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
fun LinesAnglesExtraTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        ParallelTransversalToolCard()
        PythagorasToolCard()
    }
}

@Composable
private fun ParallelTransversalToolCard() {
    val numberStyle = LocalNumberStyle.current
    var angleSlider by remember { mutableFloatStateOf(55f) }
    val acute = angleSlider.roundToInt().coerceIn(25, 85)
    val obtuse = 180 - acute

    GeomExtraToolShell(
        title = "آزمایشگر خطوط موازی و خط مورب",
        subtitle = "زاویهٔ تند خط مورب را تغییر دهید تا اندازهٔ زوایای متناظر، متبادل و هم‌طرف به‌روز شود."
    ) {
        Text(
            text = NumberFormatter.formatDigits("زاویهٔ تند خط مورب: $acute°", numberStyle),
            style = MaterialTheme.typography.labelLarge
        )
        Slider(value = angleSlider, onValueChange = { angleSlider = it }, valueRange = 25f..85f)
        ParallelTransversalDiagram(VisualSpec.ParallelTransversalSpec(acuteDegrees = acute))
        EducationalResultCard(
            label = "رابطهٔ هشت زاویه",
            result = NumberFormatter.formatDigits("۴ زاویهٔ $acute°  و  ۴ زاویهٔ $obtuse°", numberStyle),
            subtitle = NumberFormatter.formatDigits("متناظر = $acute° | متبادل داخلی = $acute° | هم‌طرف مکمل = $obtuse°", numberStyle)
        )
    }
}

@Composable
private fun PythagorasToolCard() {
    val numberStyle = LocalNumberStyle.current
    var legASlider by remember { mutableFloatStateOf(3f) }
    var legBSlider by remember { mutableFloatStateOf(4f) }

    val a = legASlider.roundToInt().coerceIn(1, 15)
    val b = legBSlider.roundToInt().coerceIn(1, 15)
    val cSq = a * a + b * b
    val rootInt = sqrt(cSq.toDouble()).roundToInt()
    val isExact = rootInt * rootInt == cSq
    val hypLabel = if (isExact) "$rootInt" else "√$cSq"

    GeomExtraToolShell(
        title = "آزمایشگاه رابطهٔ فیثاغورس",
        subtitle = "طول دو ضلع قائم مثلث را تغییر دهید تا طول دقیق وتر محاسبه و نمایش داده شود."
    ) {
        Text(
            text = NumberFormatter.formatDigits("ضلع قائم اول (a): $a", numberStyle),
            style = MaterialTheme.typography.labelLarge
        )
        Slider(value = legASlider, onValueChange = { legASlider = it }, valueRange = 1f..15f, steps = 13)
        Text(
            text = NumberFormatter.formatDigits("ضلع قائم دوم (b): $b", numberStyle),
            style = MaterialTheme.typography.labelLarge
        )
        Slider(value = legBSlider, onValueChange = { legBSlider = it }, valueRange = 1f..15f, steps = 13)

        RightTrianglePythagorasDiagram(
            VisualSpec.RightTrianglePythagorasSpec(
                legA = a,
                legB = b,
                hypLabel = hypLabel,
                label = if (isExact) "سه‌تایی فیثاغورسی دقیق ($a, $b, $rootInt)" else "وتر به شکل رادیکالی"
            )
        )
        FormulaContainer(expression = "{pow:$a|2} + {pow:$b|2} = $cSq  ⇒  c = {sqrt:$cSq}")
        EducationalResultCard(
            label = if (isExact) "وتر دقیق" else "وتر رادیکالی",
            result = NumberFormatter.formatDigits(hypLabel, numberStyle),
            subtitle = if (!isExact) {
                NumberFormatter.formatDigits("مقدار تقریبی: ${"%.2f".format(sqrt(cSq.toDouble()))}", numberStyle)
            } else "این سه عدد یک مثلث قائم‌الزاویه دقیق می‌سازند."
        )
    }
}

@Composable
fun CoordinateGraphsExtraTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        TwoPointLineToolCard()
        SymmetryExplorerToolCard()
    }
}

@Composable
private fun TwoPointLineToolCard() {
    val numberStyle = LocalNumberStyle.current
    var x1Text by remember { mutableStateOf("1") }
    var y1Text by remember { mutableStateOf("2") }
    var x2Text by remember { mutableStateOf("3") }
    var y2Text by remember { mutableStateOf("4") }

    val x1 = NumberTheoryEngine.normalizeNumericInput(x1Text).toIntOrNull()
    val y1 = NumberTheoryEngine.normalizeNumericInput(y1Text).toIntOrNull()
    val x2 = NumberTheoryEngine.normalizeNumericInput(x2Text).toIntOrNull()
    val y2 = NumberTheoryEngine.normalizeNumericInput(y2Text).toIntOrNull()

    GeomExtraToolShell(
        title = "ماشین شیب و معادله خط از دو نقطه",
        subtitle = "مختصات دو نقطه را وارد کنید تا شیب دقیق، عرض از مبدأ و نمودار خط رسم شود."
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            NumericInputField(x1Text, { x1Text = it }, "x₁", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(y1Text, { y1Text = it }, "y₁", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(x2Text, { x2Text = it }, "x₂", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(y2Text, { y2Text = it }, "y₂", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
        }
        if (x1 != null && y1 != null && x2 != null && y2 != null) {
            val slope = Phase8GeometryStatsSetsMath.slopeBetween(x1, y1, x2, y2)
            if (slope == null) {
                EducationalResultCard(
                    label = "خط عمودی",
                    result = NumberFormatter.formatDigits("x = $x1", numberStyle),
                    subtitle = "شیب خط عمودی تعریف‌نشده است (مخرج برابر صفر)."
                )
            } else {
                val b = Rational.of(y1.toLong(), 1L) - slope * Rational.of(x1.toLong(), 1L)
                val bSign = if (b >= Rational.ZERO) "+ ${b.toDisplayString()}" else "− ${(-b).toDisplayString()}"
                FormulaContainer(expression = "m = ${slope.toDisplayString()}  |  y = ${slope.toDisplayString()}x $bSign")
                LinearGraphDiagram(
                    VisualSpec.LinearGraphSpec(
                        slopeNum = slope.numerator.toInt(),
                        slopeDen = slope.denominator.toInt(),
                        intercept = b.toDecimalString(0).toIntOrNull()?.coerceIn(-4, 4) ?: 0,
                        highlightPoints = listOf(x1 to y1, x2 to y2),
                        label = "خط گذرنده از ($x1, $y1) و ($x2, $y2)"
                    )
                )
                StepExplanationBox(
                    steps = listOf(
                        "تغییر عرض: $y2 − ($y1) = ${y2 - y1}",
                        "تغییر طول: $x2 − ($x1) = ${x2 - x1}",
                        "شیب دقیق: ${slope.toDisplayString()} | عرض از مبدأ: ${b.toDisplayString()}"
                    )
                )
            }
        }
    }
}

@Composable
private fun SymmetryExplorerToolCard() {
    val numberStyle = LocalNumberStyle.current
    var pxSlider by remember { mutableFloatStateOf(3f) }
    var pySlider by remember { mutableFloatStateOf(2f) }
    var symMode by remember { mutableIntStateOf(0) } // 0=x-axis, 1=y-axis, 2=origin

    val x = pxSlider.roundToInt().coerceIn(-5, 5)
    val y = pySlider.roundToInt().coerceIn(-5, 5)
    val (sx, sy) = when (symMode) {
        0 -> x to -y
        1 -> -x to y
        else -> -x to -y
    }
    val modeLabel = when (symMode) {
        0 -> "نسبت به محور x"
        1 -> "نسبت به محور y"
        else -> "نسبت به مبدأ"
    }

    GeomExtraToolShell(
        title = "آزمایشگر تقارن نقاط در صفحهٔ مختصات",
        subtitle = "مختصات نقطه و نوع تقارن را انتخاب کنید تا نقطهٔ اصلی و قرینه‌اش نمایش داده شوند."
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            listOf("محور x", "محور y", "مبدأ (0,0)").forEachIndexed { idx, lbl ->
                FilterChip(
                    selected = symMode == idx,
                    onClick = { symMode = idx },
                    label = { Text(lbl) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        Text(
            text = NumberFormatter.formatDigits("طول نقطه (x): $x", numberStyle),
            style = MaterialTheme.typography.labelLarge
        )
        Slider(value = pxSlider, onValueChange = { pxSlider = it }, valueRange = -5f..5f, steps = 9)
        Text(
            text = NumberFormatter.formatDigits("عرض نقطه (y): $y", numberStyle),
            style = MaterialTheme.typography.labelLarge
        )
        Slider(value = pySlider, onValueChange = { pySlider = it }, valueRange = -5f..5f, steps = 9)

        CoordinatePointsDiagram(
            VisualSpec.CoordinatePointSpec(
                points = listOf(x to y, sx to sy),
                label = "نقطهٔ ($x, $y) و قرینهٔ آن ($sx, $sy) $modeLabel"
            )
        )
        EducationalResultCard(
            label = "نتیجه تقارن ($modeLabel)",
            result = NumberFormatter.formatDigits("($sx, $sy)", numberStyle),
            subtitle = NumberFormatter.formatDigits(
                "ناحیه اصلی: ${Phase8GeometryStatsSetsMath.quadrantOf(x, y).labelFa} ← ناحیه قرینه: ${Phase8GeometryStatsSetsMath.quadrantOf(sx, sy).labelFa}",
                numberStyle
            )
        )
    }
}
