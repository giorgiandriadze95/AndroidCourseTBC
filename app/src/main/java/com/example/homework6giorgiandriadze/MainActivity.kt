package com.example.homework6giorgiandriadze

import android.util.Log
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework6giorgiandriadze.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("method", "onCreate")
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }

    override fun onStart() {
        super.onStart()
        Log.d("method", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("method", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("method", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("method", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("method", "onDestroy")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("method", "onRestart")
    }

}