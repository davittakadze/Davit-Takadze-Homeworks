package com.example.homeworkstbc.message

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.databinding.MessageReceivedItemBinding
import com.example.homeworkstbc.databinding.MessageSentItemBinding

class MessagesAdapter : ListAdapter<MessageItem, RecyclerView.ViewHolder>(
    object : DiffUtil.ItemCallback<MessageItem>() {
        override fun areItemsTheSame(
            oldItem: MessageItem,
            newItem: MessageItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: MessageItem,
            newItem: MessageItem
        ): Boolean {
            return oldItem == newItem
        }

    }
) {
    override fun getItemViewType(position: Int): Int {
        return when (currentList.indexOf(currentList[position]) % 2) {
            1 -> MESSAGE_TYPE_SENT
            else -> MESSAGE_TYPE_RECEIVED
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return when (viewType) {
            MESSAGE_TYPE_SENT -> MsgSentViewHolder(
                MessageSentItemBinding.inflate(
                    LayoutInflater.from(
                        parent.context
                    ), parent, false
                )
            )

            else -> MsgReceivedViewHolder(
                MessageReceivedItemBinding.inflate(
                    LayoutInflater.from(
                        parent.context
                    ), parent, false
                )
            )
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (holder) {
            is MsgSentViewHolder -> holder.bind()
            is MsgReceivedViewHolder -> holder.bind()
        }
    }

    inner class MsgSentViewHolder(private val binding: MessageSentItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = currentList[bindingAdapterPosition]

            message.text = item.text
            date.text = item.date
        }
    }

    inner class MsgReceivedViewHolder(private val binding: MessageReceivedItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = currentList[bindingAdapterPosition]

            message.text = item.text
            date.text = item.date
        }
    }


    companion object {
        const val MESSAGE_TYPE_SENT = 1
        const val MESSAGE_TYPE_RECEIVED = 2
    }
}