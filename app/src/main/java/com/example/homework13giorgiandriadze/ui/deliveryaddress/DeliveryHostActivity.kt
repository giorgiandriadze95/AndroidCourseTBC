package com.example.homework13giorgiandriadze.ui.deliveryaddress

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework13giorgiandriadze.databinding.ActivityDeliveryHostBinding


class DeliveryHostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDeliveryHostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDeliveryHostBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}