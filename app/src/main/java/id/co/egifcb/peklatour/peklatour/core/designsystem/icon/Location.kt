package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Location: ImageVector
    get() = _location ?: canopyStrokeIcon("Location") {
        moveTo(12f, 21f)
        curveTo(12f, 21f, 18f, 15.4f, 18f, 10.2f)
        curveTo(18f, 6.78f, 15.31f, 4f, 12f, 4f)
        curveTo(8.69f, 4f, 6f, 6.78f, 6f, 10.2f)
        curveTo(6f, 15.4f, 12f, 21f, 12f, 21f)
        close()
        moveTo(14.3f, 10.2f)
        arcTo(2.3f, 2.3f, 0f, true, true, 9.7f, 10.2f)
        arcTo(2.3f, 2.3f, 0f, true, true, 14.3f, 10.2f)
    }.also { _location = it }

private var _location: ImageVector? = null

@Preview(name = "Location (Light)")
@Composable
private fun LocationLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Location) }
}

@Preview(name = "Location (Dark)")
@Composable
private fun LocationDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Location) }
}
