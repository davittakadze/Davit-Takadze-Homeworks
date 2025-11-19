package com.example.homeworkstbc.presentation.screen.home


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.homeworkstbc.data.repository.HomeRepository
import com.example.homeworkstbc.databinding.FragmentHomeBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.home.user.UserAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private lateinit var userAdapter: UserAdapter
    private val viewModel: HomeViewModel by viewModels()

    override fun bind() {
        setUpAdapter()
        viewModel.onEvent(HomeEvent.LoadUsers)
        observe()
    }

    override fun listeners() {
    }

    private fun setUpAdapter() {
        userAdapter = UserAdapter()
        binding.rvUsers.adapter = userAdapter
    }

    private fun observe() = with(binding) {
        collectFlow(viewModel.state) { state ->

            progressBar.isVisible = state.loader

            state.data?.let {
                userAdapter.submitList(state.data)
            }
        }
        collectFlow(viewModel.sideEffect) { emit ->
            when(emit) {
                is HomeSideEffect.ShowError -> root.showSnackBar(emit.message)
            }
        }
    }

}