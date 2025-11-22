package com.example.homeworkstbc.presentation.screen.contacts

import android.util.Log
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.databinding.FragmentContactsBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatListAdapter
import dagger.hilt.EntryPoint
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ContactsFragment : BaseFragment<FragmentContactsBinding>(FragmentContactsBinding::inflate) {
    private lateinit var adapter: ChatListAdapter
    private val viewModel: ContactsViewModel by viewModels()

    override fun bind() {
        viewModel.onEvent(ContactEvent.FetchChatList)

        adapter = ChatListAdapter()
        binding.rvChats.adapter = adapter
        binding.rvChats.layoutManager = LinearLayoutManager(requireContext())
        observe()

    }

    private fun observe() = with(binding){
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    progressBar.isVisible = state.loader
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is ContactsSideEffect.Error -> Log.d("taya", "dioasjoidsaji")
                        is ContactsSideEffect.Success -> adapter.submitList(effect.list)
                        is ContactsSideEffect.FilterList -> adapter.submitList(effect.list)
                    }
                }
            }
        }
    }

    override fun listeners() = with(binding) {
        btnSearch.setOnClickListener {
            val etSearch = etSearch.text.toString()

            viewModel.onEvent(ContactEvent.FilterList(etSearch))
        }
    }

}