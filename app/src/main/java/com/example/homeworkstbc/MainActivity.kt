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
import kotlin.math.PI


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var allWords = mutableListOf<String>()
    private var normalWords = mutableListOf<String>()
    private var anagrams = mutableListOf<String>()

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


        binding.btnSave.setOnClickListener {
            val textInput = binding.anagramInput.text.toString().trim()

            if (textInput.isEmpty()) {
                Toast.makeText(this, "Enter correct input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            allWords.add(textInput)
            binding.anagramInput.text.clear()

            Toast.makeText(this, "Saved: $textInput", Toast.LENGTH_SHORT).show()
        }

        binding.btnOutput.setOnClickListener {
            for (i in 0 until allWords.size) {
                var hasPair = false

                for (j in 0 until allWords.size) {
                    if (i != j) {
                        val w1 = allWords[i].lowercase().toCharArray().sorted().joinToString("")
                        val w2 = allWords[j].lowercase().toCharArray().sorted().joinToString("")

                        if (w1 == w2) {
                            hasPair = true
                            break
                        }
                    }
                }

                if (hasPair) anagrams.add(allWords[i])
                else normalWords.add(allWords[i])
            }

            var text = "Anagrams:\n"
            text += if (anagrams.isEmpty()) "None\n" else anagrams.joinToString(", ") + "\n"

            text += "\nNormal words:\n"
            text += if (normalWords.isEmpty()) "None" else normalWords.joinToString(", ")

            binding.anagramsConteiner.text = text
        }

        binding.clearBtn.setOnClickListener {
            binding.anagramInput.text.clear()
            allWords.clear()
            normalWords.clear()
            anagrams.clear()
            binding.anagramsConteiner.text = ""
        }

        // იმიტაცია უბრალოდ :D
        binding.btnConnect.setOnClickListener {
            Toast.makeText(this, "Connecting to BLE device...", Toast.LENGTH_SHORT).show()
            binding.hackerText.text = "Hello I am hacker from tbc it academy"
        }
    }
}