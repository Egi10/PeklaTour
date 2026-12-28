package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.BookmarkFilled: ImageVector
    get() = _bookmarkFilled ?: canopyFilledIcon("BookmarkFilled") {
        moveTo(6.5f, 3.5f)
        lineTo(17.5f, 3.5f)
        curveTo(18.6f, 3.5f, 19.5f, 4.4f, 19.5f, 5.5f)
        lineTo(19.5f, 20.1f)
        curveTo(19.5f, 20.72f, 18.81f, 21.08f, 18.29f, 20.74f)
        lineTo(12f, 16.5f)
        lineTo(5.71f, 20.74f)
        curveTo(5.19f, 21.08f, 4.5f, 20.72f, 4.5f, 20.1f)
        lineTo(4.5f, 5.5f)
        curveTo(4.5f, 4.4f, 5.4f, 3.5f, 6.5f, 3.5f)
        close()
    }.also { _bookmarkFilled = it }

private var _bookmarkFilled: ImageVector? = null

@Preview(name = "Bookmark Filled")
@Composable
private fun BookmarkFilledLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.BookmarkFilled) }
}
