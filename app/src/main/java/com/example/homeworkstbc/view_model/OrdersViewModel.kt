package com.example.homeworkstbc.view_model

import androidx.lifecycle.ViewModel
import com.example.homeworkstbc.filter.FilterItem
import com.example.homeworkstbc.order.OrderItem
import com.example.homeworkstbc.order.Status
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class OrdersViewModel : ViewModel() {
    private val _filtersList = MutableStateFlow(
        listOf<FilterItem>(
            FilterItem(1, "Pending", true),
            FilterItem(2, "Delivered"),
            FilterItem(3, "Cancelled"),
        )
    )

    private val _orders = MutableStateFlow(
        listOf<OrderItem>(
            OrderItem(1, "Order #1524", "IK287368838", "2", Status.PENDING, 1620864000000, "$110"),
            OrderItem(2, "Order #1524", "IK2873218897", "3", Status.PENDING, 1620777600000, "$230"),
            OrderItem(3, "Order #1524", "IK237368820", "5", Status.PENDING, 1620604800000, "$490"),
            OrderItem(
                4,
                "Order #1514",
                "IK987362341",
                "2",
                Status.PENDING,
                1620864000000,
                "$110"
            ),
            OrderItem(
                5,
                "Order #1679",
                "IK3873218890",
                "3",
                Status.PENDING,
                1620777600000,
                "$450"
            ),
            OrderItem(
                6,
                "Order #1671",
                "IK237368881",
                "3",
                Status.PENDING,
                1620604800000,
                "$400"
            ),
            OrderItem(7, "Order #1829", "IK287368831", "2", Status.PENDING, 1620604800000, "$210"),
            OrderItem(
                8,
                "Order #1824",
                "IK2882918812",
                "3",
                Status.PENDING,
                1620604800000,
                "$120"
            ),
        )
    )

    val orders: StateFlow<List<OrderItem>> = _orders
    val filtersList: StateFlow<List<FilterItem>> = _filtersList

    fun toggleSelect(itemId: Int) {
        val currentList = _filtersList.value
        val newList = currentList.map { item ->
            val newItem = if (item.id == itemId) {
                item.copy(isSelected = true)
            } else {
                item.copy(isSelected = false)
            }
            newItem
        }

        _filtersList.value = newList
    }

    fun getFilteredOrders(): List<OrderItem> {
        val selectedFilter = _filtersList.value.firstOrNull { it.isSelected }

        return when (selectedFilter?.text) {
            "Pending" -> _orders.value.filter { it.status == Status.PENDING }
            "Delivered" -> _orders.value.filter { it.status == Status.DELIVERED }
            "Cancelled" -> _orders.value.filter { it.status == Status.CANCELED }
            else -> _orders.value
        }
    }

    fun changeStatus(itemId: Int, status: Status) {
        val currentList = _orders.value
        val newList = currentList.map { item ->
            val newItem = if (item.id == itemId) {
                item.copy(status = status)
            } else {
                item
            }
            newItem
        }
        _orders.value = newList
    }
}