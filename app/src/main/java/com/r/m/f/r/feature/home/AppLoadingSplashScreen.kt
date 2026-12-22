package com.r.m.f.r.feature.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.r.m.f.r.R
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.roundToInt
import kotlin.math.sin

private data class FloatingSymbolSpec(
    val glyph: String,
    val xFraction: Float,
    val yFraction: Float,
    val sizeSp: Float,
    val baseAlpha: Float,
    val phase: Float,
    val amplitudeDp: Float,
    val rotationDeg: Float
)

private val floatingSymbols = listOf(
    FloatingSymbolSpec("+", 0.14f, 0.16f, 28f, 0.28f, 0.0f, 10f, 12f),
    FloatingSymbolSpec("√", 0.86f, 0.14f, 30f, 0.24f, 1.1f, 12f, -10f),
    FloatingSymbolSpec("π", 0.82f, 0.34f, 26f, 0.22f, 2.0f, 9f, 8f),
    FloatingSymbolSpec("÷", 0.12f, 0.38f, 24f, 0.22f, 2.9f, 11f, -14f),
    FloatingSymbolSpec("×", 0.16f, 0.64f, 26f, 0.20f, 0.7f, 10f, 18f),
    FloatingSymbolSpec("%", 0.86f, 0.60f, 24f, 0.24f, 1.8f, 12f, -8f),
    FloatingSymbolSpec("=", 0.22f, 0.84f, 22f, 0.18f, 3.6f, 8f, 6f),
    FloatingSymbolSpec("△", 0.78f, 0.82f, 22f, 0.20f, 4.2f, 10f, -12f)
)

private val loadingMessages = listOf(
    "در حال آماده‌سازی درس‌های تعاملی…",
    "بارگذاری ابزارهای هوشمند ریاضی…",
    "چیدن تمرین‌ها و مثال‌های حل‌شده…",
    "همه چیز آماده است! خوش آمدید"
)

@Composable
fun AppLoadingSplashScreen(
    versionName: String,
    isReadyToProceed: Boolean,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.45f || isSystemInDarkTheme()
    val numberStyle = LocalNumberStyle.current

    val progress = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.76f) }
    val contentAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        launch {
            logoScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = 0.62f,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        launch {
            contentAlpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing)
            )
        }
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2700, easing = FastOutSlowInEasing)
        )
        delay(280)
        if (isReadyToProceed) {
            onFinished()
        }
    }

    LaunchedEffect(isReadyToProceed, progress.value) {
        if (isReadyToProceed && progress.value >= 0.999f) {
            delay(220)
            onFinished()
        }
    }

    val infinite = rememberInfiniteTransition(label = "splash_ambient")
    val driftPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "drift_phase"
    )
    val pulseScale by infinite.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    // Harmonized rose-blush palette matching the user's glossy 3D pink calculator logo
    val bgBrush = if (isDark) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF28121B),
                Color(0xFF1D0D14),
                Color(0xFF14090E)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFFFEFF2),
                Color(0xFFFFE1E7),
                Color(0xFFFFF6F8)
            )
        )
    }

    val accentRose = if (isDark) Color(0xFFFF8DAA) else Color(0xFFD94A73)
    val accentRoseSoft = if (isDark) Color(0xFFFFB4C6) else Color(0xFFF07898)
    val titleColor = if (isDark) Color(0xFFFFEAF0) else Color(0xFF6B1E38)
    val subtitleColor = if (isDark) Color(0xFFE6BBC7) else Color(0xFF8C4259)
    val symbolColor = if (isDark) Color(0xFFFFA8BE) else Color(0xFFD45A7F)
    val cardBg = if (isDark) Color(0xFF331823).copy(alpha = 0.78f) else Color.White.copy(alpha = 0.82f)
    val cardBorder = if (isDark) Color(0xFFFF8DAA).copy(alpha = 0.25f) else Color(0xFFEBA5B8).copy(alpha = 0.55f)
    val trackColor = if (isDark) Color(0xFF4B2534) else Color(0xFFFAD3DD)

    val pct = (progress.value * 100f).roundToInt().coerceIn(0, 100)
    val stageIdx = when {
        progress.value < 0.30f -> 0
        progress.value < 0.62f -> 1
        progress.value < 0.90f -> 2
        else -> 3
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(bgBrush)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .testTag("app_loading_splash")
    ) {
        val w = maxWidth
        val h = maxHeight

        // Soft ambient floating math symbols backdrop
        floatingSymbols.forEach { spec ->
            val offsetY = (sin(driftPhase + spec.phase) * spec.amplitudeDp).dp
            val rot = spec.rotationDeg + sin(driftPhase * 0.8f + spec.phase) * 5f
            Text(
                text = spec.glyph,
                fontSize = spec.sizeSp.sp,
                fontWeight = FontWeight.Bold,
                color = symbolColor.copy(alpha = spec.baseAlpha),
                modifier = Modifier
                    .offset(x = w * spec.xFraction - 14.dp, y = h * spec.yFraction - 14.dp + offsetY)
                    .graphicsLayer { rotationZ = rot }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = Spacing.lg, vertical = Spacing.xl)
                .alpha(contentAlpha.value),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top subtle version badge
            Surface(
                shape = CircleShape,
                color = cardBg,
                border = BorderStroke(1.dp, cardBorder)
            ) {
                Text(
                    text = NumberFormatter.formatDigits("نسخه $versionName", numberStyle),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = subtitleColor,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            // Centerpiece: Glowing 3D calculator logo + title + tagline
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.scale(logoScale.value)
                ) {
                    // Outer pulsing halo
                    Box(
                        modifier = Modifier
                            .size(238.dp)
                            .scale(pulseScale)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        accentRoseSoft.copy(alpha = if (isDark) 0.28f else 0.36f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    // Inner subtle rim ring
                    Surface(
                        shape = CircleShape,
                        color = Color.Transparent,
                        border = BorderStroke(2.dp, accentRose.copy(alpha = 0.28f)),
                        modifier = Modifier.size(198.dp)
                    ) {}
                    // Brand-new circular 3D calculator logo
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFFCE8E9),
                        modifier = Modifier
                            .size(182.dp)
                            .shadow(
                                elevation = 18.dp,
                                shape = CircleShape,
                                ambientColor = accentRose,
                                spotColor = accentRose
                            )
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
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = titleColor,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "ریاضی آسان با فرمول ریاضی",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Medium),
                        color = subtitleColor,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Bottom loading progress card
            Column(
                modifier = Modifier
                    .widthIn(max = 380.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = cardBg,
                    border = BorderStroke(1.dp, cardBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = Spacing.md, vertical = 14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AnimatedContent(
                                targetState = loadingMessages[stageIdx],
                                transitionSpec = { fadeIn(tween(260)) togetherWith fadeOut(tween(180)) },
                                label = "loading_hint",
                                modifier = Modifier.weight(1f)
                            ) { msg ->
                                Text(
                                    text = msg,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = titleColor,
                                    maxLines = 1
                                )
                            }
                            Text(
                                text = NumberFormatter.formatDigits("$pct٪", numberStyle),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = accentRose
                            )
                        }

                        // Glossy gradient progress track
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(CircleShape)
                                .background(trackColor)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(progress.value.coerceIn(0.02f, 1f))
                                    .height(10.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(accentRose, accentRoseSoft)
                                        )
                                    )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                TextButton(
                    onClick = { if (isReadyToProceed) onFinished() },
                    modifier = Modifier
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("splash_skip_button")
                ) {
                    Text(
                        text = "ورود سریع",
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = subtitleColor
                    )
                }
            }
        }
    }
}
