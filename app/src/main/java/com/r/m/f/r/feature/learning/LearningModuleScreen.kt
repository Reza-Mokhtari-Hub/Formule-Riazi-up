package com.r.m.f.r.feature.learning

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.feature.learning.components.LessonCard
import com.r.m.f.r.feature.learning.components.PracticeQuestionCard
import com.r.m.f.r.feature.learning.components.RememberNotesCard
import com.r.m.f.r.feature.learning.components.WorkedExampleCard
import com.r.m.f.r.feature.learning.tools.DecimalsToolCard
import com.r.m.f.r.feature.learning.tools.FractionsToolCard
import com.r.m.f.r.feature.learning.tools.PercentageToolCard
import com.r.m.f.r.feature.learning.tools.RatioToolCard

@Composable
fun LearningModuleScreen(
    module: EducationalModule,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable(module.id.wireId) { mutableIntStateOf(0) }
    val tabs = listOf("آموزش", "ابزار تعاملی", "تمرین")

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = module.title,
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize()
            ) {
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title, maxLines = 1) },
                            modifier = Modifier.testTag("learning_tab_$index")
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(Spacing.md),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    when (selectedTab) {
                        0 -> {
                            item(key = "intro") {
                                ModuleOverviewCard(module)
                            }
                            items(module.lessons, key = { it.id }) { lesson ->
                                LessonCard(lesson)
                            }
                            item(key = "remember") {
                                RememberNotesCard(module.rememberNotes)
                            }
                            item(key = "examples_header") {
                                Text(
                                    text = "مثال‌های حل‌شده",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(top = Spacing.xs)
                                )
                            }
                            items(module.workedExamples, key = { it.id }) { example ->
                                WorkedExampleCard(example)
                            }
                        }

                        1 -> {
                            item(key = "interactive_tool") {
                                when (module.id) {
                                    LearningModuleId.FRACTIONS -> FractionsToolCard()
                                    LearningModuleId.DECIMALS -> DecimalsToolCard()
                                    LearningModuleId.RATIO -> RatioToolCard()
                                    LearningModuleId.PERCENTAGE -> PercentageToolCard()
                                }
                            }
                            item(key = "tool_remember") {
                                RememberNotesCard(module.rememberNotes)
                            }
                        }

                        2 -> {
                            itemsIndexed(module.questions, key = { _, q -> q.id }) { index, q ->
                                PracticeQuestionCard(index = index, question = q)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModuleOverviewCard(module: EducationalModule) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = module.educationalLevel.labelFa,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = module.topicCategory,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Text(
                text = module.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = module.curriculumNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
