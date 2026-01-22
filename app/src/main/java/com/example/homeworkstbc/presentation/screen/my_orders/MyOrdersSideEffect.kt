package com.example.homeworkstbc.presentation.screen.my_orders

sealed class MyOrdersSideEffect {
    data class ShowError(val message: String) : MyOrdersSideEffect()
}