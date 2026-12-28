package id.co.egifcb.peklatour.peklatour.ui.listtour.details.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyButton
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyButtonVariant
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyHorizontalDivider
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyIconButton
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Bookmark
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Share
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

@Composable
fun DetailBottomBar(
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
            CanopyButton(
                text = stringResource(id = R.string.detail_save_favorite),
                onClick = onFavoriteClick,
                variant = CanopyButtonVariant.Primary,
                leadingIcon = CanopyIcons.Bookmark,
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

@Preview(name = "DetailBottomBar", widthDp = 390)
@Composable
private fun DetailBottomBarPreview() {
    CanopyTheme {
        DetailBottomBar(
            onFavoriteClick = {},
            onShareClick = {},
        )
    }
}
