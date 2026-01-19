package com.example.homeworkstbc.data.remote.model.product

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto (
    val id: Int,
    val title: String,
    val price: String,
    val image: String?,
    val categoryType: String
)