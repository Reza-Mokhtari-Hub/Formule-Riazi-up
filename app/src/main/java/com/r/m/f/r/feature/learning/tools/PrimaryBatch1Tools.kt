package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.r.m.f.r.feature.learning.components.ColumnArithmeticDiagram
import com.r.m.f.r.feature.learning.components.DotArrayDiagram
import com.r.m.f.r.feature.learning.components.EqualSharingDiagram
import com.r.m.f.r.feature.learning.components.FrogHopLineDiagram
import com.r.m.f.r.feature.learning.components.TenBlocksDiagram

@Composable
private fun KidToolCard(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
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

// =========================================================================
// P1: Counting & Numbers to 100 — 3 touch tools
// =========================================================================
@Composable
fun PrimaryP1CountingTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        TapToCountTool()
        TenBlocksBuilderTool()
        FrogHopNumberLineTool()
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TapToCountTool() {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    var target by remember { mutableIntStateOf(7) }
    var tappedCount by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf<String?>(null) }

    KidToolCard(
        title = "ابزار ۱: لمس کن و بشمار",
        subtitle = "دایره‌ها را لمس کن تا دقیقاً به عدد هدف برسی!"
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = NumberFormatter.formatDigits("هدف: $target  |  شمرده‌شده: $tappedCount", numberStyle),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            OutlinedButton(
                onClick = {
                    target = (target % 15) + 3
                    tappedCount = 0
                    feedback = null
                },
                modifier = Modifier.heightIn(min = 56.dp)
            ) { Text("هدف جدید") }
        }
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(18) { idx ->
                val isLit = idx < tappedCount
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(
                            if (isLit) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surfaceContainerHighest
                        )
                        .clickable {
                            tappedCount = if (isLit && idx == tappedCount - 1) idx else (tappedCount + 1).coerceAtMost(18)
                            feedback = null
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isLit) NumberFormatter.formatInt(idx + 1, numberStyle) else "○",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (isLit) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    feedback = if (tappedCount == target) "آفرین! دقیقاً $target تا شمردی." else "دوباره تلاش کن! هنوز دقیقاً $target تا نیست."
                },
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 56.dp)
            ) { Text("بررسی کن") }
            FilledTonalButton(
                onClick = { tappedCount = 0; feedback = null },
                modifier = Modifier.heightIn(min = 56.dp)
            ) { Text("پاک کن") }
        }
        feedback?.let { msg ->
            Text(
                text = NumberFormatter.formatDigits(msg, numberStyle),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = if (msg.startsWith("آفرین")) semantic.success else MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Composable
private fun TenBlocksBuilderTool() {
    val numberStyle = LocalNumberStyle.current
    var tens by remember { mutableIntStateOf(3) }
    var ones by remember { mutableIntStateOf(4) }
    val total = tens * 10 + ones
    val parity = if (total % 2 == 0) "زوج" else "فرد"

    KidToolCard(
        title = "ابزار ۲: سازندهٔ عدد با مکعب ده‌تایی",
        subtitle = "دهگان و یکان را کم و زیاد کن و عدد و زوج/فرد بودنش را ببین."
    ) {
        TenBlocksDiagram(VisualSpec.TenBlocksSpec(tens = tens, ones = ones, label = "عدد $total ($parity)"))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(
                onClick = { tens = (tens - 1).coerceAtLeast(0) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("− ده‌تایی") }
            Button(
                onClick = { tens = (tens + 1).coerceAtMost(9) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("+ ده‌تایی") }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(
                onClick = { ones = (ones - 1).coerceAtLeast(0) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("− یکی") }
            Button(
                onClick = {
                    if (ones < 9) ones++ else if (tens < 9) { tens++; ones = 0 }
                },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("+ یکی") }
        }
        Text(
            text = NumberFormatter.formatDigits("شکل گسترده: ${tens * 10} + $ones = $total ($parity)", numberStyle),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun FrogHopNumberLineTool() {
    var step by remember { mutableIntStateOf(2) }
    var hops by remember { mutableIntStateOf(4) }
    val maxV = (step * hops + 4).coerceAtLeast(20)

    KidToolCard(
        title = "ابزار ۳: قورباغهٔ پرشی روی محور",
        subtitle = "اندازهٔ پرش (۲، ۵ یا ۱۰) و تعداد پرش‌ها را انتخاب کن."
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(2, 5, 10).forEach { s ->
                val selected = step == s
                if (selected) {
                    Button(
                        onClick = { step = s },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                    ) { Text("${NumberFormatter.formatInt(s, LocalNumberStyle.current)}تایی") }
                } else {
                    OutlinedButton(
                        onClick = { step = s },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                    ) { Text("${NumberFormatter.formatInt(s, LocalNumberStyle.current)}تایی") }
                }
            }
        }
        FrogHopLineDiagram(
            VisualSpec.FrogHopLineSpec(
                start = 0,
                step = step,
                hops = hops,
                maxVal = maxV,
                label = "پرش ${step}تایی: $hops بار"
            )
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { hops = (hops - 1).coerceAtLeast(1) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("یک پرش کمتر") }
            Button(
                onClick = { hops = (hops + 1).coerceAtMost(8) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("بپر جلو!") }
        }
    }
}

// =========================================================================
// P2: Addition & Subtraction — 3 touch tools
// =========================================================================
@Composable
fun PrimaryP2AddSubTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        AnimatedColumnAddSubTool()
        NumberLineJumpTool()
        MakeTenMentalTool()
    }
}

@Composable
private fun AnimatedColumnAddSubTool() {
    val numberStyle = LocalNumberStyle.current
    var isAdd by remember { mutableStateOf(true) }
    var top by remember { mutableIntStateOf(48) }
    var bottom by remember { mutableIntStateOf(27) }
    val safeTop = if (!isAdd && top < bottom) bottom + 15 else top

    KidToolCard(
        title = "ابزار ۱: محاسبه‌گر ستونی با انتقال و قرض",
        subtitle = "جمع یا تفریق را عوض کن و عددها را بالا و پایین ببر."
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (isAdd) {
                Button(onClick = { isAdd = true }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("جمع (+)") }
                OutlinedButton(onClick = { isAdd = false }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("تفریق (−)") }
            } else {
                OutlinedButton(onClick = { isAdd = true }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("جمع (+)") }
                Button(onClick = { isAdd = false }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("تفریق (−)") }
            }
        }
        ColumnArithmeticDiagram(
            VisualSpec.ColumnArithmeticSpec(
                top = safeTop,
                bottom = bottom,
                operator = if (isAdd) "+" else "-",
                showCarryBorrow = true,
                label = if (isAdd) "جمع ستونی با انتقال" else "تفریق ستونی با قرض"
            )
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(
                onClick = { top = (top - 3).coerceAtLeast(12) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("بالا −۳") }
            Button(
                onClick = { top = (top + 5).coerceAtMost(99) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("بالا +۵") }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(
                onClick = { bottom = (bottom - 3).coerceAtLeast(5) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("پایین −۳") }
            Button(
                onClick = { bottom = (bottom + 4).coerceAtMost(75) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("پایین +۴") }
        }
        val ans = if (isAdd) safeTop + bottom else safeTop - bottom
        Text(
            text = NumberFormatter.formatDigits("کنترل: $safeTop ${if (isAdd) "+" else "−"} $bottom = $ans", numberStyle),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun NumberLineJumpTool() {
    var start by remember { mutableIntStateOf(6) }
    var hops by remember { mutableIntStateOf(5) }
    var forward by remember { mutableStateOf(true) }
    val step = if (forward) 1 else -1

    KidToolCard(
        title = "ابزار ۲: پرش جلو و عقب روی محور",
        subtitle = "برای جمع جلو برو و برای تفریق عقب برگرد!"
    ) {
        FrogHopLineDiagram(
            VisualSpec.FrogHopLineSpec(
                start = start,
                step = step,
                hops = hops,
                maxVal = 20,
                label = if (forward) "$start + $hops = ${start + hops}" else "$start − $hops = ${start - hops}"
            )
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { forward = true; start = 6; hops = 5 },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("حالت جمع (+)") }
            FilledTonalButton(
                onClick = { forward = false; start = 14; hops = 5 },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("حالت تفریق (−)") }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { hops = (hops - 1).coerceAtLeast(1) },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("۱ گام کمتر") }
            Button(
                onClick = {
                    val maxH = if (forward) (20 - start) else start
                    hops = (hops + 1).coerceAtMost(maxH.coerceAtLeast(1))
                },
                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
            ) { Text("۱ گام بیشتر") }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MakeTenMentalTool() {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    var first by remember { mutableIntStateOf(7) }
    var feedback by remember { mutableStateOf<String?>(null) }
    val need = 10 - first

    KidToolCard(
        title = "ابزار ۳: بازی دوست‌های ۱۰",
        subtitle = "بگو چه عددی با عدد داده‌شده جمع شود تا ۱۰ بسازد!"
    ) {
        Text(
            text = NumberFormatter.formatDigits("$first + ؟ = 10", numberStyle),
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            (1..9).forEach { candidate ->
                FilledTonalButton(
                    onClick = {
                        feedback = if (candidate == need) {
                            "آفرین! $first + $candidate = 10."
                        } else {
                            "دوباره تلاش کن! $first + $candidate برابر ${first + candidate} است."
                        }
                    },
                    modifier = Modifier.size(56.dp)
                ) {
                    Text(
                        NumberFormatter.formatInt(candidate, numberStyle),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
        Button(
            onClick = { first = (first % 8) + 2; feedback = null },
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
        ) { Text("سؤال بعدی") }
        feedback?.let { msg ->
            Text(
                text = NumberFormatter.formatDigits(msg, numberStyle),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = if (msg.startsWith("آفرین")) semantic.success else MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

// =========================================================================
// P3: Multiplication, Division & Times Tables — 3 touch tools
// =========================================================================
@Composable
fun PrimaryP3MultDivTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        InteractiveDotArrayTool()
        TimesTablePatternTool()
        EqualSharingLongDivTool()
    }
}

@Composable
private fun InteractiveDotArrayTool() {
    val numberStyle = LocalNumberStyle.current
    var rows by remember { mutableIntStateOf(3) }
    var cols by remember { mutableIntStateOf(4) }

    KidToolCard(
        title = "ابزار ۱: آرایهٔ نقطه‌ای ضرب",
        subtitle = "ردیف و ستون را تغییر بده و ببین ضرب و جابه‌جایی چه می‌شود."
    ) {
        DotArrayDiagram(VisualSpec.DotArraySpec(rows = rows, cols = cols, highlightGroups = true))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { rows = (rows - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("− ردیف")
            }
            Button(onClick = { rows = (rows + 1).coerceAtMost(8) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("+ ردیف")
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { cols = (cols - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("− ستون")
            }
            Button(onClick = { cols = (cols + 1).coerceAtMost(9) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("+ ستون")
            }
        }
        OutlinedButton(
            onClick = { val t = rows; rows = cols; cols = t },
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
        ) {
            Text(NumberFormatter.formatDigits("بچرخان ($cols × $rows = ${rows * cols})", numberStyle))
        }
    }
}

@Composable
private fun TimesTablePatternTool() {
    val numberStyle = LocalNumberStyle.current
    var selected by remember { mutableIntStateOf(5) }
    val patternHint = when (selected) {
        2 -> "همهٔ حاصل‌ها زوج‌اند!"
        5 -> "یکان همیشه ۰ یا ۵ است!"
        9 -> "جمع رقم‌های حاصل همیشه ۹ است!"
        10 -> "یک صفر به سمت راست اضافه می‌شود!"
        else -> "هر خانه به اندازهٔ $selected تا بیشتر از قبلی است."
    }

    KidToolCard(
        title = "ابزار ۲: جدول ضرب هوشمند با کشف الگو",
        subtitle = "یک عدد انتخاب کن تا ردیف آن در جدول ضرب روشن شود."
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    (1..5).forEach { n ->
                        val active = n == selected
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 56.dp)
                                .clickable { selected = n },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    NumberFormatter.formatInt(n, numberStyle),
                                    fontWeight = FontWeight.Bold,
                                    color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    (6..10).forEach { n ->
                        val active = n == selected
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 56.dp)
                                .clickable { selected = n },
                            shape = RoundedCornerShape(10.dp),
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerHigh
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    NumberFormatter.formatInt(n, numberStyle),
                                    fontWeight = FontWeight.Bold,
                                    color = if (active) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(Spacing.sm), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = NumberFormatter.formatDigits("مضرب‌های $selected: " + (1..10).joinToString(" ، ") { "${selected * it}" }, numberStyle),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = NumberFormatter.formatDigits("الگو: $patternHint", numberStyle),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Composable
private fun EqualSharingLongDivTool() {
    val numberStyle = LocalNumberStyle.current
    var total by remember { mutableIntStateOf(17) }
    var groups by remember { mutableIntStateOf(4) }
    val q = total / groups
    val r = total % groups

    KidToolCard(
        title = "ابزار ۳: تقسیم مساوی و باقیمانده",
        subtitle = "تعداد کل و تعداد دسته‌ها را عوض کن و باقیمانده را ببین."
    ) {
        EqualSharingDiagram(VisualSpec.EqualSharingSpec(total = total, groups = groups))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { total = (total - 1).coerceAtLeast(groups) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("− کل")
            }
            Button(onClick = { total = (total + 1).coerceAtMost(36) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("+ کل")
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = { groups = (groups - 1).coerceAtLeast(2) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("− دسته")
            }
            Button(onClick = { groups = (groups + 1).coerceAtMost(6) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                Text("+ دسته")
            }
        }
        Text(
            text = NumberFormatter.formatDigits("کنترل: ($groups × $q) + $r = ${groups * q + r}", numberStyle),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
