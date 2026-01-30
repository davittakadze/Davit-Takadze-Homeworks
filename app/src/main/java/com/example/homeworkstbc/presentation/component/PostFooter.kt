package com.example.homeworkstbc.presentation.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.theme.AppTheme
import com.example.homeworkstbc.presentation.theme.LightGray

@Composable
fun PostFooter(
    commentCount: Int,
    likeCount: Int,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalLine(modifier = Modifier.padding(vertical = 12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            FooterInteractionItem(
                icon = R.drawable.ic_message,
                text = stringResource(R.string.comments, commentCount),
            )

            Spacer(modifier = Modifier.width(24.dp))

            FooterInteractionItem(
                icon = R.drawable.ic_favorite,
                text = stringResource(R.string.likes, likeCount),
            )

            Spacer(modifier = Modifier.width(24.dp))

            FooterInteractionItem(
                icon = R.drawable.ic_share,
                text = stringResource(R.string.share),
            )
        }
    }
}

@Composable
private fun FooterInteractionItem(
    text: String,
    @DrawableRes
    icon: Int,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = LightGray,
            modifier = Modifier.size(13.dp)
        )
        Text(
            text = text,
            color = AppTheme.colors.textSecondary,
            style = AppTheme.typography.small
        )
    }
}