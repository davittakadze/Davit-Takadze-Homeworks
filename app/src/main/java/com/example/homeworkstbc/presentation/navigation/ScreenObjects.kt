package com.example.homeworkstbc.presentation.navigation

import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import kotlinx.serialization.Serializable

@Serializable object MyOrdersRoute
@Serializable
data class DetailsRoute(val order: Order)