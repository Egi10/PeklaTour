package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Restaurant: ImageVector
    get() = _restaurant ?: canopyStrokeIcon("Restaurant") {
        // Fork
        moveTo(7f, 4f)
        lineTo(7f, 9f)
        moveTo(10f, 4f)
        lineTo(10f, 9f)
        moveTo(7f, 9f)
        curveTo(7f, 10.6f, 10f, 10.6f, 10f, 9f)
        moveTo(8.5f, 10.4f)
        lineTo(8.5f, 20f)
        // Knife
        moveTo(16.5f, 20f)
        lineTo(16.5f, 4f)
        curveTo(14.3f, 5.2f, 14f, 8.2f, 14f, 12f)
        lineTo(16.5f, 12f)
    }.also { _restaurant = it }

private var _restaurant: ImageVector? = null

@Preview(name = "Restaurant")
@Composable
private fun RestaurantLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Restaurant) }
}
