package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.screen.chat.ChatState
import com.example.homeworkstbc.presentation.theme.DarkGreen
import com.example.homeworkstbc.presentation.theme.Gray
import com.example.homeworkstbc.presentation.theme.Green
import com.example.homeworkstbc.presentation.theme.Radius.radius20
import com.example.homeworkstbc.presentation.theme.Spacing.space16
import com.example.homeworkstbc.presentation.theme.White

@Composable
fun TopBarSearch(
    state: ChatState,
    onSearchQueryChange: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier
                .weight(1f)
                .height(70.dp),
            color = DarkGreen,
            shape = RoundedCornerShape(radius20)
        ) {
            BasicTextField(
                value = state.searchQuery,
                onValueChange = onSearchQueryChange,
                textStyle = TextStyle(color = White, fontSize = 18.sp),
                cursorBrush = SolidColor(White),
                modifier = Modifier.fillMaxSize(),
                decorationBox = { innerTextField ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_google),
                            contentDescription = "Search",
                            tint = Color.LightGray,
                            modifier = Modifier.size(28.dp)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Box(modifier = Modifier.weight(1f)) {
                            if (state.searchQuery.isEmpty()) {
                                Text(
                                    text = stringResource(R.string.search),
                                    color = Gray,
                                    fontSize = 18.sp
                                )
                            }
                            innerTextField()
                        }
                    }
                })
        }

        Spacer(modifier = Modifier.width(space16))

        Box(
            modifier = Modifier
                .size(70.dp)
                .background(
                    color = Green, shape = RoundedCornerShape(radius20)
                )
                .clickable { }, contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.search_ic),
                contentDescription = "Filter",
                tint = White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}