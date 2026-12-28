package id.co.egifcb.peklatour.peklatour.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Home : Screen("home")
    data object Favorite : Screen("favorite")
    data object About : Screen("about")

    data object ListTour : Screen("listTour/{categoryId}?label={categoryLabel}") {
        const val ARG_CATEGORY_ID = "categoryId"
        const val ARG_CATEGORY_LABEL = "categoryLabel"

        fun createRoute(categoryId: String, categoryLabel: String): String =
            "listTour/${Uri.encode(categoryId)}?label=${Uri.encode(categoryLabel)}"
    }

    data object DetailsListTour : Screen("detailListTour/{destinationId}") {
        const val ARG_DESTINATION_ID = "destinationId"

        fun createRoute(destinationId: String): String =
            "detailListTour/${Uri.encode(destinationId)}"
    }
}
