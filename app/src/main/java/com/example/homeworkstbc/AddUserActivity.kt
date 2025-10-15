package com.example.homeworkstbc

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkstbc.databinding.ActivityAddUserBinding
import com.example.homeworkstbc.databinding.ActivityMainBinding

class AddUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        listeners()

    }

    private fun listeners() = with(binding) {

        btnSave.setOnClickListener {
            val firstName = inputFirstName.text.toString().trim()
            val lastName = inputLastName.text.toString().trim()
            val birthday = inputBirthday.text.toString().trim()
            val address = inputAddress.text.toString().trim()
            val email = inputEmail.text.toString().trim()

            // ვალიდაცია
            if (firstName.isEmpty() || lastName.isEmpty() || birthday.isEmpty() ||
                address.isEmpty() || email.isEmpty()
            ) {
                Toast.makeText(
                    this@AddUserActivity,
                    getString(R.string.please_fill_all_fields), Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val newId = if (UserManager.users.isEmpty()) 1 else UserManager.users.last().id + 1

            val newUser = User(
                id = newId,
                firstName = firstName,
                lastName = lastName,
                birthday = birthday,
                address = address,
                email = email
            )

            UserManager.addUser(newUser)

            Toast.makeText(this@AddUserActivity,
                getString(R.string.user_added_successfully), Toast.LENGTH_SHORT)
                .show()

            finish()
        }

    }
}