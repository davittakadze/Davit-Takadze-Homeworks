package com.example.homeworkstbc.presentation.screen.my_orders.bottom_sheet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.component.OrderCard
import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.theme.Green
import com.example.homeworkstbc.presentation.theme.Orange
import com.example.homeworkstbc.presentation.theme.Radius.radius25
import com.example.homeworkstbc.presentation.theme.Red
import com.example.homeworkstbc.presentation.theme.Spacing.space12
import com.example.homeworkstbc.presentation.theme.Spacing.space16
import com.example.homeworkstbc.presentation.theme.Spacing.space24
import com.example.homeworkstbc.presentation.theme.Typography
import com.example.homeworkstbc.presentation.theme.White

@Composable
fun OrderDetailsBottomSheetContent(
    order: Order,
    onStatusUpdate: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .padding(bottom = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.order_details),
            style = Typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(space16))

        OrderCard(order, {}, Orange)

        Spacer(modifier = Modifier.height(space24))

        StatusButton(
            text = stringResource(R.string.mark_as_delivered),
            color = Green,
            onClick = { onStatusUpdate("DELIVERED") }
        )

        Spacer(modifier = Modifier.height(space12))

        StatusButton(
            text = stringResource(R.string.cancel_order),
            color = Red,
            onClick = { onStatusUpdate("CANCELLED") }
        )
    }
}

@Composable
private fun StatusButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(radius25),
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(text = text, color = White, fontWeight = FontWeight.Bold)
    }
}