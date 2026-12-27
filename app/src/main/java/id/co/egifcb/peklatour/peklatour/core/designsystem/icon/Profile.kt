package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Profile: ImageVector
    get() = _profile ?: canopyStrokeIcon("Profile") {
        // Head circle
        moveTo(15.5f, 8.5f)
        arcTo(3.5f, 3.5f, 0f, true, true, 8.5f, 8.5f)
        arcTo(3.5f, 3.5f, 0f, true, true, 15.5f, 8.5f)
        // Shoulders arc
        moveTo(5f, 20f)
        curveTo(5f, 16.69f, 8.13f, 14.5f, 12f, 14.5f)
        curveTo(15.87f, 14.5f, 19f, 16.69f, 19f, 20f)
    }.also { _profile = it }

private var _profile: ImageVector? = null

@Preview(name = "Profile (Light)")
@Composable
private fun ProfileLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Profile) }
}

@Preview(name = "Profile (Dark)")
@Composable
private fun ProfileDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Profile) }
}
