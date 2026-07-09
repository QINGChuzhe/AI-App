package com.example.sevendays.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sevendays.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var b: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnLogin.setOnClickListener {
            val user = b.etUser.text.toString().ifBlank { "user" }
            getSharedPreferences("sevendays_pref", Context.MODE_PRIVATE).edit()
                .putString("username", user)
                .apply()
            setResult(Activity.RESULT_OK, Intent().putExtra("username", user))
            finish()
        }
    }
}
