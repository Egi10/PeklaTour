package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.StarFilled: ImageVector
    get() = _starFilled ?: canopyFilledIcon("StarFilled") {
        moveTo(12f, 2.8f)
        lineTo(14.84f, 8.55f)
        lineTo(21.18f, 9.47f)
        lineTo(16.59f, 13.94f)
        lineTo(17.67f, 20.26f)
        lineTo(12f, 17.28f)
        lineTo(6.33f, 20.26f)
        lineTo(7.41f, 13.94f)
        lineTo(2.82f, 9.47f)
        lineTo(9.16f, 8.55f)
        close()
    }.also { _starFilled = it }

private var _starFilled: ImageVector? = null

@Preview(name = "Star Filled (Light)")
@Composable
private fun StarFilledLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.StarFilled) }
}

@Preview(name = "Star Filled (Dark)")
@Composable
private fun StarFilledDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.StarFilled) }
}
