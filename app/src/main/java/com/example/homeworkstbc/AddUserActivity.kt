package com.example.homeworkstbc

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.isDigitsOnly
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homeworkstbc.databinding.ActivityAddUserBinding
import com.example.homeworkstbc.databinding.ActivityMainBinding
import org.intellij.lang.annotations.Language
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import android.util.Patterns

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
            val birthdayTimeStamp = inputBirthday.text.toString().trim()
            val address = inputAddress.text.toString().trim()
            val email = inputEmail.text.toString().trim()


            if (!validate(
                    firstName = firstName,
                    lastName = lastName,
                    birthdayTimeStamp = birthdayTimeStamp,
                    address = address,
                    email = email
                )) return@setOnClickListener

            val dateTime = Instant.ofEpochMilli(birthdayTimeStamp.toLong()).atZone(ZoneId.systemDefault()).toLocalDateTime()
            val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
            val formatedBirthday = dateTime.format(formatter)


            val newId = if (UserManager.users.isEmpty()) 1 else UserManager.users.last().id + 1

            val newUser = User(
                id = newId,
                firstName = firstName,
                lastName = lastName,
                birthday = formatedBirthday,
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

    private fun validate(firstName: String, lastName: String, birthdayTimeStamp: String, address: String, email: String): Boolean = with(binding) {
        if (firstName.isEmpty() || lastName.isEmpty() || birthdayTimeStamp.isEmpty() ||
            address.isEmpty() || email.isEmpty()
        ) {
            root.showSnackBar(getString(R.string.please_fill_all_fields))
            return false
        }

        if (!birthdayTimeStamp.isDigitsOnly()) {
            root.showSnackBar(getString(R.string.enter_correct_birthday_time_stamp))
            return false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            root.showSnackBar(getString(R.string.enter_correct_email))
            return false
        }

        return true
    }
}