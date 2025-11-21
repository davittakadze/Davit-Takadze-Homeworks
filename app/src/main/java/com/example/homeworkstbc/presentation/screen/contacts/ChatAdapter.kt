package com.example.homeworkstbc.presentation.screen.contacts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.data.ChatItem
import com.example.homeworkstbc.databinding.ChatItemBinding

class ChatListAdapter() : ListAdapter<ChatItem, ChatListAdapter.ChatViewHolder>(
    object : DiffUtil.ItemCallback<ChatItem>() {
        override fun areItemsTheSame(oldItem: ChatItem, newItem: ChatItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ChatItem, newItem: ChatItem): Boolean {
            return oldItem == newItem
        }
    }
) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ChatItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind()
    }

    inner class ChatViewHolder(private val binding: ChatItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            val context = binding.root.context
            val item = getItem(bindingAdapterPosition)

            tvOwner.text = item.owner
            tvTime.text = item.lastActive


            ivProfile.load(item.image)
            tvLastMessage.text = item.lastMessage

            when (item.lasteMessageType) {
                "file" -> {
                    ivAttachmentIcon.visibility = View.VISIBLE
                    ivAttachmentIcon.setImageResource(R.drawable.file_ic)
                }

                "voice" -> {
                    ivAttachmentIcon.visibility = View.VISIBLE
                    ivAttachmentIcon.setImageResource(R.drawable.voice_ic)
                }

                else -> {
                    ivAttachmentIcon.visibility = View.GONE
                }
            }

            if (item.unreadMessages > 0) {
                binding.tvUnread.text = item.unreadMessages.toString()
                binding.tvUnread.visibility = View.VISIBLE
            } else if (item.isTyping) {
                binding.tvUnread.visibility = View.GONE
            }
        }
    }
}

