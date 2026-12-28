package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.BookmarkAdd: ImageVector
    get() = _bookmarkAdd ?: canopyStrokeIcon("BookmarkAdd") {
        // Bookmark body with opening on top-right for plus mark
        moveTo(13.5f, 4f)
        lineTo(6.5f, 4f)
        curveTo(5.67f, 4f, 5f, 4.67f, 5f, 5.5f)
        lineTo(5f, 20f)
        lineTo(12f, 15.5f)
        lineTo(19f, 20f)
        lineTo(19f, 11.5f)
        // Plus mark at top-right
        moveTo(18f, 3.5f)
        lineTo(18f, 8.5f)
        moveTo(15.5f, 6f)
        lineTo(20.5f, 6f)
    }.also { _bookmarkAdd = it }

private var _bookmarkAdd: ImageVector? = null

@Preview(name = "Bookmark Add")
@Composable
private fun BookmarkAddLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.BookmarkAdd) }
}
