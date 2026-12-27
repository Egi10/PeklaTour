package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ArrowBack
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Search
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Custom top app bar built purely on Compose Foundation.
 * Uses calm tonal `surface` background with a hairline divider to let destination photography breathe.
 */
@Composable
fun CanopyTopBar(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onNavigateBack: (() -> Unit)? = null,
    containerColor: Color = CanopyTheme.colors.surface,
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
                .defaultMinSize(minHeight = 60.dp)
                .padding(
                    start = if (onNavigateBack != null) 8.dp else CanopyTheme.spacing.pageMargin,
                    end = CanopyTheme.spacing.gutterSm,
                    top = CanopyTheme.spacing.gutterXs,
                    bottom = CanopyTheme.spacing.gutterXs,
                ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onNavigateBack != null) {
                CanopyIconButton(
                    icon = CanopyIcons.ArrowBack,
                    contentDescription = "Kembali",
                    onClick = onNavigateBack,
                    contentColor = contentColor,
                )
                Spacer(modifier = Modifier.width(CanopyTheme.spacing.gutterXs))
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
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
                verticalAlignment = Alignment.CenterVertically,
                content = actions,
            )
        }
        if (showDivider) {
            CanopyHorizontalDivider()
        }
    }
}

@Preview(name = "CanopyTopBar (Light)")
@Composable
private fun CanopyTopBarLightPreview() {
    CanopyTheme(darkTheme = false) {
        CanopyTopBar(
            title = "Detail Tour",
            subtitle = "Pulau Sirandah",
            onNavigateBack = {},
            actions = {
                CanopyIconButton(icon = CanopyIcons.Search, contentDescription = "Cari", onClick = {})
            },
        )
    }
}

@Preview(name = "CanopyTopBar (Dark)")
@Composable
private fun CanopyTopBarDarkPreview() {
    CanopyTheme(darkTheme = true) {
        CanopyTopBar(
            title = "Detail Tour",
            subtitle = "Pulau Sirandah",
            onNavigateBack = {},
            actions = {
                CanopyIconButton(icon = CanopyIcons.Search, contentDescription = "Cari", onClick = {})
            },
        )
    }
}
