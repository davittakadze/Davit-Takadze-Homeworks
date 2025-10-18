//package com.example.homeworkstbc
//
//import android.content.Intent
//import android.os.Bundle
//import androidx.activity.enableEdgeToEdge
//import androidx.appcompat.app.AppCompatActivity
//import androidx.core.view.ViewCompat
//import androidx.core.view.WindowInsetsCompat
//import com.example.homeworkstbc.databinding.ActivityAddUserBinding
//import android.util.Patterns
//
//class AddUserActivity : AppCompatActivity() {
//    private lateinit var binding: ActivityAddUserBinding
//
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//
//        binding = ActivityAddUserBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//
//        listeners()
//    }
//
//    private fun listeners() {
//        binding.btnAdd.setOnClickListener {
//            addUserInput()
//        }
//    }
//
//    private fun validate(firstName: String, lastName: String, age: String, email: String): Boolean {
//        if (firstName.isEmpty() || lastName.isEmpty() || age.isEmpty() || email.isEmpty()) {
//            binding.root.showSnackBar(getString(R.string.fill_all_fields))
//            return false
//        }
//
//        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
//            binding.root.showSnackBar(getString(R.string.enter_correct_email))
//            return false
//        }
//
//        return true
//    }
//
//    private fun addUserInput() {
//        val firstName = binding.inputFirstName.text.toString()
//        val lastName = binding.inputLastName.text.toString()
//        val age = binding.inputAge.text.toString()
//        val email = binding.inputEmail.text.toString()
//
//        if (!validate(firstName, lastName, age, email)) return
//
//        if (UserManager.usersContainer.containsKey(email)) {
//            binding.alertTextAddUser.setTextColor(getColor(R.color.red))
//            binding.alertTextAddUser.text = getString(R.string.user_already_exists)
//        } else {
//            binding.alertTextAddUser.setTextColor(getColor(R.color.green))
//            binding.alertTextAddUser.text = getString(R.string.user_added_successfully)
//            binding.root.showSnackBar(getString(R.string.user_added_successfully))
//
//            UserManager.addUser(firstName, lastName, age, email)
//
//            UserManager.numberOfActiveUsers++
//
//            val intent = Intent(this, MainActivity::class.java)
//            startActivity(intent)
//
//        }
//    }
//}