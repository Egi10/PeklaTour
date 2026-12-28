package id.co.egifcb.peklatour.peklatour.ui.home.model

import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeBanner
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomeCategory
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.HomePopularDestination

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Success(
        val banners: List<HomeBanner>,
        val categories: List<HomeCategory>,
        val popularDestinations: List<HomePopularDestination>,
    ) : HomeUiState

    data class Error(val message: String) : HomeUiState
}
