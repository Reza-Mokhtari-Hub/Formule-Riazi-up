package com.r.m.f.r.feature.reference.primegame

import android.content.Intent
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.AnswerFeedback
import com.r.m.f.r.core.math.GamePhase
import com.r.m.f.r.core.math.PrimeGameState
import com.r.m.f.r.core.math.PrimeQuizEngine
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import kotlinx.coroutines.delay

@Composable
fun PrimeGameScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var gameState by remember { mutableStateOf(PrimeGameState()) }

    // Pause automatically when leaving the screen so the timer never ticks in background
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_STOP) {
                gameState = PrimeQuizEngine.pauseGame(gameState)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Single lifecycle-scoped countdown loop; strictly impossible to run duplicate timers
    LaunchedEffect(gameState.phase) {
        if (gameState.phase == GamePhase.PLAYING) {
            while (gameState.phase == GamePhase.PLAYING && gameState.remainingSeconds > 0) {
                delay(1000L)
                gameState = PrimeQuizEngine.tickSecond(gameState)
            }
        }
    }

    fun shareScore() {
        val shareText = "امتیاز من در بازی فرمول ریاضی: ${gameState.score} از ${gameState.totalQuestions} سوال (دقت ${gameState.accuracyPercent}٪)!\nدانلود برنامه از مایکت: https://myket.ir/app/com.r.m.f.r"
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        runCatching {
            context.startActivity(Intent.createChooser(intent, "اشتراک‌گذاری با"))
        }
    }

    EducationalPageScaffold(
        title = stringResource(R.string.game_title),
        onBackClick = {
            gameState = PrimeQuizEngine.pauseGame(gameState)
            onBackClick()
        },
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("prime_game_list"),
            contentPadding = PaddingValues(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.game_title),
                    subtitle = stringResource(R.string.game_subtitle),
                    icon = Icons.Rounded.SportsEsports
                )
            }

            item(key = "body") {
                AnimatedContent(
                    targetState = gameState.phase,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "prime_game_phase"
                ) { phase ->
                    when (phase) {
                        GamePhase.READY -> ReadyCard(
                            onStart = { gameState = PrimeQuizEngine.startNewGame() }
                        )

                        GamePhase.PLAYING -> PlayingSection(
                            state = gameState,
                            onAnswer = { questionId, chosenPrime ->
                                gameState = PrimeQuizEngine.submitAnswer(
                                    state = gameState,
                                    questionId = questionId,
                                    chosenPrime = chosenPrime
                                )
                            },
                            onPause = { gameState = PrimeQuizEngine.pauseGame(gameState) },
                            onRestart = { gameState = PrimeQuizEngine.startNewGame() }
                        )

                        GamePhase.PAUSED -> PausedCard(
                            state = gameState,
                            onResume = { gameState = PrimeQuizEngine.resumeGame(gameState) },
                            onRestart = { gameState = PrimeQuizEngine.startNewGame() }
                        )

                        GamePhase.FINISHED -> ResultCard(
                            state = gameState,
                            onRestart = { gameState = PrimeQuizEngine.startNewGame() },
                            onShare = { shareScore() },
                            onExit = onBackClick
                        )
                    }
                }
            }

            if (gameState.phase == GamePhase.READY) {
                item(key = "rules") {
                    EducationalHintCard(
                        title = stringResource(R.string.game_rules_title),
                        text = stringResource(R.string.game_rules_body),
                        useSecondaryTone = true
                    )
                }
            } else if (gameState.phase == GamePhase.PLAYING) {
                item(key = "feedback") {
                    gameState.lastFeedback?.let { fb ->
                        FeedbackBanner(
                            feedback = fb,
                            numberStyle = numberStyle,
                            successContainer = semantic.successContainer,
                            onSuccessContainer = semantic.onSuccessContainer,
                            errorContainer = MaterialTheme.colorScheme.errorContainer,
                            onErrorContainer = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReadyCard(
    onStart: () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    EducationalContentCard(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = "آمادهٔ چالش ۶۰ ثانیه‌ای هستی؟",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )
            Text(
                text = "در هر مرحله عددی بین ${NumberFormatter.formatInt(PrimeQuizEngine.MIN_NUMBER, numberStyle)} تا ${NumberFormatter.formatInt(PrimeQuizEngine.MAX_NUMBER, numberStyle)} نمایش داده می‌شود. اعداد اول و مرکب با احتمال متعادل انتخاب می‌شوند.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = onStart,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .testTag("game_start_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = stringResource(R.string.game_start_button),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(start = Spacing.xs)
                )
            }
        }
    }
}

@Composable
private fun PlayingSection(
    state: PrimeGameState,
    onAnswer: (Int, Boolean) -> Unit,
    onPause: () -> Unit,
    onRestart: () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val timeFraction = (state.remainingSeconds.toFloat() / PrimeQuizEngine.GAME_DURATION_SECONDS.toFloat())
        .coerceIn(0f, 1f)

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
        // Scoreboard
        EducationalContentCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ScoreStat(
                    label = stringResource(R.string.game_score_label),
                    value = NumberFormatter.formatInt(state.score, numberStyle),
                    color = semantic.success,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("game_score_text")
                )
                ScoreStat(
                    label = stringResource(R.string.game_time_label),
                    value = NumberFormatter.formatInt(state.remainingSeconds, numberStyle),
                    color = if (state.remainingSeconds <= 10) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("game_timer_text")
                )
                ScoreStat(
                    label = stringResource(R.string.game_questions_label),
                    value = NumberFormatter.formatInt(state.totalQuestions, numberStyle),
                    color = semantic.info,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("game_questions_text")
                )
            }

            LinearProgressIndicator(
                progress = { timeFraction },
                modifier = Modifier.fillMaxWidth(),
                color = if (state.remainingSeconds <= 10) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
            )
        }

        // Question card
        EducationalContentCard(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Spacing.sm),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Text(
                    text = stringResource(R.string.game_question_prompt),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Text(
                        text = NumberFormatter.formatInt(state.currentNumber, numberStyle),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontFamily = MathFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 68.sp
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.testTag("game_current_number")
                    )
                }
            }
        }

        // Choice buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Button(
                onClick = { onAnswer(state.currentQuestionId, true) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = semantic.success,
                    contentColor = semantic.onSuccess
                ),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 64.dp)
                    .testTag("game_prime_button")
            ) {
                Text(
                    text = stringResource(R.string.game_prime_choice),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            FilledTonalButton(
                onClick = { onAnswer(state.currentQuestionId, false) },
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 64.dp)
                    .testTag("game_composite_button")
            ) {
                Text(
                    text = stringResource(R.string.game_composite_choice),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            }
        }

        // Secondary controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            OutlinedButton(
                onClick = onPause,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = Spacing.minTouchTarget)
                    .testTag("game_pause_button")
            ) {
                Icon(Icons.Rounded.Pause, contentDescription = null, modifier = Modifier.size(18.dp))
                Text(
                    text = stringResource(R.string.game_pause_button),
                    modifier = Modifier.padding(start = 6.dp)
                )
            }
            OutlinedButton(
                onClick = onRestart,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = Spacing.minTouchTarget)
                    .testTag("game_restart_mid_button")
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Text(
                    text = stringResource(R.string.game_restart_button),
                    modifier = Modifier.padding(start = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun PausedCard(
    state: PrimeGameState,
    onResume: () -> Unit,
    onRestart: () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    EducationalContentCard {
        Text(
            text = stringResource(R.string.game_paused_title),
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "امتیاز فعلی: ${NumberFormatter.formatInt(state.score, numberStyle)}  •  زمان باقی‌مانده: ${NumberFormatter.formatInt(state.remainingSeconds, numberStyle)} ثانیه",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(
            onClick = onResume,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = Spacing.minTouchTarget)
                .testTag("game_resume_button")
        ) {
            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
            Text(
                text = stringResource(R.string.game_resume_button),
                modifier = Modifier.padding(start = 6.dp)
            )
        }
        OutlinedButton(
            onClick = onRestart,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = Spacing.minTouchTarget)
        ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
            Text(
                text = stringResource(R.string.game_restart_button),
                modifier = Modifier.padding(start = 6.dp)
            )
        }
    }
}

@Composable
private fun ResultCard(
    state: PrimeGameState,
    onRestart: () -> Unit,
    onShare: () -> Unit,
    onExit: () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    EducationalContentCard(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f),
        modifier = Modifier.testTag("game_result_card")
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = stringResource(R.string.game_result_title),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Spacing.sm),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ScoreStat(
                        label = stringResource(R.string.game_score_label),
                        value = NumberFormatter.formatInt(state.score, numberStyle),
                        color = semantic.success,
                        modifier = Modifier.weight(1f)
                    )
                    ScoreStat(
                        label = "صحیح",
                        value = NumberFormatter.formatInt(state.correctCount, numberStyle),
                        color = semantic.info,
                        modifier = Modifier.weight(1f)
                    )
                    ScoreStat(
                        label = "غلط",
                        value = NumberFormatter.formatInt(state.wrongCount, numberStyle),
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f)
                    )
                    ScoreStat(
                        label = "دقت",
                        value = "${NumberFormatter.formatInt(state.accuracyPercent, numberStyle)}٪",
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Button(
                onClick = onRestart,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = Spacing.minTouchTarget)
                    .testTag("game_play_again_button")
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(20.dp))
                Text(
                    text = stringResource(R.string.game_restart_button),
                    modifier = Modifier.padding(start = 6.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                FilledTonalButton(
                    onClick = onShare,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("game_share_button")
                ) {
                    Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text(
                        text = stringResource(R.string.game_share_button),
                        modifier = Modifier.padding(start = 4.dp),
                        maxLines = 1
                    )
                }
                OutlinedButton(
                    onClick = onExit,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("game_exit_button")
                ) {
                    Text(stringResource(R.string.game_finish_button))
                }
            }
        }
    }
}

