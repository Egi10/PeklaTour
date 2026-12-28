package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Share: ImageVector
    get() = _share ?: canopyStrokeIcon("Share") {
        // Top-right node
        moveTo(20f, 5.5f)
        arcTo(2.5f, 2.5f, 0f, true, true, 15f, 5.5f)
        arcTo(2.5f, 2.5f, 0f, true, true, 20f, 5.5f)
        // Middle-left node
        moveTo(9f, 12f)
        arcTo(2.5f, 2.5f, 0f, true, true, 4f, 12f)
        arcTo(2.5f, 2.5f, 0f, true, true, 9f, 12f)
        // Bottom-right node
        moveTo(20f, 18.5f)
        arcTo(2.5f, 2.5f, 0f, true, true, 15f, 18.5f)
        arcTo(2.5f, 2.5f, 0f, true, true, 20f, 18.5f)
        // Connecting edges
        moveTo(8.65f, 10.75f)
        lineTo(15.35f, 6.75f)
        moveTo(8.65f, 13.25f)
        lineTo(15.35f, 17.25f)
    }.also { _share = it }

private var _share: ImageVector? = null

@Preview(name = "Share")
@Composable
private fun ShareLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Share) }
}
