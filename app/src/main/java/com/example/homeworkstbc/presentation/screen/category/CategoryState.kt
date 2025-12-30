package com.example.homeworkstbc.presentation.screen.category

import com.example.homeworkstbc.presentation.screen.category.model.CategoryModel

data class CategoryState(
    val isLoading: Boolean = false,
    val categories: List<CategoryModel> = emptyList(),
    val searchQuery: String = ""
)