package com.example.homeworkstbc.presentation.screen.my_orders.mapper

import com.example.homeworkstbc.domain.model.GetOrder
import com.example.homeworkstbc.presentation.screen.my_orders.model.Order

fun GetOrder.toPresentation() = Order(
    orderId = orderId,
    trackingNumber = trackingNumber,
    quantity = quantity,
    status = status,
    date = date,
    subtotal = subtotal
)