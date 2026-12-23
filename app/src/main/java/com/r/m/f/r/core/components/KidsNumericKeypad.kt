package com.r.m.f.r.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.settings.DecimalSeparator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalDecimalSeparator
import com.r.m.f.r.core.theme.LocalNumberStyle

/**
 * Child-friendly numeric keypad (>= 56.dp targets) respecting the user's
 * digit style (Persian / English) and decimal separator settings.
 */
@Composable
fun KidsNumericKeypad(
    onDigit: (String) -> Unit,
    onBackspace: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    allowNegative: Boolean = false,
    allowDecimal: Boolean = false,
    confirmLabel: String = "تأیید"
) {
    val numberStyle = LocalNumberStyle.current
    val decimalSeparator = LocalDecimalSeparator.current
    val sepSymbol = when (decimalSeparator) {
        DecimalSeparator.DOT -> "."
        DecimalSeparator.SLASH -> "/"
    }

    val rows = listOf(
        listOf("1", "2", "3"),
        listOf("4", "5", "6"),
        listOf("7", "8", "9")
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("kids_numeric_keypad"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        rows.forEach { rowDigits ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowDigits.forEach { d ->
                    val label = NumberFormatter.formatDigits(d, numberStyle)
                    FilledTonalButton(
                        onClick = { onDigit(d) },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp)
                            .testTag("keypad_digit_$d"),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when {
                allowNegative -> {
                    OutlinedButton(
                        onClick = { onDigit("-") },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp)
                            .semantics { contentDescription = "علامت منفی" }
                            .testTag("keypad_minus"),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Text(
                            text = "−",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
                allowDecimal -> {
                    OutlinedButton(
                        onClick = { onDigit(".") },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp)
                            .semantics { contentDescription = "ممیز اعشار" }
                            .testTag("keypad_decimal"),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Text(
                            text = sepSymbol,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
                else -> {
                    OutlinedButton(
                        onClick = onBackspace,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 56.dp)
                            .semantics { contentDescription = "پاک کردن رقم آخر" }
                            .testTag("keypad_backspace"),
                        shape = MaterialTheme.shapes.large
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Backspace,
                            contentDescription = null
                        )
                    }
                }
            }

            FilledTonalButton(
                onClick = { onDigit("0") },
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 56.dp)
                    .testTag("keypad_digit_0"),
                shape = MaterialTheme.shapes.large
            ) {
                Text(
                    text = NumberFormatter.formatDigits("0", numberStyle),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            if (allowNegative || allowDecimal) {
                OutlinedButton(
                    onClick = onBackspace,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 56.dp)
                        .semantics { contentDescription = "پاک کردن رقم آخر" }
                        .testTag("keypad_backspace"),
                    shape = MaterialTheme.shapes.large
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Backspace,
                        contentDescription = null
                    )
                }
            } else {
                Button(
                    onClick = onConfirm,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 56.dp)
                        .testTag("keypad_confirm"),
                    shape = MaterialTheme.shapes.large,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(Icons.Rounded.Check, contentDescription = null)
                    Text(
                        text = confirmLabel,
                        modifier = Modifier.padding(start = 4.dp),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }

        if (allowNegative || allowDecimal) {
            Button(
                onClick = onConfirm,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .testTag("keypad_confirm"),
                shape = MaterialTheme.shapes.large
            ) {
                Icon(Icons.Rounded.Check, contentDescription = null)
                Text(
                    text = confirmLabel,
                    modifier = Modifier.padding(start = 6.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
