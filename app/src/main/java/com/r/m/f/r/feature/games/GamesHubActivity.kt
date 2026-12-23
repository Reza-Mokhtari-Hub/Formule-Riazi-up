package com.r.m.f.r.feature.games

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.ScatterPlot
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.core.components.ConfettiCelebrationOverlay
import com.r.m.f.r.core.components.FormulaMascot
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.components.MascotMood
import com.r.m.f.r.core.components.MathTypeset
import com.r.m.f.r.core.components.rememberShakeOffset
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.feedback.HapticFeedbackHelper
import com.r.m.f.r.core.feedback.SoundSynthEngine
import com.r.m.f.r.core.gamification.GamificationRepository
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.navigation.AppNavigator
import kotlinx.coroutines.delay
import kotlin.math.min
import kotlin.math.roundToInt

class GamesHubActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val settingsRepo = SettingsRepository.getInstance(this)
        val initialGame = intent.getStringExtra(EXTRA_GAME_KEY)
        setContent {
            val appSettings by settingsRepo.settings.collectAsStateWithLifecycle()
            FormulaRiaziTheme(appSettings = appSettings) {
                GamesHubScreen(
                    soundEnabled = appSettings.soundEnabled,
                    hapticsEnabled = appSettings.hapticsEnabled,
                    initialGameKey = initialGame,
                    onBackClick = { finish() }
                )
            }
        }
    }

    companion object {
        const val EXTRA_GAME_KEY = "extra_game_key"
        fun createIntent(context: Context, gameKey: String? = null): Intent =
            Intent(context, GamesHubActivity::class.java).apply {
                if (!gameKey.isNullOrBlank()) putExtra(EXTRA_GAME_KEY, gameKey)
            }
    }
}

