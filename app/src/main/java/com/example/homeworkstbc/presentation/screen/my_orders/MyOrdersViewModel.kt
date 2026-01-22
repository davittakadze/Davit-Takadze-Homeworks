package com.example.homeworkstbc.presentation.screen.my_orders

import android.util.Log
import com.example.homeworkstbc.domain.model.GetOrder
import com.example.homeworkstbc.domain.usecase.GetOrdersUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.my_orders.mapper.toPresentation
import com.example.homeworkstbc.presentation.screen.my_orders.model.OrderStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class MyOrdersViewModel @Inject constructor(private val getOrdersUseCase: GetOrdersUseCase) :
    BaseViewModel<MyOrdersState, MyOrdersEvent, MyOrdersSideEffect>(MyOrdersState()) {


    override fun onEvent(event: MyOrdersEvent) {
        when(event) {
            is MyOrdersEvent.GetOrders -> getOrders()
            is MyOrdersEvent.OnFilterClick -> onFilterClick(event.status)
        }
    }

    private fun onFilterClick(status: OrderStatus) {
        updateState { it.copy(selectedFilter = status) }
    }

    private fun getOrders() {
        handleResponse(
            apiCall = { getOrdersUseCase.invoke() },
            onSuccess = { orders ->
                Log.d("taya", "Orderebii: $orders")
                updateState { it.copy(orders = orders.map(GetOrder::toPresentation), isLoading = false) }
            },
            onError = {
                Log.d("taya", "aee bijo: $it")
                updateState { state -> state.copy(isLoading = false) }
                emitSideEffect(MyOrdersSideEffect.ShowError(it))
            },
            onLoading = {
                updateState { it.copy(isLoading = true) }
            }
        )
    }

}