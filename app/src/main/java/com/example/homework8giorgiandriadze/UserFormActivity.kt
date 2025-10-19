package com.example.homework8giorgiandriadze

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework8giorgiandriadze.databinding.ActivityMainBinding
import kotlin.random.Random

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

        supportFragmentManager.setFragmentResultListener("user_result", this) { _, bundle ->
            val user = bundle.getParcelable<UserData>(UserFormFragment.USER_KEY)
            val action = bundle.getSerializable(UserFormFragment.ACTION_KEY) as? UserAction
            if (user != null && action != null) {
                handleUserAddOrUpdate(user)
            }
        }

        supportFragmentManager.setFragmentResultListener("user_remove", this) { _, bundle ->
            val user = bundle.getParcelable<UserData>(UserFormFragment.USER_KEY)
            if (user != null) {
                handleUserRemove(user)
            }
        }

        setup()
    }

    private fun setup() = with(binding) {
        btnAddUser.setOnClickListener { openAddUserScreen() }
        btnUpdateUser.setOnClickListener { handleUpdateClick() }
        btnRemoveUser.setOnClickListener { removeUserFromMain() }
    }

    private fun openAddUserScreen() {
        val fragment = UserFormFragment.newInstance(UserAction.ADD)
        supportFragmentManager.beginTransaction()
            .replace(android.R.id.content, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun handleUpdateClick() {
        if (userList.isEmpty()) {
            binding.root.showSnackbar(getString(R.string.user_does_not_exist), true)
            return
        }

        val randomUser = userList[Random.nextInt(userList.size)]
        val fragment = UserFormFragment.newInstance(UserAction.UPDATE, randomUser)

        supportFragmentManager.beginTransaction()
            .replace(android.R.id.content, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun handleUserAddOrUpdate(user: UserData) {
        val existingIndex = userList.indexOfFirst { it.email == user.email }

        if (existingIndex != -1) {
            userList[existingIndex] = user
            binding.root.showSnackbar(getString(R.string.user_updated_successfully))
        } else {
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
        binding.root.showSnackbar(
            "${removed.firstname} ${removed.lastname} ${getString(R.string.user_deleted_successfully)}"
        )
        updateUserCounters()
    }
}
