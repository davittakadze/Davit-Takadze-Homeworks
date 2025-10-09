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
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityLoginBinding.inflate(layoutInflater)
        auth = FirebaseAuth.getInstance()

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
                showToast(getString(R.string.logged_in_successfully))
            else showToast(getString(R.string.email_or_passwod_is_incorrect))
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