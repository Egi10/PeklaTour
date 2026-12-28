package id.co.egifcb.peklatour.peklatour.ui.listtour.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.co.egifcb.peklatour.peklatour.data.repository.tour.TourRepository
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.model.DetailsUiState
import id.co.egifcb.peklatour.peklatour.until.PeklaTourResult
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val tourRepository: TourRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var fetchJob: Job? = null

    fun getDestinationDetail(destinationId: String) {
        fetchJob?.cancel()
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
                                DetailsUiState.Success(detail = detail)
                            }
                        }

                        is PeklaTourResult.Error -> DetailsUiState.Error(
                            message = result.exception.orEmpty(),
                        )
                    }
                }
        }
    }
}
