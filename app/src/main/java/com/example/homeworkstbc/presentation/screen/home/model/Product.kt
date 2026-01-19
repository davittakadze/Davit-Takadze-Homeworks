package com.example.homeworkstbc.presentation.screen.home.model

data class Product (
    val id: Int,
    val title: String,
    val price: String,
    val image: String?,
    val categoryType: String,
    val isSelected: Boolean = false
)