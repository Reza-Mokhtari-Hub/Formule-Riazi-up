package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.BarChartDiagram
import com.r.m.f.r.feature.learning.components.DecimalRoundingDiagram
import com.r.m.f.r.feature.learning.components.FiguralPatternDiagram
import com.r.m.f.r.feature.learning.components.RatioBarDiagram
import com.r.m.f.r.feature.learning.components.RectangleGridAreaDiagram
import com.r.m.f.r.feature.learning.components.RulerMeasureDiagram
import com.r.m.f.r.feature.learning.components.SolidShapeDiagram

@Composable
fun PrimaryP7MeasurementTools() {
    val ns = LocalNumberStyle.current
    var len by remember { mutableDoubleStateOf(5.5) }
    var meters by remember { mutableIntStateOf(3) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: خط‌کش تعاملی", "طول نوار را تغییر بده و اندازه را به سانتی‌متر و میلی‌متر ببین.") {
            RulerMeasureDiagram(VisualSpec.RulerMeasureSpec(len, 12))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { len = (len - 0.5).coerceAtLeast(0.5) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ۰/۵") }
                Button(onClick = { len = (len + 0.5).coerceAtMost(12.0) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ۰/۵") }
            }
            Text(NumberFormatter.formatDigits("میلی‌متر: ${(len * 10).toInt()} میلی‌متر", ns), fontWeight = FontWeight.Bold)
        }
        Phase6ToolCard("ابزار ۲: مبدل سریع متر و سانتی‌متر", "با لمس دکمه‌ها واحد را تبدیل کن.") {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { meters = (meters - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ۱ متر") }
                Button(onClick = { meters = (meters + 1).coerceAtMost(15) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ۱ متر") }
            }
            Text(
                NumberFormatter.formatDigits("$meters متر = ${meters * 100} سانتی‌متر = ${meters * 1000} میلی‌متر", ns),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Composable
fun PrimaryP8AreaVolumeTools() {
    val ns = LocalNumberStyle.current
    var w by remember { mutableIntStateOf(5) }
    var h by remember { mutableIntStateOf(3) }
    var d by remember { mutableIntStateOf(2) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: شبکهٔ محیط و مساحت", "طول و عرض مستطیل را عوض کن و تغییر محیط و مساحت را ببین.") {
            RectangleGridAreaDiagram(VisualSpec.RectangleGridAreaSpec(w, h, true))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { w = (w - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− طول") }
                Button(onClick = { w = (w + 1).coerceAtMost(10) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ طول") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { h = (h - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− عرض") }
                Button(onClick = { h = (h + 1).coerceAtMost(8) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ عرض") }
            }
        }
        Phase6ToolCard("ابزار ۲: حجم مکعب‌مستطیل", "ارتفاع جعبه را تغییر بده و حجم را ببین.") {
            SolidShapeDiagram(VisualSpec.SolidShapeSpec("cube", w, h, d, "حجم = ${w * h * d}"))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { d = (d - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ارتفاع") }
                Button(onClick = { d = (d + 1).coerceAtMost(8) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ارتفاع") }
            }
            Text(NumberFormatter.formatDigits("$w × $h × $d = ${w * h * d} واحد مکعبی", ns), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PrimaryP9RoundingTools() {
    var value by remember { mutableIntStateOf(47) }
    val ones = value % 10
    val roundedTen = if (ones >= 5) ((value / 10) + 1) * 10 else (value / 10) * 10

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: آزمایشگاه گرد کردن به دهگان", "عدد را تغییر بده و ببین چه زمانی بالا و چه زمانی پایین گرد می‌شود.") {
            DecimalRoundingDiagram(value.toString(), roundedTen.toString(), "دهگان", ones)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { value = (value - 1).coerceAtLeast(10) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ۱") }
                Button(onClick = { value = (value + 1).coerceAtMost(99) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ۱") }
                OutlinedButton(onClick = { value = (12..94).random() }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("تصادفی") }
            }
        }
    }
}

@Composable
fun PrimaryP10ChartsTools() {
    val ns = LocalNumberStyle.current
    var a by remember { mutableIntStateOf(6) }
    var b by remember { mutableIntStateOf(9) }
    var c by remember { mutableIntStateOf(3) }
    val sum = a + b + c
    val mean = sum / 3.0

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: سازندهٔ نمودار ستونی", "مقدار ستون‌ها را عوض کن و بیشترین و میانگین را ببین.") {
            BarChartDiagram(VisualSpec.BarChartSpec(listOf("سیب" to a, "موز" to b, "گلابی" to c), "نمودار تعاملی"))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { a = (a % 12) + 1 }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("سیب +۱") }
                Button(onClick = { b = (b % 12) + 1 }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("موز +۱") }
                Button(onClick = { c = (c % 12) + 1 }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("گلابی +۱") }
            }
            Text(
                NumberFormatter.formatDigits("جمع = $sum | دامنه = ${maxOf(a, b, c) - minOf(a, b, c)} | میانگین ≈ ${"%.1f".format(mean)}", ns),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PrimaryP11PatternsTools() {
    val ns = LocalNumberStyle.current
    var step by remember { mutableIntStateOf(3) }
    var start by remember { mutableIntStateOf(2) }
    val seq = (0 until 5).map { start + it * step }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: الگوساز عددی و تصویری", "عدد شروع و گام رشد را انتخاب کن تا ۵ جملهٔ اول رسم شود.") {
            FiguralPatternDiagram(VisualSpec.FiguralPatternSpec(seq.take(4), "square", "رشد +$step در هر گام"))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { step = (step - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− گام") }
                Button(onClick = { step = (step + 1).coerceAtMost(6) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ گام") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { start = (start - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− شروع") }
                Button(onClick = { start = (start + 1).coerceAtMost(8) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ شروع") }
            }
            Text(NumberFormatter.formatDigits("دنباله: " + seq.joinToString(" ، "), ns), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PrimaryP12ProblemSolvingTools() {
    val ns = LocalNumberStyle.current
    var total by remember { mutableIntStateOf(20) }
    var diff by remember { mutableIntStateOf(4) }
    var guess by remember { mutableIntStateOf(6) }
    val small = (total - diff) / 2
    val big = small + diff
    val msg = when {
        guess == small -> "آفرین! کوچک=$small و بزرگ=$big."
        guess < small -> "کمی بیشتر حدس بزن — دوباره تلاش کن."
        else -> "کمی کمتر حدس بزن — دوباره تلاش کن."
    }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: آزمایشگاه جمع و اختلاف با حدس و آزمایش", "عدد کوچک‌تر را حدس بزن تا جمع دو عدد برابر هدف شود.") {
            RatioBarDiagram(small.coerceAtLeast(1), big.coerceAtLeast(1), "کوچک", "بزرگ")
            Text(NumberFormatter.formatDigits("جمع = $total | اختلاف = $diff | حدس تو: $guess", ns), fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { guess = (guess - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ۱") }
                Button(onClick = { guess = (guess + 1).coerceAtMost(20) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ۱") }
                OutlinedButton(onClick = {
                    val t = listOf(16, 20, 24, 28).random()
                    val d = listOf(2, 4, 6).random()
                    total = t; diff = d; guess = 4
                }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("معمای جدید") }
            }
            Text(NumberFormatter.formatDigits(msg, ns), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}
