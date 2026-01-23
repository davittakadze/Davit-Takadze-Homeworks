package com.example.homeworkstbc.presentation.screen.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.component.TopBarSearch
import com.example.homeworkstbc.presentation.screen.chat.model.Chat
import com.example.homeworkstbc.presentation.theme.AppBg
import com.example.homeworkstbc.presentation.theme.Green
import com.example.homeworkstbc.presentation.theme.Spacing.space30
import com.example.homeworkstbc.presentation.theme.Spacing.space4
import com.example.homeworkstbc.presentation.theme.Typography
import com.example.homeworkstbc.presentation.theme.White

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = hiltViewModel(),
    snackBarHostState: SnackbarHostState
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ChatEvent.GetChats)

        viewModel.sideEffect.collect { effect ->
            when(effect) {
                is ChatSideEffect.ShowError -> {
                    snackBarHostState.showSnackbar(
                        message = effect.message,
                        withDismissAction = true
                    )
                }
            }
        }
    }

    ChatContent(
        state = state.value,
        onSearchQueryChange = { viewModel.onEvent(ChatEvent.OnSearchQueryChange(it)) }
    )
}

@Composable
private fun ChatContent(
    state: ChatState,
    onSearchQueryChange: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBg)
    ) {
        Spacer(modifier = Modifier.height(space30))

        TopBarSearch(
            state = state,
            onSearchQueryChange = onSearchQueryChange
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(
                items = state.filteredChats, key = { it.id }) { chat ->
                ChatListItem(chat = chat)

                HorizontalDivider(
                    color = Color.White.copy(alpha = 0.08f),
                    thickness = 1.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun ChatListItem(
    chat: Chat,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Green, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = chat.image,
                contentDescription = "Avatar",
                modifier = Modifier.size(32.dp),
                contentScale = ContentScale.Fit,
                placeholder = painterResource(id = R.drawable.placeholder),
                error = painterResource(id = R.drawable.placeholder)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = chat.owner,
                    style = Typography.bodyMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = chat.lastActive,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {

                if (chat.lastMessageType == "voice") {
                    Icon(
                        painter = painterResource(id = R.drawable.voice),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(space4))
                }

                if (chat.lastMessageType == "file") {
                    Icon(
                        painter = painterResource(id = R.drawable.file_ic),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(space4))
                }

                Text(
                    text = chat.lastMessage,
                    style = Typography.bodySmall,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                if (chat.unreadMessages > 0) {
                    Badge(chat.unreadMessages)
                } else if (chat.isTyping) {
                    Text("..", color = Color(0xFF4ADEA9), fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

@Composable
private fun Badge(count: Int) {
    Box(
        modifier = Modifier
            .size(20.dp)
            .background(Green, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(count.toString(), color = White, fontSize = 11.sp)
    }
}

//@Preview
//@Composable
//fun ChatScreenPreview() {
//    HomeworksTbcTheme {
//        ChatContent()
//    }
//}

