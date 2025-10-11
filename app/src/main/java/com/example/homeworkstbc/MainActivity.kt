package com.example.homeworkstbc

import android.annotation.SuppressLint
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

    private fun listeners() {

        binding.btnUpdateUser.setOnClickListener {
            val intent = Intent(this, UpdateUserActivity::class.java)
            startActivity(intent)
        }

        binding.btnAdd.setOnClickListener {
            addUserInput()
        }

        binding.btnRemove.setOnClickListener {
            val intent = Intent(this, RemoveUserActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validate(firstName: String, lastName: String, age: String, email: String) : Boolean {
        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()){
            showToast("Fill all fields")
            return false
        }

        if (!email.contains('@') || !email.contains('.') || email.contains(' ')) {
            showToast("Enter correct email")
            return false
        }

        return true
    }

    @SuppressLint("SetTextI18n")
    private fun addUserInput() {
        val firstName = binding.inputFirstName.text.toString()
        val lastName = binding.inputLastName.text.toString()
        val age = binding.inputAge.text.toString()
        val email = binding.inputEmail.text.toString()

        if(!validate(firstName, lastName, age, email)) return

        if (UserRepository.usersContainer.containsKey(email)) {
            binding.alertTextAddUser.setTextColor(getColor(R.color.red))
            binding.alertTextAddUser.text = getString(R.string.user_already_exists)
        } else {
            binding.alertTextAddUser.setTextColor(getColor(R.color.green))
            binding.alertTextAddUser.text = getString(R.string.user_added_successfully)
            binding.numberOfActive.text = "${getString(R.string.number_of_active_users)} ${++UserRepository.numberOfActiveUsers}"
            binding.numberOfDeleted.text = "${getString(R.string.number_of_deleted_users)} ${UserRepository.numberOfDeletedUsers}"
        }

        UserRepository.addUser(firstName, lastName, age, email)
    }

    private fun showToast(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }

    override fun onStart() {
        super.onStart()
        binding.numberOfActive.text = "${getString(R.string.number_of_active_users)} ${UserRepository.numberOfActiveUsers}"
        binding.numberOfDeleted.text = "${getString(R.string.number_of_deleted_users)} ${UserRepository.numberOfDeletedUsers}"
    }
}