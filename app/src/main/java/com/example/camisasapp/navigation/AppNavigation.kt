package com.example.camisasapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.camisasapp.ui.camisas.CamisasScreen
import com.example.camisasapp.ui.login.LoginScreen

// Definimos las rutas como objetos para evitar errores de tipeo
sealed class AppScreens(val route: String) {
    object LoginScreen : AppScreens("login_screen")
    object CamisasScreen : AppScreens("camisas_screen")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreens.LoginScreen.route
    ) {
        composable(AppScreens.LoginScreen.route) {
            LoginScreen(navController = navController)
        }
        composable(AppScreens.CamisasScreen.route) {
            CamisasScreen(navController = navController)
        }
    }
}
