package com.example.homeworkstbc.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomBarScreen<T>(val route: T, val title: String, val icon: ImageVector) {
    object HomeRoute :
        BottomBarScreen<Home>(route = Home, title = "Home", icon = Icons.Default.Home)

    object ProfileRoute :
        BottomBarScreen<Profile>(route = Profile, title = "Profile", icon = Icons.Default.Person)
}