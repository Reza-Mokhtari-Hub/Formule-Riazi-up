package com.r.m.f.r.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.core.theme.PersianFontFamily

internal data class MathFontRun(
    val text: String,
    val usePersianFont: Boolean
)

internal fun isPersianMathGlyph(ch: Char): Boolean =
    ch in '\u0600'..'\u06FF' ||
        ch in '\u0750'..'\u077F' ||
        ch in '\uFB50'..'\uFDFF' ||
        ch in '\uFE70'..'\uFEFF' ||
        ch == '\u200C' ||
        ch == '\u200D'

/**
 * Splits a math string into runs so Persian digits/words render with Vazirmatn
 * while math symbols, variables, and ASCII digits keep JetBrains Mono.
 */
internal fun splitMathFontRuns(text: String): List<MathFontRun> {
    if (text.isEmpty()) return emptyList()
    val runs = mutableListOf<MathFontRun>()
    var currentIsPersian = isPersianMathGlyph(text[0])
    var start = 0
    for (i in 1 until text.length) {
        val nextIsPersian = isPersianMathGlyph(text[i])
        if (nextIsPersian != currentIsPersian) {
            runs.add(MathFontRun(text.substring(start, i), currentIsPersian))
            currentIsPersian = nextIsPersian
            start = i
        }
    }
    runs.add(MathFontRun(text.substring(start), currentIsPersian))
    return runs
}

internal fun buildMathAnnotatedString(text: String): AnnotatedString {
    val runs = splitMathFontRuns(text)
    if (runs.none { it.usePersianFont }) {
        return AnnotatedString(text)
    }
    return buildAnnotatedString {
        for (run in runs) {
            if (run.usePersianFont) {
                withStyle(SpanStyle(fontFamily = PersianFontFamily)) {
                    append(run.text)
                }
            } else {
                append(run.text)
            }
        }
    }
}

/**
 * Renders mathematical numbers or expressions strictly LTR inside the Persian RTL UI
 * so expressions like "5 < 10", "1.2 × 10⁵", "2 × 3 × 5", and "3/4 + 1/2 = 5/4"
 * always preserve their true mathematical meaning.
 */
@Composable
fun MathExpressionText(
    expression: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    localizeDigits: Boolean = true,
    textAlign: TextAlign = TextAlign.Unspecified,
    style: TextStyle = MaterialTheme.typography.titleMedium.copy(
        fontFamily = MathFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        textDirection = TextDirection.Ltr
    )
) {
    val numberStyle = LocalNumberStyle.current
    val rendered = if (localizeDigits) NumberFormatter.formatDigits(expression, numberStyle) else expression
    val styledText = buildMathAnnotatedString(rendered)
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = styledText,
            modifier = modifier,
            color = color,
            textAlign = textAlign,
            style = style.copy(textDirection = TextDirection.Ltr)
        )
    }
}

/**
 * Emphasized mathematical result text styled with JetBrains Mono and theme-aware colors.
 */
@Composable
fun MathResultText(
    result: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    localizeDigits: Boolean = true,
    textAlign: TextAlign = TextAlign.Center
) {
    MathExpressionText(
        expression = result,
        modifier = modifier,
        color = color,
        localizeDigits = localizeDigits,
        textAlign = textAlign,
        style = MaterialTheme.typography.headlineSmall.copy(
            fontFamily = MathFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            lineHeight = 30.sp,
            textDirection = TextDirection.Ltr
        )
    )
}

/**
 * Reusable tonal container for displaying mathematical formulas in both themes.
 */
@Composable
fun MathFormulaContainer(
    expression: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
            color = containerColor,
            border = BorderStroke(1.dp, borderColor)
        ) {
            Box(
                modifier = Modifier.padding(horizontal = Spacing.md, vertical = Spacing.sm),
                contentAlignment = Alignment.Center
            ) {
                MathTypeset(
                    expression = expression,
                    color = contentColor
                )
            }
        }
    }
}

/**
 * Compatibility wrapper preserving existing call sites.
 */
@Composable
fun FormulaContainer(
    expression: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    MathFormulaContainer(
        expression = expression,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor
    )
}

/**
 * Theme-safe LTR numeric input field supporting Persian, Arabic, and English digits.
 */
@Composable
fun NumericInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    enabled: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Decimal,
    supportingText: String? = null
) {
        val hasPersianInput = value.any(::isPersianMathGlyph)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            singleLine = true,
            enabled = enabled,
            isError = isError,
            supportingText = supportingText?.let { { Text(it) } },
            shape = MaterialTheme.shapes.small,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontFamily = if (hasPersianInput) PersianFontFamily else MathFontFamily,
                color = MaterialTheme.colorScheme.onSurface,
                textDirection = TextDirection.Ltr
            ),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
            errorContainerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.25f),
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            errorBorderColor = MaterialTheme.colorScheme.error,
            focusedLabelColor = MaterialTheme.colorScheme.primary,
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            cursorColor = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier
    )
}

/**
 * Prominent educational result card keeping clear contrast in both light and dark modes.
 */
@Composable
fun EducationalResultCard(
    label: String,
    result: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = Spacing.md, vertical = Spacing.sm),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            MathResultText(
                result = result,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            subtitle?.let { sub ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MathExpressionText(
                        expression = sub,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = MathFontFamily,
                            fontWeight = FontWeight.Medium,
                            textDirection = TextDirection.Ltr
                        )
                    )
                }
            }
        }
    }
}
