package com.example.homeworkstbc.presentation.screen.home.user

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.ItemUserBinding

class UserAdapter : PagingDataAdapter<UserModel, UserAdapter.UserViewHolder>(
    object : DiffUtil.ItemCallback<UserModel>() {
        override fun areItemsTheSame(oldItem: UserModel, newItem: UserModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: UserModel, newItem: UserModel): Boolean {
            return oldItem == newItem
        }
    }
) {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind()
    }

    inner class UserViewHolder(private val binding: ItemUserBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding) {
            val user = getItem(bindingAdapterPosition)

            if (user == null) {
                tvUserName.text = root.context.getString(R.string.loading)
                tvUserEmail.text = ""
                return@with
            }

            tvUserName.text =
                root.context.getString(
                    R.string.user_full_name,
                    user.firstName, user.lastName
                )
            tvUserEmail.text = user.email
            ivAvatar.load(user.avatar)
        }
    }
}