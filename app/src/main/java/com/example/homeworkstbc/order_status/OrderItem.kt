package com.example.homeworkstbc.order_status

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes

data class OrderItem(
    val id: Int,
    val productName: String,
    @DrawableRes
    val image: Int,
    val colorName: String,
    @ColorRes
    val colorRes: Int,
    val quantity: String,
    val status: Status,
    val price: String,
    val button: String
)