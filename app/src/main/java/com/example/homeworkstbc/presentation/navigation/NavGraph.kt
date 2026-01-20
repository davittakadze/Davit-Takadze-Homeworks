package com.example.homeworkstbc.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homeworkstbc.presentation.MainScreen
import com.example.homeworkstbc.presentation.screen.home.HomeScreen
import com.example.homeworkstbc.presentation.screen.login.LoginScreen
import com.example.homeworkstbc.presentation.screen.profile.ProfileScreen
import com.example.homeworkstbc.presentation.screen.register.RegisterScreen
import com.example.homeworkstbc.presentation.screen.splash.SplashScreen
import com.example.homeworkstbc.presentation.screen.start.StartScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Splash,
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
                    navController.navigate(Main) {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }

        composable<Register> {
            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onSignUpClick = {
                    navController.navigate(Main){
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }

        composable<Home> {
            HomeScreen()
        }

        composable<Profile> {
            ProfileScreen(
                onLogoutClick = {
                    navController.navigate(Start) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable<Main> {
            MainScreen(navController)
        }

        composable<Splash> {
            SplashScreen(
                navigateToHome = {
                    navController.navigate(Main) {
                        popUpTo(Splash) { inclusive = true }
                    }
                },
                navigateToStart = {
                    navController.navigate(Start) {
                        popUpTo(Splash) { inclusive = true }
                    }
                }
            )
        }
    }
}