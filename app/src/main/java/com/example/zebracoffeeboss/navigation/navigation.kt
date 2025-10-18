package com.example.zebracoffeeboss.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.zebracoffeeboss.presentation.MainScreen
import com.example.zebracoffeeboss.presentation.loginScreen.LoginScreen
import com.example.zebracoffeeboss.presentation.loginScreen.LoginViewModel
import com.example.zebracoffeeboss.ui.theme.ZebraCoffeeBossTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainNavGraph() {
    val navController = rememberNavController()
    val navigateToMainScreen = {
        navController.navigate(Routes.MAIN_SCREEN.route) {
            popUpTo(Routes.LOGIN_SCREEN.route) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    val loginViewModel = koinViewModel<LoginViewModel>()

    ZebraCoffeeBossTheme {
        NavHost(
            navController = navController,
            startDestination = Routes.LOGIN_SCREEN.route,
        ) {
            composable(Routes.LOGIN_SCREEN.route) {
                LoginScreen(loginViewModel, navigateToMainScreen)
            }

            composable(Routes.MAIN_SCREEN.route){
                MainScreen()
            }
        }
    }
}


enum class Routes(val route: String) {
    LOGIN_SCREEN("login"),
    MAIN_SCREEN("mainScreen")
}
