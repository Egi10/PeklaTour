package id.co.egifcb.peklatour.peklatour.ui.listtour.list.section

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.ui.ShimmerBox
import id.co.egifcb.peklatour.peklatour.core.ui.rememberShimmerBrush

/**
 * Shimmer skeleton mirroring the 2-column destination card grid of ListTourScreen.
 */
@Composable
fun ListTourLoadingSection(
    modifier: Modifier = Modifier,
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = CanopyTheme.spacing.pageMargin,
                vertical = CanopyTheme.spacing.gutterLg,
            ),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        repeat(3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            ) {
                repeat(2) {
                    DestinationShimmerCard(
                        brush = brush,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun DestinationShimmerCard(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    CanopyCard(
        modifier = modifier,
        shape = CanopyTheme.shapes.lg,
        containerColor = CanopyTheme.colors.surfaceContainerLowest,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
        ),
        elevation = CanopyTheme.elevation.none,
        contentPadding = PaddingValues(0.dp),
    ) {
        ShimmerBox(
            brush = brush,
            shape = RectangleShape,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.94f),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(CanopyTheme.spacing.gutterMd),
            verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ShimmerBox(
                    brush = brush,
                    shape = CanopyTheme.shapes.full,
                    modifier = Modifier.size(14.dp),
                )
                ShimmerBox(
                    brush = brush,
                    shape = CanopyTheme.shapes.sm,
                    modifier = Modifier
                        .fillMaxWidth(0.75f)
                        .height(14.dp),
                )
            }
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(14.dp),
            )
        }
    }
}

@Preview(name = "ListTourLoadingSection", widthDp = 390, heightDp = 844)
@Composable
private fun ListTourLoadingSectionPreview() {
    CanopyTheme {
        ListTourLoadingSection(modifier = Modifier.background(CanopyTheme.colors.background))
    }
}
