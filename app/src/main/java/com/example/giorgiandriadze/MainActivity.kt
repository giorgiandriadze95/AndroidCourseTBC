package com.example.giorgiandriadze

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import android.widget.ToggleButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setUp()
    }

    private fun setUp() {
        //   შემოვიტანოთ UI ელემენტები:
        val numberInput: EditText = findViewById(R.id.editText)
        val convertButton: Button = findViewById(R.id.button)
        val resultTextView: TextView = findViewById(R.id.textView)
        val languageToggle: ToggleButton = findViewById(R.id.toggleSwitch)

        //   შემოვიტანოთ კონვერტერები:
        val georgianConverter = ConverterGeorgian()
        val englishConverter = ConverterEnglish()

        //   პირველი ნაბიჯი - ღილაკზე დაჭერის ლოგიკა:
        convertButton.setOnClickListener {
            //   Input-ის რიცხვად გადაქცევა + შემოწმება:
            val input = numberInput.text.toString()
            val number: Int = input.toInt()

            if (number < 1 || number > 1000) {
                resultTextView.text = "რიცხვი უნდა იყოს 1-დან 1000-ის ჩათვლით"
                return@setOnClickListener
            }


            //   ენის არჩევა და კონვერტაცია:
            val convertedWord: String = if (languageToggle.isChecked) {
                englishConverter.convertToEnglish(number)

            } else {
                georgianConverter.convertToGeorgian(number)
            }

            //შედეგის დაბეჭდვა:
            resultTextView.text = convertedWord

        }
    }
}