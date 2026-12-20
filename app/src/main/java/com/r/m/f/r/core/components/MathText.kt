package com.r.m.f.r.core.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily

/**
 * Renders mathematical numbers or expressions strictly LTR inside the Persian RTL UI
 * so expressions like "5 < 10", "1.2 × 10⁵", and "2 × 3 × 5" keep their correct meaning.
 */
@Composable
fun MathExpressionText(
    expression: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    localizeDigits: Boolean = true,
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
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = rendered,
            modifier = modifier,
            color = color,
            style = style.copy(textDirection = TextDirection.Ltr)
        )
    }
}

/**
 * Reusable tonal container for displaying formulas in upcoming educational screen migrations.
 */
@Composable
fun FormulaContainer(
    expression: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.small,
            color = containerColor,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Box(
                modifier = Modifier.padding(horizontal = Spacing.md, vertical = Spacing.sm),
                contentAlignment = Alignment.Center
            ) {
                MathExpressionText(
                    expression = expression,
                    color = contentColor
                )
            }
        }
    }
}
