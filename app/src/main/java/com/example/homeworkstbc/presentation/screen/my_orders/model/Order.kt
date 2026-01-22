package com.example.homeworkstbc.presentation.screen.my_orders.model

data class Order (
    val orderId: Int,
    val trackingNumber: String,
    val quantity: Int,
    val status: String,
    val date: Long,
    val subtotal: Int
)