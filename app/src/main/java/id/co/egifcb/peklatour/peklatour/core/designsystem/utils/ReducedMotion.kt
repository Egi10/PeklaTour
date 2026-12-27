package id.co.egifcb.peklatour.peklatour.core.designsystem.utils

import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode

/**
 * Checks whether the user has disabled system animator scale (reduced motion preference).
 * Returns false in Compose Preview / inspection mode.
 */
@Composable
fun rememberIsReducedMotion(): Boolean {
    if (LocalInspectionMode.current) return false
    val context = LocalContext.current
    return remember(context) {
        val scale = try {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f,
            )
        } catch (_: SecurityException) {
            1f
        }
        scale == 0f
    }
}
