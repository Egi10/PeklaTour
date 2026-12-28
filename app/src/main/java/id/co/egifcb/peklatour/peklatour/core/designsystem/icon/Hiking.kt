package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Hiking: ImageVector
    get() = _hiking ?: canopyStrokeIcon("Hiking") {
        // Head
        moveTo(15.2f, 5.2f)
        arcTo(1.7f, 1.7f, 0f, true, true, 11.8f, 5.2f)
        arcTo(1.7f, 1.7f, 0f, true, true, 15.2f, 5.2f)
        // Torso & legs
        moveTo(12.5f, 9f)
        lineTo(11f, 14f)
        lineTo(14.5f, 16.5f)
        lineTo(14f, 21f)
        moveTo(11f, 14f)
        lineTo(8.5f, 21f)
        // Backpack
        moveTo(9.2f, 9.8f)
        lineTo(7.4f, 10.6f)
        lineTo(6.6f, 14.3f)
        lineTo(8.8f, 15f)
        // Arms & trekking pole
        moveTo(12.3f, 9.5f)
        lineTo(15.8f, 12.2f)
        lineTo(18f, 11.5f)
        moveTo(18f, 9.5f)
        lineTo(18f, 21f)
    }.also { _hiking = it }

private var _hiking: ImageVector? = null

@Preview(name = "Hiking")
@Composable
private fun HikingLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Hiking) }
}
