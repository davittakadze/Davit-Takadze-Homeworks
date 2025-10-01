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
    private val users = mutableMapOf<String, String>()
    private var countUsers = 0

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

        binding.addBtn.setOnClickListener {
            val inputFullName = binding.inputFullName.text.toString()
            val inputEmail = binding.inputEmail.text.toString()

            // Full name validation
            var includesDigit = inputFullName.any { it.isDigit() }
            var iclunesSpace = inputFullName.contains(" ")

            if (includesDigit || inputFullName.length < 1 || !iclunesSpace)
            {
                Toast.makeText(this, "Enter correct full name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            // Email validation
            val includesSymbol = inputEmail.contains("@") // includes @
            val includesDot = inputEmail.contains(".") // includes .
            val symbolAmountMin = inputEmail.length > 4 // min 5 symbol
            val emailSpace = inputEmail.contains(" ")

            if (!includesSymbol || !includesDot || !symbolAmountMin || emailSpace) {
                Toast.makeText(this, "Enter correct Email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // Success
            Toast.makeText(this, "User added", Toast.LENGTH_SHORT).show()

            if (users.containsKey(inputEmail)) {
                Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            users[inputEmail] = inputFullName

            binding.inputEmail.text.clear()
            binding.inputFullName.text.clear()
            countUsers++
            binding.countUsersText.text = "Users -> $countUsers"

        }

        binding.getUserInfoBtn.setOnClickListener {
            val findEmail = binding.findByEmail.text.toString()
            if (users.contains(findEmail)) {
            binding.outputFullName.text = "Full name: ${users[findEmail]}"
            binding.outputEmail.text = "Email: $findEmail"
            } else {
                Toast.makeText(this, "Email does not exists", Toast.LENGTH_SHORT).show()
            }

        }

    }
}