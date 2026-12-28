package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.ChevronRight: ImageVector
    get() = _chevronRight ?: canopyStrokeIcon("ChevronRight", autoMirror = true) {
        moveTo(9f, 6f)
        lineTo(15f, 12f)
        lineTo(9f, 18f)
    }.also { _chevronRight = it }

private var _chevronRight: ImageVector? = null

@Preview(name = "Chevron Right")
@Composable
private fun ChevronRightLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.ChevronRight) }
}
