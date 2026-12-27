package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import id.co.egifcb.peklatour.peklatour.R

val PlusJakartaSansFamily = FontFamily(
    Font(R.font.plus_jakarta_sans_regular, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans_medium, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans_semibold, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans_bold, FontWeight.Bold),
)

val InstrumentSansFamily = FontFamily(
    Font(R.font.instrument_sans_regular, FontWeight.Normal),
    Font(R.font.instrument_sans_medium, FontWeight.Medium),
    Font(R.font.instrument_sans_semibold, FontWeight.SemiBold),
    Font(R.font.instrument_sans_bold, FontWeight.Bold),
)

val SplineSansMonoFamily = FontFamily(
    Font(R.font.spline_sans_mono_regular, FontWeight.Normal),
    Font(R.font.spline_sans_mono_medium, FontWeight.Medium),
    Font(R.font.spline_sans_mono_semibold, FontWeight.SemiBold),
)

/**
 * Typography scale for the Pekla Tour "Tropical Canopy" design system.
 * Concrete styles are configured inside [CanopyTheme].
 */
@Immutable
data class CanopyTypography(
    val displayLg: TextStyle,
    val displayLgMobile: TextStyle,
    val headlineLg: TextStyle,
    val headlineMd: TextStyle,
    val titleLg: TextStyle,
    val titleMd: TextStyle,
    val bodyLg: TextStyle,
    val bodyMd: TextStyle,
    val labelLg: TextStyle,
    val labelMd: TextStyle,
    val labelSm: TextStyle,
    val monoMd: TextStyle,
)

val LocalCanopyTypography = staticCompositionLocalOf {
    CanopyTypography(
        displayLg = TextStyle.Default,
        displayLgMobile = TextStyle.Default,
        headlineLg = TextStyle.Default,
        headlineMd = TextStyle.Default,
        titleLg = TextStyle.Default,
        titleMd = TextStyle.Default,
        bodyLg = TextStyle.Default,
        bodyMd = TextStyle.Default,
        labelLg = TextStyle.Default,
        labelMd = TextStyle.Default,
        labelSm = TextStyle.Default,
        monoMd = TextStyle.Default,
    )
}
