package com.example.homeworkstbc.presentation.screen.contacts

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.databinding.FragmentContactsBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatListAdapter
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class ContactsFragment : BaseFragment<FragmentContactsBinding>(FragmentContactsBinding::inflate) {
    private lateinit var adapter: ChatListAdapter
    private val viewModel: ContactsViewModel by viewModels()

    override fun bind() {
        viewModel.onEvent(ContactEvent.FetchChatList)
        setUpAdapter()
        observe()
    }

    private fun setUpAdapter() {
        adapter = ChatListAdapter()
        binding.rvChats.adapter = adapter
        binding.rvChats.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun observe() = with(binding){

        collectFlow(viewModel.state) { state ->
            progressBar.isVisible = state.loader
        }

        collectFlow(viewModel.sideEffect) { effect ->
            when (effect) {
                is ContactsSideEffect.Error -> root.showSnackBar(effect.errorMessage)
                is ContactsSideEffect.Success -> adapter.submitList(effect.list)
                is ContactsSideEffect.FilterList -> adapter.submitList(effect.list)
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