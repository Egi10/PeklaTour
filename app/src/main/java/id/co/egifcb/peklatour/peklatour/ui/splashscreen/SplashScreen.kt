package id.co.egifcb.peklatour.peklatour.ui.splashscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

@Composable
fun SplashScreen(
    versionName: String,
    modifier: Modifier = Modifier,
    logoProgress: () -> Float = { 1f },
    contentProgress: () -> Float = { 1f },
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = CanopyTheme.spacing.section
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer {
                        val p = logoProgress()
                        val scale = 0.9f + (0.1f * p)
                        scaleX = scale
                        scaleY = scale
                        alpha = p
                    },
                painter = painterResource(id = R.drawable.ic_icon),
                contentDescription = stringResource(id = R.string.app_name),
            )

            Spacer(
                modifier = Modifier
                    .height(CanopyTheme.spacing.gutterLg)
            )

            Column(
                modifier = Modifier.graphicsLayer {
                    val p = contentProgress()
                    alpha = p
                    translationY = (1f - p) * 12.dp.toPx()
                },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                CanopyText(
                    text = stringResource(id = R.string.app_name).uppercase(),
                    style = CanopyTheme.typography.headlineLg,
                    color = CanopyTheme.colors.primary,
                    textAlign = TextAlign.Center,
                )

                Spacer(
                    modifier = Modifier
                        .height(CanopyTheme.spacing.gutterXs)
                )

                CanopyText(
                    text = stringResource(id = R.string.splash_subtitle).uppercase(),
                    style = CanopyTheme.typography.labelSm,
                    color = CanopyTheme.colors.secondary,
                    textAlign = TextAlign.Center,
                )

                Spacer(
                    modifier = Modifier
                        .height(CanopyTheme.spacing.section)
                )

                CanopyText(
                    text = stringResource(id = R.string.splash_tagline),
                    style = CanopyTheme.typography.bodyLg,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }

        CanopyText(
            modifier = Modifier
                .padding(bottom = CanopyTheme.spacing.section)
                .graphicsLayer {
                    alpha = contentProgress()
                },
            text = stringResource(id = R.string.splash_version, versionName),
            style = CanopyTheme.typography.bodyMd,
            color = CanopyTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(name = "Splash Screen (Light)")
@Composable
private fun SplashScreenLightPreview() {
    CanopyTheme(darkTheme = false) {
        SplashScreen(
            versionName = "2.1.0",
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}

@Preview(name = "Splash Screen (Dark)")
@Composable
private fun SplashScreenDarkPreview() {
    CanopyTheme(darkTheme = true) {
        SplashScreen(
            versionName = "2.1.0",
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}
