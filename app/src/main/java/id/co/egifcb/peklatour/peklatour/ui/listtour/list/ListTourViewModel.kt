package id.co.egifcb.peklatour.peklatour.ui.listtour.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.egifcb.peklatour.peklatour.data.repository.tour.TourRepository
import id.co.egifcb.peklatour.peklatour.ui.listtour.list.model.TourListUiState
import id.co.egifcb.peklatour.peklatour.until.PeklaTourResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ListTourViewModel(
    private val tourRepository: TourRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<TourListUiState>(TourListUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var fetchJob: Job? = null

    fun getDestinationsByCategory(categoryId: String) {
        fetchJob?.cancel()
        fetchJob = viewModelScope.launch {
            tourRepository.getDestinationsByCategory(categoryId = categoryId)
                .collect { result ->
                    _uiState.value = when (result) {
                        is PeklaTourResult.Loading -> TourListUiState.Loading
                        is PeklaTourResult.Success -> {
                            val data = result.data
                            if (data.items.isEmpty()) {
                                TourListUiState.Empty
                            } else {
                                TourListUiState.Success(
                                    total = data.total,
                                    items = data.items,
                                )
                            }
                        }

                        is PeklaTourResult.Error -> TourListUiState.Error(
                            message = result.exception.orEmpty(),
                        )
                    }
                }
        }
    }
}
