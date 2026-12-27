package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.ProfileFilled: ImageVector
    get() = _profileFilled ?: canopyFilledIcon("ProfileFilled") {
        moveTo(12f, 4.5f)
        curveTo(14.21f, 4.5f, 16f, 6.29f, 16f, 8.5f)
        curveTo(16f, 10.71f, 14.21f, 12.5f, 12f, 12.5f)
        curveTo(9.79f, 12.5f, 8f, 10.71f, 8f, 8.5f)
        curveTo(8f, 6.29f, 9.79f, 4.5f, 12f, 4.5f)
        close()
        moveTo(12f, 14f)
        curveTo(16.14f, 14f, 19.5f, 16.36f, 19.5f, 19.25f)
        curveTo(19.5f, 20.22f, 18.72f, 21f, 17.75f, 21f)
        lineTo(6.25f, 21f)
        curveTo(5.28f, 21f, 4.5f, 20.22f, 4.5f, 19.25f)
        curveTo(4.5f, 16.36f, 7.86f, 14f, 12f, 14f)
        close()
    }.also { _profileFilled = it }

private var _profileFilled: ImageVector? = null

@Preview(name = "Profile Filled (Light)")
@Composable
private fun ProfileFilledLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.ProfileFilled) }
}

@Preview(name = "Profile Filled (Dark)")
@Composable
private fun ProfileFilledDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.ProfileFilled) }
}
