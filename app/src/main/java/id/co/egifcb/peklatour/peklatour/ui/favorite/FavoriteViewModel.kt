package id.co.egifcb.peklatour.peklatour.ui.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.FavoriteRepository
import id.co.egifcb.peklatour.peklatour.ui.favorite.model.FavoriteUiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val favoriteRepository: FavoriteRepository,
) : ViewModel() {

    val uiState: StateFlow<FavoriteUiState> = favoriteRepository.observeFavorites()
        .map { items ->
            if (items.isEmpty()) {
                FavoriteUiState.Empty
            } else {
                FavoriteUiState.Success(items = items)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FavoriteUiState.Loading,
        )

    fun removeFavorite(id: String) {
        viewModelScope.launch {
            favoriteRepository.removeFavorite(id)
        }
    }
}
