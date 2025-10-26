package com.example.homeworkstbc.screen

import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.helper.FragmentKeys
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentAddAddressBinding
import com.example.homeworkstbc.extension.showSnackBar

class AddAddressFragment : BaseFragment<FragmentAddAddressBinding>(FragmentAddAddressBinding::inflate) {

    override fun listeners() = with(binding) {
        btnAdd.setOnClickListener {
            val title = inputTitle.text.toString()
            val address = inputAddress.text.toString()
            if (title.isEmpty() || address.isEmpty()) {
                root.showSnackBar(getString(R.string.fill_all_fields))
                return@setOnClickListener
            }

            val result = bundleOf(
                FragmentKeys.KEY_TITLE to title,
                FragmentKeys.KEY_ADDRESS to address
            )

            parentFragmentManager.setFragmentResult(
                FragmentKeys.REQUEST_KEY_ADD_ADDRESS, result
            )

            findNavController().popBackStack()
        }

    }

    override fun bind() {
    }


}