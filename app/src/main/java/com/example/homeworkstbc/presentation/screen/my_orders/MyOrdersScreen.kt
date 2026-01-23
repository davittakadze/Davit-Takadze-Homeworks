package com.example.homeworkstbc.presentation.screen.my_orders

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.component.ButtonStatus
import com.example.homeworkstbc.presentation.component.OrderCard
import com.example.homeworkstbc.presentation.screen.my_orders.bottom_sheet.OrderDetailsBottomSheetContent
import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.screen.my_orders.util.formatTimestamp
import com.example.homeworkstbc.presentation.theme.Black
import com.example.homeworkstbc.presentation.theme.ButtonActive
import com.example.homeworkstbc.presentation.theme.Gray
import com.example.homeworkstbc.presentation.theme.Green
import com.example.homeworkstbc.presentation.theme.HomeworksTbcTheme
import com.example.homeworkstbc.presentation.theme.Orange
import com.example.homeworkstbc.presentation.theme.Radius.radius12
import com.example.homeworkstbc.presentation.theme.Radius.radius22
import com.example.homeworkstbc.presentation.theme.Red
import com.example.homeworkstbc.presentation.theme.Spacing.space12
import com.example.homeworkstbc.presentation.theme.Spacing.space16
import com.example.homeworkstbc.presentation.theme.Spacing.space8
import com.example.homeworkstbc.presentation.theme.Typography
import com.example.homeworkstbc.presentation.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOrdersScreen(
    viewModel: MyOrdersViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState()
    var selectedOrder by remember { mutableStateOf<Order?>(null) }
    var showSheet by remember { mutableStateOf(false) }

    if (showSheet && selectedOrder != null) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState,
            containerColor = White
        ) {
            OrderDetailsBottomSheetContent(
                order = selectedOrder!!,
                onStatusUpdate = { newStatus ->
                    viewModel.onEvent(
                        MyOrdersEvent.UpdateOrderStatus(
                            selectedOrder!!.orderId,
                            newStatus
                        )
                    )
                    showSheet = false
                }
            )
        }
    }

    LaunchedEffect(Unit) {
        viewModel.onEvent(MyOrdersEvent.GetOrders(isRefreshing = false))
    }

    MyOrdersContent(
        state = state,
        onEvent = { event ->
            when (event) {
                is MyOrdersEvent.OnDetailsClick -> {
                    selectedOrder = event.order
                    showSheet = true
                }

                else -> viewModel.onEvent(event)
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MyOrdersContent(state: MyOrdersState, onEvent: (MyOrdersEvent) -> Unit) {
    PullToRefreshBox(
        isRefreshing = state.isRefreshing,
        onRefresh = { onEvent(MyOrdersEvent.GetOrders(isRefreshing = true)) },
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(space8)
            ) {
                items(state.filters) { status ->
                    val isSelected = status == state.selectedFilter

                    FilterItem(
                        text = status.displayName,
                        isSelected = isSelected,
                        onClick = { onEvent(MyOrdersEvent.OnFilterClick(status, state.orders)) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(space16)
            ) {
                items(state.filteredOrders, key = { it.orderId }) { order ->
                    OrderItem(
                        order = order,
                        onDetailsClick = { onEvent(MyOrdersEvent.OnDetailsClick(order)) }
                    )
                }
            }
        }
    }
}

@Composable
private fun OrderItem(
    order: Order,
    onDetailsClick: () -> Unit,
) {
    val statusColor = when (order.status) {
        "CANCELLED" -> Red
        "DELIVERED" -> Green
        else -> Orange
    }

    OrderCard(
        order = order,
        onDetailsClick = onDetailsClick,
        statusColor = statusColor
    )
}

@Composable
private fun FilterItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val colorBG = if (isSelected) ButtonActive else White
    val colorText = if (isSelected) White else Black

    ButtonStatus(
        onClick = onClick,
        text = text,
        isSelected = isSelected,
        colorBG = colorBG,
        colorText = colorText
    )
}


@Preview(showBackground = true)
@Composable
private fun MyOrdersScreenPreview() {
    HomeworksTbcTheme {
        MyOrdersContent(
            state = MyOrdersState(),
            onEvent = {}
        )
    }
}