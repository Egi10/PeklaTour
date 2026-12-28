package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.Route: ImageVector
    get() = _route ?: canopyStrokeIcon("Route") {
        // Start node (bottom-left)
        moveTo(8f, 18.5f)
        arcTo(2.2f, 2.2f, 0f, true, true, 3.6f, 18.5f)
        arcTo(2.2f, 2.2f, 0f, true, true, 8f, 18.5f)
        // End node (top-right)
        moveTo(20.4f, 5.5f)
        arcTo(2.2f, 2.2f, 0f, true, true, 16f, 5.5f)
        arcTo(2.2f, 2.2f, 0f, true, true, 20.4f, 5.5f)
        // S-curve path connecting nodes
        moveTo(5.8f, 16.3f)
        lineTo(5.8f, 8.2f)
        curveTo(5.8f, 5.4f, 12f, 5.4f, 12f, 8.2f)
        lineTo(12f, 15.8f)
        curveTo(12f, 18.6f, 18.2f, 18.6f, 18.2f, 15.8f)
        lineTo(18.2f, 7.7f)
    }.also { _route = it }

private var _route: ImageVector? = null

@Preview(name = "Route")
@Composable
private fun RouteLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.Route) }
}
