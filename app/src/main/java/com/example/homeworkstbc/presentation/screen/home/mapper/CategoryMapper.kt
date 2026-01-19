package com.example.homeworkstbc.presentation.screen.home.mapper

import com.example.homeworkstbc.domain.model.GetCategory
import com.example.homeworkstbc.presentation.screen.home.model.Category

fun GetCategory.toPresentation() = Category(id = id, category = category)