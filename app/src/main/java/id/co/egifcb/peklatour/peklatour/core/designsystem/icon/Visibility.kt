package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Visibility: ImageVector
    get() = _visibility ?: canopyStrokeIcon("Visibility") {
        moveTo(2.5f, 12f)
        curveTo(4.8f, 7.8f, 8.1f, 6f, 12f, 6f)
        curveTo(15.9f, 6f, 19.2f, 7.8f, 21.5f, 12f)
        curveTo(19.2f, 16.2f, 15.9f, 18f, 12f, 18f)
        curveTo(8.1f, 18f, 4.8f, 16.2f, 2.5f, 12f)
        close()
        moveTo(14.8f, 12f)
        arcTo(2.8f, 2.8f, 0f, true, true, 9.2f, 12f)
        arcTo(2.8f, 2.8f, 0f, true, true, 14.8f, 12f)
    }.also { _visibility = it }

private var _visibility: ImageVector? = null

@Preview(name = "Visibility (Light)")
@Composable
private fun VisibilityLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Visibility) }
}

@Preview(name = "Visibility (Dark)")
@Composable
private fun VisibilityDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Visibility) }
}
