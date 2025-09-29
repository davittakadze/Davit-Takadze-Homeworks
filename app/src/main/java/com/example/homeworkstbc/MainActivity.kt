package com.example.homeworkstbc

import android.app.Activity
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

        val btnSave = binding.saveBtn
        val btnClear = binding.clearBtn

        btnSave.setOnClickListener {
            val email = binding.emailEdit.text.toString().trim()
            val username = binding.usernameEdit.text.toString().trim()
            val firstName = binding.firstNameEdit.text.toString().trim()
            val lastName = binding.lastNameEdit.text.toString().trim()
            val age = binding.ageEdit.text.toString().trim()


            //  ყველა ველი ცარიელია
            if (email.isEmpty() || username.isEmpty() ||
                firstName.isEmpty() || lastName.isEmpty() || age.isEmpty()) {
                Toast.makeText(this, "შეავსე ყველა ველი", Toast.LENGTH_SHORT ).show()
                return@setOnClickListener
            }

            // მეილის ვალიდაცია
            if (!email.contains('@') || !email.contains('.')) {
                Toast.makeText(this, "შეიყვანეთ სწორად Email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // იუზერნეიმის სიმბოლოები ნაკლებია 10-ზე
            if (username.length < 10){
                Toast.makeText(this, "Usermame უნდა იყოს მინიმუმ 10 სიმბოლო", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ასაკი
            if (age.toInt() < 1) {
                Toast.makeText(this, "შეიყვანეთ ასაკი სწორად", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            // ყველაფერი კარგადაა
            Toast.makeText(this, "მონაცემები შენახულია!", Toast.LENGTH_SHORT).show()
            binding.inputLayout.visibility = View.GONE

            binding.emailResult.text = "Email: $email"
            binding.usernameResult.text = "Username: $username"
            binding.firstNameResult.text = "First Name: $firstName"
            binding.lastNameResult.text = "Last Name: $lastName"
            binding.ageResult.text = "Age: $age"

            binding.resultLayout.visibility = View.VISIBLE

            binding.againBtn.setOnClickListener {
                binding.resultLayout.visibility = View.GONE
                binding.inputLayout.visibility = View.VISIBLE
                clearInputs()
            }

        }

        btnClear.setOnLongClickListener {
            clearInputs()
            Toast.makeText(this, "ყველა ველი გასუფთავებულია", Toast.LENGTH_SHORT).show()
            true
        }
    }
    private fun clearInputs() {
        binding.emailEdit.text.clear()
        binding.usernameEdit.text.clear()
        binding.firstNameEdit.text.clear()
        binding.lastNameEdit.text.clear()
        binding.ageEdit.text.clear()
    }

}