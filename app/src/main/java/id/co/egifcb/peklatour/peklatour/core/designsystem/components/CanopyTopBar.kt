package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ArrowBack
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Custom top app bar built purely on Compose Foundation.
 * Uses calm tonal `background` surface with a hairline divider and circular bordered back button.
 */
@Composable
fun CanopyTopBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onNavigateBack: (() -> Unit)? = null,
    backContentDescription: String = "Kembali",
    containerColor: Color = CanopyTheme.colors.background,
    contentColor: Color = CanopyTheme.colors.onSurface,
    showDivider: Boolean = true,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(containerColor),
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
            if (onNavigateBack != null) {
                CanopyIconButton(
                    icon = CanopyIcons.ArrowBack,
                    contentDescription = backContentDescription,
                    onClick = onNavigateBack,
                    containerColor = CanopyTheme.colors.surfaceContainerLowest,
                    contentColor = contentColor,
                    border = BorderStroke(
                        width = CanopyTheme.elevation.borderWidth,
                        color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
                    ),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                CanopyText(
                    text = title,
                    style = CanopyTheme.typography.titleLg,
                    color = contentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (!subtitle.isNullOrBlank()) {
                    CanopyText(
                        text = subtitle,
                        style = CanopyTheme.typography.bodyMd,
                        color = CanopyTheme.colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
                verticalAlignment = Alignment.CenterVertically,
                content = actions,
            )
        }
        if (showDivider) {
            CanopyHorizontalDivider()
        }
    }
}

@Preview(name = "CanopyTopBar", widthDp = 390)
@Composable
private fun CanopyTopBarLightPreview() {
    CanopyTheme {
        CanopyTopBar(
            title = "Wisata Pulau",
            subtitle = "Sumatera Barat",
            onNavigateBack = {},
            actions = {
                CanopyBadge(
                    text = "4 Pulau",
                    variant = CanopyBadgeVariant.Success,
                )
            },
        )
    }
}
