package com.example.homeworkstbc.presentation.screen.profile

import android.net.Uri
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentProfileBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.common.StringEnum
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.screen.profile.bottomSheet.ImagePickerBottomSheet
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : BaseFragment<FragmentProfileBinding>(FragmentProfileBinding::inflate) {
    private val viewModel: ProfileViewModel by viewModels()

    private val getContent =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                viewModel.onEvent(ProfileEvent.ProcessImage(it))
            }
        }

    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                viewModel.state.value.cameraImageUri?.let {
                    viewModel.onEvent(ProfileEvent.ProcessImage(it))
                }
            }
        }

    override fun bind() {
        observe()
    }

    override fun listeners() = with(binding) {
        btnAddPicture.setOnClickListener {
            val bottomSheet = ImagePickerBottomSheet(
                onTakePhoto = {
                    viewModel.onEvent(ProfileEvent.CreateTempImageFile)
                },
                onChooseFromGallery = {
                    getContent.launch("image/*")
                }
            )
            bottomSheet.show(parentFragmentManager, "ImagePickerBottomSheet")
        }
    }

    private fun observe() = with(binding) {
        collectFlow(viewModel.state) { state ->
            ivProfile.load(state.profileImage) {
                crossfade(true)
            }
            progressBar.isVisible = state.isLoading
        }
        collectFlow(viewModel.sideEffect) { emit ->
            when (emit) {
                is ProfileSideEffect.ShowError -> {
                    when (emit.message) {
                        StringEnum.IMAGE_UPLOAD_FAILED -> getString(R.string.image_upload_failed)
                    }
                }

                is ProfileSideEffect.UseCameraImageUri -> takePicture.launch(emit.uri)
            }
        }
    }

}