package id.co.egifcb.peklatour.peklatour.ui.splashscreen

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyMotion
import id.co.egifcb.peklatour.peklatour.core.designsystem.utils.rememberIsReducedMotion
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashRoute(
    navigationToHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val versionName = remember(context) { context.readAppVersionName() }
    val reducedMotion = rememberIsReducedMotion()

    val logoProgress = remember { Animatable(if (reducedMotion) 1f else 0f) }
    val contentProgress = remember { Animatable(if (reducedMotion) 1f else 0f) }

    LaunchedEffect(reducedMotion) {
        if (reducedMotion) {
            logoProgress.snapTo(1f)
            contentProgress.snapTo(1f)
        } else {
            val logoJob = launch {
                logoProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = 500,
                        easing = CanopyMotion.SurfaceEnterEasing,
                    ),
                )
            }
            val contentJob = launch {
                delay(120.milliseconds)
                contentProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = 480,
                        easing = CanopyMotion.SurfaceEnterEasing,
                    ),
                )
            }
            logoJob.join()
            contentJob.join()
        }

        delay(1_500.milliseconds)
        navigationToHome()
    }

    SplashScreen(
        versionName = versionName,
        modifier = modifier,
        logoProgress = { logoProgress.value },
        contentProgress = { contentProgress.value },
    )
}

private fun Context.readAppVersionName(): String {
    return runCatching {
        val packageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
        } else {
            @Suppress("DEPRECATION")
            packageManager.getPackageInfo(packageName, 0)
        }
        packageInfo.versionName ?: "2.0"
    }.getOrDefault("2.0")
}
