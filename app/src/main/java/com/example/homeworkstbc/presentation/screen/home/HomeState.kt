package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.presentation.screen.home.model.Category
import com.example.homeworkstbc.presentation.screen.home.model.Product

data class HomeState (
    val items: List<Product> = emptyList(),
    val categories: List<Category> = emptyList(),
    val filteredItems: List<Product> = emptyList(),
    val loader: Boolean = false,
    var isFavorite: Boolean = false
)