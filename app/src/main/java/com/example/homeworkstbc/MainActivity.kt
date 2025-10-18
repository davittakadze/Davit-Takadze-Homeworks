package com.example.homeworkstbc

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import com.example.homeworkstbc.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
//    private val launcher =
//        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
//            if (result.resultCode == RESULT_OK) {
//                val isSuccess = result.data?.getBooleanExtra("isUpdateSuccess", false) ?: false
//                if (isSuccess) {
//                    binding.root.showSnackBar(getString(R.string.completed))
//                    setActiveDeletedUI()
//                }
//            }
//        }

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
//        setActiveDeletedUI()
//        listeners()
    }

//    private fun listeners() = with(binding) {
//
//        btnUpdateUser.setOnClickListener {
//            if (UserManager.usersContainer.isEmpty()) {
//                root.showSnackBar(getString(R.string.there_are_no_users))
//                return@setOnClickListener
//            }
//
//            val randomUser = UserManager.usersContainer.entries.random()
//
//            val intent = Intent(this@MainActivity, UpdateUserActivity::class.java)
//            val bundle = Bundle().apply {
//                putParcelable(randomUser.key, randomUser.value)
//            }
//            intent.putExtras(bundle)
//
//            launcher.launch(intent)
//        }
//
//        btnAdd.setOnClickListener {
//            val intent = Intent(this@MainActivity, AddUserActivity::class.java)
//            startActivity(intent)
//        }
//    }
//
//    @SuppressLint("SetTextI18n")
//    private fun setActiveDeletedUI() = with(binding) {
//        numberOfActive.text =
//            "${getString(R.string.number_of_active_users)} ${UserManager.numberOfActiveUsers}"
//        numberOfDeleted.text =
//            "${getString(R.string.number_of_deleted_users)} ${UserManager.numberOfDeletedUsers}"
//    }
}