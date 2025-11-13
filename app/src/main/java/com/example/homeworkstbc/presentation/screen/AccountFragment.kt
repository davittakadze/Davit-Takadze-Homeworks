package com.example.homeworkstbc.presentation.screen

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentAccountBinding
import com.example.homeworkstbc.presentation.view_model.AccountViewModel
import kotlinx.coroutines.launch

class AccountFragment : BaseFragment<FragmentAccountBinding>(FragmentAccountBinding::inflate) {
    private val viewModel: AccountViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val tokenManager = TokenManager(requireContext())
                @Suppress("UNCHECKED_CAST")
                return AccountViewModel(tokenManager) as T
            }
        }
    }

    override fun bind() {
        observe()
    }

    fun observe() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.logOutEvent.collect {
                    val action = AccountFragmentDirections.actionAccountFragmentToWelcomeFragment()
                    findNavController().navigate(action)
                }
            }
        }
    }

    override fun listeners() = with(binding){
        btnLogOut.setOnClickListener {
            viewModel.logOut()
        }
    }

}