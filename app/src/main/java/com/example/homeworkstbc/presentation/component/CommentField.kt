package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.theme.AppTheme
import com.example.homeworkstbc.presentation.theme.Green
import com.example.homeworkstbc.presentation.theme.LightGray
import com.example.homeworkstbc.presentation.theme.Radius.radius15
import com.example.homeworkstbc.presentation.theme.Spacing.space12

@Composable
fun CommentField(userAvatarUrl: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(space12)
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Green),
            contentAlignment = Alignment.Center
        ) {
            ImageCoil(
                modifier = Modifier.fillMaxSize(),
                img = userAvatarUrl,
                placeholder = R.mipmap.profile_placeholder_foreground
            )
        }
        CommentInputField(value = "", onValueChange = {})
    }
}

@Composable
fun CommentInputField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .clip(RoundedCornerShape(radius15))
            .background(AppTheme.colors.background),
        cursorBrush = SolidColor(White),
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        Text(
                            text = stringResource(R.string.write_comment),
                            color = AppTheme.colors.textSecondary,
                            style = AppTheme.typography.small
                        )
                    }
                    innerTextField()
                }

                Icon(
                    painter = painterResource(R.drawable.ic_file),
                    contentDescription = null,
                    tint = AppTheme.colors.textSecondary,
                    modifier = Modifier
                        .size(17.dp)
                )
            }
        })
}