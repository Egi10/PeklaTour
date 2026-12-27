package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Mail: ImageVector
    get() = _mail ?: canopyStrokeIcon("Mail") {
        moveTo(4.5f, 6f)
        lineTo(19.5f, 6f)
        curveTo(20.33f, 6f, 21f, 6.67f, 21f, 7.5f)
        lineTo(21f, 16.5f)
        curveTo(21f, 17.33f, 20.33f, 18f, 19.5f, 18f)
        lineTo(4.5f, 18f)
        curveTo(3.67f, 18f, 3f, 17.33f, 3f, 16.5f)
        lineTo(3f, 7.5f)
        curveTo(3f, 6.67f, 3.67f, 6f, 4.5f, 6f)
        close()
        moveTo(3.5f, 7.5f)
        lineTo(12f, 13f)
        lineTo(20.5f, 7.5f)
    }.also { _mail = it }

private var _mail: ImageVector? = null

@Preview(name = "Mail (Light)")
@Composable
private fun MailLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Mail) }
}

@Preview(name = "Mail (Dark)")
@Composable
private fun MailDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Mail) }
}
