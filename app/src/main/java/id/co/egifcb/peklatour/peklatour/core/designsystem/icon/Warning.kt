package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Warning: ImageVector
    get() = _warning ?: canopyStrokeIcon("Warning") {
        moveTo(10.29f, 3.86f)
        lineTo(2.26f, 17.5f)
        curveTo(1.55f, 18.71f, 2.42f, 20.25f, 3.83f, 20.25f)
        lineTo(20.17f, 20.25f)
        curveTo(21.58f, 20.25f, 22.45f, 18.71f, 21.74f, 17.5f)
        lineTo(13.71f, 3.86f)
        curveTo(12.95f, 2.57f, 11.05f, 2.57f, 10.29f, 3.86f)
        close()
        moveTo(12f, 9.2f)
        lineTo(12f, 13.6f)
        moveTo(12f, 16.9f)
        lineTo(12f, 17.0f)
    }.also { _warning = it }

private var _warning: ImageVector? = null

@Preview(name = "Warning")
@Composable
private fun WarningLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Warning) }
}
