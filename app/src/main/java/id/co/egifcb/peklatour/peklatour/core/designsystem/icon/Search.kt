package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Search: ImageVector
    get() = _search ?: canopyStrokeIcon("Search") {
        moveTo(16.5f, 11f)
        arcTo(5.5f, 5.5f, 0f, true, true, 5.5f, 11f)
        arcTo(5.5f, 5.5f, 0f, true, true, 16.5f, 11f)
        moveTo(15.2f, 15.2f)
        lineTo(20f, 20f)
    }.also { _search = it }

private var _search: ImageVector? = null

@Preview(name = "Search (Light)")
@Composable
private fun SearchLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Search) }
}

@Preview(name = "Search (Dark)")
@Composable
private fun SearchDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Search) }
}
