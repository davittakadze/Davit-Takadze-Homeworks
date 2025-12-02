package com.example.homeworkstbc.presentation.screen.security.passcode

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.ItemPasscodeBinding

class PasscodeAdapter(
    private val onKeyClick: (PasscodeKey) -> Unit
) : ListAdapter<PasscodeKey, PasscodeAdapter.KeyViewHolder>(PasscodeKeyDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): KeyViewHolder {
        val binding = ItemPasscodeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return KeyViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: KeyViewHolder,
        position: Int
    ) {
        holder.bind()
    }


    inner class KeyViewHolder(private val binding: ItemPasscodeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding){
            val key = getItem(bindingAdapterPosition)

            when (key) {
                is PasscodeKey.Number -> {
                    tvKey.visibility = View.VISIBLE
                    ivIcon.visibility = View.GONE
                    tvKey.text = key.value.toString()
                    cardView.isEnabled = true
                    itemView.setOnClickListener { onKeyClick(key) }
                }

                is PasscodeKey.Fingerprint -> {
                    tvKey.visibility = View.GONE
                    ivIcon.visibility = View.VISIBLE
                    ivIcon.setImageResource(R.drawable.touch_ic)
                    cardView.isEnabled = true
                }

                is PasscodeKey.Backspace -> {
                    tvKey.visibility = View.GONE
                    ivIcon.visibility = View.VISIBLE
                    ivIcon.setImageResource(R.drawable.backspace_ic)
                    cardView.isEnabled = true
                    itemView.setOnClickListener { onKeyClick(key) }
                }
            }
        }
    }
}

class PasscodeKeyDiffCallback : DiffUtil.ItemCallback<PasscodeKey>() {
    override fun areItemsTheSame(oldItem: PasscodeKey, newItem: PasscodeKey): Boolean {
        return oldItem == newItem
    }

    override fun areContentsTheSame(oldItem: PasscodeKey, newItem: PasscodeKey): Boolean {
        return oldItem == newItem
    }
}