package com.example.homeworkstbc.presentation.screen.contacts

import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.homeworkstbc.databinding.FragmentContactsBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatListAdapter

class ContactsFragment : BaseFragment<FragmentContactsBinding>(FragmentContactsBinding::inflate) {
    private lateinit var adapter: ChatListAdapter
    private val viewModel: ContactsViewModel by viewModels()

    override fun bind() = with(binding) {
        adapter = ChatListAdapter()
        rvChats.adapter = adapter


    }

    override fun listeners() {

    }

}