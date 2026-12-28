package id.co.egifcb.peklatour.peklatour.ui.home.section

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
 * Shimmer skeleton mirroring the layout of HomeScreen:
 * hero banner carousel, 3-column category grid, and horizontal popular destination cards.
 */
@Composable
fun HomeLoadingSection(
    modifier: Modifier = Modifier,
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState(), enabled = false)
            .padding(vertical = CanopyTheme.spacing.gutterLg),
    ) {
        ShimmerBox(
            brush = brush,
            shape = CanopyTheme.shapes.xl,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = CanopyTheme.spacing.pageMargin)
                .aspectRatio(1.62f),
        )

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.section))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = CanopyTheme.spacing.pageMargin),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .width(196.dp)
                    .height(22.dp),
            )
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .width(72.dp)
                    .height(16.dp),
            )
        }

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = CanopyTheme.spacing.pageMargin),
            verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        ) {
            repeat(2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
                ) {
                    repeat(3) {
                        ShimmerBox(
                            brush = brush,
                            shape = CanopyTheme.shapes.lg,
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f),
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.section))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = CanopyTheme.spacing.pageMargin),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs)) {
                ShimmerBox(
                    brush = brush,
                    shape = CanopyTheme.shapes.sm,
                    modifier = Modifier
                        .width(164.dp)
                        .height(22.dp),
                )
                ShimmerBox(
                    brush = brush,
                    shape = CanopyTheme.shapes.sm,
                    modifier = Modifier
                        .width(140.dp)
                        .height(22.dp),
                )
            }
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .width(84.dp)
                    .height(18.dp),
            )
        }

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = CanopyTheme.spacing.pageMargin),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        ) {
            repeat(2) {
                PopularDestinationShimmerCard(brush = brush)
            }
        }
    }
}

@Composable
private fun PopularDestinationShimmerCard(
    brush: Brush,
    modifier: Modifier = Modifier,
) {
    CanopyCard(
        modifier = modifier.width(280.dp),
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
                .height(168.dp),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = CanopyTheme.spacing.gutterLg,
                    vertical = CanopyTheme.spacing.gutterMd,
                ),
            verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
        ) {
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .fillMaxWidth(0.82f)
                    .height(18.dp),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ShimmerBox(
                        brush = brush,
                        shape = CanopyTheme.shapes.full,
                        modifier = Modifier.size(16.dp),
                    )
                    ShimmerBox(
                        brush = brush,
                        shape = CanopyTheme.shapes.sm,
                        modifier = Modifier
                            .width(96.dp)
                            .height(14.dp),
                    )
                }
                ShimmerBox(
                    brush = brush,
                    shape = CanopyTheme.shapes.sm,
                    modifier = Modifier
                        .width(64.dp)
                        .height(14.dp),
                )
            }
        }
    }
}

@Preview(name = "HomeLoadingSection", widthDp = 390, heightDp = 844)
@Composable
private fun HomeLoadingSectionPreview() {
    CanopyTheme {
        HomeLoadingSection(modifier = Modifier.background(CanopyTheme.colors.background))
    }
}
