package com.example.homeworkstbc.presentation.navigation.nav_graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.homeworkstbc.presentation.screen.feed.FeedScreen
import kotlinx.serialization.Serializable

@Serializable data object FeedRoute

fun NavGraphBuilder.feedNavGraph() {
    composable<FeedRoute> {
        FeedScreen()
    }
}