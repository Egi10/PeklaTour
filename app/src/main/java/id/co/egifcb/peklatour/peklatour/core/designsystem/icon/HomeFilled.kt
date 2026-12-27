package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.HomeFilled: ImageVector
    get() = _homeFilled ?: canopyFilledIcon("HomeFilled") {
        moveTo(11.38f, 3.21f)
        curveTo(11.74f, 2.93f, 12.26f, 2.93f, 12.62f, 3.21f)
        lineTo(21.12f, 9.81f)
        curveTo(21.6f, 10.18f, 21.34f, 10.95f, 20.73f, 10.95f)
        lineTo(19f, 10.95f)
        lineTo(19f, 19.5f)
        curveTo(19f, 20.33f, 18.33f, 21f, 17.5f, 21f)
        lineTo(14.5f, 21f)
        curveTo(13.95f, 21f, 13.5f, 20.55f, 13.5f, 20f)
        lineTo(13.5f, 15.2f)
        curveTo(13.5f, 14.76f, 13.14f, 14.4f, 12.7f, 14.4f)
        lineTo(11.3f, 14.4f)
        curveTo(10.86f, 14.4f, 10.5f, 14.76f, 10.5f, 15.2f)
        lineTo(10.5f, 20f)
        curveTo(10.5f, 20.55f, 10.05f, 21f, 9.5f, 21f)
        lineTo(6.5f, 21f)
        curveTo(5.67f, 21f, 5f, 20.33f, 5f, 19.5f)
        lineTo(5f, 10.95f)
        lineTo(3.27f, 10.95f)
        curveTo(2.66f, 10.95f, 2.4f, 10.18f, 2.88f, 9.81f)
        close()
    }.also { _homeFilled = it }

private var _homeFilled: ImageVector? = null

@Preview(name = "Home Filled (Light)")
@Composable
private fun HomeFilledLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.HomeFilled) }
}

@Preview(name = "Home Filled (Dark)")
@Composable
private fun HomeFilledDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.HomeFilled) }
}
