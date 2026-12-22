package com.r.m.f.r.feature.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MascotMood
import com.r.m.f.r.core.components.MathMascotCanvas
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle

/**
 * Short 3-page skippable local onboarding shown once on first launch.
 * Zero network, zero permissions; everything stays on the student's phone.
 */
@Composable
fun OnboardingScreen(
    initialGrade: Int,
    initialNickname: String,
    initialDailyGoal: Int,
    onComplete: (grade: Int, nickname: String, dailyGoal: Int) -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    var page by rememberSaveable { mutableIntStateOf(0) }
    var selectedGrade by rememberSaveable { mutableIntStateOf(initialGrade.coerceIn(1, 9)) }
    var nickname by rememberSaveable { mutableStateOf(initialNickname) }
    var dailyGoal by rememberSaveable { mutableIntStateOf(initialDailyGoal.coerceIn(1, 3)) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 560.dp)
                    .fillMaxSize()
                    .padding(Spacing.lg),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        repeat(3) { idx ->
                            Box(
                                modifier = Modifier
                                    .size(width = if (idx == page) 24.dp else 8.dp, height = 8.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (idx == page) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.outlineVariant
                                    )
                            )
                        }
                    }
                    TextButton(
                        onClick = onSkip,
                        modifier = Modifier
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("onboarding_skip_button")
                    ) {
                        Text("رد کردن")
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                AnimatedContent(
                    targetState = page,
                    label = "onboarding_page"
                ) { currentPage ->
                    when (currentPage) {
                        0 -> Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(Spacing.md),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            MathMascotCanvas(mood = MascotMood.HAPPY, size = 128.dp)
                            Text(
                                text = "سلام! به «فرمول ریاضی» خوش آمدی",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "من همراه کوچک ریاضی تو هستم. همه‌چیز این‌جا آفلاین، بدون تبلیغ و کاملاً روی گوشی خودت ذخیره می‌شود.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }

                        1 -> Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(Spacing.md),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            MathMascotCanvas(mood = MascotMood.THINKING, size = 96.dp)
                            Text(
                                text = "پایهٔ تحصیلی‌ات را انتخاب کن",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "تا بخش‌های مناسب تو را همین‌جا در صفحهٔ اصلی جلوتر نشان بدهم. هر وقت بخواهی در تنظیمات عوض می‌شود.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(3),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                                verticalArrangement = Arrangement.spacedBy(Spacing.xs),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(220.dp)
                            ) {
                                items((1..9).toList()) { grade ->
                                    val isSelected = selectedGrade == grade
                                    Surface(
                                        onClick = { selectedGrade = grade },
                                        shape = MaterialTheme.shapes.medium,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.surfaceContainerLow,
                                        border = BorderStroke(
                                            width = if (isSelected) 2.dp else 1.dp,
                                            color = if (isSelected) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.outlineVariant
                                        ),
                                        modifier = Modifier
                                            .heightIn(min = 56.dp)
                                            .testTag("onboarding_grade_$grade")
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = NumberFormatter.formatDigits("پایه $grade", numberStyle),
                                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                                else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        else -> Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(Spacing.md),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            MathMascotCanvas(mood = MascotMood.CELEBRATE, size = 104.dp)
                            Text(
                                text = "دوست داری چطور صدایت بزنم؟",
                                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            OutlinedTextField(
                                value = nickname,
                                onValueChange = { nickname = it.take(24) },
                                label = { Text("نام مستعار (اختیاری)") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("onboarding_nickname_input")
                            )
                            Text(
                                text = "هدف روزانه‌ات چند درس یا تمرین باشد؟",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                            ) {
                                (1..3).forEach { goal ->
                                    val selected = dailyGoal == goal
                                    if (selected) {
                                        Button(
                                            onClick = { dailyGoal = goal },
                                            modifier = Modifier
                                                .weight(1f)
                                                .heightIn(min = 52.dp)
                                        ) {
                                            Text(NumberFormatter.formatDigits("$goal مورد", numberStyle))
                                        }
                                    } else {
                                        OutlinedButton(
                                            onClick = { dailyGoal = goal },
                                            modifier = Modifier
                                                .weight(1f)
                                                .heightIn(min = 52.dp)
                                        ) {
                                            Text(NumberFormatter.formatDigits("$goal مورد", numberStyle))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    if (page > 0) {
                        FilledTonalButton(
                            onClick = { page-- },
                            modifier = Modifier
                                .heightIn(min = 52.dp)
                                .weight(1f)
                        ) {
                            Text("قبلی")
                        }
                    }
                    Button(
                        onClick = {
                            if (page < 2) {
                                page++
                            } else {
                                onComplete(selectedGrade, nickname, dailyGoal)
                            }
                        },
                        modifier = Modifier
                            .heightIn(min = 52.dp)
                            .weight(if (page > 0) 2f else 1f)
                            .testTag("onboarding_next_button")
                    ) {
                        Text(if (page < 2) "ادامه" else "شروع یادگیری")
                    }
                }
            }
        }
    }
}
