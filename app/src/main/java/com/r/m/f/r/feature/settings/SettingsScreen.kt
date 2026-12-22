package com.r.m.f.r.feature.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.FormatSize
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Numbers
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.AboutAppDialog
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.AppSettings
import com.r.m.f.r.core.settings.DecimalSeparator
import com.r.m.f.r.core.settings.FontScaleOption
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.settings.ThemeMode
import com.r.m.f.r.core.theme.LocalLargeButtonsMode

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    settings: AppSettings,
    versionName: String,
    showResetConfirm: Boolean,
    progressResetStep: Int,
    progressResetCompleted: Boolean,
    showAbout: Boolean,
    onBackClick: () -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onFontScaleChange: (FontScaleOption) -> Unit,
    onNumberStyleChange: (NumberStyle) -> Unit,
    onDecimalSeparatorChange: (DecimalSeparator) -> Unit,
    onSoundEnabledChange: (Boolean) -> Unit,
    onHapticsEnabledChange: (Boolean) -> Unit,
    onDailyGoalChange: (Int) -> Unit,
    onLargeButtonsModeChange: (Boolean) -> Unit,
    onStudentGradeChange: (Int) -> Unit,
    onStudentNicknameChange: (String) -> Unit,
    onRequestReset: () -> Unit,
    onConfirmReset: () -> Unit,
    onDismissReset: () -> Unit,
    onRequestProgressReset: () -> Unit,
    onAdvanceProgressReset: () -> Unit,
    onConfirmProgressReset: () -> Unit,
    onDismissProgressReset: () -> Unit,
    onDismissProgressResetCompleted: () -> Unit,
    onShowAbout: () -> Unit,
    onDismissAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val largeButtons = LocalLargeButtonsMode.current
    val minTouch: Dp = if (largeButtons) 56.dp else Spacing.minTouchTarget
    var draftNickname by remember { mutableStateOf(settings.studentNickname) }

    LaunchedEffect(settings.studentNickname) {
        if (draftNickname.trim() != settings.studentNickname) {
            draftNickname = settings.studentNickname
        }
    }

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
                // Local Student Profile section
                item(key = "profile") {
                    SettingsSectionCard(
                        icon = Icons.Rounded.Person,
                        title = "پروفایل دانش‌آموز (آفلاین)"
                    ) {
                        OutlinedTextField(
                            value = draftNickname,
                            onValueChange = { raw ->
                                val clipped = raw.take(24)
                                draftNickname = clipped
                                onStudentNicknameChange(clipped)
                            },
                            label = { Text("نام یا لقب (اختیاری)") },
                            placeholder = { Text("مثلاً سارا یا علی") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("settings_nickname_input")
                        )

                        Text(
                            text = "پایهٔ تحصیلی",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                        ) {
                            (1..9).forEach { grade ->
                                val selected = settings.studentGrade == grade
                                val gradeText = NumberFormatter.formatInt(grade, settings.numberStyle)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onStudentGradeChange(grade) },
                                    label = { Text("پایه $gradeText") },
                                    leadingIcon = if (selected) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.Check,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    } else null,
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = minTouch)
                                        .semantics { contentDescription = "انتخاب پایه $gradeText" }
                                        .testTag("settings_grade_$grade")
                                )
                            }
                        }
                    }
                }

                // Learning & Feedback section
                item(key = "learning_feedback") {
                    SettingsSectionCard(
                        icon = Icons.Rounded.Tune,
                        title = "یادگیری، صدا و دسترس‌پذیری"
                    ) {
                        SettingsSwitchRow(
                            icon = Icons.AutoMirrored.Rounded.VolumeUp,
                            title = "پخش صدا و بازخورد صوتی",
                            subtitle = "افکت‌های کوتاه هنگام پاسخ و پایان تمرین",
                            checked = settings.soundEnabled,
                            onCheckedChange = onSoundEnabledChange,
                            minHeight = minTouch,
                            testTag = "settings_sound_switch"
                        )
                        SettingsSwitchRow(
                            icon = Icons.Rounded.Vibration,
                            title = "لرزش و بازخورد لمسی",
                            subtitle = "لرزش ملایم هنگام انتخاب گزینه‌ها و نتیجه",
                            checked = settings.hapticsEnabled,
                            onCheckedChange = onHapticsEnabledChange,
                            minHeight = minTouch,
                            testTag = "settings_haptics_switch"
                        )
                        SettingsSwitchRow(
                            icon = Icons.Rounded.TouchApp,
                            title = "حالت دکمه‌های بزرگ",
                            subtitle = "افزایش حداقل ارتفاع دکمه‌ها برای راحتی بیشتر در لمس",
                            checked = settings.largeButtonsMode,
                            onCheckedChange = onLargeButtonsModeChange,
                            minHeight = minTouch,
                            testTag = "settings_large_buttons_switch"
                        )

                        Text(
                            text = "هدف روزانه (تعداد درس یا تمرین)",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                        ) {
                            listOf(1, 2, 3).forEach { goal ->
                                val selected = settings.dailyGoal == goal
                                val goalText = NumberFormatter.formatInt(goal, settings.numberStyle)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onDailyGoalChange(goal) },
                                    label = { Text("$goalText در روز") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = minTouch)
                                        .semantics { contentDescription = "هدف روزانه $goalText فعالیت" }
                                        .testTag("settings_daily_goal_$goal")
                                )
                            }
                        }
                    }
                }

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
                            minHeight = minTouch,
                            testTag = "settings_theme_light"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.theme_dark),
                            leadingIcon = Icons.Rounded.DarkMode,
                            selected = settings.themeMode == ThemeMode.DARK,
                            onClick = { onThemeModeChange(ThemeMode.DARK) },
                            minHeight = minTouch,
                            testTag = "settings_theme_dark"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.theme_system),
                            leadingIcon = Icons.Rounded.Contrast,
                            selected = settings.themeMode == ThemeMode.SYSTEM,
                            onClick = { onThemeModeChange(ThemeMode.SYSTEM) },
                            minHeight = minTouch,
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

                        SettingsRadioRow(
                            label = stringResource(R.string.font_small),
                            selected = settings.fontScale == FontScaleOption.SMALL,
                            onClick = { onFontScaleChange(FontScaleOption.SMALL) },
                            minHeight = minTouch,
                            testTag = "settings_font_small"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.font_normal),
                            selected = settings.fontScale == FontScaleOption.NORMAL,
                            onClick = { onFontScaleChange(FontScaleOption.NORMAL) },
                            minHeight = minTouch,
                            testTag = "settings_font_normal"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.font_large),
                            selected = settings.fontScale == FontScaleOption.LARGE,
                            onClick = { onFontScaleChange(FontScaleOption.LARGE) },
                            minHeight = minTouch,
                            testTag = "settings_font_large"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.font_extra_large),
                            selected = settings.fontScale == FontScaleOption.EXTRA_LARGE,
                            onClick = { onFontScaleChange(FontScaleOption.EXTRA_LARGE) },
                            minHeight = minTouch,
                            testTag = "settings_font_extra_large"
                        )
                    }
                }

                // Number format & Decimal separator section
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
                            minHeight = minTouch,
                            testTag = "settings_numbers_persian"
                        )
                        SettingsRadioRow(
                            label = stringResource(R.string.numbers_english),
                            subtitle = "1234567890",
                            selected = settings.numberStyle == NumberStyle.ENGLISH,
                            onClick = { onNumberStyleChange(NumberStyle.ENGLISH) },
                            minHeight = minTouch,
                            testTag = "settings_numbers_english"
                        )

                        Text(
                            text = "جداکننده اعشار",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = Spacing.xs)
                        )
                        DecimalSeparator.entries.forEach { sep ->
                            val sample = NumberFormatter.formatDecimal("3.14", settings.numberStyle, sep)
                            SettingsRadioRow(
                                label = if (sep == DecimalSeparator.SLASH) "ممیز ایرانی (/)" else "ممیز نقطه (.)",
                                subtitle = "مثال: $sample",
                                selected = settings.decimalSeparator == sep,
                                onClick = { onDecimalSeparatorChange(sep) },
                                minHeight = minTouch,
                                testTag = "settings_decimal_${sep.key}"
                            )
                        }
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
                                .heightIn(min = minTouch)
                                .clickable(onClick = onShowAbout)
                                .testTag("settings_about_row")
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
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .fillMaxSize()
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
                                .heightIn(min = minTouch)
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

                        Button(
                            onClick = onRequestProgressReset,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer,
                                contentColor = MaterialTheme.colorScheme.onErrorContainer
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = Spacing.xs)
                                .heightIn(min = minTouch)
                                .testTag("settings_reset_progress_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteForever,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "بازنشانی پیشرفت",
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

    if (progressResetStep == 1) {
        AlertDialog(
            onDismissRequest = onDismissProgressReset,
            icon = {
                Icon(
                    imageVector = Icons.Rounded.DeleteForever,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = { Text("بازنشانی پیشرفت یادگیری") },
            text = {
                Text("تمام امتیازها، درس‌های خوانده‌شده، دفترچه اشتباهات، سابقه‌ی تمرین و پیشرفت همه‌ی بخش‌ها پاک می‌شود. تنظیمات ظاهری و پروفایل حفظ می‌گردد. آیا ادامه می‌دهید؟")
            },
            confirmButton = {
                TextButton(
                    onClick = onAdvanceProgressReset,
                    modifier = Modifier.testTag("settings_progress_reset_step1_confirm")
                ) {
                    Text("بله، ادامه")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissProgressReset) {
                    Text("انصراف")
                }
            }
        )
    }

    if (progressResetStep == 2) {
        AlertDialog(
            onDismissRequest = onDismissProgressReset,
            icon = {
                Icon(
                    imageVector = Icons.Rounded.DeleteForever,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = { Text("تأیید نهایی پاک‌سازی") },
            text = {
                Text("این عمل قابل بازگشت نیست. آیا کاملاً مطمئن هستید که می‌خواهید همه‌ی پیشرفت‌های خود را از صفر شروع کنید؟")
            },
            confirmButton = {
                Button(
                    onClick = onConfirmProgressReset,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier.testTag("settings_progress_reset_step2_confirm")
                ) {
                    Text("پاک کردن همه پیشرفت")
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissProgressReset) {
                    Text("لغو")
                }
            }
        )
    }

    if (progressResetCompleted) {
        AlertDialog(
            onDismissRequest = onDismissProgressResetCompleted,
            title = { Text("بازنشانی انجام شد") },
            text = { Text("تمام سابقه‌ی یادگیری، امتیازها و اشتباهات پاک شد و می‌توانید دوباره از ابتدا شروع کنید.") },
            confirmButton = {
                TextButton(
                    onClick = onDismissProgressResetCompleted,
                    modifier = Modifier.testTag("settings_progress_reset_done_ok")
                ) {
                    Text(stringResource(R.string.ok))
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
private fun SettingsSwitchRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    minHeight: Dp,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .clickable { onCheckedChange(!checked) }
            .testTag(testTag)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
private fun SettingsRadioRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    minHeight: Dp,
    testTag: String,
    leadingIcon: ImageVector? = null,
    subtitle: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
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
