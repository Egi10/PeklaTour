package id.co.egifcb.peklatour.peklatour.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

@Composable
fun PeklaTourError(
    message: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                all = 24.dp
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Oops!",
            style = CanopyTheme.typography.titleMd,
            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier
                .padding(
                    top = 8.dp
                )
        )

        Text(
            text = message,
            style = CanopyTheme.typography.bodyMd,
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier
                .padding(
                    top = 16.dp
                )
        )

        OutlinedButton(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color.Unspecified
            ),
            content = {
                Text(
                    text = stringResource(R.string.retry),
                    style = CanopyTheme.typography.labelLg
                )
            }
        )
    }
}

@Preview(
    showBackground = true
)
@Composable
fun PeklaTourErrorPreview() {
    CanopyTheme {
        PeklaTourError(
            message = "Error Message",
            onClick = {}
        )
    }
}