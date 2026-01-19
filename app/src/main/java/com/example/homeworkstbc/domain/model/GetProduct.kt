package com.example.homeworkstbc.domain.model

data class GetProduct (
    val id: Int,
    val title: String,
    val price: String,
    val image: String?,
    val categoryType: String
)