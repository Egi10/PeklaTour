package id.co.egifcb.peklatour.peklatour.core.designsystem.utils

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Applies the design system's standard horizontal page margin (20dp).
 */
@Composable
fun Modifier.canopyPagePadding(): Modifier =
    this.padding(horizontal = CanopyTheme.spacing.pageMargin)

/**
 * Applies a subtle outline-variant border matching the "Tropical Canopy" tonal depth system.
 */
@Composable
fun Modifier.canopyCardBorder(
    shape: Shape = CanopyTheme.shapes.lg,
    color: Color = CanopyTheme.colors.outlineVariant,
    width: Dp = CanopyTheme.elevation.borderWidth,
): Modifier = this.border(width = width, color = color, shape = shape)

/**
 * Draws a smooth vertical bottom scrim gradient over destination photography
 * so overlaid white titles and badges stay legible.
 */
@Composable
fun Modifier.canopyScrimGradient(
    startYFraction: Float = 0.35f,
    topColor: Color = CanopyTheme.colors.scrimTop,
    bottomColor: Color = CanopyTheme.colors.scrimBottom,
): Modifier = this.drawWithContent {
    drawContent()
    drawRect(
        brush = Brush.verticalGradient(
            colors = listOf(topColor, bottomColor),
            startY = size.height * startYFraction,
            endY = size.height,
        ),
    )
}

/**
 * Subtle tactile press scale micro-interaction (120ms ease-out), respecting reduced motion.
 */
@Composable
fun Modifier.canopyPressableScale(
    interactionSource: MutableInteractionSource,
    enabled: Boolean = true,
    pressedScale: Float = 0.98f,
): Modifier {
    val isPressed by interactionSource.collectIsPressedAsState()
    val reducedMotion = rememberIsReducedMotion()
    val scale by animateFloatAsState(
        targetValue = if (enabled && isPressed && !reducedMotion) pressedScale else 1f,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion = reducedMotion),
        label = "canopyPressableScale",
    )
    return this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}
