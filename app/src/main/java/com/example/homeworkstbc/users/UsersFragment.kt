package com.example.homeworkstbc.users

import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentUsersBinding
import com.example.homeworkstbc.extension.showSnackBar
import com.example.homeworkstbc.helper.UserManager

class UsersFragment : BaseFragment<FragmentUsersBinding>(FragmentUsersBinding::inflate) {

    override fun bind() = with(binding){
        rvUsers.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        rvUsers.adapter = UsersAdapter(UserManager.usersList) { item, position ->
            val action = UsersFragmentDirections.actionUsersFragmentToUpdateUserFragment(item, position)
            findNavController().navigate(action)
        }
    }

    override fun listeners() {
    }

}