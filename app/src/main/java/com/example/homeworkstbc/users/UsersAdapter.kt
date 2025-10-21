package com.example.homeworkstbc.users

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.UserItemLayoutBinding

class UsersAdapter(private val users: List<UserItem>,
    private val onItemLongClick: (UserItem, Int) -> Unit) :
    RecyclerView.Adapter<UsersAdapter.UserViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        return UserViewHolder(
            binding = UserItemLayoutBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
       holder.bind()
    }

    override fun getItemCount(): Int = users.size


    inner class UserViewHolder(private val binding: UserItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding){
            val userItem = users[bindingAdapterPosition]

            tvFirstName.text = root.context.getString(R.string.first_name_ph, userItem.firstName)
            tvLastName.text = root.context.getString(R.string.last_name_ph, userItem.lastName)
            tvEmail.text = root.context.getString(R.string.email_ph, userItem.email)
            tvAge.text = root.context.getString(R.string.age_ph, userItem.age)

            root.setOnLongClickListener {
                onItemLongClick(userItem, bindingAdapterPosition)
                return@setOnLongClickListener true
            }

        }
    }
}