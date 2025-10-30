package com.example.homeworkstbc.order
data class OrderItem (
    val id: Int,
    val Order: String,
    val tacking_number: String,
    val quanlity: String,
    val status: Status,
    val date: Long,
    val price: String
)