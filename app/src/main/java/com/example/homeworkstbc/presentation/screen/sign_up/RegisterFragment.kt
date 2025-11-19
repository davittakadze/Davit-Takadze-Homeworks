package com.example.homeworkstbc.presentation.screen.sign_up

import android.os.Bundle
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.data.repository.RegisterRepository
import com.example.homeworkstbc.databinding.FragmentRegisterBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegisterViewModel by viewModels()
    override fun bind() {
        observe()
    }

    override fun listeners() = with(binding) {
        btnRegister.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val repeatPassword = etRepeatPassword.text.toString()

            viewModel.onEvent(RegisterEvent.RegisterUser(email, password, repeatPassword))
        }
    }

    private fun observe() = with(binding) {

        collectFlow(viewModel.state) { state ->
            btnRegister.isEnabled = !state.loader
        }

        collectFlow(viewModel.sideEffect) { effect ->
            when (effect) {
                is RegisterSideEffect.ShowError -> {
                    root.showSnackBar(effect.message)
                }

                is RegisterSideEffect.NavigateToLogin -> {
                    val email = etEmail.text.toString()
                    val password = etPassword.text.toString()

                    val result = Bundle().apply {
                        putString("email", email)
                        putString("password", password)
                    }

                    setFragmentResult("requestKey", result)
                    findNavController().navigateUp()
                }
            }
        }
    }
}
