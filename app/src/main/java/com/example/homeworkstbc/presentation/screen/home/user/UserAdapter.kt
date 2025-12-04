package com.example.homeworkstbc.presentation.screen.home.user

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.UserItemBinding
import com.example.homeworkstbc.presentation.screen.home.ActiveEnum

class UserAdapter : ListAdapter<UserModel, UserAdapter.UserViewHolder>(UserDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val binding = UserItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind()
    }

    inner class UserViewHolder(private val binding: UserItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding){
            val item = getItem(bindingAdapterPosition)

            tvFullName.text = item.fullName
            tvEmail.text = item.email

            when(item.activationStatus) {
                1 -> {
                    tvLastActive.text = item.lastActiveDesc
                    tvActiveStatus.text = ActiveEnum.ONLINE.title
                }
                2 -> {
                    tvLastActive.text = item.lastActiveDesc
                    tvActiveStatus.text = ActiveEnum.ONLINE.title
                    cvActive.setBackgroundTintList(root.context.getColorStateList(R.color.gray))
                }
                in 3 .. 23 -> {
                    tvLastActive.text = item.lastActiveDesc
                    tvActiveStatus.text = ActiveEnum.ONLINE.title
                    cvActive.setBackgroundTintList(root.context.getColorStateList(R.color.gray))
                }
                else -> {
                    tvLastActive.text = item.lastActiveDesc
                    tvActiveStatus.text = ActiveEnum.ONLINE.title
                    cvActive.setBackgroundTintList(root.context.getColorStateList(R.color.gray))
                }
            }
            if (item.profileImageUrl.isNullOrEmpty()) {
                imgProfile.setImageResource(R.mipmap.profile_foreground)
            } else {
                imgProfile.load(item.profileImageUrl)
            }
        }
    }
}

private class UserDiffCallback() : DiffUtil.ItemCallback<UserModel>() {
    override fun areItemsTheSame(
        oldItem: UserModel,
        newItem: UserModel
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: UserModel,
        newItem: UserModel
    ): Boolean {
        return oldItem == newItem
    }
}