private data class GameHubEntry(
    val key: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@Composable
private fun GamesHubScreen(
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    initialGameKey: String?,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val numberStyle = LocalNumberStyle.current
    val repo = remember(context) { GamificationRepository(context) }
    var activeGame by remember { mutableStateOf(initialGameKey) }
    var difficulty by remember { mutableStateOf(GameDifficulty.EASY) }
    var relaxedMode by remember { mutableStateOf(true) }
    var confettiTrigger by remember { mutableIntStateOf(0) }
    var scoresVersion by remember { mutableIntStateOf(0) }

    val games = remember {
        listOf(
            GameHubEntry("times_table", "جدول ضرب سریع", "۶۰ ثانیه یا آرام بدون تایمر؛ جدول دلخواهت را انتخاب کن", Icons.Rounded.GridView),
            GameHubEntry("memory_match", "حافظهٔ کسر و درصد", "کارت‌های برابر مثل نصف، ۰٫۵ و ۵۰٪ را پیدا کن", Icons.Rounded.Memory),
            GameHubEntry("number_puzzle", "معمای عدد هدف", "با عددها و عملیات جمع، تفریق و ضرب به هدف برس", Icons.Rounded.Calculate),
            GameHubEntry("coord_shooter", "تیرانداز مختصات", "نقطهٔ خواسته‌شده را روی صفحه مختصات بزن", Icons.Rounded.ScatterPlot),
            GameHubEntry("pattern_riddle", "معمای الگوها", "عدد بعدی الگوی پنهان را کشف کن", Icons.Rounded.Timeline),
            GameHubEntry("prime", "اول یا مرکب", "بازی کلاسیک با حالت آسان بدون نمره منفی", Icons.Rounded.SportsEsports)
        )
    }

    BackHandler(enabled = activeGame != null) { activeGame = null }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = games.firstOrNull { it.key == activeGame }?.title ?: "سالن بازی‌های ریاضی",
                onBackClick = {
                    if (activeGame != null) activeGame = null else onBackClick()
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 720.dp)
            ) {
                when (activeGame) {
                    null -> LazyColumn(
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        item(key = "header") {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = MaterialTheme.shapes.large,
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(Spacing.md),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                                ) {
                                    FormulaMascot(mood = MascotMood.HAPPY, size = 60.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            "با بازی یاد بگیر!",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        Text(
                                            "بدون رقابت و بدون فشار؛ حالت آرام بدون تایمر هم همیشه روشن است.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                }
                            }
                        }
                        item(key = "controls") {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(Spacing.sm),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        GameDifficulty.entries.forEach { d ->
                                            FilterChip(
                                                selected = difficulty == d,
                                                onClick = { difficulty = d },
                                                label = { Text(d.labelFa) },
                                                modifier = Modifier.heightIn(min = 48.dp)
                                            )
                                        }
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("حالت آرام (بدون تایمر و بدون نمره منفی)")
                                        Switch(checked = relaxedMode, onCheckedChange = { relaxedMode = it })
                                    }
                                }
                            }
                        }
                        items(games, key = { it.key }) { g ->
                            val high = remember(scoresVersion, g.key) { repo.getGameHighScore(g.key) }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        if (g.key == "prime") {
                                            AppNavigator.openSection(context, SectionId.LEVEL_14)
                                        } else {
                                            activeGame = g.key
                                        }
                                    }
                                    .testTag("game_card_${g.key}"),
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(
                                    modifier = Modifier.padding(Spacing.md),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                                ) {
                                    Icon(g.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(g.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                        Text(g.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    if (high > 0) {
                                        Surface(shape = MaterialTheme.shapes.small, color = MaterialTheme.colorScheme.secondaryContainer) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Text(NumberFormatter.formatInt(high, numberStyle), style = MaterialTheme.typography.labelSmall)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    "times_table" -> TimesTableGameView(
                        difficulty = difficulty,
                        relaxed = relaxedMode,
                        soundEnabled = soundEnabled,
                        hapticsEnabled = hapticsEnabled,
                        onFinish = { sc ->
                            repo.recordGameResult("times_table", sc)
                            scoresVersion++
                            confettiTrigger++
                        },
                        onExit = { activeGame = null }
                    )

                    "memory_match" -> MemoryMatchGameView(
                        difficulty = difficulty,
                        soundEnabled = soundEnabled,
                        hapticsEnabled = hapticsEnabled,
                        onFinish = { sc ->
                            repo.recordGameResult("memory_match", sc)
                            scoresVersion++
                            confettiTrigger++
                        },
                        onExit = { activeGame = null }
                    )

                    "number_puzzle" -> NumberPuzzleGameView(
                        difficulty = difficulty,
                        soundEnabled = soundEnabled,
                        hapticsEnabled = hapticsEnabled,
                        onFinish = { sc ->
                            repo.recordGameResult("number_puzzle", sc)
                            scoresVersion++
                            confettiTrigger++
                        },
                        onExit = { activeGame = null }
                    )

                    "coord_shooter" -> CoordinateShooterGameView(
                        difficulty = difficulty,
                        soundEnabled = soundEnabled,
                        hapticsEnabled = hapticsEnabled,
                        onFinish = { sc ->
                            repo.recordGameResult("coord_shooter", sc)
                            scoresVersion++
                            confettiTrigger++
                        },
                        onExit = { activeGame = null }
                    )

                    "pattern_riddle" -> PatternRiddleGameView(
                        difficulty = difficulty,
                        soundEnabled = soundEnabled,
                        hapticsEnabled = hapticsEnabled,
                        onFinish = { sc ->
                            repo.recordGameResult("pattern_riddle", sc)
                            scoresVersion++
                            confettiTrigger++
                        },
                        onExit = { activeGame = null }
                    )
                }
            }
            ConfettiCelebrationOverlay(trigger = confettiTrigger)
        }
    }
}

@Composable
private fun TimesTableGameView(
    difficulty: GameDifficulty,
    relaxed: Boolean,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onFinish: (Int) -> Unit,
    onExit: () -> Unit
) {
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    var tables by remember { mutableStateOf(setOf(2, 3, 4, 5)) }
    var score by remember { mutableIntStateOf(0) }
    var round by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var finished by remember { mutableStateOf(false) }
    var question by remember { mutableStateOf(TimesTableGameEngine.nextQuestion(tables, difficulty)) }
    var mood by remember { mutableStateOf(MascotMood.HAPPY) }
    var shake by remember { mutableIntStateOf(0) }
    val shakeX = rememberShakeOffset(shake)

    LaunchedEffect(relaxed, finished) {
        if (!relaxed && !finished) {
            while (timeLeft > 0) {
                delay(1000L)
                timeLeft--
            }
            finished = true
            onFinish(score)
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                (2..9).forEach { n ->
                    FilterChip(
                        selected = n in tables,
                        onClick = {
                            val next = if (n in tables && tables.size > 1) tables - n else tables + n
                            tables = next
                            question = TimesTableGameEngine.nextQuestion(next, difficulty)
                        },
                        label = { Text(NumberFormatter.formatDigits("×$n", numberStyle)) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }
        }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FormulaMascot(mood = mood, size = 56.dp)
                Text(NumberFormatter.formatDigits("امتیاز: $score", numberStyle), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                if (!relaxed) {
                    Text(NumberFormatter.formatDigits("$timeLeft ثانیه", numberStyle), color = MaterialTheme.colorScheme.primary)
                } else {
                    Text(NumberFormatter.formatDigits("سؤال ${round + 1}", numberStyle))
                }
            }
        }
        item {
            if (finished) {
                GameDoneCard(score = score, onRestart = {
                    score = 0; round = 0; timeLeft = 60; finished = false
                    question = TimesTableGameEngine.nextQuestion(tables, difficulty)
                }, onExit = onExit)
            } else {
                Surface(
                    modifier = Modifier.fillMaxWidth().offset { IntOffset(shakeX, 0) },
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.lg),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        MathTypeset(
                            expression = "${question.a} × ${question.b} = ؟",
                            fontSize = MaterialTheme.typography.headlineMedium.fontSize,
                            fontWeight = FontWeight.Bold
                        )
                        question.choices.chunked(2).forEach { pair ->
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                pair.forEach { opt ->
                                    Button(
                                        onClick = {
                                            val ok = opt == question.answer
                                            val delta = TimesTableGameEngine.pointsDelta(ok, difficulty, relaxed)
                                            score = (score + delta).coerceAtLeast(0)
                                            round++
                                            if (ok) {
                                                mood = MascotMood.CELEBRATE
                                                SoundSynthEngine.play(SoundSynthEngine.SoundCue.CORRECT, soundEnabled)
                                                HapticFeedbackHelper.success(view, hapticsEnabled)
                                            } else {
                                                mood = MascotMood.THINKING
                                                shake++
                                                SoundSynthEngine.play(SoundSynthEngine.SoundCue.WRONG, soundEnabled)
                                                HapticFeedbackHelper.wrong(view, hapticsEnabled)
                                            }
                                            if (relaxed && round >= 10) {
                                                finished = true
                                                onFinish(score)
                                            } else {
                                                question = TimesTableGameEngine.nextQuestion(tables, difficulty)
                                            }
                                        },
                                        modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                                    ) {
                                        Text(NumberFormatter.formatInt(opt, numberStyle), style = MaterialTheme.typography.titleLarge)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MemoryMatchGameView(
    difficulty: GameDifficulty,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onFinish: (Int) -> Unit,
    onExit: () -> Unit
) {
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    var deck by remember(difficulty) { mutableStateOf(MemoryMatchEngine.createDeck(difficulty)) }
    var matched by remember(difficulty) { mutableStateOf(setOf<Int>()) }
    var flipped by remember(difficulty) { mutableStateOf(listOf<Int>()) }
    var moves by remember(difficulty) { mutableIntStateOf(0) }
    val done = matched.size == deck.size && deck.isNotEmpty()

    LaunchedEffect(flipped) {
        if (flipped.size == 2) {
            moves++
            val c1 = deck.first { it.id == flipped[0] }
            val c2 = deck.first { it.id == flipped[1] }
            if (c1.pairId == c2.pairId) {
                SoundSynthEngine.play(SoundSynthEngine.SoundCue.CORRECT, soundEnabled)
                HapticFeedbackHelper.success(view, hapticsEnabled)
                val nextMatched = matched + c1.id + c2.id
                matched = nextMatched
                flipped = emptyList()
                if (nextMatched.size == deck.size) {
                    val sc = (deck.size * 10 - moves).coerceAtLeast(10)
                    onFinish(sc)
                }
            } else {
                SoundSynthEngine.play(SoundSynthEngine.SoundCue.WRONG, soundEnabled)
                delay(700L)
                flipped = emptyList()
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        item {
            Text(
                NumberFormatter.formatDigits("جفت‌های پیدا‌شده: ${matched.size / 2} از ${deck.size / 2}  •  حرکت‌ها: $moves", numberStyle),
                style = MaterialTheme.typography.titleSmall
            )
        }
        if (done) {
            item {
                val sc = (deck.size * 10 - moves).coerceAtLeast(10)
                GameDoneCard(score = sc, onRestart = {
                    deck = MemoryMatchEngine.createDeck(difficulty)
                    matched = emptySet(); flipped = emptyList(); moves = 0
                }, onExit = onExit)
            }
        } else {
            items(deck.chunked(2)) { row ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEach { card ->
                        val open = card.id in matched || card.id in flipped
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 76.dp)
                                .clickable(enabled = !open && flipped.size < 2) {
                                    flipped = flipped + card.id
                                    SoundSynthEngine.play(SoundSynthEngine.SoundCue.CLICK, soundEnabled)
                                },
                            shape = MaterialTheme.shapes.medium,
                            color = when {
                                card.id in matched -> MaterialTheme.colorScheme.secondaryContainer
                                open -> MaterialTheme.colorScheme.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(Spacing.sm)) {
                                if (open) {
                                    MathTypeset(expression = card.label)
                                } else {
                                    Text("؟", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NumberPuzzleGameView(
    difficulty: GameDifficulty,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onFinish: (Int) -> Unit,
    onExit: () -> Unit
) {
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    var puzzle by remember(difficulty) { mutableStateOf(NumberPuzzleEngine.generate(difficulty)) }
    var currentVal by remember { mutableStateOf<Int?>(null) }
    var usedIndices by remember { mutableStateOf(setOf<Int>()) }
    var selectedOp by remember { mutableStateOf("+") }
    var score by remember { mutableIntStateOf(0) }
    var msg by remember { mutableStateOf("یک عدد بردار، بعد عملگر و عدد بعدی را بزن!") }

    Column(
        modifier = Modifier.fillMaxSize().padding(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Column(modifier = Modifier.padding(Spacing.md), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(NumberFormatter.formatDigits("هدف: ${puzzle.target}", numberStyle), style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
                Text(NumberFormatter.formatDigits("نتیجه فعلی: ${currentVal ?: "—"}   •   امتیاز: $score", numberStyle), style = MaterialTheme.typography.titleMedium)
                Text(puzzle.hint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
        Text(msg, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("+", "−", "×").forEach { op ->
                FilterChip(selected = selectedOp == op, onClick = { selectedOp = op }, label = { Text(op, style = MaterialTheme.typography.titleLarge) }, modifier = Modifier.heightIn(min = 48.dp))
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            puzzle.numbers.forEachIndexed { idx, numVal ->
                val used = idx in usedIndices
                Button(
                    onClick = {
                        val base = currentVal
                        val next = if (base == null) numVal else NumberPuzzleEngine.evaluatePair(base, selectedOp, numVal) ?: numVal
                        currentVal = next
                        val nextUsed = usedIndices + idx
                        usedIndices = nextUsed
                        if (next == puzzle.target) {
                            score += 15
                            msg = "آفرین! دقیقاً به هدف رسیدی!"
                            SoundSynthEngine.play(SoundSynthEngine.SoundCue.CORRECT, soundEnabled)
                            HapticFeedbackHelper.success(view, hapticsEnabled)
                            onFinish(score)
                        } else if (nextUsed.size == puzzle.numbers.size) {
                            msg = "نزدیک بود! دوباره امتحان کن."
                            SoundSynthEngine.play(SoundSynthEngine.SoundCue.WRONG, soundEnabled)
                        } else {
                            SoundSynthEngine.play(SoundSynthEngine.SoundCue.CLICK, soundEnabled)
                        }
                    },
                    enabled = !used,
                    modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                ) {
                    Text(NumberFormatter.formatInt(numVal, numberStyle), style = MaterialTheme.typography.titleLarge)
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { currentVal = null; usedIndices = emptySet(); msg = "از نو شروع شد!" },
                modifier = Modifier.weight(1f).heightIn(min = 48.dp)
            ) { Text("پاک کردن") }
            Button(
                onClick = {
                    puzzle = NumberPuzzleEngine.generate(difficulty)
                    currentVal = null; usedIndices = emptySet(); msg = "معمای جدید!"
                },
                modifier = Modifier.weight(1f).heightIn(min = 48.dp)
            ) { Text("معمای جدید") }
        }
        OutlinedButton(onClick = onExit, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("بازگشت به بازی‌ها") }
    }
}

@Composable
private fun CoordinateShooterGameView(
    difficulty: GameDifficulty,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onFinish: (Int) -> Unit,
    onExit: () -> Unit
) {
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    var target by remember(difficulty) { mutableStateOf(CoordinateShooterEngine.nextTarget(difficulty)) }
    var lastShot by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var hits by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("روی محل نقطه در صفحه ضربه بزن!") }

    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val hitColor = MaterialTheme.colorScheme.primary
    val missColor = MaterialTheme.colorScheme.error

    Column(
        modifier = Modifier.fillMaxSize().padding(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            NumberFormatter.formatDigits("هدف: (${target.x} , ${target.y})   •   امتیاز: $score   •   اصابت: $hits", numberStyle),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
        Text(feedback, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(270.dp)
                .pointerInput(target) {
                    detectTapGestures { pos ->
                        val range = 4
                        val step = min(size.width, size.height) / (range * 2f + 1.4f)
                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val sx = ((pos.x - cx) / step).roundToInt().coerceIn(-range, range)
                        val sy = ((cy - pos.y) / step).roundToInt().coerceIn(-range, range)
                        lastShot = sx to sy
                        if (CoordinateShooterEngine.isHit(target, sx, sy)) {
                            score += 10
                            hits++
                            feedback = "آفرین! دقیقاً وسط هدف!"
                            SoundSynthEngine.play(SoundSynthEngine.SoundCue.CORRECT, soundEnabled)
                            HapticFeedbackHelper.success(view, hapticsEnabled)
                            target = CoordinateShooterEngine.nextTarget(difficulty)
                            if (hits % 5 == 0) onFinish(score)
                        } else {
                            feedback = "زدی به ($sx , $sy) — دوباره تلاش کن!"
                            SoundSynthEngine.play(SoundSynthEngine.SoundCue.WRONG, soundEnabled)
                            HapticFeedbackHelper.wrong(view, hapticsEnabled)
                        }
                    }
                }
        ) {
            val range = 4
            val step = min(size.width, size.height) / (range * 2f + 1.4f)
            val cx = size.width / 2f
            val cy = size.height / 2f
            for (i in -range..range) {
                drawLine(gridColor, Offset(cx + i * step, cy - range * step), Offset(cx + i * step, cy + range * step), 1.5f)
                drawLine(gridColor, Offset(cx - range * step, cy - i * step), Offset(cx + range * step, cy - i * step), 1.5f)
            }
            drawLine(axisColor, Offset(cx - range * step, cy), Offset(cx + range * step, cy), 3.5f)
            drawLine(axisColor, Offset(cx, cy - range * step), Offset(cx, cy + range * step), 3.5f)
            lastShot?.let { (sx, sy) ->
                val p = Offset(cx + sx * step, cy - sy * step)
                drawCircle(if (sx == target.x && sy == target.y) hitColor else missColor, 12f, p)
                drawCircle(Color.White, 4f, p)
            }
        }
        OutlinedButton(onClick = onExit, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("بازگشت به بازی‌ها") }
    }
}

@Composable
private fun PatternRiddleGameView(
    difficulty: GameDifficulty,
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    onFinish: (Int) -> Unit,
    onExit: () -> Unit
) {
    val view = LocalView.current
    val numberStyle = LocalNumberStyle.current
    var riddle by remember(difficulty) { mutableStateOf(PatternRiddleEngine.nextRiddle(difficulty)) }
    var score by remember { mutableIntStateOf(0) }
    var round by remember { mutableIntStateOf(0) }
    var msg by remember { mutableStateOf("قاعده را کشف کن و عدد بعدی را بزن!") }
    var finished by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (finished) {
            GameDoneCard(score = score, onRestart = {
                score = 0; round = 0; finished = false
                riddle = PatternRiddleEngine.nextRiddle(difficulty)
            }, onExit = onExit)
        } else {
            Text(NumberFormatter.formatDigits("معما ${round + 1} از ۸   •   امتیاز: $score", numberStyle), style = MaterialTheme.typography.titleMedium)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(modifier = Modifier.padding(Spacing.lg), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                    Text(
                        text = NumberFormatter.formatDigits(riddle.terms.joinToString(" ، ") + " ، ؟", numberStyle),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(msg, style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
                }
            }
            riddle.choices.chunked(2).forEach { pair ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    pair.forEach { opt ->
                        Button(
                            onClick = {
                                if (opt == riddle.answer) {
                                    score += 10
                                    msg = "آفرین! ${riddle.explanation}"
                                    SoundSynthEngine.play(SoundSynthEngine.SoundCue.CORRECT, soundEnabled)
                                    HapticFeedbackHelper.success(view, hapticsEnabled)
                                } else {
                                    msg = "جواب درست ${riddle.answer} بود: ${riddle.explanation}"
                                    SoundSynthEngine.play(SoundSynthEngine.SoundCue.WRONG, soundEnabled)
                                    HapticFeedbackHelper.wrong(view, hapticsEnabled)
                                }
                                round++
                                if (round >= 8) {
                                    finished = true
                                    onFinish(score)
                                } else {
                                    riddle = PatternRiddleEngine.nextRiddle(difficulty)
                                }
                            },
                            modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                        ) {
                            Text(NumberFormatter.formatInt(opt, numberStyle), style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GameDoneCard(
    score: Int,
    onRestart: () -> Unit,
    onExit: () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.padding(Spacing.lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            FormulaMascot(mood = MascotMood.CELEBRATE, size = 76.dp)
            Text("آفرین قهرمان!", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            Text(NumberFormatter.formatDigits("امتیاز تو: $score", numberStyle), style = MaterialTheme.typography.titleLarge)
            Button(onClick = onRestart, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)) { Text("بازی دوباره") }
            OutlinedButton(onClick = onExit, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("بازگشت به بازی‌ها") }
        }
    }
}
