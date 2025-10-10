package com.example.homework7giorgiandriadze

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.homework7giorgiandriadze.databinding.ActivityRegisterStep1Binding


class RegisterStep1Activity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterStep1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterStep1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnNext.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if(email.isBlank()||password.isBlank()){
                Toast.makeText(this, "ველების შევსება აუცილებელია", Toast.LENGTH_SHORT).show()
            }
            else{
                startActivity<RegisterStep2Activity>()
            }
        }
    }



}
