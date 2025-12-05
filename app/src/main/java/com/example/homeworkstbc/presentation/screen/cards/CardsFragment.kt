package com.example.homeworkstbc.presentation.screen.cards

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.homeworkstbc.databinding.FragmentCardsBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.math.abs


@AndroidEntryPoint
class CardsFragment : BaseFragment<FragmentCardsBinding>(FragmentCardsBinding::inflate) {
    private val adapter: CardsAdapter by lazy { CardsAdapter() }
    private val viewModel: CardsViewModel by viewModels()

    override fun bind() {
        setupViewPager()
        observe()
        viewModel.onEvent(CardsEvent.FetchCards)
    }

    private fun observe() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.state.collect { state ->
                adapter.submitList(state.cards)
            }
        }

        collectFlow(viewModel.sideEffect) { effect ->
            when (effect) {
                is CardsSideEffect.ShowSnackBar -> binding.root.showSnackBar(effect.message)
            }
        }
    }

    private fun setupViewPager() = with(binding.viewPagerCards) {
        adapter = this@CardsFragment.adapter

        clipToPadding = false
        clipChildren = false
        offscreenPageLimit = 3

        setPageTransformer { page, position ->
            val scaleFactor = 0.9f + (1 - abs(position)) * 0.1f
            page.scaleY = scaleFactor.coerceIn(0.9f, 1f)
            page.scaleX = scaleFactor.coerceIn(0.9f, 1f)
            page.alpha = when {
                position < -1f || position > 1f -> 0f
                else -> 1f - (abs(position) * 0.3f)
            }
        }
    }

    override fun listeners() {
    }

}