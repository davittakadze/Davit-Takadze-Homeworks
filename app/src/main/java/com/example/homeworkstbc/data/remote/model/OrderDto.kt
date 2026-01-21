package com.example.homeworkstbc.data.remote.model

data class OrderDto(
    val orderId: Int,
    val trackingNumber: String,
    val quantity: Int,
    val status: String,
    val date: Long,
    val subtotal: Int
)