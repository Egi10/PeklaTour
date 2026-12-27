package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Calendar
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Group
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Info
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyIndication
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

@Immutable
data class CanopyTabItem(
    val label: String,
    val icon: ImageVector? = null,
)

/**
 * Horizontal tab bar matching "Tropical Canopy" (`tabs-horizontal` / `tabs-with-icon`).
 */
@Composable
fun CanopyTabRow(
    items: List<CanopyTabItem>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth()) {
            items.forEachIndexed { index, item ->
                CanopyTab(
                    item = item,
                    selected = index == selectedIndex,
                    onClick = { onTabSelected(index) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
        CanopyHorizontalDivider()
    }
}

@Composable
private fun CanopyTab(
    item: CanopyTabItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = CanopyTheme.colors
    val reducedMotion = rememberIsReducedMotion()
    val interactionSource = remember { MutableInteractionSource() }

    val contentColor by animateColorAsState(
        targetValue = if (selected) colors.primary else colors.onSurfaceVariant,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyTabFg",
    )
    val indicatorColor by animateColorAsState(
        targetValue = if (selected) colors.primary else Color.Transparent,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyTabIndicator",
    )
    val indication = remember(colors.primary) { CanopyIndication(color = colors.primary) }

    Column(
        modifier = modifier
            .defaultMinSize(minHeight = 48.dp)
            .semantics { this.selected = selected }
            .clickable(
                interactionSource = interactionSource,
                indication = indication,
                role = Role.Tab,
                onClick = onClick,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = CanopyTheme.spacing.gutterMd, vertical = CanopyTheme.spacing.gutterMd),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (item.icon != null) {
                CanopyIcon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(18.dp),
                )
            }
            CanopyText(
                text = item.label,
                style = CanopyTheme.typography.labelLg,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(0.65f)
                .height(3.dp)
                .clip(CanopyTheme.shapes.full)
                .background(indicatorColor),
        )
    }
}

@Composable
private fun CanopyTabsPreviewContent() {
    Box(modifier = Modifier.background(CanopyTheme.colors.surface)) {
        CanopyTabRow(
            items = listOf(
                CanopyTabItem("Ringkasan", CanopyIcons.Info),
                CanopyTabItem("Jadwal", CanopyIcons.Calendar),
                CanopyTabItem("Peserta", CanopyIcons.Group),
            ),
            selectedIndex = 0,
            onTabSelected = {},
        )
    }
}

@Preview(name = "CanopyTabRow (Light)")
@Composable
private fun CanopyTabsLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyTabsPreviewContent() }
}

@Preview(name = "CanopyTabRow (Dark)")
@Composable
private fun CanopyTabsDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyTabsPreviewContent() }
}
