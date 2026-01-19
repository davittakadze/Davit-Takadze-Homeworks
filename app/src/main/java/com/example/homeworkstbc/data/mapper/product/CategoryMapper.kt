package com.example.homeworkstbc.data.mapper.product

import com.example.homeworkstbc.data.remote.model.product.CategoryDto
import com.example.homeworkstbc.domain.model.GetCategory

fun CategoryDto.toDomain() = GetCategory(id = id, category = category)