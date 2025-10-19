package com.example.homeworkstbc

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.databinding.FragmentAddUserBinding

class AddUserFragment : Fragment() {
    private var _binding: FragmentAddUserBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        listeners()
    }

    private fun listeners() = with(binding) {
        btnAdd.setOnClickListener {
            addUserInput()
        }
    }

    private fun validate(firstName: String, lastName: String, age: String, email: String): Boolean = with(binding) {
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

            UserManager.numberOfActiveUsers++

            val action = AddUserFragmentDirections.actionAddUserFragmentToStarterFragment()
            findNavController().navigate(action)

        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance() = AddUserFragment()
    }
}