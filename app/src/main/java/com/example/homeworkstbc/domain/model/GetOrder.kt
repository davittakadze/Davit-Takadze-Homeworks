package com.example.homeworkstbc.domain.model

data class GetOrder (
    val orderId: Int,
    val trackingNumber: String,
    val quantity: Int,
    val status: String,
    val date: Long,
    val subtotal: Int
)