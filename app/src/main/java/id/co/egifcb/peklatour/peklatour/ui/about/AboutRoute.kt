package id.co.egifcb.peklatour.peklatour.ui.about

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.net.toUri
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.until.readAppVersionName

private const val DEVELOPER_PROFILE_URL =
    "https://play.google.com/store/apps/developer?id=Buaja+Dev&hl=id"
private const val PROJECT_GITHUB_URL =
    "https://github.com/Egi10/PeklaTour"
private const val PLAY_STORE_URL =
    "https://play.google.com/store/apps/details?id=id.co.egifcb.peklatour.peklatour&hl=id"

@Composable
fun AboutRoute(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val versionName = remember(context) { context.readAppVersionName() }
    val openLinkErrorMessage = stringResource(id = R.string.about_open_link_error)
    val shareTitle = stringResource(id = R.string.app_name)
    val shareText = stringResource(id = R.string.about_share_text, PLAY_STORE_URL)

    AboutScreen(
        versionName = versionName,
        onDeveloperProfileClick = {
            context.openExternalUrl(
                url = DEVELOPER_PROFILE_URL,
                errorMessage = openLinkErrorMessage,
            )
        },
        onAboutProjectClick = {
            context.openExternalUrl(
                url = PROJECT_GITHUB_URL,
                errorMessage = openLinkErrorMessage,
            )
        },
        onShareAppClick = {
            context.shareApp(
                subject = shareTitle,
                text = shareText,
            )
        },
        modifier = modifier,
    )
}

private fun Context.openExternalUrl(
    url: String,
    errorMessage: String,
) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    runCatching {
        startActivity(intent)
    }.onFailure {
        Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
    }
}

private fun Context.shareApp(
    subject: String,
    text: String,
) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, text)
    }
    startActivity(Intent.createChooser(sendIntent, subject))
}
