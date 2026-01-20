package com.example.homeworkstbc.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homeworkstbc.presentation.navigation.BottomBar
import com.example.homeworkstbc.presentation.navigation.Home
import com.example.homeworkstbc.presentation.navigation.Main
import com.example.homeworkstbc.presentation.navigation.Profile
import com.example.homeworkstbc.presentation.navigation.Start
import com.example.homeworkstbc.presentation.screen.home.HomeScreen
import com.example.homeworkstbc.presentation.screen.profile.ProfileScreen
import com.example.homeworkstbc.presentation.theme.AppBg
@Composable
fun MainScreen(globalNavController: NavHostController) {
    val localNavController = rememberNavController()

    Scaffold(
        containerColor = AppBg,
        bottomBar = { BottomBar(navController = localNavController) }
    ) { innerPadding ->
        NavHost(
            navController = localNavController,
            startDestination = Home,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Home> { HomeScreen() }
            composable<Profile> {
                ProfileScreen(
                    onLogoutClick = {
                        globalNavController.navigate(Start) {
                            popUpTo(Main) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}