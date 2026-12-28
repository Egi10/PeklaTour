package id.co.egifcb.peklatour.peklatour.ui.home.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

@Composable
fun HomeSectionHeader(
    title: String,
    trailingText: String,
    trailingColor: Color,
    modifier: Modifier = Modifier,
    onTrailingClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CanopyText(
            text = title,
            style = CanopyTheme.typography.titleLg,
            color = CanopyTheme.colors.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        CanopyText(
            text = trailingText,
            style = if (onTrailingClick != null) CanopyTheme.typography.labelLg else CanopyTheme.typography.bodyMd,
            color = trailingColor,
            maxLines = 1,
            modifier = if (onTrailingClick != null) {
                Modifier
                    .clip(CanopyTheme.shapes.sm)
                    .clickable(onClick = onTrailingClick)
                    .padding(horizontal = CanopyTheme.spacing.gutterXs, vertical = CanopyTheme.spacing.gutterXs)
            } else {
                Modifier
            },
        )
    }
}

@Preview(name = "HomeSectionHeader", widthDp = 390)
@Composable
private fun HomeSectionHeaderPreview() {
    CanopyTheme {
        HomeSectionHeader(
            title = "Kategori Wisata Sumbar",
            trailingText = "12 Kategori",
            trailingColor = CanopyTheme.colors.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = CanopyTheme.spacing.pageMargin),
        )
    }
}
