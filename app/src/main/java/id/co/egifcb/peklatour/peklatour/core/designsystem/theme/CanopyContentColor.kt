package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalCanopyContentColor = compositionLocalOf { Color.Unspecified }

@Composable
fun ProvideCanopyContentColor(
    color: Color,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalCanopyContentColor provides color, content = content)
}
