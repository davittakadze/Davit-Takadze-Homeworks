package com.example.homeworkstbc.presentation.screen.details

import com.example.homeworkstbc.presentation.screen.details.ingredient.model.RecipeDetailsModel

sealed class DetailsSideEffect {
    data object ShowError : DetailsSideEffect()
    data class ShowRecipeDetails(val recipeDetails: RecipeDetailsModel) : DetailsSideEffect()
}