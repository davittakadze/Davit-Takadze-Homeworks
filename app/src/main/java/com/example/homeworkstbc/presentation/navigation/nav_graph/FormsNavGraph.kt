package com.example.homeworkstbc.presentation.navigation.nav_graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.homeworkstbc.presentation.screen.form_field.FormsScreen
import kotlinx.serialization.Serializable

@Serializable data object FormsRoute

fun NavGraphBuilder.formsNavGraph() {
    composable<FormsRoute> {
        FormsScreen()
    }
}