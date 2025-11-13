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
import com.example.homeworkstbc.databinding.FragmentRegisterBinding
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.view_model.RegisterViewModel
import kotlinx.coroutines.launch

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegisterViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val tokenManager = TokenManager(requireContext())
                @Suppress("UNCHECKED_CAST")
                return RegisterViewModel(tokenManager) as T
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
        btnRegister.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            viewModel.registerUser(email, password)
        }
    }

    private fun observeUiState() = with(binding) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {

                viewModel.registerState.collect { state ->
                    when (state) {
                        is AuthUiState.Success -> {
                            btnRegister.isEnabled = true

                            val action = RegisterFragmentDirections.actionRegisterFragmentToAccountFragment()
                            findNavController().navigate(action)
                        }

                        is AuthUiState.Error -> {
                            btnRegister.isEnabled = true

                            val errorMessage = state.message
                            root.showSnackBar(errorMessage)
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