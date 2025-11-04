package com.example.homeworkstbc.screen

import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.message.MessagesAdapter
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentChatBinding
import com.example.homeworkstbc.view_model.MessageViewModel
import kotlinx.coroutines.launch

class ChatFragment : BaseFragment<FragmentChatBinding>(FragmentChatBinding::inflate) {
    private val viewModel: MessageViewModel by viewModels()
    private val messagesAdapter: MessagesAdapter by lazy { MessagesAdapter() }


    override fun bind() = with(binding){
        setUpAdapter()
        observer()
    }

    override fun listeners() = with(binding){
        buttonSend.setOnClickListener {
            if (inputIsEmpty()) return@setOnClickListener

            val text = editTextMessage.text.toString()
            viewModel.sendMessage(text)
            editTextMessage.text?.clear()
        }
    }

    private fun observer() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.messagesContainer.collect {
                    messagesAdapter.submitList(viewModel.messagesContainer.value)
                }
            }
        }
    }

    private fun setUpAdapter() = with(binding) {
        rvMessages.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        rvMessages.adapter = messagesAdapter

        messagesAdapter.submitList(viewModel.messagesContainer.value)
    }
    private fun inputIsEmpty() = binding.editTextMessage.text.toString().isEmpty()

}