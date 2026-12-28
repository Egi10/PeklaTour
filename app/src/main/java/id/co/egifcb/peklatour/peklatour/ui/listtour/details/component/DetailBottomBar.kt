package id.co.egifcb.peklatour.peklatour.ui.listtour.details.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyHorizontalDivider
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyIconButton
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.BookmarkAdd
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.BookmarkRemove
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Share
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyIndication
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.ProvideCanopyContentColor
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyPressableScale
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion

@Composable
fun DetailBottomBar(
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onShareClick: () -> Unit,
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
                .padding(
                    horizontal = CanopyTheme.spacing.pageMargin,
                    vertical = CanopyTheme.spacing.gutterMd,
                ),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            FavoriteActionButton(
                isFavorite = isFavorite,
                onClick = onFavoriteClick,
                modifier = Modifier.weight(1f),
            )

            CanopyIconButton(
                icon = CanopyIcons.Share,
                contentDescription = stringResource(id = R.string.detail_share),
                onClick = onShareClick,
                shape = CanopyTheme.shapes.md,
                containerColor = CanopyTheme.colors.surfaceContainerLowest,
                contentColor = CanopyTheme.colors.onSurface,
                border = BorderStroke(
                    width = CanopyTheme.elevation.borderWidth,
                    color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.8f),
                ),
            )
        }
    }
}

@Composable
private fun FavoriteActionButton(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = CanopyTheme.colors
    val reducedMotion = rememberIsReducedMotion()
    val interactionSource = remember { MutableInteractionSource() }
    val shape = CanopyTheme.shapes.md

    val containerColor by animateColorAsState(
        targetValue = if (isFavorite) colors.errorContainer else colors.primary,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "detailFavoriteContainer",
    )
    val contentColor by animateColorAsState(
        targetValue = if (isFavorite) colors.onErrorContainer else colors.onPrimary,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "detailFavoriteContent",
    )
    val borderColor by animateColorAsState(
        targetValue = if (isFavorite) colors.error.copy(alpha = 0.25f) else Color.Transparent,
        animationSpec = CanopyMotion.stateChangeSpec(reducedMotion),
        label = "detailFavoriteBorder",
    )
    val indication = remember(contentColor) { CanopyIndication(color = contentColor) }
    val label = stringResource(
        id = if (isFavorite) R.string.detail_remove_favorite else R.string.detail_save_favorite,
    )
    val icon = if (isFavorite) CanopyIcons.BookmarkRemove else CanopyIcons.BookmarkAdd

    Box(
        modifier = modifier
            .canopyPressableScale(interactionSource = interactionSource, enabled = true)
            .defaultMinSize(minHeight = 48.dp)
            .clip(shape)
            .border(
                width = CanopyTheme.elevation.borderWidth,
                color = borderColor,
                shape = shape,
            )
            .background(containerColor, shape)
            .clickable(
                interactionSource = interactionSource,
                indication = indication,
                role = Role.Button,
                onClick = onClick,
            )
            .padding(
                horizontal = CanopyTheme.spacing.gutterLg,
                vertical = CanopyTheme.spacing.gutterMd,
            ),
        contentAlignment = Alignment.Center,
    ) {
        ProvideCanopyContentColor(color = contentColor) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CanopyIcon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                CanopyText(
                    text = label,
                    style = CanopyTheme.typography.labelLg,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Preview(name = "DetailBottomBar", widthDp = 390)
@Composable
private fun DetailBottomBarPreview() {
    CanopyTheme {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            DetailBottomBar(
                isFavorite = false,
                onFavoriteClick = {},
                onShareClick = {},
            )
            DetailBottomBar(
                isFavorite = true,
                onFavoriteClick = {},
                onShareClick = {},
            )
        }
    }
}
