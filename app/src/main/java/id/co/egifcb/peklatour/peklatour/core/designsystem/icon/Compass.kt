package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Compass: ImageVector
    get() = _compass ?: canopyStrokeIcon("Compass") {
        moveTo(20.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 3.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 20.5f, 12f)
        moveTo(15.6f, 8.4f)
        lineTo(13.6f, 13.6f)
        lineTo(8.4f, 15.6f)
        lineTo(10.4f, 10.4f)
        close()
    }.also { _compass = it }

private var _compass: ImageVector? = null

@Preview(name = "Compass (Light)")
@Composable
private fun CompassLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Compass) }
}

@Preview(name = "Compass (Dark)")
@Composable
private fun CompassDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Compass) }
}
