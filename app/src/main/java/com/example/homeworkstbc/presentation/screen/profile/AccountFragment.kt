package com.example.homeworkstbc.presentation.screen.profile

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.databinding.FragmentAccountBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.notification.AppNotificationManager
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject

@AndroidEntryPoint
class AccountFragment : BaseFragment<FragmentAccountBinding>(FragmentAccountBinding::inflate) {
    private val viewModel: AccountViewModel by viewModels()
    private val args: AccountFragmentArgs by navArgs()

//    @Inject
//    lateinit var notificationManager: AppNotificationManager

    override fun bind() {
        observe()
        viewModel.onEvent(AccountEvent.LoadEmail)
    }

    override fun listeners() = with(binding) {
        btnLogOut.setOnClickListener {
            viewModel.onEvent(AccountEvent.LogOut)
        }
        btnHome.setOnClickListener {
            val action = AccountFragmentDirections.actionAccountFragmentToHomeFragment()
            findNavController().navigate(action)
        }
    }



    fun observe() = with(binding) {
        collectFlow(viewModel.sideEffect) {
            when(it) {
                AccountSideEffect.NavigateToLogin -> {
                    val action = AccountFragmentDirections.actionAccountFragmentToLoginFragment()
                    findNavController().navigate(action)
                }
            }
        }
        collectFlow(viewModel.state) { token ->
            if (token.token == null) tvTitle.text = args.email
            else tvTitle.text = token.token
        }
    }
}