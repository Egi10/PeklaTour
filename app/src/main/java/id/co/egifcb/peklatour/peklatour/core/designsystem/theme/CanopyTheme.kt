package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkCanopyColors = CanopyColors(
    isDark = true,
    accent = Color(0xFFD97707),
    primary = Color(0xFF91D78A),
    onPrimary = Color(0xFF003909),
    primaryContainer = Color(0xFF1B5E20),
    onPrimaryContainer = Color(0xFF90D689),
    secondary = Color(0xFFFFB77D),
    onSecondary = Color(0xFF4D2600),
    secondaryContainer = Color(0xFFD97707),
    onSecondaryContainer = Color(0xFF3C1C00),
    tertiary = Color(0xFFFFB1C8),
    onTertiary = Color(0xFF5D1133),
    tertiaryContainer = Color(0xFF883454),
    onTertiaryContainer = Color(0xFFFFAEC6),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF0C1510),
    onBackground = Color(0xFFDBE5DB),
    surface = Color(0xFF0C1510),
    surfaceDim = Color(0xFF0C1510),
    surfaceBright = Color(0xFF323B34),
    surfaceContainerLowest = Color(0xFF07100A),
    surfaceContainerLow = Color(0xFF151E17),
    surfaceContainer = Color(0xFF19221B),
    surfaceContainerHigh = Color(0xFF232C26),
    surfaceContainerHighest = Color(0xFF2E3730),
    onSurface = Color(0xFFDBE5DB),
    surfaceVariant = Color(0xFF41493E),
    onSurfaceVariant = Color(0xFFC0C9BB),
    outline = Color(0xFF8A9386),
    outlineVariant = Color(0xFF41493E),
    inverseSurface = Color(0xFFDBE5DB),
    inverseOnSurface = Color(0xFF29332C),
    inversePrimary = Color(0xFF2A6B2C),
    scrimTop = Color.Transparent,
    scrimBottom = Color(0xDD07100A),
    modalScrim = Color(0x88000000),
    successSoft = Color(0xFF173D1B),
    onSuccessSoft = Color(0xFF90D689),
    warningSoft = Color(0xFF4D2600),
    onWarningSoft = Color(0xFFFFB77D),
)

private val LightCanopyColors = CanopyColors(
    isDark = false,
    accent = Color(0xFFD97707),
    primary = Color(0xFF00450D),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF1B5E20),
    onPrimaryContainer = Color(0xFF90D689),
    secondary = Color(0xFF904D00),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFE932C),
    onSecondaryContainer = Color(0xFF663500),
    tertiary = Color(0xFF6B1D3D),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF883454),
    onTertiaryContainer = Color(0xFFFFAEC6),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    background = Color(0xFFF2FCF2),
    onBackground = Color(0xFF151E17),
    surface = Color(0xFFF2FCF2),
    surfaceDim = Color(0xFFD2DDD3),
    surfaceBright = Color(0xFFF2FCF2),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFECF6EC),
    surfaceContainer = Color(0xFFE6F1E6),
    surfaceContainerHigh = Color(0xFFE0EBE1),
    surfaceContainerHighest = Color(0xFFDBE5DB),
    onSurface = Color(0xFF151E17),
    surfaceVariant = Color(0xFFDCE5D6),
    onSurfaceVariant = Color(0xFF41493E),
    outline = Color(0xFF717A6D),
    outlineVariant = Color(0xFFC0C9BB),
    inverseSurface = Color(0xFF29332C),
    inverseOnSurface = Color(0xFFE9F3E9),
    inversePrimary = Color(0xFF91D78A),
    scrimTop = Color.Transparent,
    scrimBottom = Color(0xCC0C1510),
    modalScrim = Color(0x660C1510),
    successSoft = Color(0xFFD9F2D7),
    onSuccessSoft = Color(0xFF00450D),
    warningSoft = Color(0xFFFFE5C7),
    onWarningSoft = Color(0xFF663500),
)

private val DefaultCanopyTypography = CanopyTypography(
    displayLg = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        letterSpacing = (-0.5).sp,
    ),
    displayLgMobile = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.25).sp,
    ),
    headlineLg = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        letterSpacing = (-0.25).sp,
    ),
    headlineMd = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.1).sp,
    ),
    titleLg = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
    ),
    titleMd = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp,
    ),
    bodyLg = TextStyle(
        fontFamily = InstrumentSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.sp,
    ),
    bodyMd = TextStyle(
        fontFamily = InstrumentSansFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
    ),
    labelLg = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    labelMd = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.2.sp,
    ),
    labelSm = TextStyle(
        fontFamily = PlusJakartaSansFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.3.sp,
    ),
    monoMd = TextStyle(
        fontFamily = SplineSansMonoFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.sp,
        fontFeatureSettings = "tnum",
    ),
)

private val DefaultCanopyShapes = CanopyShapes(
    sm = RoundedCornerShape(8.dp),
    default = RoundedCornerShape(12.dp),
    md = RoundedCornerShape(12.dp),
    lg = RoundedCornerShape(16.dp),
    xl = RoundedCornerShape(20.dp),
    full = CircleShape,
)

private val DefaultCanopySpacing = CanopySpacing(
    gutterXs = 4.dp,
    gutterSm = 8.dp,
    gutterMd = 12.dp,
    gutterLg = 16.dp,
    gutterXl = 24.dp,
    pageMargin = 20.dp,
    section = 24.dp,
)

private val DefaultCanopyElevation = CanopyElevation(
    none = 0.dp,
    card = 1.dp,
    pressed = 0.dp,
    overlay = 8.dp,
    borderWidth = 1.dp,
    borderFocusedWidth = 1.5.dp,
)

/**
 * Root theme for the fully custom Pekla Tour "Tropical Canopy" design system.
 * Following Android's custom design system guidance, all concrete color, typography, shape,
 * spacing, and elevation values are defined here and provided via CompositionLocals.
 */
@Composable
fun CanopyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val canopyColors = if (darkTheme) DarkCanopyColors else LightCanopyColors

    val selectionColors = remember(canopyColors.primary) {
        TextSelectionColors(
            handleColor = canopyColors.primary,
            backgroundColor = canopyColors.primary.copy(alpha = 0.24f),
        )
    }

    val indication = remember(canopyColors.onSurface) {
        CanopyIndication(
            color = canopyColors.onSurface,
            durationMillis = CanopyMotion.StateChangeDurationMillis,
            easing = CanopyMotion.StateChangeEasing,
        )
    }

    CompositionLocalProvider(
        LocalCanopyColors provides canopyColors,
        LocalCanopyTypography provides DefaultCanopyTypography,
        LocalCanopyShapes provides DefaultCanopyShapes,
        LocalCanopySpacing provides DefaultCanopySpacing,
        LocalCanopyElevation provides DefaultCanopyElevation,
        LocalCanopyContentColor provides canopyColors.onBackground,
        LocalTextSelectionColors provides selectionColors,
        LocalIndication provides indication,
        content = content,
    )
}

object CanopyTheme {
    val colors: CanopyColors
        @Composable
        @ReadOnlyComposable
        get() = LocalCanopyColors.current

    val typography: CanopyTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalCanopyTypography.current

    val shapes: CanopyShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalCanopyShapes.current

    val spacing: CanopySpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalCanopySpacing.current

    val elevation: CanopyElevation
        @Composable
        @ReadOnlyComposable
        get() = LocalCanopyElevation.current

    val contentColor: Color
        @Composable
        @ReadOnlyComposable
        get() = LocalCanopyContentColor.current
}
