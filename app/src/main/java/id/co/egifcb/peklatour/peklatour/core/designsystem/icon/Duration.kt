package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Duration: ImageVector
    get() = _duration ?: canopyStrokeIcon("Duration") {
        moveTo(20.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 3.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 20.5f, 12f)
        moveTo(12f, 7.5f)
        lineTo(12f, 12f)
        lineTo(15.5f, 14f)
    }.also { _duration = it }

private var _duration: ImageVector? = null

@Preview(name = "Duration (Light)")
@Composable
private fun DurationLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Duration) }
}

@Preview(name = "Duration (Dark)")
@Composable
private fun DurationDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Duration) }
}
