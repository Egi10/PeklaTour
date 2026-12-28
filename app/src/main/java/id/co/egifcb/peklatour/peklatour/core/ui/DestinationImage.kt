package id.co.egifcb.peklatour.peklatour.core.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import coil3.compose.AsyncImage
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Reusable lightweight image loader backed by Coil [AsyncImage].
 * Shows a shimmer placeholder while loading and falls back to [R.drawable.ic_empty_image]
 * when [imageUrl] is blank or fails to load.
 */
@Composable
fun DestinationImage(
    imageUrl: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val emptyPainter = painterResource(id = R.drawable.ic_empty_image)

    if (imageUrl.isNullOrBlank()) {
        Image(
            painter = emptyPainter,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier,
        )
        return
    }

    var isLoading by remember(imageUrl) { mutableStateOf(true) }

    Box(modifier = modifier) {
        if (isLoading) {
            ShimmerBox(
                brush = rememberShimmerBrush(),
                shape = RectangleShape,
                modifier = Modifier.fillMaxSize(),
            )
        }

        AsyncImage(
            model = imageUrl,
            contentDescription = contentDescription,
            contentScale = contentScale,
            error = emptyPainter,
            fallback = emptyPainter,
            onSuccess = { isLoading = false },
            onError = { isLoading = false },
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Preview(name = "DestinationImage Empty", widthDp = 320)
@Composable
private fun DestinationImagePreview() {
    CanopyTheme {
        DestinationImage(
            imageUrl = null,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.6f),
        )
    }
}
