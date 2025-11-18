package com.example.homeworkstbc.presentation.screen.profile

import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.databinding.FragmentAccountBinding
import com.example.homeworkstbc.data.repository.AccountRepository
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow

class AccountFragment : BaseFragment<FragmentAccountBinding>(FragmentAccountBinding::inflate) {
    private val viewModel: AccountViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repository = AccountRepository(TokenManager(requireContext()))
                @Suppress("UNCHECKED_CAST")
                return AccountViewModel(repository) as T
            }
        }
    }
    private val args: AccountFragmentArgs by navArgs()


    override fun bind() {
        observe()
        viewModel.onEvent(AccountEvent.LoadEmail)
    }

    override fun listeners() = with(binding) {
        btnLogOut.setOnClickListener {
            viewModel.onEvent(AccountEvent.LogOut)
        }
        btnHome.setOnClickListener {
            val action = AccountFragmentDirections.actionAccountFragmentToHomeFragment()
            findNavController().navigate(action)
        }
    }



    fun observe() = with(binding) {
        collectFlow(viewModel.sideEffect) {
            when(it) {
                AccountSideEffect.NavigateToLogin -> {
                    val action = AccountFragmentDirections.actionAccountFragmentToLoginFragment()
                    findNavController().navigate(action)
                }
            }
        }
        collectFlow(viewModel.state) { token ->
            if (token.token == null) tvTitle.text = args.email
            else tvTitle.text = token.token
        }
    }
}