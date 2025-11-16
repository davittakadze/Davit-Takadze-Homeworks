package com.example.homeworkstbc.presentation.screen


import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentLoginBinding
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.presentation.AuthUiState
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.view_model.LoginViewModel
import kotlinx.coroutines.launch

class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {
    private val viewModel: LoginViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val tokenManager = TokenManager(requireContext())
                @Suppress("UNCHECKED_CAST")
                return LoginViewModel(tokenManager) as T
            }
        }
    }

    override fun bind() {
        observe()
        setFragmentResultListener("requestKey") { key, bundle ->
            val email = bundle.getString("email")
            val password = bundle.getString("password")

            binding.etEmail.setText(email)
            binding.etPassword.setText(password)
        }
    }

    override fun listeners() = with(binding){
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            viewModel.logIn(email = email, password = password, checkBox.isChecked)
        }

        btnRegister.setOnClickListener {
            val action = LoginFragmentDirections.actionLoginFragmentToRegisterFragment2()
            findNavController().navigate(action)
        }
    }

    private fun observe() = with(binding){
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.logInState.collect { state ->
                    when (state) {
                        is AuthUiState.Success -> {
                            btnLogin.isEnabled = true

                            val action = LoginFragmentDirections.actionLoginFragmentToAccountFragment()
                            findNavController().navigate(action)
                        }
                        is AuthUiState.Error -> {
                            btnLogin.isEnabled = true

                            root.showSnackBar(state.message)
                        }
                        is AuthUiState.Idle -> {
                            btnLogin.isEnabled = true
                        }
                        is AuthUiState.Loading -> {
                            btnLogin.isEnabled = false
                        }
                    }
                }
            }
        }
    }
}