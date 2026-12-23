package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

@Composable
fun RenderVisualSpec(visual: VisualSpec) {
    when (visual) {
        is VisualSpec.FractionBarSpec ->
            FractionBarDiagram(visual.numerator, visual.denominator, visual.label)
        is VisualSpec.FractionCompareSpec ->
            FractionCompareDiagram(visual.leftNum, visual.leftDen, visual.rightNum, visual.rightDen, visual.operator)
        is VisualSpec.FractionNumberLineSpec ->
            FractionNumberLineDiagram(visual.numerator, visual.denominator, visual.maxWhole, visual.label)
        is VisualSpec.FractionOfAmountSpec ->
            FractionOfAmountDiagram(visual.numerator, visual.denominator, visual.totalAmount, visual.label)
        is VisualSpec.DecimalPlaceSpec ->
            DecimalPlaceValueTable(visual.number, visual.highlightZeroNote)
        is VisualSpec.DecimalNumberLineSpec ->
            DecimalNumberLineDiagram(visual.value, visual.start, visual.end)
        is VisualSpec.DecimalRoundingSpec ->
            DecimalRoundingDiagram(visual.original, visual.rounded, visual.targetPlaceLabel, visual.decidingDigit)
        is VisualSpec.RatioBarSpec ->
            RatioBarDiagram(visual.left, visual.right, visual.leftLabel, visual.rightLabel)
        is VisualSpec.ProportionTableSpec ->
            ProportionTableDiagram(visual.topHeader, visual.bottomHeader, visual.columns)
        is VisualSpec.InverseProportionBarSpec ->
            InverseProportionDiagram(visual.workers1, visual.days1, visual.workers2, visual.days2, visual.label)
        is VisualSpec.ScaleMapDiagramSpec ->
            ScaleMapDiagram(visual.mapCm, visual.realMeters, visual.scalePerCm, visual.label)
        is VisualSpec.PercentageGridSpec ->
            PercentageGridDiagram(visual.percent.toFloat(), visual.label)
        is VisualSpec.PercentPieChartSpec ->
            PercentPieChartDiagram(visual.slices, visual.label)
        is VisualSpec.PercentChangeBarSpec ->
            PercentChangeBarDiagram(visual.oldValue, visual.newValue, visual.label)
        is VisualSpec.SquareRootBracketSpec ->
            SquareRootBracketDiagram(visual)
        is VisualSpec.IntegerNumberLineSpec ->
            IntegerNumberLineDiagram(visual)
        is VisualSpec.BalanceEquationSpec ->
            BalanceEquationDiagram(visual)
        is VisualSpec.PatternSequenceSpec ->
            PatternSequenceDiagram(visual)
        is VisualSpec.AlgebraTilesSpec ->
            AlgebraTilesDiagram(visual)
        is VisualSpec.EquationStepsSpec ->
            EquationStepsDiagram(visual)
        is VisualSpec.FiguralPatternSpec ->
            FiguralPatternDiagram(visual)
        is VisualSpec.SequenceDifferenceSpec ->
            SequenceDifferenceDiagram(visual)
        is VisualSpec.AngleDiagramSpec ->
            AngleDiagramView(visual)
        is VisualSpec.CoordinatePointSpec ->
            CoordinatePointsDiagram(visual)
        is VisualSpec.ParallelTransversalSpec ->
            ParallelTransversalDiagram(visual)
        is VisualSpec.TriangleDiagramSpec ->
            TriangleDiagramView(visual)
        is VisualSpec.RightTrianglePythagorasSpec ->
            RightTrianglePythagorasDiagram(visual)
        is VisualSpec.LinearGraphSpec ->
            LinearGraphDiagram(visual)
        is VisualSpec.BarChartSpec ->
            BarChartDiagram(visual)
        is VisualSpec.VennDiagramSpec ->
            VennDiagramView(visual)
        is VisualSpec.FrequencyTableSpec ->
            FrequencyTableDiagram(visual)
        is VisualSpec.ProbabilitySpinnerSpec ->
            ProbabilitySpinnerDiagram(visual)
        is VisualSpec.NumberSystemNestedSpec ->
            NumberSystemNestedDiagram(visual)
        is VisualSpec.SetOperationVennSpec ->
            SetOperationVennDiagram(visual)
        is VisualSpec.ObjectGroupCountSpec ->
            ObjectGroupCountDiagram(visual)
        is VisualSpec.TenBlocksSpec ->
            TenBlocksDiagram(visual)
        is VisualSpec.FrogHopLineSpec ->
            FrogHopLineDiagram(visual)
        is VisualSpec.ColumnArithmeticSpec ->
            ColumnArithmeticDiagram(visual)
        is VisualSpec.DotArraySpec ->
            DotArrayDiagram(visual)
        is VisualSpec.EqualSharingSpec ->
            EqualSharingDiagram(visual)
        is VisualSpec.AnalogClockSpec ->
            AnalogClockDiagram(visual)
        is VisualSpec.CoinBagSpec ->
            CoinBagDiagram(visual)
        is VisualSpec.ShapeSymmetrySpec ->
            ShapeSymmetryDiagram(visual)
        is VisualSpec.RulerMeasureSpec ->
            RulerMeasureDiagram(visual)
        is VisualSpec.RectangleGridAreaSpec ->
            RectangleGridAreaDiagram(visual)
        is VisualSpec.VectorArrowSpec ->
            VectorArrowDiagram(visual)
        is VisualSpec.CircleArcAngleSpec ->
            CircleArcAngleDiagram(visual)
        is VisualSpec.IntervalLineSpec ->
            IntervalLineDiagram(visual)
        is VisualSpec.SolidShapeSpec ->
            SolidShapeDiagram(visual)
        is VisualSpec.DualLineSystemSpec ->
            DualLineSystemDiagram(visual)
        is VisualSpec.PizzaFractionSpec ->
            PizzaFractionDiagram(visual)
        is VisualSpec.UnitCubeCuboidSpec ->
            UnitCubeCuboidDiagram(visual)
        is VisualSpec.TransformPlaneSpec ->
            TransformPlaneDiagram(visual)
        is VisualSpec.TreeDiagramSpec ->
            TreeDiagramView(visual)
    }
}

