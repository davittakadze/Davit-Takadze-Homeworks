package com.example.homeworkstbc.screen

import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.helper.FragmentKeys
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentEditBinding

class EditFragment : BaseFragment<FragmentEditBinding>(FragmentEditBinding::inflate) {
    private val args: EditFragmentArgs by navArgs()

    override fun listeners() = with(binding) {
        btnSubmit.setOnClickListener {
            val newTitle = inputTitle.text.toString().trim()
            val newAddress = inputAddress.text.toString().trim()

            if (newTitle.isNotEmpty() && newAddress.isNotEmpty()) {
                val originalItem = args.addressItem

                val editedItem = originalItem.copy(
                    title = newTitle,
                    fullAddress = newAddress
                )

                val resultBundle = bundleOf(
                    FragmentKeys.KEY_EDITED_ITEM to editedItem
                )

                parentFragmentManager.setFragmentResult(
                    FragmentKeys.REQUEST_KEY_EDIT_ADDRESS,
                    resultBundle
                )

                findNavController().popBackStack()
            }
        }
    }

    override fun bind() = with(binding) {
        val item = args.addressItem

        inputTitle.setText(item.title)
        inputAddress.setText(item.fullAddress)
    }

}