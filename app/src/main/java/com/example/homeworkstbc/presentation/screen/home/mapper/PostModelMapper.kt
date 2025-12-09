package com.example.homeworkstbc.presentation.screen.home.mapper

import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.presentation.screen.home.post.PostModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatTimestamp(timestamp: Long): String {
    val dateFormat = SimpleDateFormat("dd MMMM 'at' h:mm a", Locale.US)
    return dateFormat.format(Date(timestamp))
}
fun GetPost.toPresentation() : PostModel {

    return PostModel(
        id = id,
        avatar = avatar,
        formattedDate = formatTimestamp(postDate),
        firstName = firstName,
        lastName = lastName,
        images = images,
        commentsCount = commentsCount,
        likesCount = likesCount,
        postDesc = postDesc
    )
}