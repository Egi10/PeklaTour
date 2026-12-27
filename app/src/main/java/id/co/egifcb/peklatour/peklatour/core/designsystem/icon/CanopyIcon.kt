package id.co.egifcb.peklatour.peklatour.core.designsystem.icon

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.toolingGraphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

/**
 * Custom Icon composable for the Pekla Tour "Tropical Canopy" design system.
 * Avoids Material's Icon and tints using [CanopyTheme.contentColor] by default.
 */
@Composable
fun CanopyIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = CanopyTheme.contentColor,
) {
    CanopyIcon(
        painter = rememberVectorPainter(imageVector),
        contentDescription = contentDescription,
        modifier = modifier,
        tint = tint,
    )
}

@Composable
fun CanopyIcon(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = CanopyTheme.contentColor,
) {
    val colorFilter = remember(tint) {
        if (tint.isSpecified && tint != Color.Unspecified) {
            ColorFilter.tint(tint)
        } else {
            null
        }
    }

    val semantics = if (contentDescription != null) {
        Modifier.semantics {
            this.contentDescription = contentDescription
            this.role = Role.Image
        }
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .toolingGraphicsLayer()
            .defaultSizeFor(painter)
            .paint(
                painter = painter,
                colorFilter = colorFilter,
                contentScale = ContentScale.Fit,
            )
            .then(semantics),
    )
}

private val DefaultIconSizeModifier = Modifier.size(24.dp)

private fun Modifier.defaultSizeFor(painter: Painter): Modifier =
    this.then(
        if (painter.intrinsicSize == Size.Unspecified || painter.intrinsicSize.isInfinite()) {
            DefaultIconSizeModifier
        } else {
            Modifier.size(24.dp)
        }
    )

private fun Size.isInfinite(): Boolean = width.isInfinite() || height.isInfinite()

@Composable
internal fun CanopyIconPreview(imageVector: ImageVector) {
    val colors = CanopyTheme.colors
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CanopyTheme.shapes.sm)
            .background(colors.surfaceContainerLowest),
        contentAlignment = Alignment.Center,
    ) {
        CanopyIcon(
            imageVector = imageVector,
            contentDescription = null,
            tint = colors.onSurface,
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CanopyIconCatalogContent() {
    val colors = CanopyTheme.colors
    val icons = listOf(
        CanopyIcons.Home,
        CanopyIcons.HomeFilled,
        CanopyIcons.Order,
        CanopyIcons.OrderFilled,
        CanopyIcons.Profile,
        CanopyIcons.ProfileFilled,
        CanopyIcons.ArrowBack,
        CanopyIcons.ChevronRight,
        CanopyIcons.Close,
        CanopyIcons.Search,
        CanopyIcons.Location,
        CanopyIcons.Calendar,
        CanopyIcons.Duration,
        CanopyIcons.Group,
        CanopyIcons.CheckCircle,
        CanopyIcons.ErrorCircle,
        CanopyIcons.StarFilled,
        CanopyIcons.Ticket,
        CanopyIcons.Compass,
        CanopyIcons.Mail,
        CanopyIcons.Logout,
        CanopyIcons.Info,
        CanopyIcons.Visibility,
        CanopyIcons.VisibilityOff,
        CanopyIcons.Refresh,
    )
    FlowRow(
        modifier = Modifier
            .background(colors.background)
            .padding(CanopyTheme.spacing.gutterLg),
        horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
        verticalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
    ) {
        icons.forEach { icon ->
            CanopyIconPreview(imageVector = icon)
        }
    }
}

@Preview(name = "Icon Catalog (Light)")
@Composable
private fun CanopyIconLightPreview() {
    CanopyTheme(darkTheme = false) { CanopyIconCatalogContent() }
}

@Preview(name = "Icon Catalog (Dark)")
@Composable
private fun CanopyIconDarkPreview() {
    CanopyTheme(darkTheme = true) { CanopyIconCatalogContent() }
}
