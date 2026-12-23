package com.r.m.f.r.feature.treasure

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.core.components.AnimatedXpText
import com.r.m.f.r.core.components.ConfettiCelebrationOverlay
import com.r.m.f.r.core.components.FormulaMascot
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.components.MascotMood
import com.r.m.f.r.core.components.MathTypeset
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.feedback.HapticFeedbackHelper
import com.r.m.f.r.core.feedback.ShareHelper
import com.r.m.f.r.core.feedback.SoundSynthEngine
import com.r.m.f.r.core.gamification.BadgeCatalog
import com.r.m.f.r.core.gamification.BadgeSymbol
import com.r.m.f.r.core.gamification.DailyChallengeEngine
import com.r.m.f.r.core.gamification.DailyGoalProgress
import com.r.m.f.r.core.gamification.GamificationRepository
import com.r.m.f.r.core.gamification.GamificationSnapshot
import com.r.m.f.r.core.gamification.JalaliCalendar
import com.r.m.f.r.core.gamification.LevelTitles
import com.r.m.f.r.core.gamification.LocalDay
import com.r.m.f.r.core.gamification.MathBadge
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.XpCalculator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.notebook.FormulaFavoritesStore
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

class TreasureActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val settingsRepo = SettingsRepository.getInstance(this)
        setContent {
            val appSettings by settingsRepo.settings.collectAsStateWithLifecycle()
            FormulaRiaziTheme(appSettings = appSettings) {
                TreasureScreen(
                    studentGrade = appSettings.studentGrade,
                    dailyGoalTarget = appSettings.dailyGoal,
                    soundEnabled = appSettings.soundEnabled,
                    hapticsEnabled = appSettings.hapticsEnabled,
                    onBackClick = { finish() }
                )
            }
        }
    }
}

