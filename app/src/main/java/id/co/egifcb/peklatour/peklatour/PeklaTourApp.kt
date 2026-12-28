package id.co.egifcb.peklatour.peklatour

import android.net.Uri
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.get
import androidx.navigation.navArgument
import com.google.gson.Gson
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBottomBar
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBottomNavItem
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Bookmark
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.BookmarkFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Home
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.HomeFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Info
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.InfoFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Order
import id.co.egifcb.peklatour.peklatour.navigation.Screen
import id.co.egifcb.peklatour.peklatour.ui.auth.login.LoginRoute
import id.co.egifcb.peklatour.peklatour.ui.auth.register.RegisterRoute
import id.co.egifcb.peklatour.peklatour.ui.developer.DeveloperRoute
import id.co.egifcb.peklatour.peklatour.ui.favorite.FavoriteRoute
import id.co.egifcb.peklatour.peklatour.ui.home.HomeRoute
import id.co.egifcb.peklatour.peklatour.ui.listtour.list.ListTourRoute
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.DetailsRoute
import id.co.egifcb.peklatour.peklatour.ui.order.OrderRoute
import id.co.egifcb.peklatour.peklatour.ui.profile.ProfileRoute
import id.co.egifcb.peklatour.peklatour.ui.splashscreen.SplashRoute
import id.co.egifcb.peklatour.peklatour.ui.ticket.TicketRoute

