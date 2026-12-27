package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Home
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.HomeFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Order
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.OrderFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Profile
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ProfileFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyIndication
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

@Immutable
data class CanopyBottomNavItem(
    val id: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon,
    val badgeCount: Int = 0,
)

/**
 * Custom bottom navigation bar built purely on Compose Foundation.
 * Uses emerald active pill indicator over `surfaceContainerLowest` canvas.
 */
@Composable
fun CanopyBottomBar(
    items: List<CanopyBottomNavItem>,
    selectedId: String,
    onItemSelected: (CanopyBottomNavItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(CanopyTheme.colors.surfaceContainerLowest),
    ) {
        CanopyHorizontalDivider()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .defaultMinSize(minHeight = 68.dp)
                .padding(horizontal = CanopyTheme.spacing.gutterSm, vertical = CanopyTheme.spacing.gutterSm),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEach { item ->
                CanopyBottomBarDestination(
                    item = item,
                    selected = item.id == selectedId,
                    onClick = { onItemSelected(item) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun CanopyBottomBarDestination(
    item: CanopyBottomNavItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = CanopyTheme.colors
    val reducedMotion = rememberIsReducedMotion()
    val interactionSource = remember { MutableInteractionSource() }

    val pillColor by animateColorAsState(
        targetValue = if (selected) colors.successSoft else Color.Transparent,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyNavPill",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) colors.primary else colors.onSurfaceVariant,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "canopyNavContent",
    )
    val indication = remember(colors.primary) { CanopyIndication(color = colors.primary) }

    Column(
        modifier = modifier
            .clip(CanopyTheme.shapes.md)
            .semantics { this.selected = selected }
            .clickable(
                interactionSource = interactionSource,
                indication = indication,
                role = Role.Tab,
                onClick = onClick,
            )
            .padding(vertical = CanopyTheme.spacing.gutterXs),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            modifier = Modifier
                .width(56.dp)
                .height(30.dp)
                .clip(CanopyTheme.shapes.full)
                .background(pillColor),
            contentAlignment = Alignment.Center,
        ) {
            CanopyIcon(
                imageVector = if (selected) item.selectedIcon else item.icon,
                contentDescription = item.label,
                tint = contentColor,
                modifier = Modifier.size(22.dp),
            )
            if (item.badgeCount > 0) {
                CanopyDotBadge(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 4.dp, end = 12.dp),
                )
            }
        }
        CanopyText(
            text = item.label,
            style = CanopyTheme.typography.labelMd,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun CanopyBottomBarPreviewContent() {
    CanopyBottomBar(
        items = listOf(
            CanopyBottomNavItem("home", "Awal", CanopyIcons.Home, CanopyIcons.HomeFilled),
            CanopyBottomNavItem("order", "Pesanan", CanopyIcons.Order, CanopyIcons.OrderFilled, badgeCount = 2),
            CanopyBottomNavItem("profile", "Akun Saya", CanopyIcons.Profile, CanopyIcons.ProfileFilled),
        ),
        selectedId = "home",
        onItemSelected = {},
    )
}

@Preview(name = "CanopyBottomBar (Light)")
@Composable
private fun CanopyBottomBarLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyBottomBarPreviewContent() }
}

@Preview(name = "CanopyBottomBar (Dark)")
@Composable
private fun CanopyBottomBarDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyBottomBarPreviewContent() }
}
