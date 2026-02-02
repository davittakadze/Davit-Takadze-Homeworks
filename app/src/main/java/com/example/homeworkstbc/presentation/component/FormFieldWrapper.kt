package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.theme.Gray

@Composable
fun FormFieldWrapper(
    iconUrl: String,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f)) {
                content()
            }

            ImageCoil(
                img = iconUrl,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                placeholder = R.drawable.placeholder_ic
            )
        }

        HorizontalDivider(
            modifier = Modifier.padding(top = 4.dp),
            color = Gray,
            thickness = 1.dp
        )
    }
}