package com.example.homeworkstbc

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.databinding.FragmentUpdateUserBinding
class UpdateUserFragment : Fragment() {
    private var _binding: FragmentUpdateUserBinding? = null
    private val binding get() = _binding!!
    private val args: UpdateUserFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentUpdateUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setup()
    }

    private fun setup() {
        val user = args.user


        binding.updateInputFirstName.setText(user.firstName)
        binding.updateInputLastName.setText(user.lastName)
        binding.updateInputAge.setText(user.age)
        binding.updateInputEmail.setText(user.email)

        listeners(user.email)
    }


    private fun listeners(keyEmail: String) = with(binding) {
        btnUpdate.setOnClickListener {
            val firstName = updateInputFirstName.text.toString()
            val lastName = updateInputLastName.text.toString()
            val age = updateInputAge.text.toString()
            val email = updateInputEmail.text.toString()

            if (!validate(firstName,lastName,age,email)) return@setOnClickListener
            root.showSnackBar(getString(R.string.user_updated_successfully))

            UserManager.updateUser(firstName,lastName,age,email)
            backToMainActivity()
        }

        btnDelete.setOnClickListener {
            UserManager.removeUser(keyEmail)
            UserManager.numberOfActiveUsers--
            UserManager.numberOfDeletedUsers++
            root.showSnackBar(getString(R.string.user_deleted_successfully))

            backToMainActivity()
        }
    }

    private fun backToMainActivity() = findNavController().navigate(R.id.action_updateUserFragment_to_starterFragment)

    private fun validate(firstName: String, lastName: String, age: String, email: String): Boolean {
        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()) {
            binding.root.showSnackBar(getString(R.string.fill_all_fields))
            return false
        }
        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) = UpdateUserFragment()
    }
}