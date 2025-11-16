package com.example.homeworkstbc.presentation.screen



import android.os.Bundle
import androidx.fragment.app.setFragmentResult
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentRegisterBinding
import com.example.homeworkstbc.presentation.AuthUiState
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.view_model.RegisterViewModel
import kotlinx.coroutines.launch


class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegisterViewModel by viewModels()

    override fun bind() {
        observe()
    }

    override fun listeners() = with(binding){
        btnRegister.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val repeatPassword = etRepeatPassword.text.toString()

            viewModel.registerUser(email, password, repeatPassword)
        }
    }

    private fun observe() = with(binding) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.registerState.collect { state ->
                    when (state) {
                        is AuthUiState.Success -> {
                            btnRegister.isEnabled = true

                            val email = etEmail.text.toString()
                            val password = etPassword.text.toString()

                            val result = Bundle().apply {
                                putString("email", email)
                                putString("password", password)
                            }

                            setFragmentResult("requestKey", result)
                            findNavController().navigateUp()
                        }
                        is AuthUiState.Error -> {
                            btnRegister.isEnabled = true

                            root.showSnackBar(state.message)
                        }
                        is AuthUiState.Loading -> {
                            btnRegister.isEnabled = false
                        }
                        is AuthUiState.Idle -> {
                            btnRegister.isEnabled = true
                        }
                    }
                }
            }
        }
    }

}