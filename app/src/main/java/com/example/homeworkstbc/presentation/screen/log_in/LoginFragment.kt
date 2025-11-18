package com.example.homeworkstbc.presentation.screen.log_in

import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.data.auth.RetrofitInstance
import com.example.homeworkstbc.databinding.FragmentLoginBinding
import com.example.homeworkstbc.data.repository.LogInRepository
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar

class LoginFragment : BaseFragment<FragmentLoginBinding>(FragmentLoginBinding::inflate) {
    private val viewModel: LoginViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repository =
                    LogInRepository(RetrofitInstance.loginApi, TokenManager(requireContext()))
                @Suppress("UNCHECKED_CAST")
                return LoginViewModel(repository) as T
            }
        }
    }

    override fun bind() {
        observe()
        fragmentResultApiListener()
    }

    override fun listeners() = with(binding) {
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            viewModel.onEvent(
                LoginEvent.LogIn(
                    email = email,
                    password = password,
                    checkBox.isChecked
                )
            )
        }

        btnRegister.setOnClickListener {
            val action = LoginFragmentDirections.actionLoginFragmentToRegisterFragment2()
            findNavController().navigate(action)
        }
    }

    private fun fragmentResultApiListener() = with(binding) {
        setFragmentResultListener("requestKey") { key, bundle ->
            val email = bundle.getString("email")
            val password = bundle.getString("password")

            etEmail.setText(email)
            etPassword.setText(password)
        }
    }

    private fun observe() = with(binding) {
        collectFlow(viewModel.state) { state ->
            btnLogin.isEnabled = !state.loader
        }
        collectFlow(viewModel.sideEffect) { effect ->
            when (effect) {
                is LoginSideEffect.ShowError -> {
                    root.showSnackBar(effect.message)
                }

                is LoginSideEffect.NavigateToAcc -> {
                    val email = etEmail.text.toString()
                    val action = LoginFragmentDirections.actionLoginFragmentToAccountFragment(email)
                    findNavController().navigate(action)
                }
            }
        }
    }
}

