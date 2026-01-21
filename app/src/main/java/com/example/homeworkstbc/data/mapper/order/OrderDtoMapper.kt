package com.example.homeworkstbc.data.mapper.order

import com.example.homeworkstbc.data.remote.model.OrderDto
import com.example.homeworkstbc.domain.model.GetOrder

fun OrderDto.toDomain() = GetOrder(
    orderId = orderId,
    trackingNumber = trackingNumber,
    quantity = quantity,
    status = status,
    date = date,
    subtotal = subtotal
)
