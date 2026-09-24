package com.template.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.template.ui.screen.splash.SplashScreen

@Composable
internal fun AppNavHost(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.Splash,
    ) {
        composable<AppDestination.Splash> {
            SplashScreen()
        }
    }
}
