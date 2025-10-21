package com.example.homeworkstbc.screen.starter_screen

import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.R
import com.example.homeworkstbc.helper.UserManager
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentStarterBinding
import com.example.homeworkstbc.extension.showSnackBar


class StarterFragment : BaseFragment<FragmentStarterBinding>(FragmentStarterBinding::inflate) {


    override fun listeners() = with(binding) {
        btnViewUsers.setOnClickListener {
            if (UserManager.usersList.isEmpty()) {
                root.showSnackBar(getString(R.string.list_of_users_is_empty))
                return@setOnClickListener
            }

            val action = StarterFragmentDirections.actionStarterFragmentToUsersFragment()
            findNavController().navigate(action)
        }

        btnAdd.setOnClickListener {
            val action = StarterFragmentDirections.actionStarterFragmentToAddUserFragment()
            findNavController().navigate(action)
        }
    }

    override fun bind() {
        setActiveDeletedUI()
    }

    private fun setActiveDeletedUI() = with(binding) {
        numberOfActive.text =
            getString(R.string.number_of_active_users, UserManager.numberOfActiveUsers)
        numberOfDeleted.text =
            getString(R.string.number_of_deleted_users, UserManager.numberOfDeletedUsers)

    }
}