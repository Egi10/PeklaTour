package id.co.egifcb.peklatour.peklatour.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeBanner
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeCategory
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomePopularDestination
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomeBannerSection
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomeCategorySection
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomePopularSection

@Composable
fun HomeScreen(
    banners: List<HomeBanner>,
    categories: List<HomeCategory>,
    popularDestinations: List<HomePopularDestination>,
    onCategoryClick: (HomeCategory) -> Unit,
    modifier: Modifier = Modifier,
    onBannerClick: (HomeBanner) -> Unit = {},
    onPopularClick: (HomePopularDestination) -> Unit = {},
    onSeeAllPopularClick: () -> Unit = {},
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(CanopyTheme.colors.background),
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
            banners = previewBanners,
            categories = previewCategories,
            popularDestinations = previewPopular,
            onCategoryClick = {},
        )
    }
}
