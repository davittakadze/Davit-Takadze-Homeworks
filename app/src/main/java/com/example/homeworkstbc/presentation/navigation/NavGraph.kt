package com.example.homeworkstbc.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.homeworkstbc.presentation.screen.chat.ChatScreen

@Composable
fun AppNavigation(
    modifier: Modifier,
    navController: NavHostController,
    snackBarHostState: SnackbarHostState
) {

    NavHost(
        navController = navController,
        startDestination = ChatsRoute,
        modifier = modifier,
        enterTransition = { fadeIn(animationSpec = tween(300)) },
        exitTransition = { fadeOut(animationSpec = tween(30)) }
    ) {
        composable<ChatsRoute> {
            ChatScreen(
                snackBarHostState = snackBarHostState
            )
        }
    }
}