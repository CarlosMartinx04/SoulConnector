package com.explicyt.soulconnector.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.explicyt.soulconnector.ui.screens.home.HomeScreen
import com.explicyt.soulconnector.ui.screens.landing.LandingScreen
import com.explicyt.soulconnector.ui.screens.login.LoginScreen
import com.explicyt.soulconnector.ui.screens.register.RegisterScreen
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AppNavGraph() {
    val navController: NavHostController = rememberNavController();

    val startDestination = remember {
        if(FirebaseAuth.getInstance().currentUser != null)
            Home else Landing
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Landing> {
            LandingScreen(
                onNavigateToLogin = { navController.navigate(Login) },
                onNavigateToRegister = { navController.navigate(Register) },
            )
        }
        composable<Login> {
            LoginScreen(
                onNavigateToLanding  = { navController.popBackStack() },
                onNavigateToRegister = { navController.navigate(Register) },
                onNavigateToHome     = {
                    navController.navigate(Home) {
                        popUpTo(Landing) { inclusive = true }
                    }
                }
            )
        }

        composable<Register> {
            RegisterScreen(
                onNavigateToLanding = { navController.popBackStack() },
                onNavigateToHome = {
                    navController.navigate(Home) {
                        popUpTo(Landing) { inclusive = true }
                    }
                }
            )
        }

        composable<Home> {
            HomeScreen(
                onNavigateToLanding = {
                    navController.navigate(Landing) {
                        popUpTo(Home) { inclusive = true }
                    }
                }
            )
        }

    }
}