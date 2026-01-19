package com.example.homeworkstbc.presentation.screen.home.mapper

import com.example.homeworkstbc.domain.model.GetProduct
import com.example.homeworkstbc.presentation.screen.home.model.Product

fun GetProduct.toPresentation() : Product {
    return Product(
        id = id,
        title = title,
        price = price,
        image = image,
        categoryType = categoryType
    )
}