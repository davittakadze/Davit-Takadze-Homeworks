package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ResponseCategoryDto (
    val id: String,
    val name: String,
    val children: List<ResponseCategoryDto>?
)