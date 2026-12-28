package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.ErrorCircle: ImageVector
    get() = _errorCircle ?: canopyStrokeIcon("ErrorCircle") {
        moveTo(20.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 3.5f, 12f)
        arcTo(8.5f, 8.5f, 0f, true, true, 20.5f, 12f)
        moveTo(12f, 8f)
        lineTo(12f, 12.5f)
        moveTo(12f, 16f)
        lineTo(12f, 16.1f)
    }.also { _errorCircle = it }

private var _errorCircle: ImageVector? = null

@Preview(name = "Error Circle")
@Composable
private fun ErrorCircleLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.ErrorCircle) }
}
