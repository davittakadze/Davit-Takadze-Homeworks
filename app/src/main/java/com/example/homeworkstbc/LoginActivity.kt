package com.example.homeworkstbc

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkstbc.databinding.ActivityLoginBinding
import com.example.homeworkstbc.databinding.ActivityMainBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listeners()

    }

    private fun listeners() {
        binding.backFromLogIn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding.btnLogIn2.setOnClickListener {
            val password = binding.inputLogInPassword.text.toString()
            val email = binding.inputLogInEmail.text.toString()

            if (validate(password = password, email = email))
                Toast.makeText(this, getString(R.string.loged_in_successfully), Toast.LENGTH_SHORT).show()
            else Toast.makeText(this,
                getString(R.string.email_or_passwod_is_incorrect), Toast.LENGTH_SHORT).show()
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
}