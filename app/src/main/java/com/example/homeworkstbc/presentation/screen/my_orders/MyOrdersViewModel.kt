package com.example.homeworkstbc.presentation.screen.my_orders

import android.util.Log
import androidx.compose.ui.text.toUpperCase
import com.example.homeworkstbc.domain.model.GetOrder
import com.example.homeworkstbc.domain.usecase.GetOrdersUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.my_orders.mapper.toPresentation
import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.screen.my_orders.model.OrderStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class MyOrdersViewModel @Inject constructor(private val getOrdersUseCase: GetOrdersUseCase) :
    BaseViewModel<MyOrdersState, MyOrdersEvent, MyOrdersSideEffect>(MyOrdersState()) {

    override fun onEvent(event: MyOrdersEvent) {
        when (event) {
            is MyOrdersEvent.GetOrders -> getOrders()
            is MyOrdersEvent.OnFilterClick -> onFilterClick(event.status, event.orders)
            is MyOrdersEvent.OnDetailsClick -> {}
            is MyOrdersEvent.UpdateOrderStatus -> updateOrderStatus(event.orderId, event.newStatus)
        }
    }

    private fun updateOrderStatus(orderId: Int, newStatus: String) {
        val updatedOrders = state.value.orders.map {
            if (it.orderId == orderId) it.copy(status = newStatus) else it
        }

        updateState { it.copy(orders = updatedOrders) }

        onFilterClick(state.value.selectedFilter, updatedOrders)
    }

    private fun onFilterClick(status: OrderStatus, orders: List<Order>) {
        val filteredOrders =
            orders.filter { it.status.equals(status.displayName, ignoreCase = true) }

        updateState { it.copy(filteredOrders = filteredOrders, selectedFilter = status) }
    }

    private fun filterByStatus(status: OrderStatus, allOrders: List<Order>): List<Order> {
        return if (status == OrderStatus.PENDING) {
            allOrders
        } else {
            allOrders.filter { it.status.uppercase() == status.name }
        }
    }

    private fun getOrders(isRefresh: Boolean = false) {
        handleResponse(
            apiCall = { getOrdersUseCase.invoke() },
            onSuccess = { orders ->
                val mappedOrders = orders.map(GetOrder::toPresentation)
                updateState {
                    it.copy(
                        orders = mappedOrders,
                        filteredOrders = filterByStatus(it.selectedFilter, mappedOrders),
                        isLoading = false,
                        isRefreshing = false
                    )
                }
            },
            onError = {
                updateState { state ->
                    state.copy(isLoading = false, isRefreshing = false)
                }
                emitSideEffect(MyOrdersSideEffect.ShowError(it))
            },
            onLoading = {
                if (isRefresh) {
                    updateState { it.copy(isRefreshing = true) }
                } else {
                    updateState { it.copy(isLoading = true) }
                }
            }
        )
    }
}