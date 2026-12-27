package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Home: ImageVector
    get() = _home ?: canopyStrokeIcon("Home") {
        moveTo(3f, 10.5f)
        lineTo(12f, 3.5f)
        lineTo(21f, 10.5f)
        moveTo(5.5f, 9.5f)
        lineTo(5.5f, 19.5f)
        curveTo(5.5f, 20.05f, 5.95f, 20.5f, 6.5f, 20.5f)
        lineTo(10f, 20.5f)
        lineTo(10f, 15f)
        curveTo(10f, 14.45f, 10.45f, 14f, 11f, 14f)
        lineTo(13f, 14f)
        curveTo(13.55f, 14f, 14f, 14.45f, 14f, 15f)
        lineTo(14f, 20.5f)
        lineTo(17.5f, 20.5f)
        curveTo(18.05f, 20.5f, 18.5f, 20.05f, 18.5f, 19.5f)
        lineTo(18.5f, 9.5f)
    }.also { _home = it }

private var _home: ImageVector? = null

@Preview(name = "Home (Light)")
@Composable
private fun HomeLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Home) }
}

@Preview(name = "Home (Dark)")
@Composable
private fun HomeDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Home) }
}
