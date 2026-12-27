package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Ticket: ImageVector
    get() = _ticket ?: canopyStrokeIcon("Ticket") {
        moveTo(4f, 7f)
        lineTo(20f, 7f)
        curveTo(20.55f, 7f, 21f, 7.45f, 21f, 8f)
        lineTo(21f, 10f)
        curveTo(19.9f, 10f, 19f, 10.9f, 19f, 12f)
        curveTo(19f, 13.1f, 19.9f, 14f, 21f, 14f)
        lineTo(21f, 16f)
        curveTo(21f, 16.55f, 20.55f, 17f, 20f, 17f)
        lineTo(4f, 17f)
        curveTo(3.45f, 17f, 3f, 16.55f, 3f, 16f)
        lineTo(3f, 14f)
        curveTo(4.1f, 14f, 5f, 13.1f, 5f, 12f)
        curveTo(5f, 10.9f, 4.1f, 10f, 3f, 10f)
        lineTo(3f, 8f)
        curveTo(3f, 7.45f, 3.45f, 7f, 4f, 7f)
        close()
        moveTo(14.5f, 7.5f)
        lineTo(14.5f, 9.5f)
        moveTo(14.5f, 11.2f)
        lineTo(14.5f, 12.8f)
        moveTo(14.5f, 14.5f)
        lineTo(14.5f, 16.5f)
    }.also { _ticket = it }

private var _ticket: ImageVector? = null

@Preview(name = "Ticket (Light)")
@Composable
private fun TicketLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconPreview(CanopyIcons.Ticket) }
}

@Preview(name = "Ticket (Dark)")
@Composable
private fun TicketDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconPreview(CanopyIcons.Ticket) }
}
