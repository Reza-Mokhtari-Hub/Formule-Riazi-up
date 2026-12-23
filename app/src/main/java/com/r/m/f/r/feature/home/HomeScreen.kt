package com.r.m.f.r.feature.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.AboutAppDialog
import com.r.m.f.r.core.components.ExitConfirmDialog
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.design.adaptiveGridColumns
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.core.theme.LocalIsDarkTheme
import com.r.m.f.r.core.theme.LocalNumberStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    versionName: String,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onSectionClick: (SectionId) -> Unit,
    onOpenSettings: () -> Unit,
    onShowAbout: () -> Unit,
    onDismissAbout: () -> Unit,
    onConfirmExit: () -> Unit,
    onDismissExit: () -> Unit,
    modifier: Modifier = Modifier,
    onGradeFilterChange: (GradeFilter) -> Unit = {},
    onCategoryFilterChange: (SectionCategory?) -> Unit = {},
    onClearAllFilters: () -> Unit = onClearSearch,
    onLessonHitClick: (LessonSearchHit) -> Unit = {},
    onContinueClick: () -> Unit = {},
    onOpenMistakeNotebook: () -> Unit = {}
) {
    val isDark = LocalIsDarkTheme.current
    val numberStyle = LocalNumberStyle.current
    var showIndividualGrades by rememberSaveable { mutableStateOf(false) }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = if (isDark) 0.28f else 0.50f),
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.background
        ),
        endY = 540f
    )

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundBrush),
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.size(44.dp)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_launcher),
                                contentDescription = stringResource(R.string.app_logo_description),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        }
                        Column {
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = stringResource(R.string.home_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                },
                actions = {
                    val settingsDescription = stringResource(R.string.settings_title)
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier
                            .testTag("home_settings_button")
                            .semantics { contentDescription = settingsDescription }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Settings,
                            contentDescription = settingsDescription,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    val aboutDescription = stringResource(R.string.about_us)
                    IconButton(
                        onClick = onShowAbout,
                        modifier = Modifier
                            .testTag("home_about_button")
                            .semantics { contentDescription = aboutDescription }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = aboutDescription,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            )
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            val contentWidth = maxWidth.coerceAtMost(Spacing.maxContentWidth)
            val horizontalPadding = if (maxWidth < 360.dp) Spacing.sm else Spacing.md
            val columns = adaptiveGridColumns(contentWidth)

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier
                    .widthIn(max = Spacing.maxContentWidth)
                    .fillMaxSize()
                    .testTag("home_sections_grid"),
                contentPadding = PaddingValues(
                    start = horizontalPadding,
                    end = horizontalPadding,
                    top = Spacing.xs,
                    bottom = Spacing.xl
                ),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                item(span = { GridItemSpan(maxLineSpan) }, key = "greeting_header") {
                    HomeGreetingCard(
                        nickname = uiState.studentNickname,
                        studentGrade = uiState.studentGrade,
                        totalXp = uiState.totalXp
                    )
                }

                item(span = { GridItemSpan(maxLineSpan) }, key = "phase7_quick_hub") {
                    HomePhase7QuickHub(totalXp = uiState.totalXp)
                }

                if (!uiState.isSearching && !uiState.hasActiveFilter) {
                    uiState.lastOpenedSection?.let { lastSection ->
                        item(span = { GridItemSpan(maxLineSpan) }, key = "continue_card") {
                            ContinueLearningCard(
                                section = lastSection,
                                progressFraction = uiState.sectionProgress[lastSection.id] ?: 0f,
                                isDark = isDark,
                                onContinueClick = onContinueClick
                            )
                        }
                    }

                    uiState.suggestedSection?.let { suggestion ->
                        if (suggestion.id != uiState.lastOpenedSectionId) {
                            item(span = { GridItemSpan(maxLineSpan) }, key = "today_suggestion") {
                                TodaySuggestionCard(
                                    section = suggestion,
                                    studentGrade = uiState.studentGrade,
                                    onClick = { onSectionClick(suggestion.id) }
                                )
                            }
                        }
                    }
                }

                item(span = { GridItemSpan(maxLineSpan) }, key = "search_and_filters") {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(Spacing.xs),
                        modifier = Modifier.padding(top = Spacing.xxs)
                    ) {
                        HomeSearchBar(
                            query = uiState.searchQuery,
                            onQueryChange = onSearchQueryChange,
                            onClear = onClearSearch
                        )

                        // Quick grade filter row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GradeFilter.quickFilters.forEach { filter ->
                                val selected = uiState.selectedGradeFilter == filter
                                val label = if (filter == GradeFilter.MyGrade) {
                                    NumberFormatter.formatDigits("پایهٔ من (${uiState.studentGrade})", numberStyle)
                                } else {
                                    NumberFormatter.formatDigits(filter.labelFa, numberStyle)
                                }
                                FilterChip(
                                    selected = selected,
                                    onClick = { onGradeFilterChange(filter) },
                                    label = { Text(label) },
                                    modifier = Modifier
                                        .heightIn(min = Spacing.minTouchTarget)
                                        .testTag("grade_filter_${filter.key}")
                                )
                            }
                            TextButton(
                                onClick = { showIndividualGrades = !showIndividualGrades },
                                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                            ) {
                                Text(if (showIndividualGrades) "بستن پایه‌ها" else "انتخاب پایه")
                            }
                        }

                        AnimatedVisibility(visible = showIndividualGrades) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                            ) {
                                GradeFilter.individualGrades.forEach { single ->
                                    FilterChip(
                                        selected = uiState.selectedGradeFilter == single,
                                        onClick = { onGradeFilterChange(single) },
                                        label = { Text(NumberFormatter.formatDigits(single.labelFa, numberStyle)) },
                                        modifier = Modifier
                                            .heightIn(min = Spacing.minTouchTarget)
                                            .testTag("grade_filter_${single.key}")
                                    )
                                }
                            }
                        }

                        // Category filter row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                        ) {
                            FilterChip(
                                selected = uiState.selectedCategory == null,
                                onClick = { onCategoryFilterChange(null) },
                                label = { Text("همه دسته‌ها") },
                                modifier = Modifier
                                    .heightIn(min = Spacing.minTouchTarget)
                                    .testTag("category_filter_all")
                            )
                            SectionCategory.entries.forEach { category ->
                                FilterChip(
                                    selected = uiState.selectedCategory == category,
                                    onClick = { onCategoryFilterChange(category) },
                                    label = { Text(category.labelFa) },
                                    modifier = Modifier
                                        .heightIn(min = Spacing.minTouchTarget)
                                        .testTag("category_filter_${category.name.lowercase()}")
                                )
                            }
                        }

                        // Result count + Mistake Notebook button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Spacing.xxs),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            val countText = if (uiState.isSearching || uiState.hasActiveFilter) {
                                stringResource(
                                    R.string.home_search_results_format,
                                    NumberFormatter.formatInt(uiState.sections.size, numberStyle)
                                )
                            } else {
                                stringResource(
                                    R.string.home_section_count_format,
                                    NumberFormatter.formatInt(uiState.sections.size, numberStyle)
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = if (uiState.isSearching || uiState.hasActiveFilter) {
                                    MaterialTheme.colorScheme.secondaryContainer
                                } else {
                                    MaterialTheme.colorScheme.primaryContainer
                                }
                            ) {
                                Text(
                                    text = countText,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (uiState.isSearching || uiState.hasActiveFilter) {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    },
                                    modifier = Modifier.padding(horizontal = Spacing.sm, vertical = 5.dp)
                                )
                            }

                            FilledTonalButton(
                                onClick = onOpenMistakeNotebook,
                                contentPadding = PaddingValues(horizontal = Spacing.sm, vertical = 4.dp),
                                modifier = Modifier
                                    .heightIn(min = Spacing.minTouchTarget)
                                    .testTag("home_mistake_notebook_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoStories,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = NumberFormatter.formatDigits(
                                        if (uiState.mistakeCount > 0) "دفترچه اشتباهات (${uiState.mistakeCount})"
                                        else "دفترچه اشتباهات",
                                        numberStyle
                                    ),
                                    style = MaterialTheme.typography.labelMedium,
                                    modifier = Modifier.padding(start = 6.dp)
                                )
                            }
                        }
                    }
                }

                // Direct lesson search results when searching
                if (uiState.lessonHits.isNotEmpty()) {
                    item(span = { GridItemSpan(maxLineSpan) }, key = "lesson_hits_header") {
                        Text(
                            text = "درس‌های مرتبط",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                    }
                    items(
                        items = uiState.lessonHits,
                        span = { GridItemSpan(maxLineSpan) },
                        key = { "hit_${it.moduleId.wireId}_${it.lessonId}" }
                    ) { hit ->
                        LessonSearchHitCard(
                            hit = hit,
                            onClick = { onLessonHitClick(hit) }
                        )
                    }
                }

                if (uiState.isEmptyResult) {
                    item(span = { GridItemSpan(maxLineSpan) }, key = "empty_state") {
                        EmptySearchState(
                            hasFilter = uiState.hasActiveFilter,
                            onClearAll = onClearAllFilters,
                            modifier = Modifier.padding(top = Spacing.lg)
                        )
                    }
                } else {
                    items(
                        items = uiState.sections,
                        key = { it.id.name }
                    ) { section ->
                        SectionCategoryCard(
                            section = section,
                            currentVersion = versionName,
                            isDark = isDark,
                            progressFraction = uiState.sectionProgress[section.id] ?: 0f,
                            onClick = { onSectionClick(section.id) }
                        )
                    }
                }
            }
        }
    }

    if (uiState.isAboutVisible) {
        AboutAppDialog(
            versionName = versionName,
            onDismiss = onDismissAbout
        )
    }

    if (uiState.isExitDialogVisible) {
        ExitConfirmDialog(
            onConfirmExit = onConfirmExit,
            onDismiss = onDismissExit
        )
    }
}

