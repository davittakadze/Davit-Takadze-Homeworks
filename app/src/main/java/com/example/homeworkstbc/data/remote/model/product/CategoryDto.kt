package com.example.homeworkstbc.data.remote.model.product

import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto (
    val id: Int,
    val category: String
)