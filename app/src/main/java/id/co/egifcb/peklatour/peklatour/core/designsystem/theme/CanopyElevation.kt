package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp

/**
 * Depth and border system for "Tropical Canopy".
 * Concrete elevation and border values are configured inside [CanopyTheme].
 */
@Immutable
data class CanopyElevation(
    val none: Dp,
    val card: Dp,
    val pressed: Dp,
    val overlay: Dp,
    val borderWidth: Dp,
    val borderFocusedWidth: Dp,
)

val LocalCanopyElevation = staticCompositionLocalOf {
    CanopyElevation(
        none = Dp.Unspecified,
        card = Dp.Unspecified,
        pressed = Dp.Unspecified,
        overlay = Dp.Unspecified,
        borderWidth = Dp.Unspecified,
        borderFocusedWidth = Dp.Unspecified,
    )
}
