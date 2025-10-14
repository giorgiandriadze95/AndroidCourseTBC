package com.example.homework8giorgiandriadze

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.homework8giorgiandriadze.databinding.ActivityAddUserBinding

class AddUserActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddUserBinding
    private var currentAction: UserAction = UserAction.ADD
    private var existingUser: UserData? = null

    companion object {
        const val USER_KEY = "user_key"
        const val ACTION_KEY = "action_key"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddUserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setup()
    }
    private fun setup() = with(binding) {
        currentAction = intent.getSerializableExtra(ACTION_KEY) as? UserAction ?: UserAction.ADD
        existingUser = intent.getParcelableExtra(USER_KEY)

        if (currentAction == UserAction.UPDATE && existingUser != null) {
            etFirstname.setText(existingUser!!.firstname)
            etLastname.setText(existingUser!!.lastname)
            etAge.setText(existingUser!!.age.toString())
            etEmail.setText(existingUser!!.email)
            etEmail.isEnabled = false
            btnAction.text = getString(R.string.update_user)
            btnRemove.visibility = android.view.View.VISIBLE
        }

        btnAction.setOnClickListener {
            val firstname = etFirstname.text.toString().trim()
            val lastname = etLastname.text.toString().trim()
            val age = etAge.text.toString().toIntOrNull()
            val email = etEmail.text.toString().trim()

            if (firstname.isEmpty() || lastname.isEmpty() || age == null || email.isEmpty()) {
                root.showSnackbar(getString(R.string.please_fill_all_fields), true)
                return@setOnClickListener
            }

            if (!EmailValidator.isValid(email)) {
                root.showSnackbar(getString(R.string.email_format_is_incorrect), true)
                return@setOnClickListener
            }

            val user = UserData(firstname, lastname, age, email)
            val resultIntent = intent.apply { putExtra(USER_KEY, user) }
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        btnRemove.setOnClickListener {
            intent.putExtra(USER_KEY, existingUser)
            setResult(RESULT_FIRST_USER)
            finish()
        }
    }
}
