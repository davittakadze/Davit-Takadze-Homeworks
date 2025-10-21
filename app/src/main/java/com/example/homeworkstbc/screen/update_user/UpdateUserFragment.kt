package com.example.homeworkstbc.screen.update_user

import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.R
import com.example.homeworkstbc.helper.UserManager
import com.example.homeworkstbc.databinding.FragmentUpdateUserBinding
import com.example.homeworkstbc.extension.showSnackBar
import com.example.homeworkstbc.users.UserItem

class UpdateUserFragment : BaseFragment<FragmentUpdateUserBinding>(
    inflate = FragmentUpdateUserBinding::inflate
) {
    private val args: UpdateUserFragmentArgs by navArgs()

    override fun bind() {
        setupUserData()
    }

    override fun listeners() {
        setupListeners()
    }

    private fun setupUserData() {
        val user = args.user

        binding.apply {
            updateInputFirstName.setText(user.firstName)
            updateInputLastName.setText(user.lastName)
            updateInputAge.setText(user.age)
            updateInputEmail.setText(user.email)
        }
    }

    private fun setupListeners() = with(binding) {
        btnUpdate.setOnClickListener {
            handleUpdate()
        }

        btnDelete.setOnClickListener {
            handleDelete()
        }
    }

    private fun handleUpdate() = with(binding) {
        val firstName = updateInputFirstName.text.toString()
        val lastName = updateInputLastName.text.toString()
        val age = updateInputAge.text.toString()
        val email = updateInputEmail.text.toString()

        if (!validate(firstName, lastName, age, email)) return

        val positionOfClickedItem = args.position

        UserManager.updateUser(firstName, lastName, age, email)
        UserManager.usersList[positionOfClickedItem] = UserItem(firstName, lastName, age, email)
        root.showSnackBar(getString(R.string.user_updated_successfully))
        backToMainActivity()
    }

    private fun handleDelete() {
        val userEmail = args.user.email

        UserManager.removeUser(userEmail)
        UserManager.usersList.removeAt(args.position)

        if (UserManager.numberOfActiveUsers > 0) UserManager.numberOfActiveUsers--
        UserManager.numberOfDeletedUsers++

        binding.root.showSnackBar(getString(R.string.user_deleted_successfully))
        backToMainActivity()
    }

    private fun backToMainActivity() {
        findNavController().navigate(
            R.id.action_updateUserFragment_to_starterFragment
        )
    }

    private fun validate(
        firstName: String,
        lastName: String,
        age: String,
        email: String
    ): Boolean {
        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.fill_all_fields))
            return false
        }
        return true
    }
}