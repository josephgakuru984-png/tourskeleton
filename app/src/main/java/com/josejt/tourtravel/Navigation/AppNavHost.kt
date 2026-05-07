package com.josejt.tourtravel.Navigation



import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable



@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {

        composable(Routes.SPLASH) {
            Splash(navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.SIGNUP) {
            SignupScreen(navController)
        }

        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable(Routes.PROFILE) {
            ProfileScreen(navController)
        }

        composable(Routes.ABOUT) {
            About(navController)
        }
    }
}

@Composable
fun About(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun ProfileScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun HomeScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun SignupScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun LoginScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun Splash(x0: NavHostController) {
    TODO("Not yet implemented")
}