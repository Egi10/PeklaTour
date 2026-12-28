package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.BookmarkRemove: ImageVector
    get() = _bookmarkRemove ?: canopyStrokeIcon("BookmarkRemove") {
        // Bookmark body with opening on top-right for minus mark
        moveTo(13.5f, 4f)
        lineTo(6.5f, 4f)
        curveTo(5.67f, 4f, 5f, 4.67f, 5f, 5.5f)
        lineTo(5f, 20f)
        lineTo(12f, 15.5f)
        lineTo(19f, 20f)
        lineTo(19f, 10.5f)
        // Minus mark at top-right
        moveTo(15.5f, 6f)
        lineTo(20.5f, 6f)
    }.also { _bookmarkRemove = it }

private var _bookmarkRemove: ImageVector? = null

@Preview(name = "Bookmark Remove")
@Composable
private fun BookmarkRemoveLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.BookmarkRemove) }
}
