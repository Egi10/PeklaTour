package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

val CanopyIcons.InfoFilled: ImageVector
    get() = _infoFilled ?: ImageVector.Builder(
        name = "InfoFilled",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            pathFillType = PathFillType.EvenOdd,
        ) {
            // Outer circle
            moveTo(12f, 2.5f)
            curveTo(6.75f, 2.5f, 2.5f, 6.75f, 2.5f, 12f)
            curveTo(2.5f, 17.25f, 6.75f, 21.5f, 12f, 21.5f)
            curveTo(17.25f, 21.5f, 21.5f, 17.25f, 21.5f, 12f)
            curveTo(21.5f, 6.75f, 17.25f, 2.5f, 12f, 2.5f)
            close()
            // Dot cutout
            moveTo(12f, 6.8f)
            curveTo(11.39f, 6.8f, 10.9f, 7.29f, 10.9f, 7.9f)
            curveTo(10.9f, 8.51f, 11.39f, 9f, 12f, 9f)
            curveTo(12.61f, 9f, 13.1f, 8.51f, 13.1f, 7.9f)
            curveTo(13.1f, 7.29f, 12.61f, 6.8f, 12f, 6.8f)
            close()
            // Stem cutout
            moveTo(12f, 10.5f)
            curveTo(11.45f, 10.5f, 11f, 10.95f, 11f, 11.5f)
            lineTo(11f, 16.5f)
            curveTo(11f, 17.05f, 11.45f, 17.5f, 12f, 17.5f)
            curveTo(12.55f, 17.5f, 13f, 17.05f, 13f, 16.5f)
            lineTo(13f, 11.5f)
            curveTo(13f, 10.95f, 12.55f, 10.5f, 12f, 10.5f)
            close()
        }
    }.build().also { _infoFilled = it }

private var _infoFilled: ImageVector? = null

@Preview(name = "Info Filled")
@Composable
private fun InfoFilledLightPreview() {
    CanopyTheme { CanopyIconPreview(CanopyIcons.InfoFilled) }
}
