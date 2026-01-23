package com.example.homeworkstbc.presentation.screen.my_orders

import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.screen.my_orders.model.OrderStatus

sealed class MyOrdersEvent {
    data class GetOrders(val isRefreshing: Boolean = false) : MyOrdersEvent()
    data class OnFilterClick(val status: OrderStatus, val orders: List<Order>) : MyOrdersEvent()
    data class OnDetailsClick(val order: Order) : MyOrdersEvent()
    data class UpdateOrderStatus(val orderId: Int, val newStatus: String) : MyOrdersEvent()
}