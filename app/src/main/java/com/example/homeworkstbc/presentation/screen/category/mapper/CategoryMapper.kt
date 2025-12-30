package com.example.homeworkstbc.presentation.screen.category.mapper

import com.example.homeworkstbc.domain.model.Category
import com.example.homeworkstbc.presentation.screen.category.model.CategoryModel

fun Category.toPresentation() : CategoryModel {
    return CategoryModel(
        id = id,
        name = name,
        depth = depth
    )
}