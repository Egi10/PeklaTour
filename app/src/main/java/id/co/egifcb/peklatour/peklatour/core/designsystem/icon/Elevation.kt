package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Elevation: ImageVector
    get() = _elevation ?: canopyStrokeIcon("Elevation") {
        // Rising trend / mountain elevation line
        moveTo(3f, 16.5f)
        lineTo(8.5f, 10.5f)
        lineTo(12.5f, 14.5f)
        lineTo(19.5f, 6.5f)
        // Arrow head
        moveTo(15.2f, 6.5f)
        lineTo(19.5f, 6.5f)
        lineTo(19.5f, 10.8f)
        // Base line
        moveTo(3f, 19.5f)
        lineTo(21f, 19.5f)
    }.also { _elevation = it }

private var _elevation: ImageVector? = null

@Preview(name = "Elevation")
@Composable
private fun ElevationLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Elevation) }
}
