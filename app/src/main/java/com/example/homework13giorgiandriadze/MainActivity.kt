package com.example.homework13giorgiandriadze

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework13giorgiandriadze.ui.deliveryaddress.DeliveryHostActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = Intent(this, DeliveryHostActivity::class.java)
        startActivity(intent)

        finish()
    }
}