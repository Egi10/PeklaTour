package id.co.egifcb.peklatour.peklatour.core.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyButton
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyButtonVariant
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Refresh
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.WifiOff
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Reusable card-based error state with retry action for Pekla Tour screens.
 */
@Composable
fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Gagal Memuat Data",
    retryText: String = "Ulangi",
    icon: ImageVector = CanopyIcons.WifiOff,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = CanopyTheme.spacing.pageMargin, vertical = CanopyTheme.spacing.section),
        contentAlignment = Alignment.Center,
    ) {
        CanopyCard(
            modifier = Modifier.fillMaxWidth(),
            shape = CanopyTheme.shapes.xl,
            containerColor = CanopyTheme.colors.surfaceContainerLowest,
            border = BorderStroke(
                width = CanopyTheme.elevation.borderWidth,
                color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
            ),
            elevation = CanopyTheme.elevation.none,
            contentPadding = PaddingValues(
                horizontal = CanopyTheme.spacing.gutterXl,
                vertical = 36.dp,
            ),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CanopyTheme.shapes.full)
                        .background(CanopyTheme.colors.errorContainer),
                    contentAlignment = Alignment.Center,
                ) {
                    CanopyIcon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = CanopyTheme.colors.onErrorContainer,
                        modifier = Modifier.size(32.dp),
                    )
                }

                Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterXl))

                CanopyText(
                    text = title,
                    style = CanopyTheme.typography.headlineMd,
                    color = CanopyTheme.colors.onSurface,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterSm))

                CanopyText(
                    text = message,
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterXl))

                CanopyButton(
                    text = retryText,
                    onClick = onRetry,
                    variant = CanopyButtonVariant.Primary,
                    leadingIcon = CanopyIcons.Refresh,
                    contentPadding = PaddingValues(
                        horizontal = CanopyTheme.spacing.gutterXl,
                        vertical = CanopyTheme.spacing.gutterMd,
                    ),
                )
            }
        }
    }
}

@Preview(name = "ErrorState", widthDp = 390, heightDp = 640)
@Composable
private fun ErrorStatePreview() {
    CanopyTheme {
        ErrorState(
            message = "Terjadi gangguan jaringan saat mengambil daftar wisata. Silakan coba lagi.",
            onRetry = {},
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}
