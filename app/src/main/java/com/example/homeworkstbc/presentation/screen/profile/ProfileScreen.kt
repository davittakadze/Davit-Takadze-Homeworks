package com.example.homeworkstbc.presentation.screen.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.homeworkstbc.presentation.theme.AppBg

@Composable
fun ProfileScreen(
    viewmodel: ProfileViewModel = hiltViewModel(),
    onLogoutClick: () -> Unit = {},
) {
    LaunchedEffect(Unit) {
        viewmodel.sideEffect.collect { sideEffect ->
            when (sideEffect) {
                ProfileSideEffect.NavigateToStart -> onLogoutClick()
            }
        }
    }

    ProfileContent(onLogoutClick = { viewmodel.onEvent(ProfileEvent.LogOut) })
}


@Composable
private fun ProfileContent(onLogoutClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBg),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = { onLogoutClick() },
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonColors(Color.Red, Color.White, Color.Red, Color.Red),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Log out")
        }
    }
}