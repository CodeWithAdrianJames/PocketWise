package com.android.pocketwise.screens.login.register

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.dashboard.showToast
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.screens.register.RegisterState
import com.android.pocketwise.screens.register.RegisterViewModel
import com.android.pocketwise.screens.register.RegisterViewModelFactory

class RegisterActivity : AppCompatActivity() {

    private val viewModel: RegisterViewModel by viewModels {
        RegisterViewModelFactory((application as PocketWise).userRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etFirstName = findViewById<EditText>(R.id.etFirstName)
        val etLastName = findViewById<EditText>(R.id.etLastName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvLogin = findViewById<TextView>(R.id.tvAlreadyHaveAccount)
        val progressBar = findViewById<ProgressBar>(R.id.registerProgress)

        btnRegister.setOnClickListener {
            viewModel.register(
                etEmail.text.toString(),
                etPassword.text.toString(),
                etConfirmPassword.text.toString(),
                etFirstName.text.toString(),
                etLastName.text.toString()
            )
        }

        tvLogin.setOnClickListener { finish() }

        viewModel.state.observe(this) { state ->
            when (state) {
                is RegisterState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    btnRegister.isEnabled = false
                }
                is RegisterState.Success -> {
                    progressBar.visibility = View.GONE
                    showToast("Account created! Please log in.")
                    startActivity(Intent(this, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    })
                    finish()
                }
                is RegisterState.Error -> {
                    progressBar.visibility = View.GONE
                    btnRegister.isEnabled = true
                    showToast(state.message)
                }
                else -> {
                    progressBar.visibility = View.GONE
                    btnRegister.isEnabled = true
                }
            }
        }
    }
}