package com.example.pocketwise

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast

class RegisterActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegister = findViewById<TextView>(R.id.btnSignUp)

        btnRegister.setOnClickListener {
            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}