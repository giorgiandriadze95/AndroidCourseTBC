package com.example.finalsummary3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.finalsummary3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ConfigurationFragment())
                .commit()
        }
    }

    fun startGame(dimension: Int) {
        val gameFragment = GameFragment.newInstance(dimension)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, gameFragment)
            .addToBackStack(null)
            .commit()
    }

    fun navigateToConfiguration() {
        supportFragmentManager.popBackStack()
    }
}