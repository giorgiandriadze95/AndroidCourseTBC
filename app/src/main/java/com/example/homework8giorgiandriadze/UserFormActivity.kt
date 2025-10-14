package com.example.homework8giorgiandriadze

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework8giorgiandriadze.databinding.ActivityMainBinding
import kotlin.random.Random

class UserFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val userList = mutableListOf<UserData>()
    private var deletedCount = 0

    companion object {
        const val USER_KEY = "user_key"
        const val ACTION_KEY = "action_key"
    }

    private val userResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        when (result.resultCode) {
            Activity.RESULT_OK -> {
                val newUser = result.data?.getParcelableExtra<UserData>(USER_KEY)
                newUser?.let { handleUserAddOrUpdate(it) }
            }

            Activity.RESULT_FIRST_USER -> {
                val deletedUser = result.data?.getParcelableExtra<UserData>(USER_KEY)
                deletedUser?.let { handleUserRemove(it) }
            }
        }
    }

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

        setup()
    }

    private fun setup() = with(binding) {
        btnAddUser.setOnClickListener { openAddUserScreen() }
        btnUpdateUser.setOnClickListener { handleUpdateClick() }
        btnRemoveUser.setOnClickListener { removeUserFromMain() }
    }

    private fun openAddUserScreen() {
        val intent = Intent(this, AddUserActivity::class.java).apply {
            putExtra(ACTION_KEY, UserAction.ADD)
        }
        userResultLauncher.launch(intent)
    }

    private fun handleUpdateClick() {
        if (userList.isEmpty()) {
            binding.root.showSnackbar(getString(R.string.user_does_not_exist), true)
            return
        }

        val randomUser = userList[Random.nextInt(userList.size)]

        val intent = Intent(this, AddUserActivity::class.java).apply {
            putExtra(ACTION_KEY, UserAction.UPDATE)
            putExtra(USER_KEY, randomUser)
        }
        userResultLauncher.launch(intent)
    }

    private fun handleUserAddOrUpdate(user: UserData) {
        val existingIndex = userList.indexOfFirst { it.email == user.email }

        if (existingIndex != -1) {
            // update
            userList[existingIndex] = user
            binding.root.showSnackbar(getString(R.string.user_updated_successfully))
        } else {
            // add
            userList.add(user)
            binding.root.showSnackbar(getString(R.string.user_added_successfully))
        }
        updateUserCounters()
    }

    private fun handleUserRemove(user: UserData) {
        val existingUser = userList.find { it.email == user.email }
        if (existingUser != null) {
            userList.remove(existingUser)
            deletedCount++
            binding.root.showSnackbar(getString(R.string.user_deleted_successfully))
        } else {
            binding.root.showSnackbar(getString(R.string.user_does_not_exist), true)
        }
        updateUserCounters()
    }

    private fun updateUserCounters() = with(binding) {
        tvActiveCount.text = userList.size.toString()
        tvDeletedCount.text = deletedCount.toString()
    }

    private fun removeUserFromMain() {
        if (userList.isEmpty()) {
            binding.root.showSnackbar(getString(R.string.user_does_not_exist), true)
            return
        }
        val removed = userList.removeAt(userList.size - 1)
        deletedCount++
        binding.root.showSnackbar("${removed.firstname} ${removed.lastname} ${getString(R.string.user_deleted_successfully)}")
        updateUserCounters()
    }
}