@Composable
private fun ScoreStat(
    label: String,
    value: String,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontFamily = MathFontFamily,
                fontWeight = FontWeight.ExtraBold
            ),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun FeedbackBanner(
    feedback: AnswerFeedback,
    numberStyle: com.r.m.f.r.core.settings.NumberStyle,
    successContainer: androidx.compose.ui.graphics.Color,
    onSuccessContainer: androidx.compose.ui.graphics.Color,
    errorContainer: androidx.compose.ui.graphics.Color,
    onErrorContainer: androidx.compose.ui.graphics.Color
) {
    val bg = if (feedback.wasCorrect) successContainer else errorContainer
    val fg = if (feedback.wasCorrect) onSuccessContainer else onErrorContainer
    val numText = NumberFormatter.formatInt(feedback.questionNumber, numberStyle)
    val detail = if (feedback.wasPrime) {
        "عدد $numText اول است (فقط بر 1 و خودش بخش‌پذیر است)."
    } else {
        val pair = feedback.proofFactorPair
        if (pair != null) {
            "عدد $numText مرکب است، زیرا $numText = ${NumberFormatter.formatDigits("${pair.first} × ${pair.second}", numberStyle)}."
        } else {
            "عدد $numText مرکب است."
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("game_feedback_banner"),
        shape = MaterialTheme.shapes.medium,
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(Spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Icon(
                imageVector = if (feedback.wasCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(22.dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = if (feedback.wasCorrect) "آفرین! پاسخ درست بود (+1)" else "اشتباه شد (−2)",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = fg
                )
                Text(
                    text = NumberFormatter.formatDigits(detail, numberStyle),
                    style = MaterialTheme.typography.bodySmall,
                    color = fg
                )
            }
        }
    }
}
