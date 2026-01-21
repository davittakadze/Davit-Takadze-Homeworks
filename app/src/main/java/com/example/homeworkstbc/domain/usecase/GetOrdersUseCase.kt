package com.example.homeworkstbc.domain.usecase

import com.example.homeworkstbc.domain.repository.OrdersRepository
import javax.inject.Inject

class GetOrdersUseCase @Inject constructor(private val ordersRepository: OrdersRepository) {
    suspend operator fun invoke() = ordersRepository.getOrders()
}