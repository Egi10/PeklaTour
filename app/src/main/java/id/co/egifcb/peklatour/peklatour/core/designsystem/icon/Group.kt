package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Group: ImageVector
    get() = _group ?: canopyStrokeIcon("Group") {
        moveTo(12.2f, 9f)
        arcTo(3f, 3f, 0f, true, true, 6.2f, 9f)
        arcTo(3f, 3f, 0f, true, true, 12.2f, 9f)
        moveTo(3f, 19.5f)
        curveTo(3f, 16.4f, 5.7f, 14.5f, 9.2f, 14.5f)
        curveTo(12.7f, 14.5f, 15.4f, 16.4f, 15.4f, 19.5f)
        moveTo(16f, 6.3f)
        curveTo(17.5f, 6.6f, 18.5f, 7.8f, 18.5f, 9.3f)
        curveTo(18.5f, 10.8f, 17.5f, 12f, 16f, 12.3f)
        moveTo(18.2f, 15.1f)
        curveTo(19.9f, 15.8f, 21f, 17.4f, 21f, 19.5f)
    }.also { _group = it }

private var _group: ImageVector? = null

@Preview(name = "Group (Light)")
@Composable
private fun GroupLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Group) }
}

@Preview(name = "Group (Dark)")
@Composable
private fun GroupDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Group) }
}
