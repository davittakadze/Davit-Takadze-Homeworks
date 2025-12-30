package com.example.homeworkstbc.presentation.screen.category

sealed class CategorySideEffect {
    data class ShowError(val message: String) : CategorySideEffect()
}