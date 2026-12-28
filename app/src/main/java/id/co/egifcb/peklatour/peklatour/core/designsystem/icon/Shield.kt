package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Shield: ImageVector
    get() = _shield ?: canopyStrokeIcon("Shield") {
        moveTo(12f, 3f)
        lineTo(19f, 6f)
        lineTo(19f, 11.5f)
        curveTo(19f, 16.2f, 15.8f, 19.6f, 12f, 21f)
        curveTo(8.2f, 19.6f, 5f, 16.2f, 5f, 11.5f)
        lineTo(5f, 6f)
        close()
        moveTo(9.2f, 12f)
        lineTo(11.1f, 13.9f)
        lineTo(15f, 10f)
    }.also { _shield = it }

private var _shield: ImageVector? = null

@Preview(name = "Shield")
@Composable
private fun ShieldLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Shield) }
}
