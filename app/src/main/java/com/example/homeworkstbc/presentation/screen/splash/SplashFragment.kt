package com.example.homeworkstbc.presentation.screen.splash

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.data.data_store_module.TokenManager
import com.example.homeworkstbc.databinding.FragmentSplashBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SplashFragment : BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {
    val viewModel: SplashViewModel by viewModels()

    override fun bind() {
        observe()
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }

    fun observe() {
        collectFlow(viewModel.sideEffect) { effect ->
            when (effect) {
                SplashSideEffect.NavigateToAcc -> {
                    val action = SplashFragmentDirections.actionSplashFragmentToAccountFragment(email = null)
                    findNavController().navigate(action)
                }
                SplashSideEffect.NavigateToLogIn -> {
                    val action = SplashFragmentDirections.actionSplashFragmentToLoginFragment()
                    findNavController().navigate(action)
                }
            }
        }
        collectFlow(viewModel.state) { loader ->
            binding.progressBar.isVisible = loader.loader
        }
    }

    override fun listeners() {}

    override fun onDestroyView() {
        super.onDestroyView()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }
}