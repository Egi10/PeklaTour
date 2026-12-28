package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Bookmark: ImageVector
    get() = _bookmark ?: canopyStrokeIcon("Bookmark") {
        moveTo(6.5f, 4f)
        lineTo(17.5f, 4f)
        curveTo(18.33f, 4f, 19f, 4.67f, 19f, 5.5f)
        lineTo(19f, 20f)
        lineTo(12f, 15.5f)
        lineTo(5f, 20f)
        lineTo(5f, 5.5f)
        curveTo(5f, 4.67f, 5.67f, 4f, 6.5f, 4f)
        close()
    }.also { _bookmark = it }

private var _bookmark: ImageVector? = null

@Preview(name = "Bookmark")
@Composable
private fun BookmarkLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Bookmark) }
}
