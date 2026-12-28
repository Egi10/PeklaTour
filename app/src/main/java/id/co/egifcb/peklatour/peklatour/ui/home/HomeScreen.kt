package id.co.egifcb.peklatour.peklatour.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.ui.BrandTopBar
import id.co.egifcb.peklatour.peklatour.core.ui.EmptyState
import id.co.egifcb.peklatour.peklatour.core.ui.ErrorState
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeBanner
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeCategory
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomePopularDestination
import id.co.egifcb.peklatour.peklatour.ui.home.model.HomeUiState
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomeBannerSection
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomeCategorySection
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomeLoadingSection
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomePopularSection

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onRetry: () -> Unit,
    onCategoryClick: (HomeCategory) -> Unit,
    modifier: Modifier = Modifier,
    onBannerClick: (HomeBanner) -> Unit = {},
    onPopularClick: (HomePopularDestination) -> Unit = {},
    onSeeAllPopularClick: () -> Unit = {},
) {
    Scaffold(
        modifier = modifier,
        backgroundColor = CanopyTheme.colors.background,
        contentColor = CanopyTheme.colors.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = { BrandTopBar() },
    ) { innerPadding ->
        HomeContent(
            uiState = uiState,
            onRetry = onRetry,
            onCategoryClick = onCategoryClick,
            onBannerClick = onBannerClick,
            onPopularClick = onPopularClick,
            onSeeAllPopularClick = onSeeAllPopularClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onRetry: () -> Unit,
    onCategoryClick: (HomeCategory) -> Unit,
    onBannerClick: (HomeBanner) -> Unit,
    onPopularClick: (HomePopularDestination) -> Unit,
    onSeeAllPopularClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        is HomeUiState.Loading -> HomeLoadingSection(modifier = modifier)

        is HomeUiState.Empty -> EmptyState(
            title = stringResource(id = R.string.home_empty_title),
            description = stringResource(id = R.string.home_empty_description),
            actionText = stringResource(id = R.string.retry),
            onActionClick = onRetry,
            modifier = modifier,
        )

        is HomeUiState.Success -> HomeFeed(
            banners = uiState.banners,
            categories = uiState.categories,
            popularDestinations = uiState.popularDestinations,
            onCategoryClick = onCategoryClick,
            onBannerClick = onBannerClick,
            onPopularClick = onPopularClick,
            onSeeAllPopularClick = onSeeAllPopularClick,
            modifier = modifier,
        )

        is HomeUiState.Error -> ErrorState(
            title = stringResource(id = R.string.home_error_title),
            message = uiState.message.ifBlank { stringResource(id = R.string.home_error_message) },
            retryText = stringResource(id = R.string.retry),
            onRetry = onRetry,
            modifier = modifier,
        )
    }
}

@Composable
private fun HomeFeed(
    banners: List<HomeBanner>,
    categories: List<HomeCategory>,
    popularDestinations: List<HomePopularDestination>,
    onCategoryClick: (HomeCategory) -> Unit,
    onBannerClick: (HomeBanner) -> Unit,
    onPopularClick: (HomePopularDestination) -> Unit,
    onSeeAllPopularClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = CanopyTheme.spacing.gutterLg),
    ) {
        if (banners.isNotEmpty()) {
            item(key = "home_banners") {
                HomeBannerSection(
                    banners = banners,
                    onBannerClick = onBannerClick,
                )
            }
        }

        if (categories.isNotEmpty()) {
            item(key = "home_categories") {
                if (banners.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(CanopyTheme.spacing.section))
                }
                HomeCategorySection(
                    categories = categories,
                    onCategoryClick = onCategoryClick,
                )
            }
        }

        if (popularDestinations.isNotEmpty()) {
            item(key = "home_popular") {
                Spacer(modifier = Modifier.height(CanopyTheme.spacing.section))
                HomePopularSection(
                    destinations = popularDestinations,
                    onPopularClick = onPopularClick,
                    onSeeAllClick = onSeeAllPopularClick,
                )
            }
        }
    }
}

private val previewBanners = listOf(
    HomeBanner(
        id = "jam-gadang",
        badge = "Sorotan",
        title = "Jam Gadang Bukittinggi",
        subtitle = "Ikon Wisata Ranah Minang",
        imageUrl = null,
        destinationId = "jam-gadang",
    ),
    HomeBanner(
        id = "lembah-harau",
        badge = "Populer",
        title = "Lembah Harau",
        subtitle = "Pesona Tebing Granit & Air Terjun",
        imageUrl = null,
        destinationId = "lembah-harau",
    ),
    HomeBanner(
        id = "danau-singkarak",
        badge = "Favorit",
        title = "Danau Singkarak",
        subtitle = "Danau Vulkanik Terluas di Sumbar",
        imageUrl = null,
        destinationId = "danau-singkarak",
    ),
)

private val previewCategories = listOf(
    HomeCategory("pulau", "Pulau", "wisata_alam", null),
    HomeCategory("gunung", "Gunung", "gunung", null),
    HomeCategory("air-terjun", "Air Terjun", "wisata_alam", null),
    HomeCategory("budaya", "Budaya", "budaya", null),
    HomeCategory("kuliner", "Kuliner", "kuliner", null),
    HomeCategory("danau", "Danau", "wisata_alam", null),
)

private val previewPopular = listOf(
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
)

@Preview(name = "HomeScreen", widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    CanopyTheme {
        HomeScreen(
            uiState = HomeUiState.Success(
                banners = previewBanners,
                categories = previewCategories,
                popularDestinations = previewPopular,
            ),
            onRetry = {},
            onCategoryClick = {},
        )
    }
}
