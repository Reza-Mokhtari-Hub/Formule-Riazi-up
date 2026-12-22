package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.FrequencyTableDiagram
import com.r.m.f.r.feature.learning.components.NumberSystemNestedDiagram
import com.r.m.f.r.feature.learning.components.PercentPieChartDiagram
import com.r.m.f.r.feature.learning.components.SetOperationVennDiagram
import kotlin.math.roundToInt
import kotlin.math.sqrt
import kotlin.random.Random

@Composable
private fun StatsSetsToolShell(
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

@Composable
fun StatisticsProbabilityExtraTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        ProbabilityExperimentSimulatorTool()
        FrequencyPieBuilderTool()
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProbabilityExperimentSimulatorTool() {
    val numberStyle = LocalNumberStyle.current
    var expKind by remember { mutableIntStateOf(0) } // 0 = coin, 1 = die(even), 2 = bag(3/5)
    var totalTrials by remember { mutableIntStateOf(0) }
    var hitCount by remember { mutableIntStateOf(0) }

    val theoLabel = when (expKind) {
        0 -> "شیر آمدن سکه (1/2 = 50٪)"
        1 -> "زوج آمدن تاس (3/6 = 50٪)"
        else -> "مهره آبی از 3 آبی و 2 زرد (3/5 = 60٪)"
    }
    val theoProb = when (expKind) {
        2 -> 0.6
        else -> 0.5
    }

    fun runTrials(n: Int) {
        var hits = 0
        val rng = Random.Default
        repeat(n) {
            val success = when (expKind) {
                0 -> rng.nextBoolean()
                1 -> rng.nextInt(1, 7) % 2 == 0
                else -> rng.nextInt(1, 6) <= 3
            }
            if (success) hits++
        }
        totalTrials += n
        hitCount += hits
    }

    StatsSetsToolShell(
        title = "آزمایشگر احتمال نظری و تجربی",
        subtitle = "آزمایش‌های تصادفی را ۱۰، ۵۰ یا ۲۰۰ بار شبیه‌سازی کنید و نزدیک‌شدن احتمال تجربی به نظری را ببینید."
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            listOf("پرتاب سکه", "پرتاب تاس (زوج)", "کیسه مهره (۳ از ۵)").forEachIndexed { idx, label ->
                FilterChip(
                    selected = expKind == idx,
                    onClick = {
                        expKind = idx
                        totalTrials = 0
                        hitCount = 0
                    },
                    label = { Text(label) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        Text(
            text = NumberFormatter.formatDigits("پیشامد هدف: $theoLabel", numberStyle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Button(onClick = { runTrials(10) }, modifier = Modifier.heightIn(min = Spacing.minTouchTarget)) {
                Text("+۱۰ آزمایش")
            }
            Button(onClick = { runTrials(50) }, modifier = Modifier.heightIn(min = Spacing.minTouchTarget)) {
                Text("+۵۰ آزمایش")
            }
            Button(onClick = { runTrials(200) }, modifier = Modifier.heightIn(min = Spacing.minTouchTarget)) {
                Text("+۲۰۰ آزمایش")
            }
            FilledTonalButton(
                onClick = { totalTrials = 0; hitCount = 0 },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            ) {
                Text("پاک‌سازی")
            }
        }
        if (totalTrials > 0) {
            val expPct = (hitCount * 100.0) / totalTrials
            val theoPct = theoProb * 100.0
            val diff = kotlin.math.abs(expPct - theoPct)
            EducationalResultCard(
                label = "مقایسه تجربی و نظری",
                result = NumberFormatter.formatDigits(
                    "تجربی: ${"%.1f".format(expPct)}٪ ($hitCount از $totalTrials)",
                    numberStyle
                ),
                subtitle = NumberFormatter.formatDigits(
                    "نظری: ${theoPct.roundToInt()}٪  |  اختلاف فعلی: ${"%.1f".format(diff)}٪",
                    numberStyle
                )
            )
        }
    }
}

@Composable
private fun FrequencyPieBuilderTool() {
    val numberStyle = LocalNumberStyle.current
    var rawText by remember { mutableStateOf("10, 12, 12, 15, 15, 15, 18, 18, 20") }

    StatsSetsToolShell(
        title = "سازنده جدول فراوانی و نمودار دایره‌ای",
        subtitle = "فهرستی از اعداد صحیح وارد کنید تا جدول فراوانی نسبی، تجمعی و زاویه هر بخش نمودار دایره‌ای ساخته شود."
    ) {
        OutlinedTextField(
            value = rawText,
            onValueChange = { rawText = it },
            label = { Text("داده‌ها (جداشده با ویرگول یا فاصله)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        val list = Phase8GeometryStatsSetsMath.parseIntList(rawText)
        val summary = list?.let { Phase8GeometryStatsSetsMath.summarizeData(it) }
        if (summary == null || summary.frequencyTable.isEmpty()) {
            Text("حداقل یک عدد صحیح معتبر وارد کنید.", color = MaterialTheme.colorScheme.error)
        } else {
            val total = summary.frequencyTable.sumOf { it.second }.coerceAtLeast(1)
            var cumulative = 0
            val rows = summary.frequencyTable.take(6).map { (v, f) ->
                cumulative += f
                Triple(v.toString(), f, cumulative)
            }
            FrequencyTableDiagram(
                VisualSpec.FrequencyTableSpec(rows = rows, label = "جدول فراوانی نسبی و تجمعی")
            )
            val slices = summary.frequencyTable.take(6).map { (v, f) ->
                val pct = ((f * 100f) / total).roundToInt().coerceAtLeast(1)
                v.toString() to pct
            }
            PercentPieChartDiagram(
                slices = slices,
                label = "نمودار دایره‌ای سهم هر داده"
            )
            val angleLines = summary.frequencyTable.take(6).joinToString("  |  ") { (v, f) ->
                val deg = (f * 360.0) / total
                "$v → ${"%.0f".format(deg)}°"
            }
            EducationalResultCard(
                label = "زاویه مرکزی بخش‌ها",
                result = NumberFormatter.formatDigits(angleLines, numberStyle),
                subtitle = NumberFormatter.formatDigits("کل داده‌ها: $total عدد", numberStyle)
            )
        }
    }
}

@Composable
fun SetsNumberSystemsExtraTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        CustomSetsWorkbenchTool()
        NumberSystemClassifierLabTool()
    }
}

@Composable
private fun CustomSetsWorkbenchTool() {
    val numberStyle = LocalNumberStyle.current
    var textA by remember { mutableStateOf("1, 2, 3, 4") }
    var textB by remember { mutableStateOf("3, 4, 5, 6") }
    var op by remember { mutableIntStateOf(0) } // 0=union,1=inter,2=A-B,3=B-A

    StatsSetsToolShell(
        title = "کارگاه تعاملی مجموعه‌ها (A و B)",
        subtitle = "اعضای دلخواه دو مجموعه را وارد کنید و اجتماع، اشتراک، تفاضل، زیرمجموعه و تعداد عضوها را زنده ببینید."
    ) {
        OutlinedTextField(
            value = textA,
            onValueChange = { textA = it },
            label = { Text("اعضای مجموعه A") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = textB,
            onValueChange = { textB = it },
            label = { Text("اعضای مجموعه B") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        val listA = Phase8GeometryStatsSetsMath.parseIntList(textA)?.toSet().orEmpty()
        val listB = Phase8GeometryStatsSetsMath.parseIntList(textB)?.toSet().orEmpty()
        val onlyA = Phase8GeometryStatsSetsMath.difference(listA, listB).sorted()
        val both = Phase8GeometryStatsSetsMath.intersection(listA, listB).sorted()
        val onlyB = Phase8GeometryStatsSetsMath.difference(listB, listA).sorted()
        val union = Phase8GeometryStatsSetsMath.union(listA, listB).sorted()

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            listOf("A ∪ B", "A ∩ B", "A − B", "B − A").forEachIndexed { idx, lbl ->
                FilterChip(
                    selected = op == idx,
                    onClick = { op = idx },
                    label = { Text(lbl) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        val opKey = listOf("UNION", "INTER", "DIFF_AB", "DIFF_BA")[op]
        SetOperationVennDiagram(
            VisualSpec.SetOperationVennSpec(
                onlyA = onlyA.take(6).map { "$it" },
                both = both.take(6).map { "$it" },
                onlyB = onlyB.take(6).map { "$it" },
                operation = opKey,
                label = "نمودار ون تعاملی"
            )
        )
        val resList = when (op) {
            0 -> union
            1 -> both
            2 -> onlyA
            else -> onlyB
        }
        val resStr = if (resList.isEmpty()) "∅" else "{${resList.joinToString(", ")}}"
        val subNote = when {
            listA.isNotEmpty() && Phase8GeometryStatsSetsMath.isSubset(listA, listB) -> "A زیرمجموعه B است (A ⊆ B)."
            listB.isNotEmpty() && Phase8GeometryStatsSetsMath.isSubset(listB, listA) -> "B زیرمجموعه A است (B ⊆ A)."
            both.isEmpty() -> "دو مجموعه جدا از هم هستند."
            else -> "هیچ‌کدام زیرمجموعه دیگری نیست."
        }
        EducationalResultCard(
            label = listOf("اجتماع A ∪ B", "اشتراک A ∩ B", "تفاضل A − B", "تفاضل B − A")[op],
            result = NumberFormatter.formatDigits(resStr, numberStyle),
            subtitle = NumberFormatter.formatDigits("n(A) = ${listA.size} | n(B) = ${listB.size} | $subNote", numberStyle)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NumberSystemClassifierLabTool() {
    var inputText by remember { mutableStateOf("0") }
    var presetKey by remember { mutableStateOf<String?>(null) }

    val classified: Pair<String, Pair<String, String>> = when (presetKey) {
        "sqrt2" -> Triple("√2", "I", "نمایش اعشاری نامختوم و غیرمتناوب دارد؛ پس گنگ است.").let { it.first to (it.second to it.third) }
        "sqrt9" -> Triple("√9 = 3", "N", "چون جذر دقیق 3 است، یک عدد طبیعی است.").let { it.first to (it.second to it.third) }
        "pi" -> Triple("π", "I", "عدد پی گنگ است و با کسر دو عدد صحیح برابر نیست.").let { it.first to (it.second to it.third) }
        else -> classifyFreeNumberInput(inputText)
    }

    StatsSetsToolShell(
        title = "آزمایشگر طبقه‌بندی اعداد N تا R",
        subtitle = "عدد صحیح، اعشاری یا کسر (مثل 3/4) وارد کنید یا نمونه‌های ویژه √2، √9 و π را انتخاب کنید."
    ) {
        OutlinedTextField(
            value = inputText,
            onValueChange = {
                inputText = it
                presetKey = null
            },
            label = { Text("عدد دلخواه (مثلاً 0، −5، 2.5 یا 3/4)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            listOf("sqrt2" to "√2", "sqrt9" to "√9", "pi" to "π").forEach { (key, lbl) ->
                FilterChip(
                    selected = presetKey == key,
                    onClick = { presetKey = key },
                    label = { Text(lbl) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        NumberSystemNestedDiagram(
            VisualSpec.NumberSystemNestedSpec(
                highlightValue = classified.first,
                highlightSystem = classified.second.first,
                label = "کوچک‌ترین مجموعه شامل این عدد"
            )
        )
        EducationalResultCard(
            label = "نتیجه طبقه‌بندی",
            result = "${classified.first} ∈ ${classified.second.first}",
            subtitle = classified.second.second
        )
    }
}

private fun classifyFreeNumberInput(raw: String): Pair<String, Pair<String, String>> {
    val norm = NumberTheoryEngine.normalizeNumericInput(raw)
        .replace('−', '-')
        .replace('٫', '.')
        .trim()
    if (norm.isEmpty()) return "—" to ("R" to "یک عدد معتبر وارد کنید.")
    if ('/' in norm) {
        val parts = norm.split('/')
        val num = parts.getOrNull(0)?.trim()?.toLongOrNull()
        val den = parts.getOrNull(1)?.trim()?.toLongOrNull()
        if (num != null && den != null && den != 0L) {
            val rat = Rational.of(num, den)
            return if (rat.denominator.toLong() == 1L) {
                classifyIntVal(rat.numerator.toLong(), "$num/$den")
            } else {
                "$num/$den" to ("Q" to "کسر دو عدد صحیح با مخرج غیرصفر، یک عدد گویا است.")
            }
        }
    }
    if (norm.startsWith("√") || norm.startsWith("sqrt", ignoreCase = true)) {
        val inside = norm.removePrefix("√").removePrefix("sqrt").trim().toLongOrNull()
        if (inside != null && inside >= 0) {
            val r = sqrt(inside.toDouble()).toLong()
            return if (r * r == inside) classifyIntVal(r, "√$inside = $r")
            else "√$inside" to ("I" to "عدد $inside مربع کامل نیست؛ پس √$inside گنگ است.")
        }
    }
    val intVal = norm.toLongOrNull()
    if (intVal != null) return classifyIntVal(intVal, intVal.toString())
    val dec = norm.toDoubleOrNull()
    if (dec != null) {
        return if (dec % 1.0 == 0.0) classifyIntVal(dec.toLong(), norm)
        else norm to ("Q" to "هر عدد اعشاری مختوم را می‌توان به کسر نوشت؛ پس گویا است.")
    }
    return norm to ("R" to "یک عدد صحیح، اعشاری یا کسر معتبر وارد کنید.")
}

private fun classifyIntVal(v: Long, label: String): Pair<String, Pair<String, String>> = when {
    v > 0L -> label to ("N" to "عدد صحیح مثبت عضو اعداد طبیعی (N) است.")
    v == 0L -> label to ("W" to "مطابق قرارداد ایران، صفر عضو W است ولی عضو N نیست.")
    else -> label to ("Z" to "عدد صحیح منفی کوچک‌ترین مجموعه‌اش Z است.")
}