@Composable
private fun TreasureScreen(
    studentGrade: Int,
    dailyGoalTarget: Int,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    val gamificationRepo = remember(context) { GamificationRepository(context) }
    val history = remember(context) { DataStorePracticeHistoryBackend.getInstance(context) }
    val favStore = remember(context) { FormulaFavoritesStore(context) }
    val today = remember { LocalDay.fromEpochMs(System.currentTimeMillis()) }
    val jalaliToday = remember(today) { JalaliCalendar.fromGregorian(today) }

    var snapshot by remember { mutableStateOf(GamificationSnapshot()) }
    var showChallenge by remember { mutableStateOf(false) }
    var challengeDoneToday by remember { mutableStateOf(gamificationRepo.isDailyChallengeCompletedToday()) }
    var confettiTrigger by remember { mutableIntStateOf(0) }
    var refreshKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(refreshKey) {
        val baseXp = history.getTotalXp()
        val allStats = history.getAllSectionProgress()
        val lessons = allStats.values.sumOf { it.studiedLessonsCount }
        val practice = allStats.values.sumOf { it.totalAnswered }
        val quizzes = allStats.values.count { it.bestQuizStars > 0 }
        val explored = allStats.values.count { it.studiedLessonsCount > 0 || it.totalAnswered > 0 || it.toolUseCount > 0 }
        snapshot = gamificationRepo.buildSnapshot(
            baseXpFromHistory = baseXp,
            lessonsStudied = lessons,
            practiceAnswered = practice,
            quizzesCompleted = quizzes,
            favoritesCount = favStore.load().size,
            exploredModulesCount = explored
        )
        challengeDoneToday = gamificationRepo.isDailyChallengeCompletedToday()
    }

    val levelProgress = remember(snapshot.totalXp) { XpCalculator.levelProgress(snapshot.totalXp) }
    val levelTitle = remember(levelProgress.level) { LevelTitles.titleForLevel(levelProgress.level) }
    val dailyGoal = remember(dailyGoalTarget, snapshot.todayCompletedActivities) {
        DailyGoalProgress(dailyGoalTarget, snapshot.todayCompletedActivities)
    }
    val unlocked = remember(snapshot) { BadgeCatalog.unlockedBadges(snapshot).map { it.id }.toSet() }

    BackHandler(enabled = showChallenge) { showChallenge = false }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = if (showChallenge) "چالش روزانه" else "گنجینهٔ من",
                onBackClick = {
                    if (showChallenge) showChallenge = false else onBackClick()
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            if (showChallenge) {
                DailyChallengeView(
                    today = today,
                    studentGrade = studentGrade,
                    soundEnabled = soundEnabled,
                    hapticsEnabled = hapticsEnabled,
                    onFinished = { correct ->
                        gamificationRepo.markDailyChallengeCompleted(correct)
                        refreshKey++
                        confettiTrigger++
                        showChallenge = false
                    }
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().widthIn(max = 720.dp),
                    contentPadding = PaddingValues(Spacing.md),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    item(key = "hero") {
                        Surface(
                            modifier = Modifier.fillMaxWidth().testTag("treasure_hero_card"),
                            shape = MaterialTheme.shapes.large,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Column(
                                modifier = Modifier.padding(Spacing.md),
                                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                                ) {
                                    FormulaMascot(
                                        mood = if (dailyGoal.isMet) MascotMood.CELEBRATE else MascotMood.HAPPY,
                                        size = 70.dp
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = NumberFormatter.formatDigits("سطح ${levelProgress.level}: $levelTitle", numberStyle),
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        AnimatedXpText(
                                            xp = snapshot.totalXp,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = NumberFormatter.formatDigits("امروز: ${jalaliToday.formatShort()}", numberStyle),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                        )
                                    }
                                }
                                LinearProgressIndicator(
                                    progress = { levelProgress.progressInLevel },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Text(
                                    text = NumberFormatter.formatDigits(
                                        "${levelProgress.nextLevelStartXp - snapshot.totalXp} امتیاز تا سطح ${levelProgress.level + 1}",
                                        numberStyle
                                    ),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }

                    item(key = "streak_goal") {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(Spacing.md),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(Icons.Rounded.LocalFireDepartment, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(30.dp))
                                    Text(NumberFormatter.formatDigits("${snapshot.streak.currentStreak} روز", numberStyle), style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                                    Text("پیوستگی فعلی", style = MaterialTheme.typography.labelSmall)
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Icon(Icons.Rounded.Shield, contentDescription = null, modifier = Modifier.size(16.dp), tint = if (snapshot.streak.shieldAvailable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline)
                                        Text(
                                            if (snapshot.streak.shieldAvailable) "سپر هفتگی آماده" else "سپر استفاده شده",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(Spacing.md),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    val ringColor = MaterialTheme.colorScheme.primary
                                    val trackColor = MaterialTheme.colorScheme.surfaceVariant
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(56.dp)) {
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            val stroke = Stroke(width = 7f, cap = StrokeCap.Round)
                                            drawArc(trackColor, 0f, 360f, false, style = stroke)
                                            drawArc(ringColor, -90f, 360f * dailyGoal.fraction, false, style = stroke)
                                        }
                                        Text(
                                            NumberFormatter.formatDigits("${dailyGoal.completedToday}/${dailyGoal.goalTarget}", numberStyle),
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                                        )
                                    }
                                    Text("هدف روزانه", style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                                    Text(
                                        NumberFormatter.formatDigits(dailyGoal.messageFa, numberStyle),
                                        style = MaterialTheme.typography.labelSmall,
                                        textAlign = TextAlign.Center,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    item(key = "daily_challenge") {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(Spacing.md),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("چالش روزانه (۵ سؤال)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                    Text(
                                        if (challengeDoneToday) "چالش امروز را انجام دادی! فردا سؤال‌های تازه منتظرته."
                                        else NumberFormatter.formatDigits("ویژهٔ پایه $studentGrade • بدون نمره منفی", numberStyle),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Button(
                                    onClick = {
                                        HapticFeedbackHelper.tap(view, hapticsEnabled)
                                        showChallenge = true
                                    },
                                    enabled = !challengeDoneToday,
                                    modifier = Modifier.heightIn(min = 48.dp).testTag("daily_challenge_btn")
                                ) {
                                    Text(if (challengeDoneToday) "کامل شد" else "شروع")
                                }
                            }
                        }
                    }

                    item(key = "badges_header") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                NumberFormatter.formatDigits("نشان‌های من (${unlocked.size} از ${BadgeCatalog.allBadges.size})", numberStyle),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            OutlinedButton(
                                onClick = {
                                    ShareHelper.shareText(
                                        context,
                                        "در اپلیکیشن فرمول ریاضی به سطح ${levelProgress.level} ($levelTitle) رسیدم و ${unlocked.size} نشان باز کردم!"
                                    )
                                },
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                                Text("اشتراک", modifier = Modifier.padding(start = 6.dp))
                            }
                        }
                    }

                    items(BadgeCatalog.allBadges.chunked(2)) { pair ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                            pair.forEach { badge ->
                                BadgeCard(
                                    badge = badge,
                                    isUnlocked = badge.id in unlocked,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) Box(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
            ConfettiCelebrationOverlay(trigger = confettiTrigger)
        }
    }
}

@Composable
private fun BadgeCard(
    badge: MathBadge,
    isUnlocked: Boolean,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val accent = MaterialTheme.colorScheme.tertiary
    val muted = MaterialTheme.colorScheme.outlineVariant
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = if (isUnlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, if (isUnlocked) primary.copy(alpha = 0.45f) else muted)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(48.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val c = Offset(size.width / 2f, size.height / 2f)
                    val r = size.minDimension * 0.44f
                    drawCircle(color = if (isUnlocked) primary.copy(alpha = 0.16f) else muted.copy(alpha = 0.35f), radius = r, center = c)
                    if (isUnlocked) {
                        val color = when (badge.symbol) {
                            BadgeSymbol.FLAME, BadgeSymbol.CROWN, BadgeSymbol.TROPHY -> accent
                            else -> primary
                        }
                        val pts = Path()
                        val spikes = 5
                        for (i in 0 until spikes * 2) {
                            val rad = if (i % 2 == 0) r * 0.58f else r * 0.28f
                            val ang = (i * 180.0 / spikes - 90.0) * PI / 180.0
                            val px = c.x + rad * cos(ang).toFloat()
                            val py = c.y + rad * sin(ang).toFloat()
                            if (i == 0) pts.moveTo(px, py) else pts.lineTo(px, py)
                        }
                        pts.close()
                        drawPath(pts, color = color)
                    } else {
                        drawOval(
                            color = Color.Gray.copy(alpha = 0.35f),
                            topLeft = Offset(c.x - r * 0.4f, c.y - r * 0.4f),
                            size = Size(r * 0.8f, r * 0.8f),
                            style = Stroke(3f)
                        )
                    }
                }
                if (!isUnlocked) {
                    Icon(Icons.Rounded.Lock, contentDescription = "قفل", modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Text(
                badge.title,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center,
                color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                badge.description,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DailyChallengeView(
    today: LocalDay,
    studentGrade: Int,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onFinished: (Int) -> Unit
) {
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    val questions = remember(today, studentGrade) { DailyChallengeEngine.generateForDate(today, studentGrade) }
    var index by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var answeredOpt by remember { mutableStateOf<Int?>(null) }

    if (questions.isEmpty()) {
        Text("امروز سؤالی برای چالش آماده نبود.", modifier = Modifier.padding(Spacing.lg))
        return
    }
    val q = questions[index]

    Column(
        modifier = Modifier.fillMaxSize().widthIn(max = 720.dp).padding(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        Text(
            NumberFormatter.formatDigits("سؤال ${index + 1} از ${questions.size}", numberStyle),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Column(modifier = Modifier.padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                MathTypeset(expression = q.prompt, fontSize = MaterialTheme.typography.titleMedium.fontSize)
                q.mathExpression?.let { expr ->
                    MathTypeset(expression = expr, fontSize = MaterialTheme.typography.headlineSmall.fontSize)
                }
            }
        }
        q.options.forEachIndexed { idx, opt ->
            val picked = answeredOpt == idx
            Button(
                onClick = {
                    if (answeredOpt != null) return@Button
                    answeredOpt = idx
                    if (idx == q.correctOptionIndex) {
                        correctCount++
                        SoundSynthEngine.play(SoundSynthEngine.SoundCue.CORRECT, soundEnabled)
                        HapticFeedbackHelper.success(view, hapticsEnabled)
                    } else {
                        SoundSynthEngine.play(SoundSynthEngine.SoundCue.WRONG, soundEnabled)
                        HapticFeedbackHelper.wrong(view, hapticsEnabled)
                    }
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
            ) {
                MathTypeset(
                    expression = opt + if (picked && idx == q.correctOptionIndex) " ✓" else "",
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
        if (answeredOpt != null) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                MathTypeset(expression = q.explanation, modifier = Modifier.padding(Spacing.sm))
            }
            OutlinedButton(
                onClick = {
                    if (index + 1 >= questions.size) {
                        onFinished(correctCount)
                    } else {
                        index++
                        answeredOpt = null
                    }
                },
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
            ) {
                Text(if (index + 1 >= questions.size) "پایان چالش و دریافت امتیاز" else "سؤال بعدی")
            }
        }
    }
}
