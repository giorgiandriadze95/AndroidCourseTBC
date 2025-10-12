package com.example.homework8giorgiandriadze

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework8giorgiandriadze.databinding.ActivityMainBinding

class UserFormActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val userList = mutableListOf<UserData>()
    private var deletedCount = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        listeners()
    }

    private fun listeners() = with(binding) {
        btnAddUser.setOnClickListener { addUser() }
        btnRemoveUser.setOnClickListener { removeUser() }
        btnUpdateUser.setOnClickListener { updateUser() }
    }

    private fun getUserInput(): UserData? = with(binding) {
        val firstname = etFirstname.text.toString().trim()
        val lastname = etLastname.text.toString().trim()
        val ageText = etAge.text.toString().trim()
        val email = etEmail.text.toString().trim()

        if (firstname.isEmpty() || lastname.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
            tvStatus.showError(getString(R.string.please_fill_all_fields))
            return null
        }
        if (!email.contains('@')) {
            tvStatus.showError(getString(R.string.email_format_is_incorrect))
            return null
        }

        val age = ageText.toIntOrNull()
        if (age == null || age <= 0) {
            tvStatus.showError(getString(R.string.age_must_be_a_positive_number))
            return null
        }

        return UserData(firstname, lastname, age, email)
    }

    private fun addUser() {
        val newUser = getUserInput() ?: return
        val existingUser = userList.find { it.email == newUser.email }

        if (existingUser != null) {
            binding.tvStatus.showError(getString(R.string.user_already_exists))
        } else {
            userList.add(newUser)
            binding.tvStatus.showSuccess(getString(R.string.user_added_successfully))
            updateUserCounters()
        }
    }

    private fun removeUser() {
        val user = getUserInput() ?: return
        val existingUser = userList.find { it.email == user.email }

        if (existingUser != null) {
            userList.remove(existingUser)
            deletedCount++
            binding.tvStatus.showSuccess(getString(R.string.user_deleted_successfully))
            updateUserCounters()
        } else {
            binding.tvStatus.showError(getString(R.string.user_does_not_exist))
        }
    }

    private fun updateUser() {
        val updatedUser = getUserInput() ?: return
        val existingIndex = userList.indexOfFirst { it.email == updatedUser.email }

        if (existingIndex != -1) {
            userList[existingIndex] = updatedUser
            binding.tvStatus.showSuccess(getString(R.string.user_updated_successfully))
        } else {
            binding.tvStatus.showError(getString(R.string.user_does_not_exist))
        }
    }

    private fun updateUserCounters() = with(binding) {
        tvActiveCount.text = userList.size.toString()
        tvDeletedCount.text = deletedCount.toString()
    }
}