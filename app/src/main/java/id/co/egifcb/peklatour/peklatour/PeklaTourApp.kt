package id.co.egifcb.peklatour.peklatour

import android.content.Context
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBottomBar
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyBottomNavItem
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyHorizontalDivider
import id.co.egifcb.peklatour.peklatour.core.designsystem.components.CanopyText
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.CanopyIcons
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Home
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.HomeFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Order
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.OrderFilled
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.Profile
import id.co.egifcb.peklatour.peklatour.core.designsystem.icon.ProfileFilled
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.get
import androidx.navigation.navArgument
import com.google.gson.Gson
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.Order
import id.co.egifcb.peklatour.peklatour.data.repository.tour.model.TourList
import id.co.egifcb.peklatour.peklatour.navigation.Screen
import id.co.egifcb.peklatour.peklatour.ui.auth.login.LoginRoute
import id.co.egifcb.peklatour.peklatour.ui.auth.register.RegisterRoute
import id.co.egifcb.peklatour.peklatour.ui.developer.DeveloperRoute
import id.co.egifcb.peklatour.peklatour.ui.home.HomeRoute
import id.co.egifcb.peklatour.peklatour.ui.listtour.ListTourRoute
import id.co.egifcb.peklatour.peklatour.ui.listtour.details.DetailsRoute
import id.co.egifcb.peklatour.peklatour.ui.order.OrderRoute
import id.co.egifcb.peklatour.peklatour.ui.profile.ProfileRoute
import id.co.egifcb.peklatour.peklatour.ui.splashscreen.SplashRoute
import id.co.egifcb.peklatour.peklatour.core.designsystem.theme.CanopyTheme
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
        topBar = {
            if (currentRoute == Screen.Home.route) {
                HomeTopBar()
            } else if (routeBottomBar.contains(currentRoute)) {
                TopBar(
                    navHostController = navHostController
                )
            } else if (currentRoute != Screen.Splash.route) {
                val context = LocalContext.current

                TopBarContent(
                    title = titleTopAppBar(
                        route = currentRoute.toString(),
                        context = context
                    ),
                    navigationOnClick = {
                        navHostController.navigateUp()
                    }
                )
            }
        },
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
                                "listTour/${category.name}"
                            )
                        }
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
                        navArgument("type") {
                            type = NavType.StringType
                            defaultValue = ""
                        }
                    )
                ) { backStack ->
                    val value = backStack.arguments?.getString("type") ?: ""

                    ListTourRoute(
                        tourType = value,
                        onItemClick = { tourList ->
                            val json = Uri.encode(Gson().toJson(tourList))
                            navHostController.navigate(
                                "detailListTour/$json"
                            )
                        }
                    )
                }

                // Detail ListTour
                composable(
                    route = Screen.DetailsListTour.route,
                    arguments = listOf(
                        navArgument("data") {
                            type = NavType.StringType
                        }
                    )
                ) { backStack ->
                    val value = backStack.arguments?.getString("data")
                    val tourList = Gson().fromJson(value, TourList::class.java)

                    DetailsRoute(
                        tourList = tourList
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
    Screen.Order.route,
    Screen.Profile.route
)

private fun titleTopAppBar(context: Context, route: String) = when (route) {
    Screen.Login.route -> context.getString(R.string.login_pekla_tour)
    Screen.DetailOrder.route -> context.getString(R.string.ticket_tour)
    Screen.ListTour.route -> context.getString(R.string.list_tour)
    Screen.DetailsListTour.route -> context.getString(R.string.detail_tour)
    Screen.DeveloperProfile.route -> "Developer Profile"
    else -> "Belum Ada"
}

@Composable
private fun HomeTopBar(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(CanopyTheme.colors.background),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = CanopyTheme.spacing.pageMargin,
                    vertical = CanopyTheme.spacing.gutterMd,
                ),
            horizontalArrangement = Arrangement.spacedBy(CanopyTheme.spacing.gutterMd),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CanopyTheme.shapes.md)
                    .background(CanopyTheme.colors.surfaceContainerLowest)
                    .border(
                        border = BorderStroke(
                            width = CanopyTheme.elevation.borderWidth,
                            color = CanopyTheme.colors.outlineVariant.copy(alpha = 0.7f),
                        ),
                        shape = CanopyTheme.shapes.md,
                    )
                    .padding(4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_icon),
                    contentDescription = stringResource(id = R.string.app_name),
                    modifier = Modifier.size(36.dp),
                )
            }

            Column {
                CanopyText(
                    text = stringResource(id = R.string.app_name).uppercase(),
                    style = CanopyTheme.typography.titleLg,
                    color = CanopyTheme.colors.primary,
                    maxLines = 1,
                )
                CanopyText(
                    text = stringResource(id = R.string.splash_subtitle),
                    style = CanopyTheme.typography.bodyMd,
                    color = CanopyTheme.colors.onSurfaceVariant,
                    maxLines = 1,
                )
            }
        }
        CanopyHorizontalDivider()
    }
}

@Composable
fun TopBar(
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        modifier = modifier,
        backgroundColor = Color.White
    ) {
        val title = when (currentRoute(navHostController)) {
            Screen.Home.route -> {
                stringResource(id = R.string.app_name)
            }

            Screen.Order.route -> {
                stringResource(id = R.string.pesanan)
            }

            else -> {
                stringResource(id = R.string.akun_saya)
            }
        }

        Text(
            text = title.uppercase(),
            style = CanopyTheme.typography.titleMd,
            color = CanopyTheme.colors.primary,
            textAlign = TextAlign.Center,
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
        )
    }
}

@Composable
fun TopBarContent(
    title: String,
    navigationOnClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        modifier = modifier
            .fillMaxWidth(),
        title = {
            Text(
                text = title,
                style = CanopyTheme.typography.titleMd,
                color = Color.White,
                fontSize = 18.sp,
                modifier = Modifier
                    .fillMaxWidth()
            )
        },
        navigationIcon = {
            IconButton(onClick = navigationOnClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
            }
        },
        backgroundColor = CanopyTheme.colors.primary
    )
}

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
            id = Screen.Order.route,
            label = stringResource(id = R.string.pesanan),
            icon = CanopyIcons.Order,
            selectedIcon = CanopyIcons.OrderFilled,
        ),
        CanopyBottomNavItem(
            id = Screen.Profile.route,
            label = stringResource(id = R.string.akun_saya),
            icon = CanopyIcons.Profile,
            selectedIcon = CanopyIcons.ProfileFilled,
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