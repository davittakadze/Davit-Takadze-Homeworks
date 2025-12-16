package com.example.homeworkstbc.presentation.screen.addRecipe

sealed interface AddRecipeSideEffect {
    data object SaveSuccess : AddRecipeSideEffect
    data class ShowError(val message: String) : AddRecipeSideEffect
}