package com.r.m.f.r.feature.practice

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.MistakeEntry
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.SectionProgressCalculator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.learning.components.GeneratedQuestionCard
import kotlinx.coroutines.launch

@Composable
fun MistakeNotebookScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val history = remember(context) { DataStorePracticeHistoryBackend.getInstance(context) }

    var mistakes by remember { mutableStateOf<List<MistakeEntry>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var showConfirmClear by remember { mutableStateOf(false) }
    var statusBanner by remember { mutableStateOf<String?>(null) }

    val sectionTitlesByKey = remember {
        SectionCatalog.allSections.associate { section ->
            SectionProgressCalculator.progressKeyFor(section.id) to section.title
        }
    }

    LaunchedEffect(Unit) {
        mistakes = history.getMistakes()
        isLoading = false
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = stringResource(R.string.mistake_notebook_title),
                onBackClick = onBackClick,
                actions = {
                    if (mistakes.isNotEmpty()) {
                        IconButton(
                            onClick = { showConfirmClear = true },
                            modifier = Modifier.testTag("mistake_clear_all_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "پاک‌کردن همه اشتباهات",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize()
                    .testTag("mistake_notebook_list"),
                contentPadding = PaddingValues(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                item(key = "header") {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(Spacing.md),
                            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoStories,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = NumberFormatter.formatDigits(
                                        "سؤال‌های نیازمند مرور: ${mistakes.size} از ${PracticeEngine.MAX_MISTAKES_NOTEBOOK}",
                                        numberStyle
                                    ),
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            Text(
                                text = "هر سؤالی را که اشتباه پاسخ داده‌اید اینجا دوباره حل کنید. با پاسخ درست، از دفترچه خط می‌خورد و امتیاز تجربه دریافت می‌کنید.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

                statusBanner?.let { banner ->
                    item(key = "status_banner") {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.small,
                            color = semantic.successContainer,
                            border = BorderStroke(1.dp, semantic.success.copy(alpha = 0.4f))
                        ) {
                            Row(
                                modifier = Modifier.padding(Spacing.sm),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = semantic.onSuccessContainer
                                )
                                Text(
                                    text = NumberFormatter.formatDigits(banner, numberStyle),
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = semantic.onSuccessContainer
                                )
                            }
                        }
                    }
                }

                if (!isLoading && mistakes.isEmpty()) {
                    item(key = "empty") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = Spacing.xl, horizontal = Spacing.md)
                                .testTag("mistake_notebook_empty"),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(semantic.successContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = semantic.onSuccessContainer,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            Text(
                                text = "دفترچه اشتباهات خالی است!",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "عالی است! فعلاً هیچ پاسخ نادرستی برای مرور ذخیره نشده است. هر زمان در تمرین یا آزمون پاسخی اشتباه باشد، برای یادگیری دوباره اینجا ثبت می‌شود.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    itemsIndexed(mistakes, key = { _, entry -> entry.id }) { index, entry ->
                        var retryToken by remember(entry.id) { mutableIntStateOf(0) }
                        var hintStage by remember(entry.id) { mutableIntStateOf(0) }
                        var solvedCorrectly by remember(entry.id) { mutableStateOf(false) }
                        val sectionTitle = sectionTitlesByKey[entry.moduleKey] ?: entry.moduleKey

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(Spacing.sm),
                                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.secondaryContainer
                                    ) {
                                        Text(
                                            text = "بخش: $sectionTitle",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    TextButton(
                                        onClick = {
                                            scope.launch {
                                                history.removeMistake(entry.id)
                                                mistakes = history.getMistakes()
                                            }
                                        },
                                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                                    ) {
                                        Text("حذف")
                                    }
                                }

                                androidx.compose.runtime.key(retryToken) {
                                    GeneratedQuestionCard(
                                        index = index,
                                        question = entry.question.copy(id = "${entry.id}_$retryToken"),
                                        revealedHintStage = hintStage,
                                        onHintStageChanged = { hintStage = it },
                                        onOptionSelected = { _, isCorrect ->
                                            solvedCorrectly = isCorrect
                                        }
                                    )
                                }

                                if (solvedCorrectly) {
                                    FilledTonalButton(
                                        onClick = {
                                            scope.launch {
                                                val xp = history.resolveMistake(entry.id)
                                                mistakes = history.getMistakes()
                                                statusBanner = "آفرین! سؤال برطرف شد و $xp امتیاز تجربه گرفتید."
                                            }
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = Spacing.minTouchTarget)
                                            .testTag("resolve_mistake_${entry.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(
                                            text = "یاد گرفتم — حذف از دفترچه",
                                            modifier = Modifier.padding(start = 6.dp)
                                        )
                                    }
                                } else {
                                    OutlinedButton(
                                        onClick = {
                                            retryToken++
                                        },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = Spacing.minTouchTarget)
                                    ) {
                                        Text("پاک‌کردن انتخاب و تلاش مجدد")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showConfirmClear) {
        AlertDialog(
            onDismissRequest = { showConfirmClear = false },
            title = { Text("پاک‌کردن دفترچه اشتباهات") },
            text = { Text("تمام سؤال‌های ذخیره‌شده در دفترچه اشتباهات حذف می‌شوند. ادامه می‌دهید؟") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showConfirmClear = false
                        scope.launch {
                            history.clearAllMistakes()
                            mistakes = emptyList()
                            statusBanner = null
                        }
                    }
                ) { Text("پاک کن") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmClear = false }) { Text("انصراف") }
            }
        )
    }
}
