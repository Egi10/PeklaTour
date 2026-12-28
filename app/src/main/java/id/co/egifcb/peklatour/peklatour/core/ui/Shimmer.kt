package id.co.egifcb.peklatour.peklatour.core.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

/**
 * Animated diagonal shimmer brush respecting reduced motion preferences.
 */
@Composable
fun rememberShimmerBrush(): Brush {
    val reducedMotion = rememberIsReducedMotion()
    val baseColor = CanopyTheme.colors.surfaceContainerHigh
    val highlightColor = CanopyTheme.colors.surfaceContainerLowest.copy(alpha = 0.7f)

    if (reducedMotion) {
        return SolidColor(baseColor)
    }

    val transition = rememberInfiniteTransition(label = "shimmer")
    val translate by transition.animateFloat(
        initialValue = -400f,
        targetValue = 1200f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1_150,
                easing = LinearEasing,
            ),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmerTranslate",
    )

    return Brush.linearGradient(
        colors = listOf(baseColor, highlightColor, baseColor),
        start = Offset(x = translate, y = translate * 0.35f),
        end = Offset(x = translate + 360f, y = (translate + 360f) * 0.35f),
    )
}

/**
 * Rounded placeholder block painted with a shared shimmer [brush].
 */
@Composable
fun ShimmerBox(
    brush: Brush,
    modifier: Modifier = Modifier,
    shape: Shape = CanopyTheme.shapes.md,
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(brush),
    )
}
