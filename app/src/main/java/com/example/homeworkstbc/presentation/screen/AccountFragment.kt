package com.example.homeworkstbc.presentation.screen

import android.view.View
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.data.TokenManager
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentAccountBinding
import com.example.homeworkstbc.presentation.AuthUiState
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.user.UserAdapter
import com.example.homeworkstbc.presentation.view_model.AccountViewModel
import kotlinx.coroutines.launch

class AccountFragment : BaseFragment<FragmentAccountBinding>(FragmentAccountBinding::inflate) {
    private val viewModel: AccountViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return AccountViewModel(TokenManager(requireContext())) as T
            }
        }
    }
    private lateinit var userAdapter: UserAdapter

    override fun bind() {
        userAdapter = UserAdapter()
        binding.rvUsers.adapter = userAdapter
        observe()
    }

    fun observe() = with(binding){
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiStateEmail.collect { email ->
                    tvTitle.text = email
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.logoutEvent.collect {
                val action = AccountFragmentDirections.actionAccountFragmentToLoginFragment()
                findNavController().navigate(action)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.usersListState.collect { state ->
                    when (state) {
                        is AuthUiState.Loading -> {
                            progressBar.visibility = View.VISIBLE
                        }
                        is AuthUiState.Success -> {
                            progressBar.visibility = View.GONE
                            // 3. ვაწვდით სიას ადაპტერს
                            userAdapter.submitList(state.data.data)
                        }
                        is AuthUiState.Error -> {
                            progressBar.visibility = View.GONE
                            root.showSnackBar(state.message)
                        }
                        is AuthUiState.Idle -> {
                            progressBar.visibility = View.GONE
                        }
                    }
                }
            }
        }
    }

    override fun listeners() = with(binding) {
        btnLogOut.setOnClickListener {
            viewModel.logOut()
        }
    }

}