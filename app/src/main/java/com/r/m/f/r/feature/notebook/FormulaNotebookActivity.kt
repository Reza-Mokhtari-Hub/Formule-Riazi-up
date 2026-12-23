package com.r.m.f.r.feature.notebook

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.components.MathTypeset
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.navigation.AppNavigator

class FormulaNotebookActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val settingsRepo = SettingsRepository.getInstance(this)
        setContent {
            val appSettings by settingsRepo.settings.collectAsStateWithLifecycle()
            FormulaRiaziTheme(appSettings = appSettings) {
                FormulaNotebookScreen(onBackClick = { finish() })
            }
        }
    }
}

@Composable
fun FormulaNotebookScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current
    val numberStyle = LocalNumberStyle.current
    val allEntries = remember { FormulaIndexBuilder.buildAll() }
    val categories = remember(allEntries) { allEntries.map { it.category }.distinct().sorted() }
    val gradeBands = remember { listOf("۱ تا ۳", "۴ تا ۶", "۷ تا ۹") }
    val favStore = remember(context) { FormulaFavoritesStore(context) }

    var favorites by remember { mutableStateOf(favStore.load()) }
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var selectedGradeBand by remember { mutableStateOf<String?>(null) }
    var onlyFavorites by remember { mutableStateOf(false) }

    val filtered = remember(allEntries, query, selectedCategory, selectedGradeBand, onlyFavorites, favorites) {
        FormulaIndexBuilder.filter(
            entries = allEntries,
            query = query,
            selectedCategory = selectedCategory,
            selectedGradeBand = selectedGradeBand,
            onlyFavorites = onlyFavorites,
            favorites = favorites
        )
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = "دفترچه فرمول‌های من",
                onBackClick = onBackClick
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
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.md, vertical = Spacing.xs)
                        .testTag("notebook_search_input"),
                    singleLine = true,
                    placeholder = { Text("جستجو در فرمول‌ها، موضوع یا مثال…") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "جستجو") }
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = Spacing.md, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = onlyFavorites,
                        onClick = { onlyFavorites = !onlyFavorites },
                        label = { Text(NumberFormatter.formatDigits("ستاره‌دار (${favorites.size})", numberStyle)) },
                        leadingIcon = {
                            Icon(
                                if (onlyFavorites) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = null
                            )
                        },
                        modifier = Modifier.heightIn(min = 48.dp).testTag("notebook_fav_filter")
                    )
                    gradeBands.forEach { band ->
                        FilterChip(
                            selected = selectedGradeBand == band,
                            onClick = { selectedGradeBand = if (selectedGradeBand == band) null else band },
                            label = { Text("پایه $band") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                    categories.forEach { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                            label = { Text(cat) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }

                Text(
                    text = NumberFormatter.formatDigits("${filtered.size} فرمول پیدا شد", numberStyle),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = Spacing.md, vertical = 4.dp)
                )

                if (filtered.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Spacing.xl),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Functions,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (onlyFavorites) "هنوز هیچ فرمولی را ستاره‌دار نکرده‌ای."
                            else "فرمولی با این فیلتر پیدا نشد؛ جستجو را کوتاه‌تر کن.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        items(filtered, key = { it.id }) { entry ->
                            val isFav = entry.id in favorites
                            FormulaNotebookCard(
                                entry = entry,
                                isFavorite = isFav,
                                onToggleFavorite = { favorites = favStore.toggle(entry.id) },
                                onCopy = {
                                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
                                    cm?.setPrimaryClip(ClipData.newPlainText(entry.title, "${entry.title}: ${entry.formula}"))
                                    Toast.makeText(context, "فرمول کپی شد", Toast.LENGTH_SHORT).show()
                                },
                                onOpenLesson = {
                                    AppNavigator.openSection(context, entry.sectionId, entry.lessonId)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FormulaNotebookCard(
    entry: FormulaEntry,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onCopy: () -> Unit,
    onOpenLesson: () -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenLesson)
            .testTag("formula_card_${entry.id}"),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = NumberFormatter.formatDigits("${entry.sectionTitle} • ${entry.gradeLabel}", numberStyle),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Row {
                    IconButton(onClick = onCopy) {
                        Icon(Icons.Rounded.ContentCopy, contentDescription = "کپی فرمول")
                    }
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = if (isFavorite) "حذف از علاقه‌مندی" else "افزودن به علاقه‌مندی",
                            tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
            ) {
                MathTypeset(
                    expression = entry.formula,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                )
            }
            if (entry.example.isNotBlank()) {
                MathTypeset(
                    expression = "نمونه: ${entry.example}",
                    fontSize = MaterialTheme.typography.bodySmall.fontSize,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
