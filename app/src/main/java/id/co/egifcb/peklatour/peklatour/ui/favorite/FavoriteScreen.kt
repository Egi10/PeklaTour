package id.co.egifcb.peklatour.peklatour.ui.favorite

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyIconButton
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Bookmark
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.ui.BrandTopBar
import id.co.egifcb.peklatour.peklatour.core.ui.DestinationImage
import id.co.egifcb.peklatour.peklatour.core.ui.EmptyState
import id.co.egifcb.peklatour.peklatour.core.ui.ShimmerBox
import id.co.egifcb.peklatour.peklatour.core.ui.rememberShimmerBrush
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.FavoriteDestination
import id.co.egifcb.peklatour.peklatour.ui.favorite.model.FavoriteUiState

@Composable
fun FavoriteScreen(
    uiState: FavoriteUiState,
    onItemClick: (String) -> Unit,
    onRemoveClick: (String) -> Unit,
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        backgroundColor = CanopyTheme.colors.background,
        contentColor = CanopyTheme.colors.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            BrandTopBar(
                title = stringResource(id = R.string.favorite_title),
                subtitle = stringResource(id = R.string.favorite_subtitle),
            )
        },
    ) { innerPadding ->
        FavoriteContent(
            uiState = uiState,
            onItemClick = onItemClick,
            onRemoveClick = onRemoveClick,
            onExploreClick = onExploreClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun FavoriteContent(
    uiState: FavoriteUiState,
    onItemClick: (String) -> Unit,
    onRemoveClick: (String) -> Unit,
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        is FavoriteUiState.Loading -> FavoriteLoadingSection(modifier = modifier)

        is FavoriteUiState.Empty -> EmptyState(
            title = stringResource(id = R.string.favorite_empty_title),
            description = stringResource(id = R.string.favorite_empty_description),
            icon = CanopyIcons.Bookmark,
            actionText = stringResource(id = R.string.favorite_empty_action),
            onActionClick = onExploreClick,
            modifier = modifier,
        )

        is FavoriteUiState.Success -> FavoriteList(
            items = uiState.items,
            onItemClick = onItemClick,
            onRemoveClick = onRemoveClick,
            modifier = modifier,
        )
    }
}

@Composable
private fun FavoriteList(
    items: List<FavoriteDestination>,
    onItemClick: (String) -> Unit,
    onRemoveClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = CanopyTheme.spacing.pageMargin,
            vertical = CanopyTheme.spacing.gutterLg,
        ),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        item(key = "favorite_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = CanopyTheme.spacing.gutterXs),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CanopyText(
                    text = stringResource(id = R.string.favorite_section_title),
                    style = CanopyTheme.typography.titleLg,
                    color = CanopyTheme.colors.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                CanopyText(
                    text = stringResource(id = R.string.favorite_count, items.size),
                    style = CanopyTheme.typography.labelMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                )
            }
        }

        items(
            items = items,
            key = { it.id },
        ) { destination ->
            FavoriteCard(
                destination = destination,
                onClick = { onItemClick(destination.id) },
                onRemoveClick = { onRemoveClick(destination.id) },
                modifier = Modifier.animateItem(),
            )
        }
    }
}

