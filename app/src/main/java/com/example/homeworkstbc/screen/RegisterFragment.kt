package com.example.homeworkstbc.screen


import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.homeworkstbc.AuthUiState
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentRegisterBinding
import com.example.homeworkstbc.extension.showSnackBar
import com.example.homeworkstbc.view_model.RegisterViewModel
import kotlinx.coroutines.launch

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegisterViewModel by viewModels()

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

                            val token = state.data.token
                            val id = state.data.id
                            root.showSnackBar(
                                getString(
                                    R.string.registration_is_successfull_id_token,
                                    id,
                                    token
                                )
                            )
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