@Composable
fun PeklaTourApp(
    modifier: Modifier = Modifier,
    navHostController: NavHostController = rememberNavController()
) {
    val currentRoute = currentRoute(navHostController)

    Scaffold(
        modifier = modifier,
        backgroundColor = CanopyTheme.colors.background,
        contentColor = CanopyTheme.colors.onBackground,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (routeBottomBar.contains(currentRoute)) {
                BottomBar(
                    navHostController = navHostController
                )
            }
        },
        content = {
            NavHost(
                navController = navHostController,
                startDestination = Screen.Splash.route,
                modifier = Modifier
                    .padding(it)
            ) {
                composable(
                    route = Screen.Splash.route
                ) {
                    SplashRoute(
                        navigationToHome = {
                            navHostController.popBackStack()
                            navHostController.navigate(Screen.Home.route) {
                                launchSingleTop = true
                            }
                        }
                    )
                }

                // Dashboard
                composable(
                    route = Screen.Home.route
                ) {
                    HomeRoute(
                        onCategoryClick = { category ->
                            navHostController.navigate(
                                Screen.ListTour.createRoute(
                                    categoryId = category.id,
                                    categoryLabel = category.name,
                                )
                            )
                        },
                        onBannerClick = { banner ->
                            if (banner.destinationId.isNotBlank()) {
                                navHostController.navigate(
                                    Screen.DetailsListTour.createRoute(destinationId = banner.destinationId)
                                )
                            }
                        },
                        onPopularClick = { destination ->
                            if (destination.id.isNotBlank()) {
                                navHostController.navigate(
                                    Screen.DetailsListTour.createRoute(destinationId = destination.id)
                                )
                            }
                        },
                    )
                }

                composable(
                    route = Screen.Favorite.route
                ) {
                    FavoriteRoute(
                        onItemClick = { destinationId ->
                            if (destinationId.isNotBlank()) {
                                navHostController.navigate(
                                    Screen.DetailsListTour.createRoute(destinationId = destinationId)
                                )
                            }
                        },
                        onExploreClick = {
                            navHostController.navigate(Screen.Home.route) {
                                popUpTo(navHostController.graph[Screen.Home.route].id) {
                                    saveState = false
                                }
                                restoreState = true
                                launchSingleTop = true
                            }
                        },
                    )
                }

                composable(
                    route = Screen.Order.route
                ) {
                    OrderRoute(
                        detailOnClick = { order ->
                            val json = Uri.encode(Gson().toJson(order))
                            navHostController.navigate(
                                "detail/$json"
                            )
                        }
                    )
                }

                composable(
                    route = Screen.Profile.route
                ) {
                    ProfileRoute(
                        loginOnClick = {
                            navHostController.navigate(
                                Screen.Login.route
                            ) {
                                launchSingleTop = true
                            }
                        },
                        registerOnClick = {
                            navHostController.navigate(
                                Screen.Register.route
                            ) {
                                launchSingleTop = true
                            }
                        },
                        logoutOnClick = {
                            navHostController.popBackStack()
                            navHostController.navigate(
                                Screen.Home.route
                            ) {
                                popUpTo(Screen.Profile.route) {
                                    inclusive = true
                                }
                            }
                        },
                        developerInfoOnClick = {
                            navHostController.navigate(
                                Screen.DeveloperProfile.route
                            )
                        }
                    )
                }

                // Auth
                composable(
                    route = Screen.Login.route
                ) {
                    LoginRoute(
                        onSuccessLogin = {
                            navHostController.popBackStack()
                            navHostController.navigate(
                                Screen.Home.route
                            ) {
                                popUpTo(Screen.Profile.route) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }

                composable(
                    route = Screen.Register.route
                ) {
                    RegisterRoute(
                        onSuccessRegister = {
                            navHostController.popBackStack()
                            navHostController.navigate(
                                Screen.Home.route
                            ) {
                                popUpTo(Screen.Profile.route) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                }

                // Detail Order
                composable(
                    route = Screen.DetailOrder.route,
                    arguments = listOf(
                        navArgument("order") {
                            type = NavType.StringType
                        }
                    )
                ) { backStack ->
                    val value = backStack.arguments?.getString("order")
                    val order = Gson().fromJson(value, Order::class.java)

                    TicketRoute(
                        order = order
                    )
                }

                // ListTour
                composable(
                    route = Screen.ListTour.route,
                    arguments = listOf(
                        navArgument(Screen.ListTour.ARG_CATEGORY_ID) {
                            type = NavType.StringType
                            defaultValue = ""
                        },
                        navArgument(Screen.ListTour.ARG_CATEGORY_LABEL) {
                            type = NavType.StringType
                            defaultValue = ""
                        },
                    )
                ) { backStack ->
                    val categoryId = backStack.arguments?.getString(Screen.ListTour.ARG_CATEGORY_ID).orEmpty()
                    val categoryLabel = backStack.arguments?.getString(Screen.ListTour.ARG_CATEGORY_LABEL).orEmpty()

                    ListTourRoute(
                        categoryId = categoryId,
                        categoryLabel = categoryLabel,
                        onNavigateBack = {
                            navHostController.navigateUp()
                        },
                        onItemClick = { destination ->
                            if (destination.id.isNotBlank()) {
                                navHostController.navigate(
                                    Screen.DetailsListTour.createRoute(destinationId = destination.id)
                                )
                            }
                        },
                    )
                }

                // Detail ListTour
                composable(
                    route = Screen.DetailsListTour.route,
                    arguments = listOf(
                        navArgument(Screen.DetailsListTour.ARG_DESTINATION_ID) {
                            type = NavType.StringType
                            defaultValue = ""
                        }
                    )
                ) { backStack ->
                    val destinationId = backStack.arguments?.getString(Screen.DetailsListTour.ARG_DESTINATION_ID).orEmpty()

                    DetailsRoute(
                        destinationId = destinationId,
                        onNavigateBack = {
                            navHostController.navigateUp()
                        },
                    )
                }

                // Developer
                composable(
                    route = Screen.DeveloperProfile.route,
                ) {
                    DeveloperRoute()
                }
            }
        }
    )
}

private val routeBottomBar = listOf(
    Screen.Home.route,
    Screen.Favorite.route,
    Screen.Profile.route
)

@Composable
private fun BottomBar(
    navHostController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val currentRoute = currentRoute(navHostController).orEmpty()
    val navigationItems = listOf(
        CanopyBottomNavItem(
            id = Screen.Home.route,
            label = stringResource(id = R.string.awal),
            icon = CanopyIcons.Home,
            selectedIcon = CanopyIcons.HomeFilled,
        ),
        CanopyBottomNavItem(
            id = Screen.Favorite.route,
            label = stringResource(id = R.string.nav_favorite),
            icon = CanopyIcons.Bookmark,
            selectedIcon = CanopyIcons.BookmarkFilled,
        ),
        CanopyBottomNavItem(
            id = Screen.Profile.route,
            label = stringResource(id = R.string.nav_about),
            icon = CanopyIcons.Info,
            selectedIcon = CanopyIcons.InfoFilled,
        ),
    )

    CanopyBottomBar(
        items = navigationItems,
        selectedId = currentRoute,
        onItemSelected = { item ->
            navHostController.navigate(item.id) {
                popUpTo(navHostController.graph[Screen.Home.route].id) {
                    saveState = false
                }
                restoreState = true
                launchSingleTop = true
            }
        },
        modifier = modifier,
    )
}

@Composable
private fun currentRoute(navHostController: NavHostController): String? {
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    return navBackStackEntry?.destination?.route
}