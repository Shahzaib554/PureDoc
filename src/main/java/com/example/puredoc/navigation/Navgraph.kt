package com.example.puredoc.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.puredoc.screens.Home.HomeScreen
import com.example.puredoc.screens.Splash.SplashScreen // This is your custom splash
import com.example.puredoc.screens.File.File
import com.example.puredoc.screens.Tools.Tools
import com.example.puredoc.screens.Setting.Setting
import com.example.puredoc.ui.components.BottomNavBar

sealed class Screen(val route: String, val title: String) {
    object SplashScreen : Screen("splash_screen", "Splash")
    object Home : Screen("home_screen", "Home")
    object File : Screen("file_screen", "Files")
    object Tools : Screen("tools_screen", "Tools")
    object Settings : Screen("settings_screen", "Settings")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.SplashScreen.route // Starts with your custom splash
    ) {
        // Splash screen (no bottom bar)
        composable(Screen.SplashScreen.route) { // Defines the route for your custom splash
            SplashScreen {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.SplashScreen.route) { inclusive = true }
                }
            }
        }

        // All main screens with bottom bar
        composable(Screen.Home.route) {
            Scaffold(
                bottomBar = { BottomNavBar(navController = navController) }
            ) { innerPadding ->
                HomeScreen(modifier = Modifier.padding(innerPadding))
            }
        }
        composable(Screen.File.route) {
            Scaffold(
                bottomBar = { BottomNavBar(navController = navController) }
            ) { innerPadding ->
                File(modifier = Modifier.padding(innerPadding))
            }
        }
        composable(Screen.Tools.route) {
            Scaffold(
                bottomBar = { BottomNavBar(navController = navController) }
            ) { innerPadding ->
                Tools(modifier = Modifier.padding(innerPadding))
            }
        }
        composable(Screen.Settings.route) {
            Scaffold(
                bottomBar = { BottomNavBar(navController = navController) }
            ) { innerPadding ->
                Setting(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}
