package id.co.egifcb.peklatour.peklatour.ui.listtour.details.section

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.ui.ShimmerBox
import id.co.egifcb.peklatour.peklatour.core.ui.rememberShimmerBrush

/**
 * Shimmer skeleton mirroring the structure of DetailsScreen.
 */
@Composable
fun DetailLoadingSection(
    modifier: Modifier = Modifier,
) {
    val brush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState(), enabled = false)
            .padding(
                horizontal = CanopyTheme.spacing.pageMargin,
                vertical = CanopyTheme.spacing.gutterLg,
            ),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterLg),
    ) {
        ShimmerBox(
            brush = brush,
            shape = CanopyTheme.shapes.xl,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.95f),
        )

        Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs)) {
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .fillMaxWidth(0.72f)
                    .height(26.dp),
            )
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .fillMaxWidth(0.45f)
                    .height(16.dp),
            )
        }

        CanopyCard(
            modifier = Modifier.fillMaxWidth(),
            shape = CanopyTheme.shapes.lg,
            containerColor = CanopyTheme.colors.surfaceContainerLowest,
            border = BorderStroke(
                width = CanopyTheme.elevation.borderWidth,
                color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
            ),
            elevation = CanopyTheme.elevation.none,
            contentPadding = PaddingValues(CanopyTheme.spacing.gutterLg),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterLg),
            ) {
                repeat(2) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                    ) {
                        ShimmerBox(
                            brush = brush,
                            shape = CanopyTheme.shapes.sm,
                            modifier = Modifier
                                .fillMaxWidth(0.55f)
                                .height(14.dp),
                        )
                        ShimmerBox(
                            brush = brush,
                            shape = CanopyTheme.shapes.sm,
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .height(20.dp),
                        )
                    }
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm)) {
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .fillMaxWidth(0.4f)
                    .height(20.dp),
            )
            repeat(3) { index ->
                ShimmerBox(
                    brush = brush,
                    shape = CanopyTheme.shapes.sm,
                    modifier = Modifier
                        .fillMaxWidth(if (index == 2) 0.65f else 1f)
                        .height(14.dp),
                )
            }
        }

        ShimmerBox(
            brush = brush,
            shape = CanopyTheme.shapes.lg,
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp),
        )

        CanopyCard(
            modifier = Modifier.fillMaxWidth(),
            shape = CanopyTheme.shapes.lg,
            containerColor = CanopyTheme.colors.surfaceContainerLowest,
            border = BorderStroke(
                width = CanopyTheme.elevation.borderWidth,
                color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
            ),
            elevation = CanopyTheme.elevation.none,
            contentPadding = PaddingValues(CanopyTheme.spacing.gutterLg),
        ) {
            ShimmerBox(
                brush = brush,
                shape = CanopyTheme.shapes.sm,
                modifier = Modifier
                    .fillMaxWidth(0.48f)
                    .height(18.dp),
            )
            Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))
            Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm)) {
                repeat(3) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ShimmerBox(
                            brush = brush,
                            shape = CanopyTheme.shapes.full,
                            modifier = Modifier.size(18.dp),
                        )
                        ShimmerBox(
                            brush = brush,
                            shape = CanopyTheme.shapes.sm,
                            modifier = Modifier
                                .fillMaxWidth(0.85f)
                                .height(14.dp),
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "DetailLoadingSection", widthDp = 390, heightDp = 844)
@Composable
private fun DetailLoadingSectionPreview() {
    CanopyTheme {
        DetailLoadingSection(modifier = Modifier.background(CanopyTheme.colors.background))
    }
}
