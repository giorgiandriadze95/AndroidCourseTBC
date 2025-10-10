package com.example.homework7giorgiandriadze

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.homework7giorgiandriadze.databinding.ActivityRegisterStep2Binding

class RegisterStep2Activity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterStep2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterStep2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnSignUp.setOnClickListener {
         val username = binding.etUsername.text.toString()

         if (username.isBlank()) {
             Toast.makeText(this, "სახელის შეყვანა აუცილებელია", Toast.LENGTH_SHORT).show()
         }

         else{
             Toast.makeText(this, "რეგისტრაცია წარმატებულია", Toast.LENGTH_SHORT).show()
             startActivity<LoginActivity>()
             finish()
         }

        }

    }
}