@Composable
private fun FavoriteCard(
    destination: FavoriteDestination,
    onClick: () -> Unit,
    onRemoveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val metaText = if (destination.shortEstimate.isNotBlank()) {
        stringResource(
            id = R.string.favorite_meta_separator,
            destination.categoryLabel,
            destination.shortEstimate,
        )
    } else {
        destination.categoryLabel
    }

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
        contentPadding = PaddingValues(CanopyTheme.spacing.gutterMd),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            DestinationImage(
                imageUrl = destination.imageUrl,
                contentDescription = destination.name,
                modifier = Modifier
                    .size(84.dp)
                    .clip(CanopyTheme.shapes.md),
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                CanopyText(
                    text = destination.name,
                    style = CanopyTheme.typography.titleMd,
                    color = CanopyTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (metaText.isNotBlank()) {
                    CanopyText(
                        text = metaText,
                        style = CanopyTheme.typography.bodyMd,
                        color = CanopyTheme.colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (destination.shortLocation.isNotBlank()) {
                    CanopyText(
                        text = destination.shortLocation,
                        style = CanopyTheme.typography.labelMd,
                        color = CanopyTheme.colors.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            CanopyIconButton(
                icon = CanopyIcons.Bookmark,
                contentDescription = stringResource(id = R.string.favorite_remove_description),
                onClick = onRemoveClick,
                contentColor = CanopyTheme.colors.primary,
            )
        }
    }
}

@Composable
private fun FavoriteLoadingSection(
    modifier: Modifier = Modifier,
) {
    val shimmerBrush = rememberShimmerBrush()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = CanopyTheme.spacing.pageMargin,
                vertical = CanopyTheme.spacing.gutterLg,
            ),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = CanopyTheme.spacing.gutterXs),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ShimmerBox(
                brush = shimmerBrush,
                modifier = Modifier.size(width = 160.dp, height = 22.dp),
                shape = CanopyTheme.shapes.sm,
            )
            ShimmerBox(
                brush = shimmerBrush,
                modifier = Modifier.size(width = 64.dp, height = 16.dp),
                shape = CanopyTheme.shapes.sm,
            )
        }

        repeat(4) {
            CanopyCard(
                modifier = Modifier.fillMaxWidth(),
                shape = CanopyTheme.shapes.lg,
                containerColor = CanopyTheme.colors.surfaceContainerLowest,
                border = BorderStroke(
                    width = CanopyTheme.elevation.borderWidth,
                    color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
                ),
                elevation = CanopyTheme.elevation.none,
                contentPadding = PaddingValues(CanopyTheme.spacing.gutterMd),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ShimmerBox(
                        brush = shimmerBrush,
                        modifier = Modifier.size(84.dp),
                        shape = CanopyTheme.shapes.md,
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ShimmerBox(
                            brush = shimmerBrush,
                            modifier = Modifier
                                .fillMaxWidth(0.75f)
                                .height(18.dp),
                            shape = CanopyTheme.shapes.sm,
                        )
                        ShimmerBox(
                            brush = shimmerBrush,
                            modifier = Modifier
                                .fillMaxWidth(0.9f)
                                .height(14.dp),
                            shape = CanopyTheme.shapes.sm,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        ShimmerBox(
                            brush = shimmerBrush,
                            modifier = Modifier
                                .fillMaxWidth(0.6f)
                                .height(12.dp),
                            shape = CanopyTheme.shapes.sm,
                        )
                    }
                }
            }
        }
    }
}

private val previewFavorites = listOf(
    FavoriteDestination(
        id = "lembah-harau",
        name = "Lembah Harau",
        categoryLabel = "Air Terjun",
        shortEstimate = "Estimasi 1 Hari",
        shortLocation = "Lima Puluh Kota, Sumbar",
        imageUrl = null,
        savedAt = 3L,
    ),
    FavoriteDestination(
        id = "kawasan-mandeh",
        name = "Kawasan Mandeh",
        categoryLabel = "Pulau",
        shortEstimate = "Estimasi 1 Hari",
        shortLocation = "Pesisir Selatan, Sumbar",
        imageUrl = null,
        savedAt = 2L,
    ),
    FavoriteDestination(
        id = "istano-basa-pagaruyung",
        name = "Istano Basa Pagaruyung",
        categoryLabel = "Budaya",
        shortEstimate = "Estimasi 4 Jam",
        shortLocation = "Tanah Datar, Sumbar",
        imageUrl = null,
        savedAt = 1L,
    ),
)

@Preview(name = "Favorite Screen", widthDp = 390, heightDp = 844)
@Composable
private fun FavoriteScreenPreview() {
    CanopyTheme {
        FavoriteScreen(
            uiState = FavoriteUiState.Success(items = previewFavorites),
            onItemClick = {},
            onRemoveClick = {},
            onExploreClick = {},
        )
    }
}

@Preview(name = "Favorite Empty", widthDp = 390, heightDp = 844)
@Composable
private fun FavoriteScreenEmptyPreview() {
    CanopyTheme {
        FavoriteScreen(
            uiState = FavoriteUiState.Empty,
            onItemClick = {},
            onRemoveClick = {},
            onExploreClick = {},
        )
    }
}
