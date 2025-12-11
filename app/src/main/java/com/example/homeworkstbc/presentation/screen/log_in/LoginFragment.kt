package com.example.homeworkstbc.presentation.screen.log_in

import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.databinding.FragmentLoginBinding
import com.example.homeworkstbc.presentation.common.BaseFragment

class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {
    override fun bind() {
    }

    override fun listeners() = with(binding){
        btnNavToRegister.setOnClickListener {
            val action = LoginFragmentDirections.actionLoginFragmentToRegisterFragment()
            findNavController().navigate(action)
        }
    }
}