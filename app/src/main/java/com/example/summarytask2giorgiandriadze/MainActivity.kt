package com.example.summarytask2giorgiandriadze

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.summarytask2giorgiandriadze.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        const val KEY_USER = "key_user"
    }

    private val users = listOf(
        User(1,
            getString(R.string.fg),
            getString(R.string.oniani),
            getString(R.string.date),
            getString(R.string.place), getString(R.string.grisha_mail), getString(R.string.desc)),
        User(2,
            getString(R.string.jemal),
            getString(R.string.kakauridze),
            getString(R.string._1714647601641),
            getString(R.string.place1), getString(R.string.jemal_gmail_com),
            getString(R.string.engineering)),
        User(3,
            getString(R.string.omger), getString(R.string.kakauridze1),
            getString(R.string._1724647701641),
            getString(R.string._18), getString(R.string.omger_gmail_com), getString(R.string.desc2)),
        User(32,
            getString(R.string.boris),
            getString(R.string.garuchava),
            getString(R.string._1714947701641), getString(R.string._14), "",
            getString(R.string.dont_have_email)),
        User(34,
            getString(R.string.abto),
            getString(R.string.sixarulidze),
            getString(R.string._1711947701641), getString(R.string.poti),
            getString(R.string.tebzi_gmail_com), getString(R.string.desc3))
    )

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
        setUp()
    }

    private fun setUp() = with(binding) {
        btnFindUser.setOnClickListener {
            val input = etEmail.text.toString().trim()
            if (input.isEmpty()) {
                root.showSnackbar(getString(R.string.please_enter_email))
                return@setOnClickListener
            }

            val foundUser = users.find {
                it.firstName.contains(input, true) ||
                        it.lastName.contains(input, true) ||
                        it.email.contains(input, true) ||
                        it.address.contains(input, true) ||
                        it.birthday.contains(input, true)
            }

            if (foundUser != null) {
                val intent = Intent(this@MainActivity, UserDetailsActivity::class.java).apply {
                    putExtra(KEY_USER, foundUser)
                }
                startActivity(intent)
            } else {
                root.showSnackbar("User not found")
            }
        }

        btnAddUser.setOnClickListener {
            root.showSnackbar(getString(R.string.add_user_clicked))
        }
    }
}
