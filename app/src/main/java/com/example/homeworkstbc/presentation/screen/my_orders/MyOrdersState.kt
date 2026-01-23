package com.example.homeworkstbc.presentation.screen.my_orders

import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.screen.my_orders.model.OrderStatus

data class MyOrdersState (
    val orders: List<Order> = emptyList(),
    val filteredOrders: List<Order> = emptyList(),
    val isLoading: Boolean = false,
    val filters: List<OrderStatus> = OrderStatus.entries.toList(),
    val selectedFilter: OrderStatus = OrderStatus.PENDING,
    val isRefreshing: Boolean = false
)