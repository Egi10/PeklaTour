package id.co.egifcb.peklatour.peklatour.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeBanner
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeCategory
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomePopularDestination
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeRoute(
    onCategoryClick: (HomeCategory) -> Unit,
    onBannerClick: (HomeBanner) -> Unit = {},
    onPopularClick: (HomePopularDestination) -> Unit = {},
    onSeeAllPopularClick: () -> Unit = {},
    viewModel: HomeViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreen(
        uiState = uiState,
        onRetry = viewModel::getHome,
        onCategoryClick = onCategoryClick,
        onBannerClick = onBannerClick,
        onPopularClick = onPopularClick,
        onSeeAllPopularClick = onSeeAllPopularClick,
    )
}
