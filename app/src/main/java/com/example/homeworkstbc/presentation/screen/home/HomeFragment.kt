package com.example.homeworkstbc.presentation.screen.home


import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentHomeBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.home.user.UserAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private val viewModel: HomeViewModel by viewModels()
    private val userAdapter: UserAdapter by lazy { UserAdapter() }

    override fun bind() {
        setUpAdapter()
    }

    override fun listeners() {
        navigateBack()
    }

    private fun navigateBack() {
        binding.btnBack.setOnClickListener {
            val action = HomeFragmentDirections.actionHomeFragmentToAccountFragment(null)
            findNavController().navigate(action)
        }
    }

    private fun setUpAdapter() {
        binding.rvUsers.adapter = userAdapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.usersPagingFlow.collectLatest { pagingData ->
                userAdapter.submitData(pagingData)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            userAdapter.loadStateFlow.collectLatest { loadStates ->
                val isLoading = loadStates.refresh is LoadState.Loading

                binding.progressBar.isVisible = isLoading

                val errorState = loadStates.source.refresh as? LoadState.Error
                errorState?.let {
                    binding.root.showSnackBar(
                        it.error.localizedMessage ?: getString(R.string.unknown_error)
                    )
                }
            }
        }
    }
}