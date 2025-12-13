package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.presentation.screen.home.recipe.RecipeModel

sealed class HomeSideEffect {
    data object NavigateToAuth: HomeSideEffect()
    data class ShowError(val message: String): HomeSideEffect()
    data class ShowRecipes(val data: List<RecipeModel>): HomeSideEffect()
}