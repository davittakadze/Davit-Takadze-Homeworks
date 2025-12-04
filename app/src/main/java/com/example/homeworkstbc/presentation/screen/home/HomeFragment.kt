package com.example.homeworkstbc.presentation.screen.home

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentHomeBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.home.user.UserAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private val adapter: UserAdapter by lazy { UserAdapter() }
    private val viewModel: HomeViewModel by viewModels()

    override fun bind() = with(binding) {
        rvUsers.adapter = adapter
        rvUsers.layoutManager = LinearLayoutManager(requireContext())
        viewModel.onEvent(HomeEvent.LoadUsers)
        viewModel.onEvent(HomeEvent.ObserveConnectivity)
        observe()
    }

    private fun observe() = with(binding) {
        collectFlow(viewModel.state) { state ->
            state.users?.let {
                adapter.submitList(state.users)
            }
            binding.progressBar.isVisible = state.loader
        }
        collectFlow(viewModel.sideEffect) {
            when (it) {
                is HomeSideEffect.ShowError -> root.showSnackBar(it.error)
                is HomeSideEffect.ShowNetworkError -> {
                    when (it.status) {
                        ActiveEnum.ONLINE -> root.showSnackBar(getString(R.string.you_are_online))
                        ActiveEnum.OFFLINE -> root.showSnackBar(getString(R.string.you_are_offline))
                    }
                }
            }
        }
    }
}