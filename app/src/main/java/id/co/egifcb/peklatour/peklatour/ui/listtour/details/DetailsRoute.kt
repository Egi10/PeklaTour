package id.co.egifcb.peklatour.peklatour.ui.listtour.details

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DestinationDetail
import org.koin.androidx.compose.koinViewModel

@Composable
fun DetailsRoute(
    destinationId: String,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailsViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val favoriteComingSoonMessage = stringResource(id = R.string.detail_favorite_coming_soon)
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(key1 = destinationId) {
        viewModel.getDestinationDetail(destinationId = destinationId)
    }

    DetailsScreen(
        uiState = uiState,
        onNavigateBack = onNavigateBack,
        onRetry = { viewModel.getDestinationDetail(destinationId = destinationId) },
        onFavoriteClick = {
            Toast.makeText(
                context,
                favoriteComingSoonMessage,
                Toast.LENGTH_SHORT,
            ).show()
        },
        onShareClick = { detail ->
            shareDestination(context = context, detail = detail)
        },
        modifier = modifier,
    )
}

private fun shareDestination(
    context: Context,
    detail: DestinationDetail,
) {
    val shareText = buildString {
        appendLine(detail.name)
        if (detail.shortLocation.isNotBlank()) appendLine(detail.shortLocation)
        if (detail.description != null && detail.description.content.isNotBlank()) {
            appendLine()
            appendLine(detail.description.content)
        }
        if (detail.locationOrRoute != null && detail.locationOrRoute.content.isNotBlank()) {
            appendLine()
            appendLine("${detail.locationOrRoute.title}: ${detail.locationOrRoute.content}")
        }
    }.trim()

    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, detail.name)
        putExtra(Intent.EXTRA_TEXT, shareText)
    }
    context.startActivity(Intent.createChooser(sendIntent, detail.name))
}
