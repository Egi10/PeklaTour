package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CheckCircle
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Duration
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ErrorCircle
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

enum class CanopyBadgeVariant {
    Primary,
    Success,
    Amber,
    Neutral,
    Error,
}

/**
 * Pill status badge (e.g., "Disetujui", "Menunggu", "Pengajuan Ditolak", "3 Hari 2 Malam").
 */
@Composable
fun CanopyBadge(
    text: String,
    modifier: Modifier = Modifier,
    variant: CanopyBadgeVariant = CanopyBadgeVariant.Primary,
    leadingIcon: ImageVector? = null,
) {
    val colors = CanopyTheme.colors
    val bg = when (variant) {
        CanopyBadgeVariant.Primary -> colors.primary
        CanopyBadgeVariant.Success -> colors.successSoft
        CanopyBadgeVariant.Amber -> colors.warningSoft
        CanopyBadgeVariant.Neutral -> colors.surfaceContainerHighest
        CanopyBadgeVariant.Error -> colors.errorContainer
    }
    val fg = when (variant) {
        CanopyBadgeVariant.Primary -> colors.onPrimary
        CanopyBadgeVariant.Success -> colors.onSuccessSoft
        CanopyBadgeVariant.Amber -> colors.onWarningSoft
        CanopyBadgeVariant.Neutral -> colors.onSurfaceVariant
        CanopyBadgeVariant.Error -> colors.onErrorContainer
    }

    Row(
        modifier = modifier
            .clip(CanopyTheme.shapes.full)
            .background(bg)
            .padding(horizontal = CanopyTheme.spacing.gutterMd, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            CanopyIcon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(14.dp),
            )
        }
        CanopyText(
            text = text,
            style = CanopyTheme.typography.labelSm,
            color = fg,
            maxLines = 1,
        )
    }
}

/**
 * Compact numeric pill badge (e.g., order count or notification count).
 */
@Composable
fun CanopyNumericBadge(
    count: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = CanopyTheme.colors.secondary,
    contentColor: Color = CanopyTheme.colors.onSecondary,
) {
    if (count <= 0) return
    val display = if (count > 99) "99+" else count.toString()
    Box(
        modifier = modifier
            .defaultMinSize(minWidth = 20.dp, minHeight = 20.dp)
            .clip(CanopyTheme.shapes.full)
            .background(containerColor)
            .padding(horizontal = 6.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center,
    ) {
        CanopyText(
            text = display,
            style = CanopyTheme.typography.labelSm,
            color = contentColor,
            maxLines = 1,
        )
    }
}

/**
 * Minimal dot indicator badge.
 */
@Composable
fun CanopyDotBadge(
    modifier: Modifier = Modifier,
    color: Color = CanopyTheme.colors.accent,
) {
    Box(
        modifier = modifier
            .size(8.dp)
            .clip(CanopyTheme.shapes.full)
            .background(color),
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CanopyBadgePreviewContent() {
    FlowRow(
        modifier = Modifier
            .background(CanopyTheme.colors.background)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        CanopyBadge("Disetujui", variant = CanopyBadgeVariant.Success, leadingIcon = CanopyIcons.CheckCircle)
        CanopyBadge("3 Hari 2 Malam", variant = CanopyBadgeVariant.Amber, leadingIcon = CanopyIcons.Duration)
        CanopyBadge("Pengajuan Ditolak", variant = CanopyBadgeVariant.Error, leadingIcon = CanopyIcons.ErrorCircle)
        CanopyBadge("Info", variant = CanopyBadgeVariant.Neutral)
        CanopyNumericBadge(count = 5)
        CanopyDotBadge()
    }
}

@Preview(name = "CanopyBadge (Light)")
@Composable
private fun CanopyBadgeLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyBadgePreviewContent() }
}

@Preview(name = "CanopyBadge (Dark)")
@Composable
private fun CanopyBadgeDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyBadgePreviewContent() }
}
