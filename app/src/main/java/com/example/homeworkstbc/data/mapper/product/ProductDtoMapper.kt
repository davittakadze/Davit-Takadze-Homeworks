package com.example.homeworkstbc.data.mapper.product

import com.example.homeworkstbc.data.remote.model.product.ProductDto
import com.example.homeworkstbc.domain.model.GetProduct

fun ProductDto.toDomain() = GetProduct(
    id = id,
    title = title,
    price = price,
    image = image,
    categoryType = categoryType
)
