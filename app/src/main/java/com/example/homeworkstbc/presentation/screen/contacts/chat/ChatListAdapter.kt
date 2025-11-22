package com.example.homeworkstbc.presentation.screen.contacts.chat

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.marginStart
import androidx.core.view.updateLayoutParams
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.ChatItemBinding
import com.google.android.material.internal.ViewUtils.dpToPx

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

        fun View.dpToPx(dp: Int): Int {
            return (dp * this.context.resources.displayMetrics.density).toInt()
        }

        // Extension Function, რომელიც ასეტებს მარცხენა მარჯინს (marginStart)
        fun View.setMarginStartInDp(marginDp: Int) {
            val layoutParams = this.layoutParams
            if (layoutParams is ViewGroup.MarginLayoutParams) {
                val marginPx = this.dpToPx(marginDp)

                // setMarginStart გამოიყენება მარცხენა მარჯინის დასასეტად
                layoutParams.marginStart = marginPx
                this.requestLayout()
            }
        }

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
                    tvLastMessage.setMarginStartInDp(8)
                }

                "voice" -> {
                    ivAttachmentIcon.visibility = View.VISIBLE
                    ivAttachmentIcon.setImageResource(R.drawable.voice_ic)
                    tvLastMessage.setMarginStartInDp(8)
                }

                else -> {
                    ivAttachmentIcon.visibility = View.GONE
                    attachmentBg.visibility = View.GONE
                }
            }

            if (item.unreadMessages > 0) {
                tvUnread.text = item.unreadMessages.toString()
                tvUnread.visibility = View.VISIBLE
            } else if (item.isTyping) {
                tvUnread.visibility = View.GONE
                ivTypingIndicator.visibility = View.VISIBLE
            }
        }
    }
}

