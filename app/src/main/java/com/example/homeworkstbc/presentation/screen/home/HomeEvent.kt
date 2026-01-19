package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.presentation.screen.home.model.Category
import com.example.homeworkstbc.presentation.screen.home.model.Product

sealed class HomeEvent {
    data object FetchProducts: HomeEvent()
    data object FetchCategories: HomeEvent()
    data class OnCategoryClick(val category: Category): HomeEvent()
    data class OnFavoriteClick(val product: Product): HomeEvent()
}