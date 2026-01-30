package com.example.homeworkstbc.presentation.screen.feed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.component.CommentField
import com.example.homeworkstbc.presentation.component.HorizontalLine
import com.example.homeworkstbc.presentation.component.ImageCoil
import com.example.homeworkstbc.presentation.component.PostFooter
import com.example.homeworkstbc.presentation.component.PostImageGrid
import com.example.homeworkstbc.presentation.component.UserHeader
import com.example.homeworkstbc.presentation.screen.feed.model.Post
import com.example.homeworkstbc.presentation.screen.feed.model.Story
import com.example.homeworkstbc.presentation.theme.AppTheme
import com.example.homeworkstbc.presentation.theme.Radius.radius25
import com.example.homeworkstbc.presentation.theme.Spacing.space10
import com.example.homeworkstbc.presentation.theme.Spacing.space18
import com.example.homeworkstbc.presentation.theme.Spacing.space9

@Composable
fun FeedScreen(
    viewModel: FeedViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(FeedEvent.LoadStories)
        viewModel.onEvent(FeedEvent.LoadPosts)
    }

    FeedContent(
        state = state
    )
}

@Composable
private fun FeedContent(state: FeedState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
            .systemBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        if (state.loader) {
            CircularProgressIndicator(
                color = AppTheme.colors.textPrimary
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 18.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.stories, key = { it.id }) { story ->
                            StoryItem(story = story)
                        }
                    }
                }

                items(state.posts, key = { it.id }) { post ->
                    PostItem(post = post)
                }
            }
        }
    }
}

@Composable
private fun PostItem(post: Post) {
    Card(
        modifier = Modifier
            .padding(top = 24.dp, start = 18.dp, end = 18.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(radius25),
        colors = CardDefaults.cardColors(containerColor = AppTheme.colors.postBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            UserHeader(
                avatar = post.avatar,
                firstName = post.firstName,
                lastName = post.lastName,
                postDate = post.postDate
            )

            Spacer(modifier = Modifier.height(space9))

            if (post.postDesc !== null) {
                Text(
                    text = post.postDesc,
                    style = AppTheme.typography.small,
                    color = AppTheme.colors.textPrimary
                )
            }

            Spacer(modifier = Modifier.height(space10))

            PostImageGrid(post.images)

            Spacer(modifier = Modifier.height(space18))

            PostFooter(post.commentsCount, post.likesCount)

            Spacer(modifier = Modifier.height(space9))
        }

        Column{
            HorizontalLine()
        }

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            CommentField(R.mipmap.grisha_profile_foreground)
        }

    }
}

@Composable
private fun StoryItem(story: Story) {
    Card(
        modifier = Modifier
            .padding(9.dp)
            .width(143.dp)
            .height(200.dp),
        shape = RoundedCornerShape(radius25),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            ImageCoil(
                img = story.cover,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                placeholder = R.mipmap.img_placeholder_foreground
            )
            Text(
                text = story.title,
                color = AppTheme.colors.textPrimary,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(26.dp),
                style = AppTheme.typography.medium
            )
        }
    }
}