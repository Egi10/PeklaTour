package id.co.egifcb.peklatour.peklatour.ui.listtour.list.model

import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Destination

sealed interface TourListUiState {
    data object Loading : TourListUiState
    data object Empty : TourListUiState
    data class Success(
        val total: Int,
        val items: List<Destination>,
    ) : TourListUiState

    data class Error(val message: String) : TourListUiState
}
