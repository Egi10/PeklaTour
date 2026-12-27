package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Location
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.StarFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.ProvideCanopyContentColor
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyPressableScale
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyScrimGradient

/**
 * Elevated tonal card using "Tropical Canopy" surface hierarchy:
 * `surfaceContainerLowest` over `surface` with a subtle 1dp `outlineVariant` border.
 */
@Composable
fun CanopyCard(
    modifier: Modifier = Modifier,
    shape: Shape = CanopyTheme.shapes.lg,
    containerColor: Color = CanopyTheme.colors.surfaceContainerLowest,
    contentColor: Color = contentColorFor(containerColor),
    border: BorderStroke? = BorderStroke(
        width = CanopyTheme.elevation.borderWidth,
        color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
    ),
    elevation: Dp = CanopyTheme.elevation.card,
    contentPadding: PaddingValues = PaddingValues(CanopyTheme.spacing.gutterLg),
    content: @Composable ColumnScope.() -> Unit,
) {
    CanopySurface(
        modifier = modifier,
        shape = shape,
        color = containerColor,
        contentColor = contentColor,
        border = border,
        elevation = elevation,
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}

/**
 * Interactive / clickable card with tactile press-scale micro-interaction.
 */
@Composable
fun CanopyCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CanopyTheme.shapes.lg,
    containerColor: Color = CanopyTheme.colors.surfaceContainerLowest,
    contentColor: Color = contentColorFor(containerColor),
    border: BorderStroke? = BorderStroke(
        width = CanopyTheme.elevation.borderWidth,
        color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
    ),
    elevation: Dp = CanopyTheme.elevation.card,
    contentPadding: PaddingValues = PaddingValues(CanopyTheme.spacing.gutterLg),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    content: @Composable ColumnScope.() -> Unit,
) {
    CanopySurface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.canopyPressableScale(interactionSource = interactionSource, enabled = enabled),
        shape = shape,
        color = containerColor,
        contentColor = contentColor,
        border = border,
        elevation = elevation,
        interactionSource = interactionSource,
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}

/**
 * Photo-overlay destination/promo card with a smooth bottom gradient scrim so white titles stay legible.
 */
@Composable
fun CanopyMediaCard(
    onClick: () -> Unit,
    media: @Composable BoxScope.() -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CanopyTheme.shapes.lg,
    topBadge: (@Composable BoxScope.() -> Unit)? = null,
    overlayContent: @Composable BoxScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    CanopySurface(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.canopyPressableScale(interactionSource = interactionSource, enabled = enabled),
        shape = shape,
        color = CanopyTheme.colors.surfaceContainerHigh,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.5f),
        ),
        interactionSource = interactionSource,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .canopyScrimGradient(),
                content = media,
            )
            if (topBadge != null) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(CanopyTheme.spacing.gutterMd),
                    content = topBadge,
                )
            }
            ProvideCanopyContentColor(color = Color.White) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(CanopyTheme.spacing.gutterLg),
                    content = overlayContent,
                )
            }
        }
    }
}

@Composable
private fun CanopyCardPreviewContent() {
    Column(
        modifier = Modifier
            .background(CanopyTheme.colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CanopyCard(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            CanopyText("No. Pesanan #1042", style = CanopyTheme.typography.labelMd, color = CanopyTheme.colors.onSurfaceVariant)
            CanopyText("Bromo Sunrise Tour", style = CanopyTheme.typography.titleMd)
            CanopyText("Rp 450.000", style = CanopyTheme.typography.monoMd, color = CanopyTheme.colors.primary)
        }
        CanopyMediaCard(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp),
            media = {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(Brush.linearGradient(listOf(Color(0xFF1B5E20), Color(0xFF1F6E6C)))),
                )
            },
            topBadge = { CanopyBadge("4.9", variant = CanopyBadgeVariant.Amber, leadingIcon = CanopyIcons.StarFilled) },
            overlayContent = {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    CanopyText("Pulau Sirandah", style = CanopyTheme.typography.titleLg)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        CanopyIcon(CanopyIcons.Location, null, Modifier.size(14.dp))
                        CanopyText("Padang • 2 Hari 1 Malam", style = CanopyTheme.typography.bodyMd)
                    }
                }
            },
        )
    }
}

@Preview(name = "CanopyCard (Light)")
@Composable
private fun CanopyCardLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyCardPreviewContent() }
}

@Preview(name = "CanopyCard (Dark)")
@Composable
private fun CanopyCardDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyCardPreviewContent() }
}
