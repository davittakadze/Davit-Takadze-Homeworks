package com.example.homeworkstbc.presentation.screen.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.homeworkstbc.presentation.theme.AppBg
import com.example.homeworkstbc.presentation.theme.Green

@Composable
fun SplashScreen(
    viewModel: SplashViewModel = hiltViewModel(),
    navigateToStart: () -> Unit,
    navigateToHome: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect {
            when (it) {
                SplashSideEffect.NavigateToHome -> navigateToHome()
                SplashSideEffect.NavigateToStart -> navigateToStart()
            }
        }
    }

    SplashContent()
}

@Composable
private fun SplashContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBg),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Green)
    }
}