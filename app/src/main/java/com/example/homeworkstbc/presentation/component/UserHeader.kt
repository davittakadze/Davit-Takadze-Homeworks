package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.theme.AppTheme
import com.example.homeworkstbc.presentation.theme.Spacing.space15
import com.example.homeworkstbc.presentation.theme.Spacing.space6
import com.example.homeworkstbc.presentation.util.formatTimestamp

@Composable
fun UserHeader(
    avatar: String?,
    firstName: String,
    lastName: String,
    postDate: Long
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
        ) {
            ImageCoil(
                modifier = Modifier.fillMaxSize(),
                img = avatar,
                placeholder = R.mipmap.profile_placeholder_foreground
            )
        }

        Spacer(modifier = Modifier.width(space15))

        Column{
            Text(
                text = firstName.plus(" ").plus(lastName),
                style = AppTheme.typography.medium,
                color = AppTheme.colors.textPrimary
            )

            Spacer(modifier = Modifier.height(space6))

            Text(
                text = formatTimestamp(postDate),
                style = AppTheme.typography.small,
                color = AppTheme.colors.textSecondary
            )
        }
    }
}