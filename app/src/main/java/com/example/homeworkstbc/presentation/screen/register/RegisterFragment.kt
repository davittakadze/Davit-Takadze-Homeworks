package com.example.homeworkstbc.presentation.screen.register

import androidx.fragment.app.viewModels
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentRegisterBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: RegisterViewModel by viewModels()

    override fun bind() {
        observe()
    }

    override fun listeners() = with(binding) {
        btnSave.setOnClickListener {
            saveData()
        }
        btnRead.setOnClickListener {
            viewModel.onEvent(RegisterEvent.ReadData)
        }
        btnClear.setOnClickListener {
            viewModel.onEvent(RegisterEvent.ClearData)
        }
    }

    private fun saveData() = with(binding) {
        val firstName = etFirstName.text.toString()
        val lastName = etLastName.text.toString()
        val email = etEmail.text.toString()

        viewModel.onEvent(
            RegisterEvent.SaveData(
                firstName = firstName,
                lastName = lastName,
                email = email
            )
        )
    }

    private fun observe() = with(binding) {
        collectFlow(viewModel.sideEffect) { emit ->
            when (emit) {
                is RegisterSideEffect.ReadData -> {
                    tvFirstName.text =
                        getString(R.string.first_name_read).plus(emit.userData.firstName)

                    tvLastName.text =
                        getString(R.string.last_name_read).plus(emit.userData.lastName)

                    tvEmail.text = getString(R.string.email_read).plus(emit.userData.email)
                }

                is RegisterSideEffect.ShowError -> {
                    root.showSnackBar(getString(emit.message))
                }

                is RegisterSideEffect.ClearData -> {
                    tvFirstName.text = ""
                    tvLastName.text = ""
                    tvEmail.text = ""
                    root.showSnackBar(getString(R.string.data_cleared))
                }

                is RegisterSideEffect.SaveData -> {
                    root.showSnackBar(getString(R.string.data_saved))
                    etEmail.text?.clear()
                    etFirstName.text?.clear()
                    etLastName.text?.clear()
                }
            }
        }
    }
}