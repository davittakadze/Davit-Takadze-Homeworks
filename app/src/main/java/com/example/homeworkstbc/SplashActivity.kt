package com.example.homeworkstbc

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.homeworkstbc.databinding.ActivitySplashBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private lateinit var b: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(b.root)

        // 1.5 წმ ვაჩვენოთ სპლეში და ჩავრთოთ Main
        lifecycleScope.launch {
            delay(1500) // შეცვალე რამდენიც გინდა (მილიწამებში)
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish() // back-ზე რომ სპლეში აღარ დაბრუნდეს
            // სურვილისამებრ: გადასვლის ანიმაცია
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}