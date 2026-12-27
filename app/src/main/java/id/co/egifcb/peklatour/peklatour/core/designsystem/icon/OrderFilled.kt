package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.OrderFilled: ImageVector
    get() = _orderFilled ?: canopyFilledIcon("OrderFilled") {
        moveTo(7f, 3.5f)
        lineTo(17f, 3.5f)
        curveTo(18.38f, 3.5f, 19.5f, 4.62f, 19.5f, 6f)
        lineTo(19.5f, 19.8f)
        curveTo(19.5f, 20.57f, 18.67f, 21.05f, 18f, 20.66f)
        lineTo(16f, 19.5f)
        lineTo(14.5f, 20.55f)
        curveTo(14.2f, 20.76f, 13.8f, 20.76f, 13.5f, 20.55f)
        lineTo(12f, 19.5f)
        lineTo(10.5f, 20.55f)
        curveTo(10.2f, 20.76f, 9.8f, 20.76f, 9.5f, 20.55f)
        lineTo(8f, 19.5f)
        lineTo(6f, 20.66f)
        curveTo(5.33f, 21.05f, 4.5f, 20.57f, 4.5f, 19.8f)
        lineTo(4.5f, 6f)
        curveTo(4.5f, 4.62f, 5.62f, 3.5f, 7f, 3.5f)
        close()
        moveTo(8.5f, 8.25f)
        curveTo(8.09f, 8.25f, 7.75f, 8.59f, 7.75f, 9f)
        curveTo(7.75f, 9.41f, 8.09f, 9.75f, 8.5f, 9.75f)
        lineTo(15.5f, 9.75f)
        curveTo(15.91f, 9.75f, 16.25f, 9.41f, 16.25f, 9f)
        curveTo(16.25f, 8.59f, 15.91f, 8.25f, 15.5f, 8.25f)
        close()
        moveTo(8.5f, 11.75f)
        curveTo(8.09f, 11.75f, 7.75f, 12.09f, 7.75f, 12.5f)
        curveTo(7.75f, 12.91f, 8.09f, 13.25f, 8.5f, 13.25f)
        lineTo(15.5f, 13.25f)
        curveTo(15.91f, 13.25f, 16.25f, 12.91f, 16.25f, 12.5f)
        curveTo(16.25f, 12.09f, 15.91f, 11.75f, 15.5f, 11.75f)
        close()
        moveTo(8.5f, 15.25f)
        curveTo(8.09f, 15.25f, 7.75f, 15.59f, 7.75f, 16f)
        curveTo(7.75f, 16.41f, 8.09f, 16.75f, 8.5f, 16.75f)
        lineTo(12.5f, 16.75f)
        curveTo(12.91f, 16.75f, 13.25f, 16.41f, 13.25f, 16f)
        curveTo(13.25f, 15.59f, 12.91f, 15.25f, 12.5f, 15.25f)
        close()
    }.also { _orderFilled = it }

private var _orderFilled: ImageVector? = null

@Preview(name = "Order Filled (Light)")
@Composable
private fun OrderFilledLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.OrderFilled) }
}

@Preview(name = "Order Filled (Dark)")
@Composable
private fun OrderFilledDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.OrderFilled) }
}
