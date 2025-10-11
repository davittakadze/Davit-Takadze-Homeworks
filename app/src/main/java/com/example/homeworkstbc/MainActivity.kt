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
import com.example.homeworkstbc.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val usersContainer = mutableMapOf<String, User>()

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
        val firstName = binding.inputFirstName.text.toString()
        val lastName = binding.inputLastName.text.toString()
        val age = binding.inputAge.text.toString()
        val email = binding.inputEmail.text.toString()


        listeners(firstName, lastName, age, email)
    }

    private fun listeners(firstName: String, lastName: String, age: String, email: String) {
        binding.btnUpdateUser.setOnClickListener {
            val intent = Intent(this, UpdateUserActivity::class.java)
            startActivity(intent)
        }

        binding.btnAdd.setOnClickListener {
            usersContainer[email] = User(firstName, lastName, age, email)
        }

        binding.btnRemove.setOnClickListener {
            binding.alertTextAddRemoveUser.text = "${usersContainer[email]}"
        }
    }
}