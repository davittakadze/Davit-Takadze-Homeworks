package com.example.homeworkstbc.presentation.screen

import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentWelcomeBinding

class WelcomeFragment : BaseFragment<FragmentWelcomeBinding>(FragmentWelcomeBinding::inflate) {
    override fun bind() {
    }

    override fun listeners() = with(binding){
        btnRegister.setOnClickListener {
            val action = WelcomeFragmentDirections.actionWelcomeFragmentToRegisterFragment()
            findNavController().navigate(action)
        }

        btnLogin.setOnClickListener {
            val action = WelcomeFragmentDirections.actionWelcomeFragmentToLoginFragment()
            findNavController().navigate(action)
        }
    }

}