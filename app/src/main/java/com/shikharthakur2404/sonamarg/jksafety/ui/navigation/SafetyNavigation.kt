package com.shikharthakur2404.sonamarg.jksafety.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Sos
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.PlaceholderScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.SettingsScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.SplashScreen

private data class BottomDestination(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

private val bottomDestinations = listOf(
    BottomDestination(SafetyRoute.Alerts.route, "Alerts", Icons.Default.Notifications),
    BottomDestination(SafetyRoute.Weather.route, "Weather", Icons.Default.Cloud),
    BottomDestination(SafetyRoute.Sos.route, "SOS", Icons.Default.Sos),
    BottomDestination(SafetyRoute.Checklists.route, "Checklists", Icons.Default.Checklist),
    BottomDestination(SafetyRoute.Settings.route, "Settings", Icons.Default.Settings),
)

@Composable
fun SafetyNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute != SafetyRoute.Splash.route

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomDestinations.forEach { destination ->
                        NavigationBarItem(
                            selected = currentRoute == destination.route,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = destination.icon,
                                    contentDescription = destination.label,
                                )
                            },
                            label = { Text(destination.label) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = SafetyRoute.Splash.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(SafetyRoute.Splash.route) {
                SplashScreen(onContinue = {
                    navController.navigate(SafetyRoute.Alerts.route) {
                        popUpTo(SafetyRoute.Splash.route) { inclusive = true }
                    }
                })
            }
            composable(SafetyRoute.Alerts.route) { PlaceholderScreen("Alerts") }
            composable(SafetyRoute.Weather.route) { PlaceholderScreen("Weather") }
            composable(SafetyRoute.Sos.route) { PlaceholderScreen("SOS") }
            composable(SafetyRoute.Checklists.route) { PlaceholderScreen("Checklists") }
            composable(SafetyRoute.FirstAid.route) { PlaceholderScreen("First Aid") }
            composable(SafetyRoute.Numbers.route) { PlaceholderScreen("Numbers") }
            composable(SafetyRoute.Settings.route) {
                SettingsScreen(
                    onFirstAidClick = { navController.navigate(SafetyRoute.FirstAid.route) },
                    onNumbersClick = { navController.navigate(SafetyRoute.Numbers.route) },
                    onAboutClick = { navController.navigate(SafetyRoute.About.route) },
                )
            }
            composable(SafetyRoute.About.route) { PlaceholderScreen("About") }
        }
    }
}
