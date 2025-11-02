package com.example.homeworkstbc.view_model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import com.example.homeworkstbc.R
import com.example.homeworkstbc.order_status.OrderItem
import com.example.homeworkstbc.order_status.Status
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class OrdersViewModel(application: Application) : AndroidViewModel(application) {

    private val _activeOrders = MutableStateFlow(
        listOf<OrderItem>(
            OrderItem(
                1,
                application.getString(R.string.lawson_chair),
                R.mipmap.chair_foreground,
                application.getString(R.string.blue_grey),
                R.color.blue_grey,
                "1",
                Status.IN_DELIVERY,
                "$120.00",
                application.getString(R.string.track_order)
            ),
            OrderItem(
                2,
                application.getString(R.string.parabolic_reflector),
                R.mipmap.reflector_foreground,
                application.getString(R.string.brown),
                R.color.brown,
                "2",
                Status.IN_DELIVERY,
                "$170.00",
                application.getString(R.string.track_order)
            ),
            OrderItem(
                3,
                application.getString(R.string.mini_wooden_table),
                R.mipmap.table_foreground,
                application.getString(R.string.brown),
                R.color.brown,
                "3",
                Status.IN_DELIVERY,
                "$165.00",
                application.getString(R.string.track_order)
            ),
        )
    )

    private val _completedOrders = MutableStateFlow(
        listOf<OrderItem>(
            OrderItem(
                1,
                application.getString(R.string.modern_windgback),
                R.mipmap.chair_black_foreground,
                application.getString(R.string.black),
                R.color.black,
                "2",
                Status.COMPLETED,
                "$280.00",
                application.getString(R.string.leave_review)
            ),
            OrderItem(
                2,
                application.getString(R.string.wooden_chair),
                R.mipmap.wooden_chair_foreground,
                application.getString(R.string.brown),
                R.color.brown,
                "3",
                Status.COMPLETED,
                "$140.00",
                application.getString(R.string.leave_review)
            ),
            OrderItem(
                3,
                application.getString(R.string.mirrorred_reflector),
                R.mipmap.black_reflector_foreground,
                application.getString(R.string.black),
                R.color.black,
                "1",
                Status.COMPLETED,
                "$90.00",
                application.getString(R.string.leave_review)
            ),
        )
    )

    val activOrders: StateFlow<List<OrderItem>> = _activeOrders
    val completedOrders: StateFlow<List<OrderItem>> = _completedOrders

    fun addReview(itemId: Int) {
        val currentList = _completedOrders.value

        val newList = currentList.map { item ->
            val newItem = if (item.id == itemId) {
                item.copy(button = "Buy Again")
            } else {
                item
            }
            newItem
        }
        _completedOrders.value = newList
    }

}