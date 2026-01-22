package com.example.homeworkstbc.presentation.screen.my_orders

import com.example.homeworkstbc.presentation.screen.my_orders.model.OrderStatus

sealed class MyOrdersEvent {
    data object GetOrders : MyOrdersEvent()
    data class OnFilterClick(val status: OrderStatus) : MyOrdersEvent()
}