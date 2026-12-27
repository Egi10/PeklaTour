package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Logout: ImageVector
    get() = _logout ?: canopyStrokeIcon("Logout", autoMirror = true) {
        moveTo(14f, 4.5f)
        lineTo(6.5f, 4.5f)
        curveTo(5.4f, 4.5f, 4.5f, 5.4f, 4.5f, 6.5f)
        lineTo(4.5f, 17.5f)
        curveTo(4.5f, 18.6f, 5.4f, 19.5f, 6.5f, 19.5f)
        lineTo(14f, 19.5f)
        moveTo(10.5f, 12f)
        lineTo(20f, 12f)
        moveTo(16.5f, 8.5f)
        lineTo(20f, 12f)
        lineTo(16.5f, 15.5f)
    }.also { _logout = it }

private var _logout: ImageVector? = null

@Preview(name = "Logout (Light)")
@Composable
private fun LogoutLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Logout) }
}

@Preview(name = "Logout (Dark)")
@Composable
private fun LogoutDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Logout) }
}
