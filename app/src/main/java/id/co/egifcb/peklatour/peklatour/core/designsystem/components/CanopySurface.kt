package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyIndication
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.ProvideCanopyContentColor

/**
 * Custom surface primitive implementing "Tropical Canopy" tonal layering without Material.
 * Clips content, applies tonal background, optional border/shadow, and cascades [contentColor].
 */
@Composable
fun CanopySurface(
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    color: Color = CanopyTheme.colors.surface,
    contentColor: Color = contentColorFor(color),
    border: BorderStroke? = null,
    elevation: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    ProvideCanopyContentColor(color = contentColor) {
        Box(
            modifier = modifier
                .surfaceDecoration(shape = shape, color = color, border = border, elevation = elevation)
                .semantics(mergeDescendants = false) { isTraversalGroup = true }
                .pointerInput(Unit) {},
            propagateMinConstraints = true,
            content = content,
        )
    }
}

@Composable
fun CanopySurface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RectangleShape,
    color: Color = CanopyTheme.colors.surface,
    contentColor: Color = contentColorFor(color),
    border: BorderStroke? = null,
    elevation: Dp = 0.dp,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    content: @Composable BoxScope.() -> Unit,
) {
    val indication = remember(contentColor) {
        CanopyIndication(color = contentColor)
    }
    ProvideCanopyContentColor(color = contentColor) {
        Box(
            modifier = modifier
                .surfaceDecoration(shape = shape, color = color, border = border, elevation = elevation)
                .clickable(
                    interactionSource = interactionSource,
                    indication = indication,
                    enabled = enabled,
                    onClick = onClick,
                ),
            propagateMinConstraints = true,
            content = content,
        )
    }
}

private fun Modifier.surfaceDecoration(
    shape: Shape,
    color: Color,
    border: BorderStroke?,
    elevation: Dp,
): Modifier = this
    .then(if (elevation > 0.dp) Modifier.shadow(elevation = elevation, shape = shape, clip = false) else Modifier)
    .then(if (border != null) Modifier.border(border = border, shape = shape) else Modifier)
    .background(color = color, shape = shape)
    .clip(shape)

/**
 * Resolves the appropriate on-color for a given [CanopyTheme.colors] background token.
 */
@Composable
fun contentColorFor(backgroundColor: Color): Color {
    val colors = CanopyTheme.colors
    return when (backgroundColor) {
        colors.primary -> colors.onPrimary
        colors.primaryContainer -> colors.onPrimaryContainer
        colors.secondary -> colors.onSecondary
        colors.secondaryContainer -> colors.onSecondaryContainer
        colors.tertiary -> colors.onTertiary
        colors.tertiaryContainer -> colors.onTertiaryContainer
        colors.error -> colors.onError
        colors.errorContainer -> colors.onErrorContainer
        colors.successSoft -> colors.onSuccessSoft
        colors.warningSoft -> colors.onWarningSoft
        colors.inverseSurface -> colors.inverseOnSurface
        colors.surface,
        colors.background,
        colors.surfaceDim,
        colors.surfaceBright,
        colors.surfaceContainerLowest,
        colors.surfaceContainerLow,
        colors.surfaceContainer,
        colors.surfaceContainerHigh,
        colors.surfaceContainerHighest -> colors.onSurface
        colors.surfaceVariant -> colors.onSurfaceVariant
        else -> CanopyTheme.contentColor
    }
}

@Composable
private fun CanopySurfacePreviewContent() {
    val colors = CanopyTheme.colors
    Column(
        modifier = Modifier
            .background(colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CanopySurface(
            color = colors.surfaceContainerLowest,
            shape = CanopyTheme.shapes.lg,
            border = BorderStroke(CanopyTheme.elevation.borderWidth, colors.outlineVariant),
            modifier = Modifier.fillMaxWidth(),
        ) {
            CanopyText("Surface Container Lowest", modifier = Modifier.padding(16.dp))
        }
        CanopySurface(
            onClick = {},
            color = colors.primary,
            shape = CanopyTheme.shapes.md,
            modifier = Modifier.fillMaxWidth(),
        ) {
            CanopyText("Clickable Primary Surface", modifier = Modifier.padding(16.dp))
        }
    }
}

@Preview(name = "CanopySurface (Light)")
@Composable
private fun CanopySurfaceLightPreview() {
    CanopyTheme(darkTheme = false) { CanopySurfacePreviewContent() }
}

@Preview(name = "CanopySurface (Dark)")
@Composable
private fun CanopySurfaceDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopySurfacePreviewContent() }
}
