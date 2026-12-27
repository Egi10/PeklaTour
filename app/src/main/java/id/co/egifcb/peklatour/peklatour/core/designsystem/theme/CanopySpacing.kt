package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp

/**
 * Spacing scale for the Pekla Tour "Tropical Canopy" design system (4dp base step).
 * Concrete spacing values are configured inside [CanopyTheme].
 */
@Immutable
data class CanopySpacing(
    val gutterXs: Dp,
    val gutterSm: Dp,
    val gutterMd: Dp,
    val gutterLg: Dp,
    val gutterXl: Dp,
    val pageMargin: Dp,
    val section: Dp,
)

val LocalCanopySpacing = staticCompositionLocalOf {
    CanopySpacing(
        gutterXs = Dp.Unspecified,
        gutterSm = Dp.Unspecified,
        gutterMd = Dp.Unspecified,
        gutterLg = Dp.Unspecified,
        gutterXl = Dp.Unspecified,
        pageMargin = Dp.Unspecified,
        section = Dp.Unspecified,
    )
}
