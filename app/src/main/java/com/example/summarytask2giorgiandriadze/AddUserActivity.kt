package com.example.summarytask2giorgiandriadze

import android.app.Activity
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.summarytask2giorgiandriadze.databinding.ActivityAddUserBinding

class AddUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddUserBinding.inflate(layoutInflater)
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
        btnSaveUser.setOnClickListener {
            val first = etFirstName.text.toString().trim()
            val last = etLastName.text.toString().trim()
            val birthday = etBirthday.text.toString().trim()
            val address = etAddress.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val desc = etDesc.text.toString().trim()

            if (first.isEmpty() || last.isEmpty() || birthday.isEmpty() || address.isEmpty() || email.isEmpty() || desc.isEmpty()) {
                root.showSnackbar(getString(R.string.all_fields))
                return@setOnClickListener
            }

            val newUser = User(
                id = System.currentTimeMillis().toInt(),
                firstName = first,
                lastName = last,
                birthday = birthday,
                address = address,
                email = email,
                description = desc
            )

            val intent = intent
            intent.putExtra("new_user", newUser)
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}
