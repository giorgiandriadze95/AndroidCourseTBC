package com.example.summarytask2giorgiandriadze

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.summarytask2giorgiandriadze.databinding.ActivityUserDetailsBinding

class UserDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserDetailsBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setUp()
    }

    private fun setUp() = with(binding) {
        val user = intent.getParcelableExtra<User>(MainActivity.KEY_USER)

        if (user != null) {
            val userInfo = """
                Full Name: ${user.firstName} ${user.lastName}
                Birthday: ${user.birthday}
                Address: ${user.address}
                Email: ${user.email}
                Description: ${user.description}
            """.trimIndent()
            tvUserInfo.text = userInfo
        } else {
            tvUserInfo.text = getString(R.string.user_data_not_found)
        }

        btnGoBack.setOnClickListener { finish() }
    }
}
