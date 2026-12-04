package com.dignerdranch.anroid.prakt1
import android.content.Intent
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BankActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etLogin = findViewById<EditText>(R.id.etLogin)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (login.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Введите логин и пароль", Toast.LENGTH_SHORT).show()
            } else {
                val sharedPref = getSharedPreferences("BankPrefs", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("USER_LOGIN", login)
                editor.putString("USER_PASSWORD", password)
                editor.apply()

                val intent = Intent(this, CreditCalculatorActivity::class.java)
                startActivity(intent)
            }
        }
    }
}