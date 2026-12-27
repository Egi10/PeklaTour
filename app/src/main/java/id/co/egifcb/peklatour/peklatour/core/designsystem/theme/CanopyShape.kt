package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/**
 * Shape system for the Pekla Tour "Tropical Canopy" design system.
 * Concrete corner shapes are configured inside [CanopyTheme].
 */
@Immutable
data class CanopyShapes(
    val sm: CornerBasedShape,
    val default: CornerBasedShape,
    val md: CornerBasedShape,
    val lg: CornerBasedShape,
    val xl: CornerBasedShape,
    val full: CornerBasedShape,
)

val LocalCanopyShapes = staticCompositionLocalOf {
    val none = RoundedCornerShape(0.dp)
    CanopyShapes(
        sm = none,
        default = none,
        md = none,
        lg = none,
        xl = none,
        full = none,
    )
}

/**
 * Custom ticket shape with concave quarter-circle corner cutouts, used on tour e-tickets.
 */
class CanopyTicketShape(private val cornerRadius: Dp = 14.dp) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val radiusPx = with(density) { cornerRadius.toPx() }
        return Outline.Generic(path = buildTicketPath(size = size, cornerRadius = radiusPx))
    }
}

private fun buildTicketPath(size: Size, cornerRadius: Float): Path = Path().apply {
    reset()
    arcTo(
        rect = Rect(
            left = -cornerRadius,
            top = -cornerRadius,
            right = cornerRadius,
            bottom = cornerRadius,
        ),
        startAngleDegrees = 90f,
        sweepAngleDegrees = -90f,
        forceMoveTo = false,
    )
    lineTo(x = size.width - cornerRadius, y = 0f)
    arcTo(
        rect = Rect(
            left = size.width - cornerRadius,
            top = -cornerRadius,
            right = size.width + cornerRadius,
            bottom = cornerRadius,
        ),
        startAngleDegrees = 180f,
        sweepAngleDegrees = -90f,
        forceMoveTo = false,
    )
    lineTo(x = size.width, y = size.height - cornerRadius)
    arcTo(
        rect = Rect(
            left = size.width - cornerRadius,
            top = size.height - cornerRadius,
            right = size.width + cornerRadius,
            bottom = size.height + cornerRadius,
        ),
        startAngleDegrees = 270f,
        sweepAngleDegrees = -90f,
        forceMoveTo = false,
    )
    lineTo(x = cornerRadius, y = size.height)
    arcTo(
        rect = Rect(
            left = -cornerRadius,
            top = size.height - cornerRadius,
            right = cornerRadius,
            bottom = size.height + cornerRadius,
        ),
        startAngleDegrees = 0f,
        sweepAngleDegrees = -90f,
        forceMoveTo = false,
    )
    close()
}
