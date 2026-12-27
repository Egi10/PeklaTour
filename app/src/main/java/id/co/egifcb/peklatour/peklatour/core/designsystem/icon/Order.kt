package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Order: ImageVector
    get() = _order ?: canopyStrokeIcon("Order") {
        // Clipboard / ticket receipt outline
        moveTo(7f, 4f)
        lineTo(17f, 4f)
        curveTo(18.1f, 4f, 19f, 4.9f, 19f, 6f)
        lineTo(19f, 20f)
        lineTo(16f, 18.5f)
        lineTo(14f, 20f)
        lineTo(12f, 18.5f)
        lineTo(10f, 20f)
        lineTo(8f, 18.5f)
        lineTo(5f, 20f)
        lineTo(5f, 6f)
        curveTo(5f, 4.9f, 5.9f, 4f, 7f, 4f)
        close()
        moveTo(8.5f, 9f)
        lineTo(15.5f, 9f)
        moveTo(8.5f, 12.5f)
        lineTo(15.5f, 12.5f)
        moveTo(8.5f, 15.5f)
        lineTo(12.5f, 15.5f)
    }.also { _order = it }

private var _order: ImageVector? = null

@Preview(name = "Order (Light)")
@Composable
private fun OrderLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Order) }
}

@Preview(name = "Order (Dark)")
@Composable
private fun OrderDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Order) }
}
