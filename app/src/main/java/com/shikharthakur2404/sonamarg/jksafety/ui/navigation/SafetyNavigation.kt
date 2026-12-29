package com.shikharthakur2404.sonamarg.jksafety.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Numbers
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Sos
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.AboutScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.AlertsScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.ChecklistScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.FirstAidScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.NumbersScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.SettingsScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.SettingsViewModel
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.SosScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.SplashScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.screens.WeatherScreen
import com.shikharthakur2404.sonamarg.jksafety.ui.theme.SafetyTheme

private data class Destination(
    val route: SafetyRoute,
    val label: String,
    val icon: ImageVector,
)

private val destinations = listOf(
    Destination(SafetyRoute.Alerts, "Alerts", Icons.Default.Notifications),
    Destination(SafetyRoute.Weather, "Weather", Icons.Default.Cloud),
    Destination(SafetyRoute.Sos, "SOS", Icons.Default.Sos),
    Destination(SafetyRoute.Checklists, "Checklist", Icons.Default.Checklist),
    Destination(SafetyRoute.Settings, "Settings", Icons.Default.Settings),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyNavigation() {
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val darkMode by settingsViewModel.darkMode.collectAsStateWithLifecycle()
    SafetyTheme(darkTheme = darkMode) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val isSplash = currentRoute == SafetyRoute.Splash.route
        val title = when (currentRoute) {
            SafetyRoute.Splash.route -> "Sonamarg: J&K Snow Safety"
            SafetyRoute.Alerts.route -> "Alerts"
            SafetyRoute.Weather.route -> "Weather"
            SafetyRoute.Sos.route -> "Emergency help"
            SafetyRoute.Checklists.route -> "Checklist"
            SafetyRoute.FirstAid.route -> "First aid"
            SafetyRoute.Numbers.route -> "Emergency numbers"
            SafetyRoute.Settings.route -> "Settings"
            SafetyRoute.About.route -> "About"
            else -> "Sonamarg"
        }
        val isTopLevel = destinations.any { it.route.route == currentRoute }
        val canNavigateBack =
            !isSplash && !isTopLevel && navController.previousBackStackEntry != null

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val expanded = maxWidth >= 600.dp
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(title) },
                        navigationIcon = {
                            if (canNavigateBack) {
                                IconButton(onClick = { navController.popBackStack() }) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Navigate back",
                                    )
                                }
                            }
                        },
                        colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                        ),
                    )
                },
                bottomBar = {
                    if (!expanded && !isSplash) {
                        NavigationBar {
                            destinations.forEach { destination ->
                                NavigationBarItem(
                                    selected = currentRoute == destination.route.route,
                                    onClick = { navController.navigateTo(destination.route) },
                                    icon = {
                                        Icon(
                                            destination.icon,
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
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    if (expanded && !isSplash) {
                        NavigationRail {
                            destinations.forEach { destination ->
                                NavigationRailItem(
                                    selected = currentRoute == destination.route.route,
                                    onClick = { navController.navigateTo(destination.route) },
                                    icon = {
                                        Icon(
                                            destination.icon,
                                            contentDescription = destination.label,
                                        )
                                    },
                                    label = { Text(destination.label) },
                                    alwaysShowLabel = true,
                                )
                            }
                        }
                    }
                    NavHost(
                        navController = navController,
                        startDestination = SafetyRoute.Splash.route,
                        modifier = Modifier.weight(1f),
                    ) {
                        composable(SafetyRoute.Splash.route) {
                            SplashScreen(onContinue = {
                                navController.navigate(SafetyRoute.Alerts.route) {
                                    popUpTo(SafetyRoute.Splash.route) { inclusive = true }
                                }
                            })
                        }
                        composable(SafetyRoute.Alerts.route) { AlertsScreen() }
                        composable(SafetyRoute.Weather.route) { WeatherScreen() }
                        composable(SafetyRoute.Sos.route) { SosScreen() }
                        composable(SafetyRoute.Checklists.route) { ChecklistScreen() }
                        composable(SafetyRoute.FirstAid.route) { FirstAidScreen() }
                        composable(SafetyRoute.Numbers.route) { NumbersScreen() }
                        composable(SafetyRoute.Settings.route) {
                            SettingsScreen(
                                darkMode = darkMode,
                                onDarkModeChange = settingsViewModel::setDarkMode,
                                onFirstAidClick = { navController.navigate(SafetyRoute.FirstAid.route) },
                                onNumbersClick = { navController.navigate(SafetyRoute.Numbers.route) },
                                onAboutClick = { navController.navigate(SafetyRoute.About.route) },
                            )
                        }
                        composable(SafetyRoute.About.route) { AboutScreen() }
                    }
                }
            }
        }
    }
}

private fun androidx.navigation.NavHostController.navigateTo(destination: SafetyRoute) {
    navigate(destination.route) {
        popUpTo(SafetyRoute.Alerts.route) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
