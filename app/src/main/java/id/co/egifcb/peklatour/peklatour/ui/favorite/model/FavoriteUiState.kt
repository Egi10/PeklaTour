package id.co.egifcb.peklatour.peklatour.ui.favorite.model

import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.FavoriteDestination

sealed interface FavoriteUiState {
    data object Loading : FavoriteUiState
    data object Empty : FavoriteUiState
    data class Success(val items: List<FavoriteDestination>) : FavoriteUiState
}
