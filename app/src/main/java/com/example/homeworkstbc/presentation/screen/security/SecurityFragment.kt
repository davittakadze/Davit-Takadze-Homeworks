package com.example.homeworkstbc.presentation.screen.security

import android.animation.ObjectAnimator
import android.view.animation.DecelerateInterpolator
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentSecurityBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.security.passcode.PasscodeAdapter
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject

@AndroidEntryPoint
class SecurityFragment @Inject constructor() :
    BaseFragment<FragmentSecurityBinding>(FragmentSecurityBinding::inflate) {
    private val viewModel: SecurityViewModel by viewModels()
    private val adapter: PasscodeAdapter by lazy {
        PasscodeAdapter { key ->
            viewModel.onEvent(
                SecurityEvent.HandleKeyPress(key)
            )
        }
    }
    private val dots by lazy {
        listOf(binding.dot1, binding.dot2, binding.dot3, binding.dot4)
    }

    override fun bind() {
        setupRecyclerView()
        observe()
        viewModel.onEvent(SecurityEvent.LoadPasscodeKeys)
    }

    private fun setupRecyclerView() {
        binding.rvKeypad.apply {
            layoutManager = GridLayoutManager(requireContext(), 3)
            adapter = this@SecurityFragment.adapter
        }
    }


    private fun observe() = with(binding) {
        collectFlow(viewModel.sideEffect) { effect ->
            when (effect) {
                SecuritySideEffect.Success -> root.showSnackBar(getString(R.string.success))
                SecuritySideEffect.Wrong -> {
                    root.showSnackBar(getString(R.string.wrong_passcode))
                    clearDots()
                    shakePasscodeView()
                }
            }
        }
        collectFlow(viewModel.state) { state ->
            adapter.submitList(state.passcodeKeys)
            updateDots(state.filledDotsCount)
        }
    }

    private fun updateDots(filledCount: Int) {
        dots.forEachIndexed { index, dot ->
            dot.isSelected = index < filledCount
        }
    }

    private fun clearDots() {
        dots.forEach { it.isSelected = false }
    }

    private fun shakePasscodeView() {
        val shake = ObjectAnimator.ofFloat(
            binding.dotsContainer,
            "translationX",
            0f, 25f, -25f, 25f, -25f, 15f, -15f, 6f, -6f, 0f
        ).apply {
            duration = 500
            interpolator = DecelerateInterpolator()
        }
        shake.start()
    }
}