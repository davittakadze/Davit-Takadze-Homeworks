package com.example.homeworkstbc.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homeworkstbc.presentation.screen.login.LoginScreen
import com.example.homeworkstbc.presentation.screen.login.LoginViewModel
import com.example.homeworkstbc.presentation.screen.register.RegisterScreen
import com.example.homeworkstbc.presentation.screen.register.RegisterViewModel
import com.example.homeworkstbc.presentation.screen.register_username.RegisterUserNameScreen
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
            val viewModel: LoginViewModel = viewModel()

            LoginScreen(
                onBackClick = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable<Register> {
            val viewModel: RegisterViewModel = viewModel()

            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onNextClick = { navController.navigate(RegisterUserName) },
                viewModel = viewModel
            )
        }

        composable<RegisterUserName> {
            RegisterUserNameScreen(onBackClick = { navController.popBackStack() })
        }
    }
}