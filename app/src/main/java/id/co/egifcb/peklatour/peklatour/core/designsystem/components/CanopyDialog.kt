package id.co.egifcb.peklatour.peklatour.core.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CheckCircle
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Logout
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Custom alert dialog built purely on [Dialog] and [CanopySurface].
 */
@Composable
fun CanopyAlertDialog(
    title: String,
    message: String,
    confirmText: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    dismissText: String? = "Batal",
    onDismiss: () -> Unit = onDismissRequest,
    icon: ImageVector? = null,
    isDestructive: Boolean = false,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        CanopySurface(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = CanopyTheme.spacing.gutterXl),
            shape = CanopyTheme.shapes.xl,
            color = CanopyTheme.colors.surfaceContainerLowest,
            border = BorderStroke(
                width = CanopyTheme.elevation.borderWidth,
                color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.6f),
            ),
            elevation = CanopyTheme.elevation.overlay,
        ) {
            Column(
                modifier = Modifier.padding(CanopyTheme.spacing.gutterXl),
                verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            ) {
                if (icon != null) {
                    val iconBg = if (isDestructive) CanopyTheme.colors.errorContainer else CanopyTheme.colors.successSoft
                    val iconFg = if (isDestructive) CanopyTheme.colors.onErrorContainer else CanopyTheme.colors.onSuccessSoft
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CanopyTheme.shapes.md)
                            .background(iconBg),
                        contentAlignment = Alignment.Center,
                    ) {
                        CanopyIcon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconFg,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }

                CanopyText(
                    text = title,
                    style = CanopyTheme.typography.headlineMd,
                    color = CanopyTheme.colors.onSurface,
                )

                CanopyText(
                    text = message,
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = CanopyTheme.spacing.gutterSm),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm, Alignment.End),
                ) {
                    if (!dismissText.isNullOrBlank()) {
                        CanopyButton(
                            text = dismissText,
                            onClick = onDismiss,
                            variant = CanopyButtonVariant.Text,
                        )
                    }
                    CanopyButton(
                        text = confirmText,
                        onClick = onConfirm,
                        variant = if (isDestructive) CanopyButtonVariant.Destructive else CanopyButtonVariant.Primary,
                    )
                }
            }
        }
    }
}

@Preview(name = "CanopyAlertDialog (Light)")
@Composable
private fun CanopyAlertDialogLightPreview() {
    CanopyTheme(darkTheme = false) {
        CanopyAlertDialog(
            title = "Keluar dari Akun",
            message = "Apakah Anda yakin ingin keluar dari akun Pekla Tour?",
            confirmText = "Keluar",
            onConfirm = {},
            onDismissRequest = {},
            icon = CanopyIcons.Logout,
            isDestructive = true,
        )
    }
}

@Preview(name = "CanopyAlertDialog (Dark)")
@Composable
private fun CanopyAlertDialogDarkPreview() {
    CanopyTheme(darkTheme = true) {
        CanopyAlertDialog(
            title = "Konfirmasi Pesanan",
            message = "Paket Pulau Sirandah untuk 4 penumpang siap dipesan.",
            confirmText = "Pesan Tour",
            onConfirm = {},
            onDismissRequest = {},
            icon = CanopyIcons.CheckCircle,
        )
    }
}
