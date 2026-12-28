package id.co.egifcb.peklatour.peklatour.ui.listtour.details.model

import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail

sealed interface DetailsUiState {
    data object Loading : DetailsUiState
    data object Empty : DetailsUiState
    data class Success(
        val detail: DestinationDetail,
        val isFavorite: Boolean = false,
    ) : DetailsUiState
    data class Error(val message: String) : DetailsUiState
}
