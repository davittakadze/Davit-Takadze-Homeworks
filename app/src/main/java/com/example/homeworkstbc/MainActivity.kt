package com.example.homeworkstbc

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import androidx.core.widget.addTextChangedListener
import com.example.homeworkstbc.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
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
        listeners()
    }

    private fun listeners() = with(binding) {
        inputUser.addTextChangedListener { text ->
            val query = text.toString().trim()

            if (UserManager.users.isEmpty()) {
                tvResult.text = getString(R.string.user_not_found)
                return@addTextChangedListener
            }

            val foundUser = UserManager.users.find {
                it.email.equals(query, true) ||
                        it.firstName.equals(query, true) ||
                        it.lastName.equals(query, true) ||
                        it.address.equals(query, true) ||
                        it.birthday.equals(query, true)
            }

            tvResult.text = foundUser?.let {
                """
                ID: ${it.id}
                Name: ${it.firstName} ${it.lastName}
                Birthday: ${it.birthday}
                Address: ${it.address}
                Email: ${it.email}
                """.trimIndent()
            } ?: getString(R.string.user_not_found)
        }

        btnAddUser.setOnClickListener {
            val intent = Intent(this@MainActivity, AddUserActivity::class.java)
            startActivity(intent)
        }
    }
}