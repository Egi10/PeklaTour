package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.VisibilityOff: ImageVector
    get() = _visibilityOff ?: canopyStrokeIcon("VisibilityOff") {
        moveTo(3.5f, 3.5f)
        lineTo(20.5f, 20.5f)
        moveTo(10.6f, 6.2f)
        curveTo(11.1f, 6.07f, 11.5f, 6f, 12f, 6f)
        curveTo(15.9f, 6f, 19.2f, 7.8f, 21.5f, 12f)
        curveTo(20.6f, 13.7f, 19.4f, 15.1f, 18f, 16f)
        moveTo(14.1f, 17.6f)
        curveTo(13.4f, 17.86f, 12.7f, 18f, 12f, 18f)
        curveTo(8.1f, 18f, 4.8f, 16.2f, 2.5f, 12f)
        curveTo(3.6f, 10f, 5.1f, 8.4f, 6.9f, 7.4f)
        moveTo(9.9f, 9.9f)
        curveTo(9.45f, 10.45f, 9.2f, 11.2f, 9.2f, 12f)
        curveTo(9.2f, 13.55f, 10.45f, 14.8f, 12f, 14.8f)
        curveTo(12.8f, 14.8f, 13.55f, 14.55f, 14.1f, 14.1f)
    }.also { _visibilityOff = it }

private var _visibilityOff: ImageVector? = null

@Preview(name = "Visibility Off (Light)")
@Composable
private fun VisibilityOffLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.VisibilityOff) }
}

@Preview(name = "Visibility Off (Dark)")
@Composable
private fun VisibilityOffDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.VisibilityOff) }
}
