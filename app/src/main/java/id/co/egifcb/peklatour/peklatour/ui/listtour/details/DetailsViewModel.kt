package id.co.egifcb.peklatour.peklatour.ui.listtour.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.FavoriteRepository
import id.co.egifcb.peklatour.peklatour.data.repository.favorite.model.toFavoriteDestination
import id.co.egifcb.peklatour.peklatour.data.repository.tour.TourRepository
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.model.DetailsUiState
import id.co.egifcb.peklatour.peklatour.until.PeklaTourResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val tourRepository: TourRepository,
    private val favoriteRepository: FavoriteRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var fetchJob: Job? = null
    private var favoriteJob: Job? = null
    private var currentIsFavorite: Boolean = false

    fun getDestinationDetail(destinationId: String) {
        fetchJob?.cancel()
        favoriteJob?.cancel()

        favoriteJob = viewModelScope.launch {
            favoriteRepository.observeIsFavorite(destinationId)
                .collect { isFavorite ->
                    currentIsFavorite = isFavorite
                    _uiState.update { state ->
                        if (state is DetailsUiState.Success) {
                            state.copy(isFavorite = isFavorite)
                        } else {
                            state
                        }
                    }
                }
        }

        fetchJob = viewModelScope.launch {
            tourRepository.getDestinationDetail(destinationId = destinationId)
                .collect { result ->
                    _uiState.value = when (result) {
                        is PeklaTourResult.Loading -> DetailsUiState.Loading
                        is PeklaTourResult.Success -> {
                            val detail = result.data
                            if (detail == null) {
                                DetailsUiState.Empty
                            } else {
                                DetailsUiState.Success(
                                    detail = detail,
                                    isFavorite = currentIsFavorite,
                                )
                            }
                        }

                        is PeklaTourResult.Error -> DetailsUiState.Error(
                            message = result.exception.orEmpty(),
                        )
                    }
                }
        }
    }

    fun toggleFavorite(detail: DestinationDetail) {
        val currentlyFavorite = (_uiState.value as? DetailsUiState.Success)?.isFavorite ?: currentIsFavorite
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(
                destination = detail.toFavoriteDestination(),
                isCurrentlyFavorite = currentlyFavorite,
            )
        }
    }
}
