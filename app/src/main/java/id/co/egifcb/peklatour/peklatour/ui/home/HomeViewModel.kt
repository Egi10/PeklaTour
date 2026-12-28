package id.co.egifcb.peklatour.peklatour.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.egifcb.peklatour.peklatour.data.repository.tour.TourRepository
import id.co.egifcb.peklatour.peklatour.ui.home.model.HomeUiState
import id.co.egifcb.peklatour.peklatour.until.PeklaTourResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val tourRepository: TourRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var fetchHomeJob: Job? = null

    init {
        getHome()
    }

    fun getHome() {
        fetchHomeJob?.cancel()
        fetchHomeJob = viewModelScope.launch {
            tourRepository.getHome()
                .collect { result ->
                    _uiState.value = when (result) {
                        is PeklaTourResult.Loading -> HomeUiState.Loading
                        is PeklaTourResult.Success -> {
                            val home = result.data
                            if (home.isEmpty) {
                                HomeUiState.Empty
                            } else {
                                HomeUiState.Success(
                                    banners = home.banners,
                                    categories = home.categories,
                                    popularDestinations = home.popularDestinations,
                                )
                            }
                        }

                        is PeklaTourResult.Error -> HomeUiState.Error(
                            message = result.exception.orEmpty(),
                        )
                    }
                }
        }
    }
}
