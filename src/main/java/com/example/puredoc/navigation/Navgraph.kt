package com.example.puredoc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.puredoc.screens.Home.HomeScreen
import com.example.puredoc.screens.Splash.SplashScreen

sealed class Screen(val route: String) {

    object SplashScreen : Screen("splash_screen")
    object HomeScreen : Screen("home_screen")

}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.SplashScreen.route
    ) {
        composable(Screen.SplashScreen.route) {
            SplashScreen {
                navController.navigate(Screen.HomeScreen.route) {
                    popUpTo(Screen.SplashScreen.route) {
                        inclusive = true
                    }
                }
            }
        }

        composable(Screen.HomeScreen.route) { HomeScreen() }
    }

}