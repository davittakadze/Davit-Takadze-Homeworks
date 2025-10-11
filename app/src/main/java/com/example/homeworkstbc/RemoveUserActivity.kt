package com.example.homeworkstbc

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkstbc.databinding.ActivityMainBinding
import com.example.homeworkstbc.databinding.ActivityRemoveUserBinding

class RemoveUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRemoveUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        binding = ActivityRemoveUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listeners()
    }

    private fun listeners() {
        binding.btnDone.setOnClickListener {
            val email = binding.inputDeleteEmail.text.toString()
            if (!userExists(email)) {
                binding.alertTextRemoveUser.text =
                    getString(R.string.user_does_not_exist)

                return@setOnClickListener
            }

            UserRepository.removeUser(email)
            showToast(getString(R.string.user_deleted_successfully))

            UserRepository.numberOfActiveUsers--
            UserRepository.numberOfDeletedUsers++

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
    private fun userExists(email: String): Boolean = UserRepository.usersContainer.containsKey(email)

    private fun showToast(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }
}