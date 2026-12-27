package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Info: ImageVector
    get() = _info ?: canopyStrokeIcon("Info") {
        moveTo(20.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 3.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 20.5f, 12f)
        moveTo(12f, 11f)
        lineTo(12f, 16f)
        moveTo(12f, 8f)
        lineTo(12f, 8.1f)
    }.also { _info = it }

private var _info: ImageVector? = null

@Preview(name = "Info (Light)")
@Composable
private fun InfoLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Info) }
}

@Preview(name = "Info (Dark)")
@Composable
private fun InfoDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Info) }
}
