//package com.example.homeworkstbc
//
//import android.content.Intent
//import android.os.Bundle
//import android.util.Patterns
//import android.view.View
//import android.view.ViewGroup
//import android.widget.Toast
//import androidx.activity.enableEdgeToEdge
//import androidx.appcompat.app.AppCompatActivity
//import androidx.core.view.ViewCompat
//import androidx.core.view.WindowInsetsCompat
//import com.example.homeworkstbc.databinding.ActivityMainBinding
//import com.example.homeworkstbc.databinding.ActivityUpdateUserBinding
//import com.google.android.material.snackbar.Snackbar
//
//class UpdateUserActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityUpdateUserBinding
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//
//        binding = ActivityUpdateUserBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        setup()
//    }
//
//    private fun setup() {
//        intent.extras?.let {
//            val key = it.keySet().first()
//            val user = it.getParcelable<User>(key)
//
//            binding.updateInputFirstName.setText(user?.firstName)
//            binding.updateInputLastName.setText(user?.lastName)
//            binding.updateInputAge.setText(user?.age)
//            binding.updateInputEmail.setText(user?.email)
//
//            listeners(key)
//        }
//    }
//
//
//    private fun listeners(key: String) = with(binding) {
//        btnUpdate.setOnClickListener {
//            val firstName = updateInputFirstName.text.toString()
//            val lastName = updateInputLastName.text.toString()
//            val age = updateInputAge.text.toString()
//            val email = updateInputEmail.text.toString()
//
//            if (!validate(firstName,lastName,age,email)) return@setOnClickListener
//
//            UserManager.updateUser(firstName,lastName,age,email)
//            backToMainActivity()
//        }
//
//        btnDelete.setOnClickListener {
//            UserManager.removeUser(key)
//            UserManager.numberOfActiveUsers--
//            UserManager.numberOfDeletedUsers++
//
//            backToMainActivity()
//
//        }
//    }
//
//    private fun backToMainActivity() {
//        val resultIntent = Intent().apply {
//            putExtra("isUpdateSuccess", true)
//        }
//        setResult(RESULT_OK, resultIntent)
//        finish()
//    }
//
//    private fun validate(firstName: String, lastName: String, age: String, email: String): Boolean {
//        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()) {
//            binding.root.showSnackBar(getString(R.string.fill_all_fields))
//            return false
//        }
//        return true
//    }
//
//}