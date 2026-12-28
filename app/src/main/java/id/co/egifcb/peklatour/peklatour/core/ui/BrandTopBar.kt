package id.co.egifcb.peklatour.peklatour.core.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyHorizontalDivider
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Reusable branded top bar with bordered app icon, uppercase title, subtitle, and bottom divider.
 */
@Composable
fun BrandTopBar(
    modifier: Modifier = Modifier,
    title: String = stringResource(id = R.string.app_name).uppercase(),
    subtitle: String = stringResource(id = R.string.splash_subtitle),
    @DrawableRes iconResId: Int = R.drawable.ic_icon,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(CanopyTheme.colors.background),
    ) {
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
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CanopyTheme.shapes.md)
                    .background(CanopyTheme.colors.surfaceContainerLowest)
                    .border(
                        border = BorderStroke(
                            width = CanopyTheme.elevation.borderWidth,
                            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
                        ),
                        shape = CanopyTheme.shapes.md,
                    )
                    .padding(4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = iconResId),
                    contentDescription = title,
                    modifier = Modifier.size(36.dp),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                CanopyText(
                    text = title,
                    style = CanopyTheme.typography.titleLg,
                    color = CanopyTheme.colors.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (subtitle.isNotBlank()) {
                    CanopyText(
                        text = subtitle,
                        style = CanopyTheme.typography.bodyMd,
                        color = CanopyTheme.colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        CanopyHorizontalDivider()
    }
}

@Preview(name = "BrandTopBar", widthDp = 390)
@Composable
private fun BrandTopBarPreview() {
    CanopyTheme {
        BrandTopBar()
    }
}
