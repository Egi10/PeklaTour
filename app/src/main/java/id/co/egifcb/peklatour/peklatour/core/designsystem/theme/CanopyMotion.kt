package id.co.egifcb.peklatour.peklatour.core.designsystem.theme

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween

/**
 * Motion timing and easing tokens for the Pekla Tour "Tropical Canopy" design system.
 * Exposed as a static object since motion curves and durations remain constant across light and dark themes.
 */
object CanopyMotion {
    const val StateChangeDurationMillis: Int = 120
    const val SurfaceEnterDurationMillis: Int = 220
    const val SurfaceExitDurationMillis: Int = 150

    val StateChangeEasing: Easing = CubicBezierEasing(0f, 0f, 0.2f, 1f)
    val SurfaceEnterEasing: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    val SurfaceExitEasing: Easing = CubicBezierEasing(0.3f, 0f, 1f, 1f)

    fun <T> stateChangeSpec(reducedMotion: Boolean = false): AnimationSpec<T> =
        if (reducedMotion) snap()
        else tween(durationMillis = StateChangeDurationMillis, easing = StateChangeEasing)

    fun <T> surfaceEnterSpec(reducedMotion: Boolean = false): AnimationSpec<T> =
        if (reducedMotion) snap()
        else tween(durationMillis = SurfaceEnterDurationMillis, easing = SurfaceEnterEasing)

    fun <T> surfaceExitSpec(reducedMotion: Boolean = false): AnimationSpec<T> =
        if (reducedMotion) snap()
        else tween(durationMillis = SurfaceExitDurationMillis, easing = SurfaceExitEasing)
}