@Composable
private fun HomeSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    val clearDescription = stringResource(R.string.home_clear_search)

    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_search_input"),
        placeholder = {
            Text(
                text = "جستجو در بخش‌ها و عنوان درس‌ها...",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = stringResource(R.string.search_icon_description),
                tint = MaterialTheme.colorScheme.primary
            )
        },
        trailingIcon = {
            AnimatedVisibility(
                visible = query.isNotEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                IconButton(
                    onClick = onClear,
                    modifier = Modifier
                        .testTag("home_clear_search_button")
                        .semantics { contentDescription = clearDescription }
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = clearDescription,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        singleLine = true,
        shape = MaterialTheme.shapes.extraLarge,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            color = MaterialTheme.colorScheme.onSurface
        ),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            cursorColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Preview(showBackground = true, widthDp = 411, heightDp = 914)
@Composable
private fun HomeScreenLightPreview() {
    FormulaRiaziTheme(darkTheme = false) {
        HomeScreen(
            uiState = HomeUiState(),
            versionName = "5.0",
            onSearchQueryChange = {},
            onClearSearch = {},
            onSectionClick = {},
            onOpenSettings = {},
            onShowAbout = {},
            onDismissAbout = {},
            onConfirmExit = {},
            onDismissExit = {}
        )
    }
}
