package com.example.finanticaapp.naviagtion

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.finanticaapp.screens.add_card.AddCards
import com.example.finanticaapp.screens.add_transaction.TransactionScreen
import com.example.finanticaapp.screens.all_bills.AllBillsScreen
import com.example.finanticaapp.screens.analytics.AnalyticsScreen
import com.example.finanticaapp.screens.cards_screen.CardsScreen
import com.example.finanticaapp.screens.home.HomeScreen
import com.example.finanticaapp.screens.security_pin.SecurityPinScreen
import com.example.finanticaapp.screens.settings.SettingsScreen

private val topLevelRoutes = setOf(
    Routes.HOME,
    Routes.CARD,
    Routes.ANALYTICS
)

/**
 * Безопасный переход на экран: блокирует повторное открытие при быстром двойном нажатии.
 */
fun NavHostController.navigateSingleTop(route: String) {
    if (currentBackStackEntry?.lifecycle?.currentState != Lifecycle.State.RESUMED) return
    if (currentDestination?.route == route) return
    navigate(route) {
        launchSingleTop = true
    }
}

/**
 * Безопасный возврат назад: не позволяет закрыть стартовый экран при двойном тапе по стрелке Back.
 */
fun NavHostController.safePopBackStack() {
    if (currentBackStackEntry?.lifecycle?.currentState != Lifecycle.State.RESUMED) return
    if (previousBackStackEntry != null) {
        popBackStack()
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        enterTransition = {
            val isTabSwitch = initialState.destination.route in topLevelRoutes &&
                targetState.destination.route in topLevelRoutes
            if (isTabSwitch) {
                fadeIn(animationSpec = tween(180))
            } else {
                slideInHorizontally(animationSpec = tween(240)) { it }
            }
        },
        exitTransition = {
            val isTabSwitch = initialState.destination.route in topLevelRoutes &&
                targetState.destination.route in topLevelRoutes
            if (isTabSwitch) {
                fadeOut(animationSpec = tween(180))
            } else {
                slideOutHorizontally(animationSpec = tween(240)) { -it / 4 }
            }
        },
        popEnterTransition = {
            val isTabSwitch = initialState.destination.route in topLevelRoutes &&
                targetState.destination.route in topLevelRoutes
            if (isTabSwitch) {
                fadeIn(animationSpec = tween(180))
            } else {
                slideInHorizontally(animationSpec = tween(240)) { -it / 4 }
            }
        },
        popExitTransition = {
            val isTabSwitch = initialState.destination.route in topLevelRoutes &&
                targetState.destination.route in topLevelRoutes
            if (isTabSwitch) {
                fadeOut(animationSpec = tween(180))
            } else {
                slideOutHorizontally(animationSpec = tween(240)) { it }
            }
        },
        // Переопределяем стандартный Predictive Back из Navigation 2.10 (который сжимал экран до 0.7f в квадрат)
        predictivePopEnterTransition = { _ ->
            EnterTransition.None
        },
        predictivePopExitTransition = { swipeEdge ->
            // 0 = свайп с левого края (уезжает вправо), 1 = с правого края (уезжает влево)
            val direction = if (swipeEdge == 0) 1 else -1
            slideOutHorizontally(animationSpec = tween(240)) { fullWidth -> fullWidth * direction }
        }
    ) {
        composable(Routes.HOME) { HomeScreen(navController) }
        composable(Routes.CARD) { CardsScreen(navController) }
        composable(Routes.ANALYTICS) { AnalyticsScreen(navController) }
        composable(Routes.TRANSACTION) { TransactionScreen(navController) }
        composable(Routes.SETTINGS) { SettingsScreen(navController) }
        composable(Routes.ALL_BILLS) { AllBillsScreen(navController) }
        composable(Routes.ADD_CARD_SCREEN) { AddCards(navController) }
        composable(Routes.SECURITY_PIN) { SecurityPinScreen(navController) }
    }
}
