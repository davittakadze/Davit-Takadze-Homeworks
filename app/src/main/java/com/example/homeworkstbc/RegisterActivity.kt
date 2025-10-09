package com.example.homeworkstbc

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkstbc.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listeners()
    }
    private fun listeners() {
        binding.btnBackFromRegister.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding.btnRegisterNext.setOnClickListener {
            val password = binding.inputRegisterPassword.text.toString()
            val email = binding.inputRegisterEmail.text.toString()

            if (!validate(password = password, email = email))
                return@setOnClickListener showToast(getString(R.string.incorrect_input))

            val intent = Intent(this, RegisterActivity2::class.java)
            startActivity(intent)
        }
    }

    private fun validate(password: String, email: String): Boolean {
        if (password.isEmpty() || email.isEmpty()) return false

        val includesSymbol = email.contains('@')
        val includesPoint = email.contains('.')
        val includesSpace = email.contains(' ')

        if (!includesSymbol || !includesPoint || includesSpace) return false
        return true
    }

    private fun showToast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}