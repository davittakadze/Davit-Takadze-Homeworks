package com.example.homeworkstbc.presentation.screen.activity

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.NavHostFragment
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.ActivityMainBinding
import com.example.homeworkstbc.presentation.extension.showSnackBar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val viewModel: MainActivityViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        askNotificationPermission()
        handleNavigationIntent(intent)
        observeFCMToken()
        viewModel.onEvent(MainActivityEvent.GetFCMToken)
    }

    private fun observeFCMToken() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when(effect) {
                        is MainActivitySideEffect.SendToken -> {
                            Log.d("FCMToken", "Token: ${effect.token}")
                        }
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleNavigationIntent(intent)
    }

    private fun handleNavigationIntent(intent: Intent?) {
        val type = intent?.extras?.getString("type")

        if (type != null) {
            val navHostFragment =
                supportFragmentManager.findFragmentById(R.id.my_nav_host_fragment) as? NavHostFragment
            val navController = navHostFragment?.navController

            when (type) {
                "channel one" -> navController?.navigate(R.id.homeFragment)
                "channel two" -> navController?.navigate(R.id.registerFragment)
            }
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { isGranted: Boolean ->
        if (!isGranted) {
            binding.root.showSnackBar(getString(R.string.notification_permission_is_required_to_show_notifications))
        }
    }


    private fun askNotificationPermission() = with(binding) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS) -> {
                    binding.root.showSnackBar(getString(R.string.notifications_permission_is_required_to_show_notifications))
                }
                else -> requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}