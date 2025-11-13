package com.example.homeworkstbc.presentation.screen

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.presentation.AuthUiState
import com.example.homeworkstbc.R
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentLoginBinding
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.view_model.LoginViewModel
import kotlinx.coroutines.launch


class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {
    @Suppress("UNCHECKED_CAST")
    private val viewModel: LoginViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val tokenManager = TokenManager(requireContext())
                return LoginViewModel(tokenManager) as T
            }
        }
    }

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

                            val action = LoginFragmentDirections.actionLoginFragmentToAccountFragment()
                            findNavController().navigate(action)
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