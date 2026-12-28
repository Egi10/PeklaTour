package id.co.egifcb.peklatour.peklatour.until

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

fun Context.readAppVersionName(defaultVersion: String = "3.0.0"): String {
    return runCatching {
        val packageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
        } else {
            @Suppress("DEPRECATION")
            packageManager.getPackageInfo(packageName, 0)
        }
        packageInfo.versionName ?: defaultVersion
    }.getOrDefault(defaultVersion)
}
