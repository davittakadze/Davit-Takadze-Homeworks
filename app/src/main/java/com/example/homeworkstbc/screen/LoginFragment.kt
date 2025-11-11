package com.example.homeworkstbc.screen

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.homeworkstbc.AuthUiState
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentLoginBinding
import com.example.homeworkstbc.extension.showSnackBar
import com.example.homeworkstbc.view_model.LoginViewModel
import kotlinx.coroutines.launch


class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {
    private val viewModel: LoginViewModel by viewModels()

    override fun bind() {
        observeUiState()
    }

    override fun listeners() {
        setupClickListener()
    }

    private fun setupClickListener() = with(binding) {
        btnLogin.setOnClickListener {
            val email = etUsername.text.toString()
            val password = etPassword.text.toString()

            viewModel.loginUser(email, password)
        }
    }

    private fun observeUiState() = with(binding) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.loginState.collect { state ->
                    when (state) {
                        is AuthUiState.Success -> {

                            btnLogin.isEnabled = true
                            val token = state.data.token
                            root.showSnackBar(getString(R.string.success_your_token, token))
                        }

                        is AuthUiState.Error -> {
                            btnLogin.isEnabled = true

                            val errorMessage = state.message
                            root.showSnackBar(errorMessage)
                        }

                        is AuthUiState.Loading -> {
                            btnLogin.isEnabled = false
                        }

                        is AuthUiState.Idle -> {
                            btnLogin.isEnabled = true
                        }
                    }
                }
            }
        }
    }
}