@Composable
fun LessonCard(
    lesson: LessonItem,
    modifier: Modifier = Modifier,
    isStudied: Boolean = false,
    onToggleStudied: ((Boolean) -> Unit)? = null
) {
    val semantic = LocalSemanticColors.current
    val numberStyle = LocalNumberStyle.current
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText,
                    modifier = Modifier.weight(1f)
                )
                lesson.gradeLabel?.let { grade ->
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits(grade, numberStyle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }
            Text(
                text = NumberFormatter.formatDigits(lesson.explanation, numberStyle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            lesson.formula?.let { formula ->
                FormulaContainer(expression = formula)
            }
            lesson.visual?.let { visual ->
                RenderVisualSpec(visual)
            }
            lesson.commonMistake?.let { mistake ->
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "اشتباه رایج: ${NumberFormatter.formatDigits(mistake, numberStyle)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(Spacing.sm)
                    )
                }
            }
            lesson.realLifeUse?.let { life ->
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "کاربرد در زندگی: ${NumberFormatter.formatDigits(life, numberStyle)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.padding(Spacing.sm)
                    )
                }
            }
            if (onToggleStudied != null) {
                FilledTonalButton(
                    onClick = { onToggleStudied(!isStudied) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = if (isStudied) semantic.success else MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isStudied) "مطالعه شد ✓" else "ثبت مطالعه درس",
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun RememberNotesCard(notes: List<String>, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.secondaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lightbulb,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "به‌خاطر بسپار",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            notes.forEach { note ->
                Text(
                    text = "• $note",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@Composable
fun WorkedExampleCard(example: WorkedExample, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Text(
                text = example.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = LocalSemanticColors.current.primaryText
            )
            Text(
                text = example.problem,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface
            )
            Column(
                modifier = Modifier.padding(top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                example.steps.forEachIndexed { idx, step ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = NumberFormatter.formatInt(idx + 1, numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Text(
                            text = NumberFormatter.formatDigits(step, numberStyle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            example.visual?.let { RenderVisualSpec(it) }
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = Spacing.sm, vertical = Spacing.xs),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "پاسخ نهایی:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    MathExpressionText(
                        expression = example.finalAnswer,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun StepExplanationBox(steps: List<String>, modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "مراحل حل:",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        steps.forEachIndexed { idx, step ->
            Text(
                text = "${NumberFormatter.formatInt(idx + 1, numberStyle)}. ${NumberFormatter.formatDigits(step, numberStyle)}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun PracticeQuestionCard(
    index: Int,
    question: PracticeQuestion,
    modifier: Modifier = Modifier
) {
    var selectedOption by remember(question.id) { mutableStateOf<Int?>(null) }
    val numberStyle = LocalNumberStyle.current
    val answered = selectedOption != null
    val isCorrect = selectedOption == question.correctOptionIndex
    val semantic = LocalSemanticColors.current

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = "تمرین ${NumberFormatter.formatInt(index + 1, numberStyle)}: ${question.prompt}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            question.mathExpression?.let { expr ->
                FormulaContainer(expression = expr)
            }
            question.visual?.let { RenderVisualSpec(it) }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { optIdx, option ->
                    val isSelected = selectedOption == optIdx
                    val isRightOpt = optIdx == question.correctOptionIndex
                    val border = when {
                        !answered -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        isRightOpt -> BorderStroke(2.dp, semantic.success)
                        isSelected -> BorderStroke(2.dp, MaterialTheme.colorScheme.error)
                        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    }
                    val container = when {
                        !answered -> MaterialTheme.colorScheme.surfaceContainerLow
                        isRightOpt -> semantic.successContainer
                        isSelected -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                    }
                    val contentInk = when {
                        !answered -> MaterialTheme.colorScheme.onSurface
                        isRightOpt -> semantic.onSuccessContainer
                        isSelected -> MaterialTheme.colorScheme.onErrorContainer
                        else -> MaterialTheme.colorScheme.onSurface
                    }

                    OutlinedCard(
                        onClick = { if (!answered) selectedOption = optIdx },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget),
                        shape = MaterialTheme.shapes.small,
                        border = border,
                        colors = CardDefaults.outlinedCardColors(containerColor = container)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MathExpressionText(
                                expression = option,
                                color = contentInk,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                            )
                            if (answered && (isRightOpt || isSelected)) {
                                Icon(
                                    imageVector = if (isRightOpt) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                    contentDescription = if (isRightOpt) "پاسخ درست" else "پاسخ نادرست",
                                    tint = contentInk,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (answered) {
                val feedbackContainer = if (isCorrect) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
                val feedbackInk = if (isCorrect) semantic.onSuccessContainer else MaterialTheme.colorScheme.onErrorContainer
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = feedbackContainer,
                    border = BorderStroke(
                        1.dp,
                        if (isCorrect) semantic.success.copy(alpha = 0.45f) else MaterialTheme.colorScheme.error.copy(alpha = 0.45f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.sm),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                        ) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = feedbackInk
                            )
                            Text(
                                text = if (isCorrect) "آفرین! پاسخ درست است." else "نیاز به مرور دارد — دلیل پاسخ درست:",
                                style = MaterialTheme.typography.labelLarge,
                                color = feedbackInk
                            )
                        }
                        Text(
                            text = NumberFormatter.formatDigits(question.explanation, numberStyle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = feedbackInk
                        )
                    }
                }

                FilledTonalButton(
                    onClick = { selectedOption = null },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "تلاش دوباره",
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }
    }
}
