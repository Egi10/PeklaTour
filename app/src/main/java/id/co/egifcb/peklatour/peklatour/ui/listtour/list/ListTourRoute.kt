package id.co.egifcb.peklatour.peklatour.ui.listtour.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Destination
import org.koin.androidx.compose.koinViewModel

@Composable
fun ListTourRoute(
    categoryId: String,
    categoryLabel: String,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    onItemClick: (Destination) -> Unit = {},
    viewModel: ListTourViewModel = koinViewModel(),
) {
    LaunchedEffect(key1 = categoryId) {
        viewModel.getDestinationsByCategory(categoryId = categoryId)
    }

    val uiState by viewModel.uiState.collectAsState()
    val displayLabel = categoryLabel.ifBlank {
        categoryId.replace("-", " ").replaceFirstChar { it.uppercase() }
    }

    ListTourScreen(
        uiState = uiState,
        categoryLabel = displayLabel,
        onNavigateBack = onNavigateBack,
        onRetry = { viewModel.getDestinationsByCategory(categoryId = categoryId) },
        onItemClick = onItemClick,
        modifier = modifier,
    )
}
