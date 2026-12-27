package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Refresh
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Search
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Ticket
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyIndication
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.ProvideCanopyContentColor
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyPressableScale
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

enum class CanopyButtonVariant {
    Primary,
    Secondary,
    Outlined,
    Text,
    Destructive,
}

/**
 * Fully custom button component for Pekla Tour ("Tropical Canopy").
 * Built purely on Compose Foundation with 48dp minimum touch target, 12dp corner radius,
 * tactile press scale, custom indication, and animated loading spinner.
 */
@Composable
fun CanopyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: CanopyButtonVariant = CanopyButtonVariant.Primary,
    enabled: Boolean = true,
    loading: Boolean = false,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    shape: Shape = CanopyTheme.shapes.md,
    contentPadding: PaddingValues = PaddingValues(
        horizontal = CanopyTheme.spacing.gutterLg,
        vertical = CanopyTheme.spacing.gutterMd,
    ),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val colors = CanopyTheme.colors
    val reducedMotion = rememberIsReducedMotion()
    val interactive = enabled && !loading

    val targetContainer = when (variant) {
        CanopyButtonVariant.Primary -> if (enabled) colors.primary else colors.surfaceContainerHighest
        CanopyButtonVariant.Secondary -> if (enabled) colors.secondaryContainer else colors.surfaceContainerHighest
        CanopyButtonVariant.Outlined -> Color.Transparent
        CanopyButtonVariant.Text -> Color.Transparent
        CanopyButtonVariant.Destructive -> if (enabled) colors.error else colors.surfaceContainerHighest
    }
    val targetContent = when (variant) {
        CanopyButtonVariant.Primary -> if (enabled) colors.onPrimary else colors.onSurfaceVariant.copy(alpha = 0.6f)
        CanopyButtonVariant.Secondary -> if (enabled) colors.onSecondaryContainer else colors.onSurfaceVariant.copy(alpha = 0.6f)
        CanopyButtonVariant.Outlined -> if (enabled) colors.primary else colors.onSurfaceVariant.copy(alpha = 0.6f)
        CanopyButtonVariant.Text -> if (enabled) colors.primary else colors.onSurfaceVariant.copy(alpha = 0.6f)
        CanopyButtonVariant.Destructive -> if (enabled) colors.onError else colors.onSurfaceVariant.copy(alpha = 0.6f)
    }

    val containerColor by animateColorAsState(
        targetValue = targetContainer,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyButtonContainer",
    )
    val contentColor by animateColorAsState(
        targetValue = targetContent,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyButtonContent",
    )

    val border = when (variant) {
        CanopyButtonVariant.Outlined -> BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = if (enabled) colors.outline else colors.outlineVariant,
        )
        else -> null
    }

    val indication = remember(contentColor) { CanopyIndication(color = contentColor) }

    Box(
        modifier = modifier
            .canopyPressableScale(interactionSource = interactionSource, enabled = interactive)
            .defaultMinSize(minWidth = 64.dp, minHeight = 48.dp)
            .clip(shape)
            .then(if (border != null) Modifier.border(border, shape) else Modifier)
            .background(containerColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = indication,
                enabled = interactive,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(contentPadding),
        contentAlignment = Alignment.Center,
    ) {
        ProvideCanopyContentColor(color = contentColor) {
            if (loading) {
                CanopyCircularProgress(
                    color = contentColor,
                    trackColor = contentColor.copy(alpha = 0.25f),
                    size = 20.dp,
                    strokeWidth = 2.5.dp,
                )
            } else {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (leadingIcon != null) {
                        CanopyIcon(
                            imageVector = leadingIcon,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    CanopyText(
                        text = text,
                        style = CanopyTheme.typography.labelLg,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    if (trailingIcon != null) {
                        CanopyIcon(
                            imageVector = trailingIcon,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Circular / rounded icon button with 48dp minimum accessible touch target.
 */
@Composable
fun CanopyIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = Color.Transparent,
    contentColor: Color = CanopyTheme.colors.onSurface,
    shape: Shape = CanopyTheme.shapes.full,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val effectiveTint = if (enabled) contentColor else contentColor.copy(alpha = 0.38f)
    val indication = remember(contentColor) { CanopyIndication(color = contentColor) }

    Box(
        modifier = modifier
            .canopyPressableScale(interactionSource = interactionSource, enabled = enabled, pressedScale = 0.94f)
            .size(48.dp)
            .clip(shape)
            .then(if (border != null) Modifier.border(border, shape) else Modifier)
            .background(containerColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = indication,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        CanopyIcon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = effectiveTint,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun CanopyButtonPreviewContent() {
    Column(
        modifier = Modifier
            .background(CanopyTheme.colors.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CanopyButton(
            text = "Pesan Tour",
            onClick = {},
            leadingIcon = CanopyIcons.Ticket,
            modifier = Modifier.fillMaxWidth(),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CanopyButton(
                text = "Promo",
                onClick = {},
                variant = CanopyButtonVariant.Secondary,
                modifier = Modifier.weight(1f),
            )
            CanopyButton(
                text = "Ulangi",
                onClick = {},
                variant = CanopyButtonVariant.Outlined,
                leadingIcon = CanopyIcons.Refresh,
                modifier = Modifier.weight(1f),
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CanopyButton(text = "Loading", onClick = {}, loading = true, modifier = Modifier.weight(1f))
            CanopyButton(text = "Hapus", onClick = {}, variant = CanopyButtonVariant.Destructive, modifier = Modifier.weight(1f))
            CanopyIconButton(icon = CanopyIcons.Search, contentDescription = "Cari", onClick = {})
        }
    }
}

@Preview(name = "CanopyButton (Light)")
@Composable
private fun CanopyButtonLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyButtonPreviewContent() }
}

@Preview(name = "CanopyButton (Dark)")
@Composable
private fun CanopyButtonDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyButtonPreviewContent() }
}
