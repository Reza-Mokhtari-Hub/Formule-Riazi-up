package com.r.m.f.r.feature.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.r.m.f.r.core.components.FormulaMascot
import com.r.m.f.r.core.components.MascotMood
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.gamification.GamificationRepository
import com.r.m.f.r.core.gamification.LevelTitles
import com.r.m.f.r.core.practice.XpCalculator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.navigation.AppNavigator

@Composable
internal fun HomePhase7QuickHub(
    totalXp: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val numberStyle = LocalNumberStyle.current
    val repo = remember(context) { GamificationRepository(context) }
    val lifecycleOwner = LocalLifecycleOwner.current
    var resumeTick by remember { mutableIntStateOf(0) }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) resumeTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val streak = remember(repo, resumeTick) { repo.getStreak() }
    val combinedXp = remember(totalXp, repo, resumeTick) { totalXp + repo.getBonusXp() }
    val levelProg = remember(combinedXp) { XpCalculator.levelProgress(combinedXp) }
    val title = remember(levelProg.level) { LevelTitles.titleForLevel(levelProg.level) }

    Surface(
        modifier = modifier.fillMaxWidth().testTag("home_phase7_hub"),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                FormulaMascot(mood = MascotMood.HAPPY, size = 48.dp)
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits("سطح ${levelProg.level} • $title", numberStyle),
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Icon(
                                Icons.Rounded.LocalFireDepartment,
                                contentDescription = "پیوستگی روزانه",
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = NumberFormatter.formatDigits("${streak.currentStreak}", numberStyle),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                    LinearProgressIndicator(
                        progress = { levelProg.progressInLevel },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilledTonalButton(
                    onClick = { AppNavigator.openTreasure(context) },
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("home_open_treasure")
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text("گنجینه", maxLines = 1, modifier = Modifier.padding(start = 4.dp))
                }
                FilledTonalButton(
                    onClick = { AppNavigator.openGamesHub(context) },
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("home_open_games")
                ) {
                    Icon(Icons.Rounded.SportsEsports, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text("بازی‌ها", maxLines = 1, modifier = Modifier.padding(start = 4.dp))
                }
                OutlinedButton(
                    onClick = { AppNavigator.openFormulaNotebook(context) },
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("home_open_notebook")
                ) {
                    Icon(Icons.Rounded.Functions, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text("فرمول‌ها", maxLines = 1, modifier = Modifier.padding(start = 4.dp))
                }
            }
        }
    }
}
