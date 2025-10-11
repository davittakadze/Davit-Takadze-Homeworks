package com.example.homeworkstbc

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkstbc.databinding.ActivityMainBinding
import com.example.homeworkstbc.databinding.ActivityUpdateUserBinding

class UpdateUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUpdateUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityUpdateUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listeners()
    }

    private fun listeners() {
        binding.btnSearch.setOnClickListener {
            val email = binding.searchEmail.text.toString()

            if (!validateSearchEmail(email)) {
                binding.alertTextUserSearch.visibility = View.VISIBLE
                return@setOnClickListener
            }
            binding.alertTextUserSearch.visibility = View.GONE
            binding.updateInfoContainer.visibility = View.VISIBLE
        }

        binding.btnDone.setOnClickListener {
            val firstName = binding.updateInputFirstName.text.toString()
            val lastName = binding.updateInputLastName.text.toString()
            val age = binding.updateInputAge.text.toString()
            val email = binding.searchEmail.text.toString()

            if(!validateNewInputs(firstName, lastName, age, email)) return@setOnClickListener

            UserRepository.updateUser(firstName, lastName, age, email)
            showToast("User updated successfully")

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validateSearchEmail(email: String): Boolean = UserRepository.usersContainer.containsKey(email)

    private fun validateNewInputs(firstName: String, lastName: String, age: String, email: String): Boolean {
        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()){
            showToast("Fill all fields")
            return false
        }

        return true
    }

    private fun showToast(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }

}