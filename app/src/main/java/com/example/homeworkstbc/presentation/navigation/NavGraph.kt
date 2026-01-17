package com.example.homeworkstbc.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homeworkstbc.presentation.screen.home.HomeScreen
import com.example.homeworkstbc.presentation.screen.login.LoginScreen
import com.example.homeworkstbc.presentation.screen.register.RegisterScreen
import com.example.homeworkstbc.presentation.screen.start.StartScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Start,
        enterTransition = { fadeIn(animationSpec = tween(300)) },
        exitTransition = { fadeOut(animationSpec = tween(30)) }
    ) {
        composable<Start> {
            StartScreen(
                onLoginClick = { navController.navigate(Login) },
                onRegisterClick = { navController.navigate(Register) }
            )
        }

        composable<Login> {
            LoginScreen(
                onBackClick = { navController.popBackStack() },
                navigateToHome = {
                    navController.navigate(Home) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }

        composable<Register> {
            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onSignUpClick = {
                    navController.navigate(Home){
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }

        composable<Home> {
            HomeScreen()
        }
    }
}