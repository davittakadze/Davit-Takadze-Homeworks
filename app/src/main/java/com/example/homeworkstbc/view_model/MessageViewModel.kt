package com.example.homeworkstbc.view_model

import androidx.lifecycle.ViewModel
import com.example.homeworkstbc.message.MessageItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

class MessageViewModel : ViewModel() {
    private val _messagesContainer = MutableStateFlow<List<MessageItem>>(listOf(
    ))

    val messagesContainer: StateFlow<List<MessageItem>> = _messagesContainer

    fun sendMessage(text: String) {
        val currentList = _messagesContainer.value

        val newId = (currentList.lastOrNull()?.id ?: 0) + 1

        val newMessage = MessageItem(newId, text, formatTimestampToChatTime(System.currentTimeMillis()))

        val newList = currentList + newMessage
        _messagesContainer.value = newList
    }


    fun formatTimestampToChatTime(timestamp: Long): String {
        val OLD_DATE_FORMATTER = DateTimeFormatter.ofPattern("MMM d", Locale.getDefault())

        val TIME_FORMATTER = DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault())

        val messageInstant = Instant.ofEpochMilli(timestamp)
        val messageDateTime = LocalDateTime.ofInstant(messageInstant, ZoneId.systemDefault())

        val today = LocalDate.now(ZoneId.systemDefault())
        val yesterday = today.minus(1, ChronoUnit.DAYS)

        val datePart = when (messageDateTime.toLocalDate()) {
            today -> "Today"
            yesterday -> "Yesterday"
            else -> {
                messageDateTime.format(OLD_DATE_FORMATTER)
            }
        }

        val timePart = messageDateTime.format(TIME_FORMATTER).lowercase()

        return "$datePart, $timePart"
    }
}

