package com.example.homeworkstbc.presentation.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.homeworkstbc.presentation.theme.HomeworksTbcTheme

@Composable
fun HomeScreen() {
    HomeContent()
}

@Composable
private fun HomeContent() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text("zdarovaaaa")
    }
}


@Composable
@Preview(showBackground = true)
fun HomeContentPreview() {
    HomeworksTbcTheme {
        HomeContent()
    }
}