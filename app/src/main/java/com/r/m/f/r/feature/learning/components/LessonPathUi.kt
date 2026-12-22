package com.r.m.f.r.feature.learning.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayCircleOutline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.MascotMood
import com.r.m.f.r.core.components.MathMascotCanvas
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalLargeButtonsMode
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.WorkedExample
import kotlin.random.Random

/**
 * Node inside the open (unlocked) Lesson Path so students can browse lessons freely
 * while seeing clear checkmarks for studied lessons.
 */
@Composable
fun LessonPathNodeCard(
    index: Int,
    lesson: LessonItem,
    isStudied: Boolean,
    onOpenLesson: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val minHeight = if (LocalLargeButtonsMode.current) 64.dp else 56.dp

    Card(
        onClick = onOpenLesson,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .testTag("lesson_path_node_${lesson.id}"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = if (isStudied) {
                semantic.successContainer.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (isStudied) semantic.success.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.md, vertical = Spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        if (isStudied) semantic.success
                        else MaterialTheme.colorScheme.primaryContainer
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isStudied) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "مطالعه شده",
                        tint = semantic.onSuccessContainer,
                        modifier = Modifier.size(22.dp)
                    )
                } else {
                    Text(
                        text = NumberFormatter.formatInt(index + 1, numberStyle),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (isStudied) "یاد گرفته شد — برای مرور دوباره بزن" else "شروع درس مرحله‌به‌مرحله",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isStudied) semantic.onSuccessContainer else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = if (isStudied) Icons.Rounded.CheckCircle else Icons.Rounded.PlayCircleOutline,
                contentDescription = null,
                tint = if (isStudied) semantic.success else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

/**
 * Focused 4-stage interactive lesson viewer:
 * 0: توضیح (concept + formula + visual)
 * 1: مثال حل‌شده (worked example)
 * 2: خودت امتحان کن (1-2 instant mini-checks WITHOUT consuming the Practice pool)
 * 3: جمع‌بندی و علامت «یاد گرفتم» (+25 XP via existing Phase 2 backend)
 */
@Composable
fun LessonStepViewerCard(
    lessonIndex: Int,
    lessonCount: Int,
    lesson: LessonItem,
    workedExample: WorkedExample?,
    templates: List<QuestionTemplate>,
    isStudied: Boolean,
    hasNextLesson: Boolean,
    onMarkStudied: (Boolean) -> Unit,
    onClose: () -> Unit,
    onNextLesson: () -> Unit,
    modifier: Modifier = Modifier,
    enableReadAloud: Boolean = false
) {
    BackHandler(onBack = onClose)

    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val stepLabels = listOf("توضیح", "مثال حل‌شده", "خودت امتحان کن", "جمع‌بندی")
    var stage by rememberSaveable(lesson.id) { mutableIntStateOf(0) }
    val minBtnHeight = if (enableReadAloud || LocalLargeButtonsMode.current) 56.dp else Spacing.minTouchTarget

    // Use curated lesson mini-checks when available; otherwise ephemeral template checks (never consumes Practice pool)
    val miniChecks: List<GeneratedQuestion> = remember(lesson.id, lesson.miniChecks, templates) {
        if (lesson.miniChecks.isNotEmpty()) {
            lesson.miniChecks.map { mc ->
                GeneratedQuestion(
                    id = mc.id,
                    templateId = "lesson_mini_${lesson.id}",
                    moduleKey = lesson.id,
                    skillTag = "mini_check",
                    difficulty = com.r.m.f.r.core.practice.DifficultyLevel.EASY,
                    semanticFingerprint = "mini:${mc.id}",
                    prompt = mc.prompt,
                    mathExpression = mc.mathExpression,
                    options = mc.options,
                    correctOptionIndex = mc.correctOptionIndex,
                    steps = listOf(mc.explanation),
                    explanation = mc.explanation
                )
            }
        } else if (templates.isEmpty()) {
            emptyList()
        } else {
            val seed = lesson.id.hashCode() + lessonIndex * 31
            val rng = Random(seed)
            val chosen = templates.shuffled(rng).take(2)
            chosen.mapNotNull { tpl -> runCatching { tpl.generator(rng) }.getOrNull()?.takeIf { it.isValid() } }
        }
    }
    var miniAnswers by remember(lesson.id) { mutableStateOf<Map<String, Int>>(emptyMap()) }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("lesson_step_viewer_${lesson.id}"),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onClose,
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "بازگشت به مسیر درس‌ها",
                        modifier = Modifier.size(18.dp)
                    )
                    Text("مسیر درس‌ها", modifier = Modifier.padding(start = 4.dp))
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = NumberFormatter.formatDigits("درس ${lessonIndex + 1} از $lessonCount", numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText,
                    modifier = Modifier.weight(1f)
                )
                lesson.gradeLabel?.let { grade ->
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits(grade, numberStyle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            LinearProgressIndicator(
                progress = { (stage + 1f) / stepLabels.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(CircleShape)
            )
            Text(
                text = NumberFormatter.formatDigits(
                    "گام ${stage + 1} از ${stepLabels.size}: ${stepLabels[stage]}",
                    numberStyle
                ),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedContent(
                targetState = stage,
                label = "lesson_stage"
            ) { currentStage ->
                when (currentStage) {
                    0 -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        if (enableReadAloud) {
                            com.r.m.f.r.core.components.PersianTtsButton(
                                textToRead = "${lesson.title}. ${lesson.explanation}",
                                buttonLabel = "خواندن درس",
                                testTag = "tts_lesson_${lesson.id}"
                            )
                        }
                        Text(
                            text = NumberFormatter.formatDigits(lesson.explanation, numberStyle),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        lesson.formula?.let { FormulaContainer(expression = it) }
                        lesson.visual?.let { RenderVisualSpec(it) }
                        lesson.keyPoint?.let { point ->
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "نکتهٔ مهم: ${NumberFormatter.formatDigits(point, numberStyle)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(Spacing.sm)
                                )
                            }
                        }
                        lesson.commonMistake?.let { mistake ->
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "اشتباه رایج: ${NumberFormatter.formatDigits(mistake, numberStyle)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    modifier = Modifier.padding(Spacing.sm)
                                )
                            }
                        }
                        lesson.realLifeUse?.let { life ->
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "کاربرد در زندگی: ${NumberFormatter.formatDigits(life, numberStyle)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(Spacing.sm)
                                )
                            }
                        }
                    }

                    1 -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        if (workedExample != null) {
                            WorkedExampleCard(workedExample)
                        } else {
                            Text(
                                text = "برای این درس، ابتدا فرمول و نکتهٔ کلیدی را مرور کن و سپس در مرحلهٔ بعد خودت را امتحان کن.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            lesson.formula?.let { FormulaContainer(expression = it) }
                        }
                    }

                    2 -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        if (miniChecks.isEmpty()) {
                            Text(
                                text = "تمرین‌های کامل این بخش در تب «تمرین» منتظر تو هستند!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            Text(
                                text = "پاسخ این سؤال‌های کوتاه فقط برای اطمینان از یادگیری است و استخر تمرین را مصرف نمی‌کند.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            miniChecks.forEachIndexed { idx, q ->
                                GeneratedQuestionCard(
                                    index = idx,
                                    question = q,
                                    savedSelectedOption = miniAnswers[q.id],
                                    onOptionSelected = { optIdx, _ ->
                                        miniAnswers = miniAnswers + (q.id to optIdx)
                                    }
                                )
                            }
                        }
                    }

                    else -> Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Spacing.sm),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        MathMascotCanvas(
                            mood = if (isStudied) MascotMood.CELEBRATE else MascotMood.HAPPY,
                            size = 88.dp
                        )
                        Text(
                            text = if (isStudied) "آفرین! این درس را یاد گرفتی." else "جمع‌بندی درس تمام شد!",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        lesson.keyPoint?.let { point ->
                            Text(
                                text = NumberFormatter.formatDigits(point, numberStyle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                        Button(
                            onClick = { onMarkStudied(!isStudied) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = minBtnHeight)
                                .testTag("lesson_mark_studied_${lesson.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (isStudied) "مطالعه شد (لغو نشان)" else "یاد گرفتم! (+۲۵ امتیاز تجربه)",
                                modifier = Modifier.padding(start = 6.dp)
                            )
                        }
                        if (hasNextLesson) {
                            FilledTonalButton(
                                onClick = {
                                    if (!isStudied) onMarkStudied(true)
                                    onNextLesson()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = minBtnHeight)
                                    .testTag("lesson_next_button")
                            ) {
                                Text("درس بعدی ←")
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                if (stage > 0) {
                    OutlinedButton(
                        onClick = { stage-- },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = minBtnHeight)
                    ) {
                        Text("گام قبلی")
                    }
                }
                if (stage < stepLabels.lastIndex) {
                    Button(
                        onClick = { stage++ },
                        modifier = Modifier
                            .weight(if (stage > 0) 1.6f else 1f)
                            .heightIn(min = minBtnHeight)
                            .testTag("lesson_next_stage_button")
                    ) {
                        Text("گام بعدی")
                    }
                }
            }
        }
    }
}
