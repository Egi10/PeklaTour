package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Code: ImageVector
    get() = _code ?: canopyStrokeIcon("Code") {
        // Left chevron "<"
        moveTo(8.5f, 8f)
        lineTo(4.5f, 12f)
        lineTo(8.5f, 16f)
        // Right chevron ">"
        moveTo(15.5f, 8f)
        lineTo(19.5f, 12f)
        lineTo(15.5f, 16f)
    }.also { _code = it }

private var _code: ImageVector? = null

@Preview(name = "Code")
@Composable
private fun CodeLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Code) }
}
