package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

@Composable
fun CanopyHorizontalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = CanopyTheme.elevation.borderWidth,
    color: Color = CanopyTheme.colors.outlineVariant,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness)
            .background(color),
    )
}

@Composable
fun CanopyVerticalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = CanopyTheme.elevation.borderWidth,
    color: Color = CanopyTheme.colors.outlineVariant,
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .width(thickness)
            .background(color),
    )
}

@Composable
private fun CanopyDividerPreviewContent() {
    Column(
        modifier = Modifier
            .background(CanopyTheme.colors.surfaceContainerLowest)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        CanopyText("Horizontal Divider")
        CanopyHorizontalDivider()
        Row(
            modifier = Modifier.height(32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            CanopyText("Kiri")
            CanopyVerticalDivider()
            CanopyText("Kanan")
        }
    }
}

@Preview(name = "CanopyDivider (Light)")
@Composable
private fun CanopyDividerLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyDividerPreviewContent() }
}

@Preview(name = "CanopyDivider (Dark)")
@Composable
private fun CanopyDividerDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyDividerPreviewContent() }
}
