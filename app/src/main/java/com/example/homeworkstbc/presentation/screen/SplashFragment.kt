package com.example.homeworkstbc.presentation.screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.R
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.databinding.FragmentSplashBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.view_model.SplashViewModel
import kotlinx.coroutines.launch

class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    val viewModel: SplashViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val tokenManager = TokenManager(requireContext())
                @Suppress("UNCHECKED_CAST")
                return SplashViewModel(tokenManager) as T
            }
        }
    }

    override fun bind() {
        observe()
    }

    fun observe() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isAuthorized.collect { isAuthorized ->
                    when(isAuthorized) {
                        true -> {
                            val action = SplashFragmentDirections.actionSplashFragmentToAccountFragment()
                            findNavController().navigate(action)
                        }
                        false -> {
                            val action = SplashFragmentDirections.actionSplashFragmentToWelcomeFragment()
                            findNavController().navigate(action)
                        }
                        null -> binding.progressBar.visibility = View.VISIBLE
                    }
                }
            }
        }
    }

    override fun listeners() {

    }
}