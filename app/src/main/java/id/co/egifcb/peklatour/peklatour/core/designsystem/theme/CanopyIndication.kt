package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.node.DelegatableNode
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.invalidateDraw
import kotlinx.coroutines.launch

/**
 * Custom [IndicationNodeFactory] for Pekla Tour replacing Material's ripple.
 * Renders a subtle tonal press/hover/focus overlay.
 */
@Immutable
data class CanopyIndication(
    val color: Color = Color.Unspecified,
    val pressedAlpha: Float = 0.12f,
    val hoveredAlpha: Float = 0.06f,
    val focusedAlpha: Float = 0.08f,
    val durationMillis: Int = 120,
    val easing: Easing = CubicBezierEasing(0f, 0f, 0.2f, 1f),
) : IndicationNodeFactory {

    override fun create(interactionSource: InteractionSource): DelegatableNode =
        CanopyIndicationNode(
            interactionSource = interactionSource,
            tint = color,
            pressedAlpha = pressedAlpha,
            hoveredAlpha = hoveredAlpha,
            focusedAlpha = focusedAlpha,
            durationMillis = durationMillis,
            easing = easing,
        )

    private class CanopyIndicationNode(
        private val interactionSource: InteractionSource,
        private val tint: Color,
        private val pressedAlpha: Float,
        private val hoveredAlpha: Float,
        private val focusedAlpha: Float,
        private val durationMillis: Int,
        private val easing: Easing,
    ) : Modifier.Node(), DrawModifierNode {

        private val alpha = Animatable(0f)
        private var isPressed = false
        private var isHovered = false
        private var isFocused = false

        override fun onAttach() {
            coroutineScope.launch {
                interactionSource.interactions.collect { interaction ->
                    when (interaction) {
                        is PressInteraction.Press -> isPressed = true
                        is PressInteraction.Release,
                        is PressInteraction.Cancel -> isPressed = false
                        is HoverInteraction.Enter -> isHovered = true
                        is HoverInteraction.Exit -> isHovered = false
                        is FocusInteraction.Focus -> isFocused = true
                        is FocusInteraction.Unfocus -> isFocused = false
                    }
                    val target = when {
                        isPressed -> pressedAlpha
                        isFocused -> focusedAlpha
                        isHovered -> hoveredAlpha
                        else -> 0f
                    }
                    coroutineScope.launch {
                        alpha.animateTo(
                            targetValue = target,
                            animationSpec = tween(
                                durationMillis = durationMillis,
                                easing = easing,
                            ),
                        )
                    }
                    invalidateDraw()
                }
            }
        }

        override fun ContentDrawScope.draw() {
            drawContent()
            val currentAlpha = alpha.value
            if (currentAlpha > 0f && tint != Color.Unspecified) {
                drawRect(color = tint.copy(alpha = currentAlpha))
            }
        }
    }
}
