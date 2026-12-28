package id.co.egifcb.peklatour.peklatour.ui.home.section

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Duration
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomePopularDestination
import id.co.egifcb.peklatour.peklatour.core.ui.DestinationImage
import id.co.egifcb.peklatour.peklatour.ui.home.component.HomeSectionHeader

@Composable
fun HomePopularSection(
    destinations: List<HomePopularDestination>,
    onPopularClick: (HomePopularDestination) -> Unit,
    onSeeAllClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        HomeSectionHeader(
            title = stringResource(id = R.string.home_popular_title),
            trailingText = stringResource(id = R.string.home_see_all),
            trailingColor = CanopyTheme.colors.primary,
            onTrailingClick = onSeeAllClick,
            modifier = Modifier.padding(horizontal = CanopyTheme.spacing.pageMargin),
        )

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = CanopyTheme.spacing.pageMargin),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        ) {
            items(
                items = destinations,
                key = { it.id },
            ) { destination ->
                PopularDestinationCard(
                    destination = destination,
                    onClick = { onPopularClick(destination) },
                )
            }
        }
    }
}

@Composable
private fun PopularDestinationCard(
    destination: HomePopularDestination,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val displayTitle = if (destination.regencyCity.isNotBlank()) {
        "${destination.name}, ${destination.regencyCity}"
    } else {
        destination.name
    }

    CanopyCard(
        onClick = onClick,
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
        DestinationImage(
            imageUrl = destination.imageUrl,
            contentDescription = displayTitle,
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
            CanopyText(
                text = displayTitle,
                style = CanopyTheme.typography.titleMd,
                color = CanopyTheme.colors.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (destination.shortEstimate.isNotBlank()) {
                        CanopyIcon(
                            imageVector = CanopyIcons.Duration,
                            contentDescription = null,
                            tint = CanopyTheme.colors.secondary,
                            modifier = Modifier.size(16.dp),
                        )
                        CanopyText(
                            text = destination.shortEstimate,
                            style = CanopyTheme.typography.bodyMd,
                            color = CanopyTheme.colors.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                if (destination.categoryName.isNotBlank()) {
                    Spacer(modifier = Modifier.width(CanopyTheme.spacing.gutterSm))
                    CanopyText(
                        text = destination.categoryName,
                        style = CanopyTheme.typography.labelMd,
                        color = CanopyTheme.colors.primary,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Preview(name = "HomePopularSection", widthDp = 390)
@Composable
private fun HomePopularSectionPreview() {
    CanopyTheme {
        HomePopularSection(
            destinations = listOf(
                HomePopularDestination(
                    id = "lembah-harau",
                    categoryId = "air-terjun",
                    categoryName = "Air Terjun",
                    templateType = "wisata_alam",
                    name = "Lembah Harau",
                    regencyCity = "Lima Puluh Kota",
                    shortEstimate = "Estimasi 1 Hari",
                    imageUrl = null,
                ),
                HomePopularDestination(
                    id = "pulau-pasumpahan",
                    categoryId = "pulau",
                    categoryName = "Pulau",
                    templateType = "wisata_alam",
                    name = "Pulau Pasumpahan",
                    regencyCity = "Kota Padang",
                    shortEstimate = "Estimasi 1 Hari",
                    imageUrl = null,
                ),
            ),
            onPopularClick = {},
            onSeeAllClick = {},
        )
    }
}
