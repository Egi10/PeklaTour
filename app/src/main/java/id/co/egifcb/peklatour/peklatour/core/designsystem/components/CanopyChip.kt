package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyIndication
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyPressableScale
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

/**
 * Pill-shaped filter chip (`9999dp` radius) for tour categories and quick filters.
 */
@Composable
fun CanopyFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val colors = CanopyTheme.colors
    val reducedMotion = rememberIsReducedMotion()

    val containerColor by animateColorAsState(
        targetValue = if (selected) colors.primary else colors.surfaceContainerLowest,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyChipBg",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) colors.onPrimary else colors.onSurfaceVariant,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyChipFg",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) colors.primary else colors.outlineVariant,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyChipBorder",
    )

    val indication = remember(contentColor) { CanopyIndication(color = contentColor) }

    Row(
        modifier = modifier
            .canopyPressableScale(interactionSource = interactionSource, enabled = enabled, pressedScale = 0.96f)
            .defaultMinSize(minHeight = 36.dp)
            .clip(CanopyTheme.shapes.full)
            .border(BorderStroke(CanopyTheme.elevation.borderWidth, borderColor), CanopyTheme.shapes.full)
            .background(containerColor, CanopyTheme.shapes.full)
            .semantics { this.selected = selected }
            .clickable(
                interactionSource = interactionSource,
                indication = indication,
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(horizontal = CanopyTheme.spacing.gutterLg, vertical = CanopyTheme.spacing.gutterSm),
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            CanopyIcon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(16.dp),
            )
        }
        CanopyText(
            text = label,
            style = CanopyTheme.typography.labelMd,
            color = contentColor,
            maxLines = 1,
        )
    }
}

@Composable
private fun CanopyChipPreviewContent() {
    Row(
        modifier = Modifier
            .background(CanopyTheme.colors.background)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        CanopyFilterChip(label = "Pulau", selected = true, onClick = {})
        CanopyFilterChip(label = "Gunung", selected = false, onClick = {})
        CanopyFilterChip(label = "Budaya", selected = false, onClick = {})
    }
}

@Preview(name = "CanopyFilterChip (Light)")
@Composable
private fun CanopyChipLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyChipPreviewContent() }
}

@Preview(name = "CanopyFilterChip (Dark)")
@Composable
private fun CanopyChipDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyChipPreviewContent() }
}
