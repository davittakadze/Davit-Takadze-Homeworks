package com.example.homeworkstbc.screen.add_user

import android.util.Patterns
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.R
import com.example.homeworkstbc.helper.UserManager
import com.example.homeworkstbc.databinding.FragmentAddUserBinding
import com.example.homeworkstbc.extension.showSnackBar
import com.example.homeworkstbc.users.UserItem

class AddUserFragment : BaseFragment<FragmentAddUserBinding>(FragmentAddUserBinding::inflate) {
    override fun bind() {
    }

    override fun listeners() = with(binding) {
        btnAdd.setOnClickListener {
            addUserInput()
        }
    }

    private fun validate(firstName: String, lastName: String, age: String, email: String): Boolean =
        with(binding) {
            if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()) {
                root.showSnackBar(getString(R.string.fill_all_fields))
                return false
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                root.showSnackBar(getString(R.string.enter_correct_email))
                return false
            }

            return true
        }

    private fun addUserInput() = with(binding) {
        val firstName = inputFirstName.text.toString()
        val lastName = inputLastName.text.toString()
        val age = inputAge.text.toString()
        val email = inputEmail.text.toString()

        if (!validate(firstName, lastName, age, email)) return


        if (UserManager.usersContainer.containsKey(email)) {
            alertTextAddUser.setTextColor(requireContext().getColor(R.color.red))
            alertTextAddUser.text = getString(R.string.user_already_exists)
        } else {
            alertTextAddUser.setTextColor(requireContext().getColor(R.color.green))
            alertTextAddUser.text = getString(R.string.user_added_successfully)
            root.showSnackBar(getString(R.string.user_added_successfully))

            UserManager.addUser(firstName, lastName, age, email)
            UserManager.usersList.add(UserItem(firstName, lastName, age, email))

            UserManager.numberOfActiveUsers++

            val action = AddUserFragmentDirections.actionAddUserFragmentToStarterFragment()
            findNavController().navigate(action)

        }
    }
}