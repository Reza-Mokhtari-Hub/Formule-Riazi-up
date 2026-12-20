package com.r.m.f.r.feature.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Numbers
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.AboutAppDialog
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.AppSettings
import com.r.m.f.r.core.settings.FontScaleOption
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.settings.ThemeMode

@Composable
fun SettingsScreen(
    settings: AppSettings,
    versionName: String,
    showResetConfirm: Boolean,
    showAbout: Boolean,
    onBackClick: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onFontScaleChange: (FontScaleOption) -> Unit,
    onNumberStyleChange: (NumberStyle) -> Unit,
    onRequestReset: () -> Unit,
    onConfirmReset: () -> Unit,
    onDismissReset: () -> Unit,
    onShowAbout: () -> Unit,
    onDismissAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = stringResource(R.string.settings_title),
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
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                // Theme section
                item(key = "theme") {
                    SettingsSectionCard(
                        icon = Icons.Rounded.Palette,
                        title = stringResource(R.string.settings_theme_title)
                    ) {
                        SettingsRadioRow(
                            label = stringResource(R.string.theme_light),
                            leadingIcon = Icons.Rounded.LightMode,
                            selected = settings.themeMode == ThemeMode.LIGHT,
                            onClick = { onThemeModeChange(ThemeMode.LIGHT) },
                            testTag = "settings_theme_light"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.theme_dark),
                            leadingIcon = Icons.Rounded.DarkMode,
                            selected = settings.themeMode == ThemeMode.DARK,
                            onClick = { onThemeModeChange(ThemeMode.DARK) },
                            testTag = "settings_theme_dark"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.theme_system),
                            leadingIcon = Icons.Rounded.Contrast,
                            selected = settings.themeMode == ThemeMode.SYSTEM,
                            onClick = { onThemeModeChange(ThemeMode.SYSTEM) },
                            testTag = "settings_theme_system"
                        )
                    }
                }

                // Font size section
                item(key = "font_scale") {
                    SettingsSectionCard(
                        icon = Icons.Rounded.FormatSize,
                        title = stringResource(R.string.settings_font_title)
                    ) {
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(Spacing.sm),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.settings_font_preview_label),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = stringResource(R.string.settings_font_preview_sample),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                FormulaContainer(
                                    expression = "3/4 + 1/2 = 5/4",
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        FontScaleRow(
                            label = stringResource(R.string.font_small),
                            selected = settings.fontScale == FontScaleOption.SMALL,
                            onClick = { onFontScaleChange(FontScaleOption.SMALL) },
                            testTag = "settings_font_small"
                        )
                        FontScaleRow(
                            label = stringResource(R.string.font_normal),
                            selected = settings.fontScale == FontScaleOption.NORMAL,
                            onClick = { onFontScaleChange(FontScaleOption.NORMAL) },
                            testTag = "settings_font_normal"
                        )
                        FontScaleRow(
                            label = stringResource(R.string.font_large),
                            selected = settings.fontScale == FontScaleOption.LARGE,
                            onClick = { onFontScaleChange(FontScaleOption.LARGE) },
                            testTag = "settings_font_large"
                        )
                        FontScaleRow(
                            label = stringResource(R.string.font_extra_large),
                            selected = settings.fontScale == FontScaleOption.EXTRA_LARGE,
                            onClick = { onFontScaleChange(FontScaleOption.EXTRA_LARGE) },
                            testTag = "settings_font_extra_large"
                        )
                    }
                }

                // Number format section
                item(key = "number_style") {
                    SettingsSectionCard(
                        icon = Icons.Rounded.Numbers,
                        title = stringResource(R.string.settings_numbers_title)
                    ) {
                        SettingsRadioRow(
                            label = stringResource(R.string.numbers_persian),
                            subtitle = "۱۲۳۴۵۶۷۸۹۰",
                            selected = settings.numberStyle == NumberStyle.PERSIAN,
                            onClick = { onNumberStyleChange(NumberStyle.PERSIAN) },
                            testTag = "settings_numbers_persian"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.numbers_english),
                            subtitle = "1234567890",
                            selected = settings.numberStyle == NumberStyle.ENGLISH,
                            onClick = { onNumberStyleChange(NumberStyle.ENGLISH) },
                            testTag = "settings_numbers_english"
                        )
                    }
                }

                // About & Reset section
                item(key = "about_reset") {
                    SettingsSectionCard(
                        icon = Icons.Outlined.Info,
                        title = stringResource(R.string.settings_other_title)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = Spacing.minTouchTarget)
                                .clickable(onClick = onShowAbout)
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                                modifier = Modifier.weight(1f)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.size(40.dp)
                                ) {
                                    Image(
                                        painter = painterResource(R.drawable.ic_launcher),
                                        contentDescription = stringResource(R.string.app_logo_description),
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(2.dp)
                                            .clip(CircleShape)
                                    )
                                }
                                Column {
                                    Text(
                                        text = stringResource(R.string.about_title),
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = stringResource(R.string.settings_developer_label),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            MathExpressionText(
                                expression = "v$versionName",
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        OutlinedButton(
                            onClick = onRequestReset,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("settings_reset_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.RestartAlt,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.settings_reset_defaults),
                                modifier = Modifier.padding(start = Spacing.xs)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = onDismissReset,
            title = { Text(stringResource(R.string.settings_reset_confirm_title)) },
            text = { Text(stringResource(R.string.settings_reset_confirm_message)) },
            confirmButton = {
                TextButton(
                    onClick = onConfirmReset,
                    modifier = Modifier.testTag("settings_reset_confirm_button")
                ) {
                    Text(stringResource(R.string.yes))
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissReset) {
                    Text(stringResource(R.string.no))
                }
            }
        )
    }

    if (showAbout) {
        AboutAppDialog(
            versionName = versionName,
            onDismiss = onDismissAbout
        )
    }
}

@Composable
private fun SettingsSectionCard(
    icon: ImageVector,
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                modifier = Modifier.padding(bottom = 4.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            content()
        }
    }
}

@Composable
private fun SettingsRadioRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String,
    leadingIcon: ImageVector? = null,
    subtitle: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = Spacing.minTouchTarget)
            .clickable(onClick = onClick)
            .testTag(testTag)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
    ) {
        RadioButton(selected = selected, onClick = onClick)
        leadingIcon?.let {
            Icon(
                imageVector = it,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun FontScaleRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    SettingsRadioRow(
        label = label,
        selected = selected,
        onClick = onClick,
        testTag = testTag
    )
}
