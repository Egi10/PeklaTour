package id.co.egifcb.peklatour.peklatour.ui.listtour.details.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import id.co.egifcb.peklatour.peklatour.R
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CheckCircle
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Compass
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Duration
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Elevation
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Hiking
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Info
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Location
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Restaurant
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Route
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Shield
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.StarFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Warning
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme

data class DetailIconVisual(
    val icon: ImageVector,
    val tint: Color,
)

fun mapDetailTitleRes(templateType: String?): Int = when (templateType?.lowercase()) {
    "gunung" -> R.string.detail_title_mountain
    "kuliner" -> R.string.detail_title_culinary
    "budaya" -> R.string.detail_title_culture
    "religi" -> R.string.detail_title_religion
    "desa_wisata" -> R.string.detail_title_village
    else -> R.string.detail_title_default
}

fun mapDetailInfoIcon(iconKey: String?): ImageVector? = when (iconKey?.lowercase()) {
    "elevation", "height", "mountain", "mdpl" -> CanopyIcons.Elevation
    "schedule", "clock", "time", "timer", "duration" -> CanopyIcons.Duration
    "hiking", "trek", "walk" -> CanopyIcons.Hiking
    "route", "directions", "path" -> CanopyIcons.Route
    "location", "map", "place", "address" -> CanopyIcons.Location
    "restaurant", "utensils", "food", "menu" -> CanopyIcons.Restaurant
    "star", "highlight" -> CanopyIcons.StarFilled
    "compass", "explore" -> CanopyIcons.Compass
    "info", "tips" -> CanopyIcons.Info
    "warning", "alert" -> CanopyIcons.Warning
    "shield", "rule", "etiquette" -> CanopyIcons.Shield
    "check_circle", "check" -> CanopyIcons.CheckCircle
    null, "" -> null
    else -> CanopyIcons.Info
}

@Composable
fun mapDetailPointIcon(iconKey: String?): DetailIconVisual {
    val colors = CanopyTheme.colors
    return when (iconKey?.lowercase()) {
        "check_circle", "check" -> DetailIconVisual(CanopyIcons.CheckCircle, colors.primary)
        "warning", "alert" -> DetailIconVisual(CanopyIcons.Warning, colors.secondary)
        "info", "tips", "lightbulb" -> DetailIconVisual(CanopyIcons.Info, colors.secondary)
        "shield", "rule", "etiquette" -> DetailIconVisual(CanopyIcons.Shield, colors.secondary)
        "restaurant", "utensils", "food", "menu" -> DetailIconVisual(CanopyIcons.Restaurant, colors.primary)
        "route", "directions" -> DetailIconVisual(CanopyIcons.Route, colors.primary)
        "location", "map" -> DetailIconVisual(CanopyIcons.Location, colors.primary)
        "hiking" -> DetailIconVisual(CanopyIcons.Hiking, colors.primary)
        "elevation" -> DetailIconVisual(CanopyIcons.Elevation, colors.secondary)
        else -> DetailIconVisual(CanopyIcons.CheckCircle, colors.primary)
    }
}
