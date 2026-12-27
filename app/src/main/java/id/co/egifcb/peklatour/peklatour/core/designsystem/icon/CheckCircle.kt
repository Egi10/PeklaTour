package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.CheckCircle: ImageVector
    get() = _checkCircle ?: canopyStrokeIcon("CheckCircle") {
        moveTo(20.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 3.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 20.5f, 12f)
        moveTo(8.5f, 12.3f)
        lineTo(10.8f, 14.6f)
        lineTo(15.7f, 9.7f)
    }.also { _checkCircle = it }

private var _checkCircle: ImageVector? = null

@Preview(name = "Check Circle (Light)")
@Composable
private fun CheckCircleLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.CheckCircle) }
}

@Preview(name = "Check Circle (Dark)")
@Composable
private fun CheckCircleDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.CheckCircle) }
}
