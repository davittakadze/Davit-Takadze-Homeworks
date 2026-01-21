package com.example.homeworkstbc.presentation.screen.my_orders

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import com.example.homeworkstbc.presentation.theme.HomeworksTbcTheme

@Composable
fun MyOrdersScreen() {
    LaunchedEffect(Unit) {

    }

    MyOrdersContent()
}

@Composable
private fun MyOrdersContent() {

}

@Preview(showBackground = true)
@Composable
private fun MyOrdersScreenPreview() {
    HomeworksTbcTheme {
        MyOrdersScreen()
    }
}