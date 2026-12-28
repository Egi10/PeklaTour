package id.co.egifcb.peklatour.peklatour.ui.favorite

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun FavoriteRoute(
    onItemClick: (String) -> Unit,
    onExploreClick: () -> Unit,
    viewModel: FavoriteViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    FavoriteScreen(
        uiState = uiState,
        onItemClick = onItemClick,
        onRemoveClick = viewModel::removeFavorite,
        onExploreClick = onExploreClick,
    )
}
