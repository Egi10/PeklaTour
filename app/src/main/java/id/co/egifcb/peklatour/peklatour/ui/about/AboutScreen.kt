package id.co.egifcb.peklatour.peklatour.ui.about

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBadge
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBadgeVariant
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyHorizontalDivider
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ChevronRight
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Code
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Profile
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Share
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.core.ui.BrandTopBar

@Composable
fun AboutScreen(
    versionName: String,
    onDeveloperProfileClick: () -> Unit,
    onAboutProjectClick: () -> Unit,
    onShareAppClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        backgroundColor = CanopyTheme.colors.background,
        contentColor = CanopyTheme.colors.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            BrandTopBar(
                title = stringResource(id = R.string.about_title),
                subtitle = stringResource(id = R.string.about_subtitle),
            )
        },
    ) { innerPadding ->
        AboutContent(
            versionName = versionName,
            onDeveloperProfileClick = onDeveloperProfileClick,
            onAboutProjectClick = onAboutProjectClick,
            onShareAppClick = onShareAppClick,
            modifier = Modifier.padding(innerPadding),
        )
    }
}

@Composable
private fun AboutContent(
    versionName: String,
    onDeveloperProfileClick: () -> Unit,
    onAboutProjectClick: () -> Unit,
    onShareAppClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(
                horizontal = CanopyTheme.spacing.pageMargin,
                vertical = CanopyTheme.spacing.gutterLg,
            ),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        AboutAppInfoCard(versionName = versionName)

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterXs))

        CanopyText(
            text = stringResource(id = R.string.about_section_title),
            style = CanopyTheme.typography.titleMd,
            color = CanopyTheme.colors.onBackground,
        )

        AboutActionCard(
            icon = CanopyIcons.Profile,
            title = stringResource(id = R.string.about_developer_title),
            subtitle = stringResource(id = R.string.about_developer_subtitle),
            onClick = onDeveloperProfileClick,
        )

        AboutActionCard(
            icon = CanopyIcons.Code,
            title = stringResource(id = R.string.about_project_title),
            subtitle = stringResource(id = R.string.about_project_subtitle),
            onClick = onAboutProjectClick,
        )

        AboutActionCard(
            icon = CanopyIcons.Share,
            title = stringResource(id = R.string.about_share_title),
            subtitle = stringResource(id = R.string.about_share_subtitle),
            onClick = onShareAppClick,
        )
    }
}

@Composable
private fun AboutAppInfoCard(
    versionName: String,
    modifier: Modifier = Modifier,
) {
    CanopyCard(
        modifier = modifier.fillMaxWidth(),
        shape = CanopyTheme.shapes.xl,
        containerColor = CanopyTheme.colors.surfaceContainerLowest,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
        ),
        elevation = CanopyTheme.elevation.none,
        contentPadding = PaddingValues(CanopyTheme.spacing.gutterLg),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CanopyTheme.shapes.md)
                    .background(CanopyTheme.colors.surfaceContainerLowest)
                    .border(
                        width = CanopyTheme.elevation.borderWidth,
                        color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
                        shape = CanopyTheme.shapes.md,
                    )
                    .padding(6.dp),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_icon),
                    contentDescription = stringResource(id = R.string.app_name),
                    modifier = Modifier.size(40.dp),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                CanopyText(
                    text = stringResource(id = R.string.app_name),
                    style = CanopyTheme.typography.titleLg,
                    color = CanopyTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                CanopyText(
                    text = stringResource(id = R.string.splash_subtitle),
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            CanopyBadge(
                text = stringResource(id = R.string.about_badge_open_source),
                variant = CanopyBadgeVariant.Success,
            )
        }

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterLg))

        CanopyText(
            text = stringResource(id = R.string.about_description),
            style = CanopyTheme.typography.bodyMd,
            color = CanopyTheme.colors.onSurfaceVariant,
        )

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterLg))

        CanopyHorizontalDivider()

        Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CanopyText(
                text = stringResource(id = R.string.about_version_label),
                style = CanopyTheme.typography.labelMd,
                color = CanopyTheme.colors.onSurfaceVariant,
            )
            CanopyText(
                text = stringResource(id = R.string.about_version_value, versionName),
                style = CanopyTheme.typography.monoMd,
                color = CanopyTheme.colors.primary,
            )
        }
    }
}

@Composable
private fun AboutActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    CanopyCard(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = CanopyTheme.shapes.lg,
        containerColor = CanopyTheme.colors.surfaceContainerLowest,
        border = BorderStroke(
            width = CanopyTheme.elevation.borderWidth,
            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
        ),
        elevation = CanopyTheme.elevation.none,
        contentPadding = PaddingValues(CanopyTheme.spacing.gutterLg),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CanopyTheme.shapes.md)
                    .background(CanopyTheme.colors.successSoft),
                contentAlignment = Alignment.Center,
            ) {
                CanopyIcon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CanopyTheme.colors.primary,
                    modifier = Modifier.size(22.dp),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                CanopyText(
                    text = title,
                    style = CanopyTheme.typography.titleMd,
                    color = CanopyTheme.colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                CanopyText(
                    text = subtitle,
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            CanopyIcon(
                imageVector = CanopyIcons.ChevronRight,
                contentDescription = null,
                tint = CanopyTheme.colors.onSurfaceVariant,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@Preview(name = "About Screen", widthDp = 390, heightDp = 844)
@Composable
private fun AboutScreenPreview() {
    CanopyTheme {
        AboutScreen(
            versionName = "2.1.0",
            onDeveloperProfileClick = {},
            onAboutProjectClick = {},
            onShareAppClick = {},
        )
    }
}
