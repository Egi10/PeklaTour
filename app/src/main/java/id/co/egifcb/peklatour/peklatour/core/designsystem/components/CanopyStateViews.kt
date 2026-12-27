package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Compass
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ErrorCircle
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Refresh
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Empty state view for lists, orders, or filtered tours.
 */
@Composable
fun CanopyEmptyState(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    icon: ImageVector = CanopyIcons.Compass,
    illustration: (@Composable () -> Unit)? = null,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = CanopyTheme.spacing.gutterXl, vertical = CanopyTheme.spacing.section),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (illustration != null) {
            illustration()
        } else {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CanopyTheme.shapes.xl)
                    .background(CanopyTheme.colors.surfaceContainerHigh),
                contentAlignment = Alignment.Center,
            ) {
                CanopyIcon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CanopyTheme.colors.primary,
                    modifier = Modifier.size(34.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterLg))

        CanopyText(
            text = title,
            style = CanopyTheme.typography.titleLg,
            color = CanopyTheme.colors.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )

        if (!description.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterSm))
            CanopyText(
                text = description,
                style = CanopyTheme.typography.bodyMd,
                color = CanopyTheme.colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        if (!actionText.isNullOrBlank() && onActionClick != null) {
            Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterXl))
            CanopyButton(
                text = actionText,
                onClick = onActionClick,
            )
        }
    }
}

/**
 * Error state view aligned with Pekla Tour's friendly Indonesian tone ("Oops!", "Ulangi").
 */
@Composable
fun CanopyErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Oops!",
    retryText: String = "Ulangi",
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = CanopyTheme.spacing.gutterXl, vertical = CanopyTheme.spacing.section),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(68.dp)
                .clip(CanopyTheme.shapes.xl)
                .background(CanopyTheme.colors.errorContainer),
            contentAlignment = Alignment.Center,
        ) {
            CanopyIcon(
                imageVector = CanopyIcons.ErrorCircle,
                contentDescription = null,
                tint = CanopyTheme.colors.onErrorContainer,
                modifier = Modifier.size(32.dp),
            )
        }

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterLg))

        CanopyText(
            text = title,
            style = CanopyTheme.typography.headlineMd,
            color = CanopyTheme.colors.onSurface,
            textAlign = TextAlign.Center,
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
            variant = CanopyButtonVariant.Outlined,
            leadingIcon = CanopyIcons.Refresh,
        )
    }
}

@Preview(name = "CanopyEmptyState (Light)", widthDp = 360, heightDp = 420)
@Composable
private fun CanopyEmptyStateLightPreview() {
    CanopyTheme(darkTheme = false) {
        CanopyEmptyState(
            title = "Belum Ada Pesanan",
            description = "Jelajahi destinasi pulau dan gunung favoritmu sekarang.",
            actionText = "Pilih Tour Mu",
            onActionClick = {},
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}

@Preview(name = "CanopyErrorState (Dark)", widthDp = 360, heightDp = 420)
@Composable
private fun CanopyErrorStateDarkPreview() {
    CanopyTheme(darkTheme = true) {
        CanopyErrorState(
            message = "Koneksi terputus. Periksa jaringan internet Anda dan coba lagi.",
            onRetry = {},
            modifier = Modifier.background(CanopyTheme.colors.background),
        )
    }
}
