package com.example.homework4giorgiandriadze

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework4giorgiandriadze.databinding.ActivityMainBinding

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
        setUp()


    }

    private fun setUp() {
        binding.btnSave.setOnClickListener {
            val email = binding.email.text.toString()
            val username = binding.username.text.toString()
            val firstname = binding.firstname.text.toString()
            val lastname = binding.lastname.text.toString()
            val age = binding.age.text.toString()

            when {
                email.isEmpty() || username.isEmpty() || firstname.isEmpty() || lastname.isEmpty() || age.isEmpty() -> binding.message.setText(
                    "გთხოვთ, შეავსოთ ყველა ველი"
                )

                username.length < 10 -> binding.message.setText("Username უნდა იყოს მინიმუმ 10 სიმბოლო")

                else -> binding.message.setText("მონაცემები წარმატებით შეინახა")
            }
        }

    }
}