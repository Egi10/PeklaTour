package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.WifiOff: ImageVector
    get() = _wifiOff ?: canopyStrokeIcon("WifiOff") {
        moveTo(3f, 3f)
        lineTo(21f, 21f)
        moveTo(1.5f, 9f)
        curveTo(3.4f, 7.2f, 5.7f, 6f, 8.2f, 5.4f)
        moveTo(12f, 5f)
        curveTo(15.6f, 5f, 19.1f, 6.3f, 22.5f, 9f)
        moveTo(5f, 12.6f)
        curveTo(6.3f, 11.4f, 7.8f, 10.6f, 9.5f, 10.2f)
        moveTo(15.6f, 10.6f)
        curveTo(16.9f, 11.1f, 18f, 11.7f, 19f, 12.6f)
        moveTo(8.5f, 16.2f)
        curveTo(9.5f, 15.4f, 10.7f, 15f, 12f, 15f)
        curveTo(13.3f, 15f, 14.5f, 15.4f, 15.5f, 16.2f)
        moveTo(12f, 19.5f)
        lineTo(12.01f, 19.5f)
    }.also { _wifiOff = it }

private var _wifiOff: ImageVector? = null

@Preview(name = "WifiOff")
@Composable
private fun WifiOffLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.WifiOff) }
}
