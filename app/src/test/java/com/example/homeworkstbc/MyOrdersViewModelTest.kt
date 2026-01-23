package com.example.homeworkstbc

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetOrder
import com.example.homeworkstbc.domain.usecase.GetOrdersUseCase
import com.example.homeworkstbc.presentation.screen.my_orders.MyOrdersEvent
import com.example.homeworkstbc.presentation.screen.my_orders.MyOrdersViewModel
import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.screen.my_orders.model.OrderStatus
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MyOrdersViewModelTest {
    private val getOrdersUseCase: GetOrdersUseCase = mockk()
    private lateinit var viewModel: MyOrdersViewModel
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = MyOrdersViewModel(getOrdersUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `getOrders should update state with mapped orders on success`() = runTest {
        val domainOrders = listOf(
            GetOrder(
                orderId = 1,
                status = "PENDING",
                trackingNumber = "TR123",
                quantity = 2,
                date = 1620864000000,
                subtotal = 100
            )
        )
        coEvery { getOrdersUseCase.invoke() } returns flowOf(Resource.Success(domainOrders))

        viewModel.onEvent(MyOrdersEvent.GetOrders())

        // then
        val state = viewModel.state.value
        assertEquals(1, state.orders.size)
        assertEquals("PENDING", state.orders[0].status)
        assertEquals(false, state.isLoading)
    }

    @Test
    fun `updateOrderStatus should update specific order status and appear in correct filter`() =
        runTest {

            val orderId = 1
            val initialOrders = listOf(
                Order(
                    orderId = 1,
                    status = "PENDING",
                    trackingNumber = "TR123",
                    quantity = 2,
                    date = 1620864000000,
                    subtotal = 100
                )
            )
            viewModel.updateState {
                it.copy(
                    orders = initialOrders,
                    filteredOrders = initialOrders
                )
            }

            // change status
            viewModel.onEvent(
                MyOrdersEvent.UpdateOrderStatus(
                    orderId = orderId,
                    newStatus = "DELIVERED"
                )
            )

            // check if status is updated
            val state = viewModel.state.value
            val updatedOrder = state.orders.find { it.orderId == orderId }

            assertEquals("DELIVERED", updatedOrder?.status)


            if (state.selectedFilter == OrderStatus.PENDING) {
                assertEquals(0, state.filteredOrders.size)
            }
        }

    @Test
    fun `onFilterClick should update filteredOrders based on status`() = runTest {
        // given
        val orders = listOf(
            Order(
                orderId = 1,
                status = "PENDING",
                trackingNumber = "TR123",
                quantity = 2,
                date = 1620864000000,
                subtotal = 100
            ),
            Order(
                orderId = 1,
                status = "DELIVERED",
                trackingNumber = "TR123",
                quantity = 2,
                date = 1620864000000,
                subtotal = 100
            )
        )
        viewModel.updateState { it.copy(orders = orders) }

        // when
        viewModel.onEvent(MyOrdersEvent.OnFilterClick(OrderStatus.DELIVERED, orders))

        // then
        val state = viewModel.state.value
        assertEquals(1, state.filteredOrders.size)
        assertEquals("DELIVERED", state.filteredOrders[0].status)
    }
}