package com.example.homeworkstbc.presentation.screen.profile.bottomSheet

import com.example.homeworkstbc.databinding.LayoutBottomSheetBinding
import com.example.homeworkstbc.presentation.common.BaseBottomSheet

class ImagePickerBottomSheet(
    private val onTakePhoto: () -> Unit,
    private val onChooseFromGallery: () -> Unit,
) : BaseBottomSheet<LayoutBottomSheetBinding>(LayoutBottomSheetBinding::inflate) {
    override fun listeners() {
        setUpListeners()
    }

    private fun setUpListeners() = with(binding) {
        btnTakePhoto.setOnClickListener {
            onTakePhoto.invoke()
            dismiss()
        }
        btnChooseGallery.setOnClickListener {
            onChooseFromGallery.invoke()
            dismiss()
        }
    }
}