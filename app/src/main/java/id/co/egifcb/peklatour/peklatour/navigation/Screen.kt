package id.co.egifcb.peklatour.peklatour.navigation

import android.net.Uri

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Favorite : Screen("favorite")
    object Order : Screen("order")
    object Profile : Screen("profile")
    object Login : Screen("login")
    object Register : Screen("register")

    object DetailOrder : Screen("detail/{order}")

    object ListTour : Screen("listTour/{categoryId}?label={categoryLabel}") {
        const val ARG_CATEGORY_ID = "categoryId"
        const val ARG_CATEGORY_LABEL = "categoryLabel"

        fun createRoute(categoryId: String, categoryLabel: String): String =
            "listTour/${Uri.encode(categoryId)}?label=${Uri.encode(categoryLabel)}"
    }

    object DetailsListTour : Screen("detailListTour/{destinationId}") {
        const val ARG_DESTINATION_ID = "destinationId"

        fun createRoute(destinationId: String): String =
            "detailListTour/${Uri.encode(destinationId)}"
    }

    object DeveloperProfile : Screen("developer")
}
