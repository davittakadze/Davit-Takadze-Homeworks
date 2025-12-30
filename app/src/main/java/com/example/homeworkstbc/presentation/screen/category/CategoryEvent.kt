package com.example.homeworkstbc.presentation.screen.category

sealed class CategoryEvent {
    data class SearchQueryChanged(val query: String) : CategoryEvent()
}