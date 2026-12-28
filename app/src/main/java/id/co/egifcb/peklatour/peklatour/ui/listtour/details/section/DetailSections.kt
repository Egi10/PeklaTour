package id.co.egifcb.peklatour.peklatour.ui.listtour.details.section

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyCard
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyVerticalDivider
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcon
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Location
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailHighlight
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailInfoItem
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailLocationRoute
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.DetailPointSection
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.component.mapDetailInfoIcon
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.component.mapDetailPointIcon

@Composable
fun DetailInfoBoxCard(
    leftInfo: DetailInfoItem?,
    rightInfo: DetailInfoItem?,
    modifier: Modifier = Modifier,
) {
    CanopyCard(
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
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (leftInfo != null) {
                val leftIcon = mapDetailInfoIcon(leftInfo.icon)
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = if (rightInfo != null) CanopyTheme.spacing.gutterMd else 0.dp),
                    verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                ) {
                    if (leftInfo.label.isNotBlank()) {
                        CanopyText(
                            text = leftInfo.label,
                            style = CanopyTheme.typography.bodyMd,
                            color = CanopyTheme.colors.onSurfaceVariant,
                        )
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (leftIcon != null) {
                            CanopyIcon(
                                imageVector = leftIcon,
                                contentDescription = null,
                                tint = CanopyTheme.colors.secondary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        CanopyText(
                            text = leftInfo.value,
                            style = CanopyTheme.typography.titleMd,
                            color = CanopyTheme.colors.onSurface,
                        )
                    }
                }
            }

            if (leftInfo != null && rightInfo != null) {
                CanopyVerticalDivider()
            }

            if (rightInfo != null) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = if (leftInfo != null) CanopyTheme.spacing.gutterLg else 0.dp),
                    verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterXs),
                ) {
                    if (rightInfo.label.isNotBlank()) {
                        CanopyText(
                            text = rightInfo.label,
                            style = CanopyTheme.typography.bodyMd,
                            color = CanopyTheme.colors.onSurfaceVariant,
                        )
                    }
                    CanopyText(
                        text = rightInfo.value,
                        style = CanopyTheme.typography.titleMd,
                        color = CanopyTheme.colors.primary,
                    )
                }
            }
        }
    }
}

@Composable
fun DetailHighlightCard(
    highlight: DetailHighlight,
    modifier: Modifier = Modifier,
) {
    val icon = mapDetailInfoIcon(highlight.icon)

    CanopyCard(
        modifier = modifier.fillMaxWidth(),
        shape = CanopyTheme.shapes.lg,
        containerColor = CanopyTheme.colors.surfaceContainer,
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
            if (icon != null) {
                CanopyIcon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CanopyTheme.colors.secondary,
                    modifier = Modifier.size(22.dp),
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                if (highlight.title.isNotBlank()) {
                    CanopyText(
                        text = highlight.title,
                        style = CanopyTheme.typography.bodyMd,
                        color = CanopyTheme.colors.onSurfaceVariant,
                    )
                }
                CanopyText(
                    text = highlight.value,
                    style = CanopyTheme.typography.titleMd,
                    color = CanopyTheme.colors.onSurface,
                )
            }
        }
    }
}

@Composable
fun DetailLocationRouteSection(
    locationOrRoute: DetailLocationRoute,
    modifier: Modifier = Modifier,
) {
    val icon = mapDetailInfoIcon(locationOrRoute.icon) ?: CanopyIcons.Location

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
    ) {
        if (locationOrRoute.title.isNotBlank()) {
            CanopyText(
                text = locationOrRoute.title,
                style = CanopyTheme.typography.titleMd,
                color = CanopyTheme.colors.onSurface,
            )
        }

        CanopyCard(
            modifier = Modifier.fillMaxWidth(),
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
                verticalAlignment = Alignment.Top,
            ) {
                CanopyIcon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CanopyTheme.colors.primary,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(20.dp),
                )
                CanopyText(
                    text = locationOrRoute.content,
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
fun DetailPointSectionCard(
    section: DetailPointSection,
    modifier: Modifier = Modifier,
) {
    val iconVisual = mapDetailPointIcon(section.icon)

    CanopyCard(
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
        if (section.title.isNotBlank()) {
            CanopyText(
                text = section.title,
                style = CanopyTheme.typography.titleMd,
                color = CanopyTheme.colors.onSurface,
            )
            Spacer(modifier = Modifier.height(CanopyTheme.spacing.gutterMd))
        }

        Column(verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd)) {
            section.items.forEach { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterSm),
                    verticalAlignment = Alignment.Top,
                ) {
                    CanopyIcon(
                        imageVector = iconVisual.icon,
                        contentDescription = null,
                        tint = iconVisual.tint,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp),
                    )
                    CanopyText(
                        text = item,
                        style = CanopyTheme.typography.bodyMd,
                        color = CanopyTheme.colors.onSurfaceVariant,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}
