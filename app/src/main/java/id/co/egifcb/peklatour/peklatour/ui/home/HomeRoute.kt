package id.co.egifcb.peklatour.peklatour.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.ui.EmptyState
import id.co.egifcb.peklatour.peklatour.core.ui.ErrorState
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeBanner
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeCategory
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomePopularDestination
import id.co.egifcb.peklatour.peklatour.ui.home.model.HomeUiState
import id.co.egifcb.peklatour.peklatour.ui.home.section.HomeLoadingSection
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

    when (val state = uiState) {
        is HomeUiState.Loading -> HomeLoadingSection()

        is HomeUiState.Empty -> EmptyState(
            title = stringResource(id = R.string.home_empty_title),
            description = stringResource(id = R.string.home_empty_description),
            actionText = stringResource(id = R.string.retry),
            onActionClick = viewModel::getHome,
        )

        is HomeUiState.Success -> HomeScreen(
            banners = state.banners,
            categories = state.categories,
            popularDestinations = state.popularDestinations,
            onCategoryClick = onCategoryClick,
            onBannerClick = onBannerClick,
            onPopularClick = onPopularClick,
            onSeeAllPopularClick = onSeeAllPopularClick,
        )

        is HomeUiState.Error -> ErrorState(
            title = stringResource(id = R.string.home_error_title),
            message = state.message.ifBlank { stringResource(id = R.string.home_error_message) },
            retryText = stringResource(id = R.string.retry),
            onRetry = viewModel::getHome,
        )
    }
}
