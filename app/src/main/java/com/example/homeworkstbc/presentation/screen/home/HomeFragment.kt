package com.example.homeworkstbc.presentation.screen.home


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.homeworkstbc.data.auth.RetrofitInstance
import com.example.homeworkstbc.data.repository.HomeRepository
import com.example.homeworkstbc.databinding.FragmentHomeBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.home.user.UserAdapter


class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private lateinit var userAdapter: UserAdapter
    private val viewModel: HomeViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repository = HomeRepository(RetrofitInstance.userApi)
                @Suppress("UNCHECKED_CAST")
                return HomeViewModel(repository) as T
            }
        }
    }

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