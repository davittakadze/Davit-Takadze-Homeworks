package com.example.homeworkstbc.presentation.screen.favorite

import com.example.homeworkstbc.presentation.screen.home.model.RecipeModel

sealed interface FavoriteEvent {
    data object LoadFavorites: FavoriteEvent
}