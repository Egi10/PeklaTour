package id.co.egifcb.peklatour.peklatour

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.Modifier
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val lightSystemBarStyle = SystemBarStyle.light(
            scrim = Color.TRANSPARENT,
            darkScrim = Color.TRANSPARENT,
        )
        enableEdgeToEdge(
            statusBarStyle = lightSystemBarStyle,
            navigationBarStyle = lightSystemBarStyle,
        )

        setContent {
            CanopyTheme {
                PeklaTourApp(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(CanopyTheme.colors.background)
                        .statusBarsPadding()
                        .navigationBarsPadding(),
                )
            }
        }
    }
}
