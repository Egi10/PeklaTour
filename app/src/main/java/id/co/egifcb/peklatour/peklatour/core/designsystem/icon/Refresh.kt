package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Refresh: ImageVector
    get() = _refresh ?: canopyStrokeIcon("Refresh") {
        moveTo(19.5f, 12f)
        curveTo(19.5f, 16.14f, 16.14f, 19.5f, 12f, 19.5f)
        curveTo(8.9f, 19.5f, 6.24f, 17.62f, 5.1f, 14.94f)
        moveTo(4.5f, 12f)
        curveTo(4.5f, 7.86f, 7.86f, 4.5f, 12f, 4.5f)
        curveTo(14.5f, 4.5f, 16.71f, 5.72f, 18.08f, 7.6f)
        moveTo(18.5f, 4f)
        lineTo(18.5f, 8f)
        lineTo(14.5f, 8f)
    }.also { _refresh = it }

private var _refresh: ImageVector? = null

@Preview(name = "Refresh (Light)")
@Composable
private fun RefreshLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Refresh) }
}

@Preview(name = "Refresh (Dark)")
@Composable
private fun RefreshDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Refresh) }
}
