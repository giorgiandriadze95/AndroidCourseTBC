package com.example.homework7giorgiandriadze

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework7giorgiandriadze.databinding.FinalImageBinding

class ImageActivity : AppCompatActivity() {
    private lateinit var binding: FinalImageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = FinalImageBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}