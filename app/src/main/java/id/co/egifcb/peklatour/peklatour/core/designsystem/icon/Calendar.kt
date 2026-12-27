package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Calendar: ImageVector
    get() = _calendar ?: canopyStrokeIcon("Calendar") {
        moveTo(5f, 6.5f)
        lineTo(19f, 6.5f)
        curveTo(20.1f, 6.5f, 21f, 7.4f, 21f, 8.5f)
        lineTo(21f, 18.5f)
        curveTo(21f, 19.6f, 20.1f, 20.5f, 19f, 20.5f)
        lineTo(5f, 20.5f)
        curveTo(3.9f, 20.5f, 3f, 19.6f, 3f, 18.5f)
        lineTo(3f, 8.5f)
        curveTo(3f, 7.4f, 3.9f, 6.5f, 5f, 6.5f)
        close()
        moveTo(3f, 10.5f)
        lineTo(21f, 10.5f)
        moveTo(8f, 4f)
        lineTo(8f, 7.5f)
        moveTo(16f, 4f)
        lineTo(16f, 7.5f)
    }.also { _calendar = it }

private var _calendar: ImageVector? = null

@Preview(name = "Calendar (Light)")
@Composable
private fun CalendarLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Calendar) }
}

@Preview(name = "Calendar (Dark)")
@Composable
private fun CalendarDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Calendar) }
}
