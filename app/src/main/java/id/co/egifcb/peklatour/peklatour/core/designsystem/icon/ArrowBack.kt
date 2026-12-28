package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.ArrowBack: ImageVector
    get() = _arrowBack ?: canopyStrokeIcon("ArrowBack", autoMirror = true) {
        moveTo(19f, 12f)
        lineTo(5f, 12f)
        moveTo(11f, 6f)
        lineTo(5f, 12f)
        lineTo(11f, 18f)
    }.also { _arrowBack = it }

private var _arrowBack: ImageVector? = null

@Preview(name = "Arrow Back")
@Composable
private fun ArrowBackLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.ArrowBack) }
}
