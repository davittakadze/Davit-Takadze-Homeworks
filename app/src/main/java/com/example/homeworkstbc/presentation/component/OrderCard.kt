package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.screen.my_orders.model.Order
import com.example.homeworkstbc.presentation.screen.my_orders.util.formatTimestamp
import com.example.homeworkstbc.presentation.theme.Black
import com.example.homeworkstbc.presentation.theme.Gray
import com.example.homeworkstbc.presentation.theme.Orange
import com.example.homeworkstbc.presentation.theme.Radius.radius12
import com.example.homeworkstbc.presentation.theme.Radius.radius22
import com.example.homeworkstbc.presentation.theme.Spacing.space12
import com.example.homeworkstbc.presentation.theme.Spacing.space16
import com.example.homeworkstbc.presentation.theme.Typography
import com.example.homeworkstbc.presentation.theme.White

@Composable
fun OrderCard(
    order: Order,
    onDetailsClick: () -> Unit,
    statusColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(radius12),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(space16)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.order).plus(order.orderId),
                    style = Typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = formatTimestamp(order.date),
                    style = Typography.bodySmall,
                    color = Gray
                )
            }

            Spacer(modifier = Modifier.padding(space12))

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.tracking_number),
                    style = Typography.bodySmall,
                    color = Gray
                )

                Text(
                    text = order.trackingNumber,
                    style = Typography.bodySmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.padding(space12))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row {
                    Text(
                        text = stringResource(R.string.quantity),
                        style = Typography.bodySmall,
                        color = Gray
                    )

                    Text(
                        text = order.quantity.toString(),
                        style = Typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row {
                    Text(
                        text = stringResource(R.string.subtotal),
                        style = Typography.bodySmall,
                        color = Gray
                    )
                    Text(
                        text = "$".plus(order.subtotal),
                        style = Typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.padding(space16))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = order.status.uppercase(),
                    color = statusColor,
                    fontWeight = FontWeight.Bold,
                    style = Typography.bodySmall
                )

                OutlinedButton(
                    onClick = onDetailsClick,
                    shape = RoundedCornerShape(radius22),
                    border = BorderStroke(1.dp, Black),
                    contentPadding = PaddingValues(horizontal = 24.dp)
                ) {
                    Text(
                        text = stringResource(R.string.details),
                        color = Black,
                        style = Typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}