package id.co.egifcb.peklatour.peklatour.ui.listtour.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBadge
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBadgeVariant
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyTopBar
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Location
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.canopyScrimGradient
import id.co.egifcb.peklatour.peklatour.core.ui.DestinationImage
import id.co.egifcb.peklatour.peklatour.core.ui.EmptyState
import id.co.egifcb.peklatour.peklatour.core.ui.ErrorState
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Destination
import id.co.egifcb.peklatour.peklatour.ui.listtour.list.model.TourListUiState
import id.co.egifcb.peklatour.peklatour.ui.listtour.list.section.ListTourLoadingSection

@Composable
fun ListTourScreen(
    uiState: TourListUiState,
    categoryLabel: String,
    onNavigateBack: () -> Unit,
    onRetry: () -> Unit,
    onItemClick: (Destination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val totalCount = (uiState as? TourListUiState.Success)?.total

    Scaffold(
        modifier = modifier,
        backgroundColor = CanopyTheme.colors.background,
        contentColor = CanopyTheme.colors.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            CanopyTopBar(
                title = stringResource(id = R.string.list_title, categoryLabel),
                subtitle = stringResource(id = R.string.list_subtitle),
                onNavigateBack = onNavigateBack,
                backContentDescription = stringResource(id = R.string.list_back_description),
                actions = {
                    if (totalCount != null && totalCount > 0) {
                        CanopyBadge(
                            text = stringResource(id = R.string.list_count_badge, totalCount, categoryLabel),
                            variant = CanopyBadgeVariant.Success,
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        ListTourContent(
            uiState = uiState,
            categoryLabel = categoryLabel,
            onRetry = onRetry,
            onItemClick = onItemClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun ListTourContent(
    uiState: TourListUiState,
    categoryLabel: String,
    onRetry: () -> Unit,
    onItemClick: (Destination) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        is TourListUiState.Loading -> ListTourLoadingSection(modifier = modifier)

        is TourListUiState.Success -> ListTourGrid(
            destinations = uiState.items,
            onItemClick = onItemClick,
            modifier = modifier,
        )

        is TourListUiState.Empty -> EmptyState(
            title = stringResource(id = R.string.list_empty_title),
            description = stringResource(id = R.string.list_empty_description, categoryLabel),
            modifier = modifier,
        )

        is TourListUiState.Error -> ErrorState(
            title = stringResource(id = R.string.list_error_title),
            message = stringResource(id = R.string.list_error_message),
            retryText = stringResource(id = R.string.retry),
            onRetry = onRetry,
            modifier = modifier,
        )
    }
}

@Composable
private fun ListTourGrid(
    destinations: List<Destination>,
    onItemClick: (Destination) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = CanopyTheme.spacing.pageMargin,
            vertical = CanopyTheme.spacing.gutterLg,
        ),
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        items(
            items = destinations,
            key = { it.id },
        ) { destination ->
            DestinationGridCard(
                destination = destination,
                onClick = { onItemClick(destination) },
            )
        }
    }
}

@Composable
private fun DestinationGridCard(
    destination: Destination,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val locationText = destination.regencyCity.ifBlank { destination.shortLocation }

    CanopyCard(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = CanopyTheme.shapes.lg,
        containerColor = CanopyTheme.colors.surfaceContainerLowest,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
        ),
        elevation = CanopyTheme.elevation.none,
        contentPadding = PaddingValues(0.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.94f),
        ) {
            DestinationImage(
                imageUrl = destination.imageUrl,
                contentDescription = destination.name,
                modifier = Modifier
                    .fillMaxSize()
                    .canopyScrimGradient(startYFraction = 0.45f),
            )

            CanopyText(
                text = destination.name,
                style = CanopyTheme.typography.titleMd,
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(
                        horizontal = CanopyTheme.spacing.gutterMd,
                        vertical = CanopyTheme.spacing.gutterSm,
                    ),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(CanopyTheme.spacing.gutterMd),
            verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
        ) {
            if (locationText.isNotBlank()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CanopyIcon(
                        imageVector = CanopyIcons.Location,
                        contentDescription = null,
                        tint = CanopyTheme.colors.secondary,
                        modifier = Modifier.size(14.dp),
                    )
                    CanopyText(
                        text = locationText,
                        style = CanopyTheme.typography.bodyMd,
                        color = CanopyTheme.colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            if (destination.shortEstimate.isNotBlank()) {
                CanopyText(
                    text = destination.shortEstimate,
                    style = CanopyTheme.typography.labelMd,
                    color = CanopyTheme.colors.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

private fun sampleDestination(
    id: String,
    name: String,
    regencyCity: String,
) = Destination(
    id = id,
    categoryId = "pulau",
    categoryLabel = "Pulau",
    templateType = "wisata_alam",
    name = name,
    shortLocation = "$regencyCity, Sumbar",
    regencyCity = regencyCity,
    imageUrl = null,
    shortEstimate = "Estimasi 1 Hari",
    leftInfoLabel = "Jam Buka",
    leftInfoValue = "07.00 – 17.00",
    rightInfoLabel = "Waktu Terbaik",
    rightInfoValue = "Mei – Sep",
    descriptionTitle = "Informasi Tempat",
    description = "Destinasi wisata bahari di Sumatera Barat.",
    highlightTitle = "Estimasi Kunjungan",
    highlightValue = "1 Hari Penuh",
    locationTitle = "Rute Perjalanan",
    locationContent = "Dapat diakses dari Kota Padang.",
    point1Title = "Fasilitas Tersedia",
    point1Items = emptyList(),
    point2Title = "Tips Berkunjung",
    point2Items = emptyList(),
    isPopular = false,
)

@Preview(name = "ListTourScreen", widthDp = 390, heightDp = 844)
@Composable
private fun ListTourScreenPreview() {
    CanopyTheme {
        ListTourScreen(
            uiState = TourListUiState.Success(
                total = 4,
                items = listOf(
                    sampleDestination("kawasan-mandeh", "Kawasan Mandeh", "Pesisir Selatan"),
                    sampleDestination("pulau-pasumpahan", "Pulau Pasumpahan", "Kota Padang"),
                    sampleDestination("pulau-pagang", "Pulau Pagang", "Pesisir Selatan"),
                    sampleDestination("pulau-sirandah", "Pulau Sirandah", "Kota Padang"),
                ),
            ),
            categoryLabel = "Pulau",
            onNavigateBack = {},
            onRetry = {},
            onItemClick = {},
        )
    }
}
