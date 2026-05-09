package com.android.pocketwise.screens.login

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.login.dashboard.DashboardActivity
import com.android.pocketwise.screens.login.register.RegisterActivity
import com.android.pocketwise.utils.showToast

class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModels {
        val app = application as PocketWise
        LoginViewModelFactory(app.userRepository, app.sessionManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Auto-login if session is active
        val app = application as PocketWise
        if (app.sessionManager.isLoggedIn()) {
            goToDashboard()
            return
        }

        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.loginButton)
        val tvRegister = findViewById<TextView>(R.id.tvcreateAccount)
        val ivToggle = findViewById<ImageView>(R.id.ivTogglePassword)
        val progressBar = findViewById<ProgressBar>(R.id.loginProgress) // add to XML

        var passwordVisible = false
        ivToggle.setOnClickListener {
            passwordVisible = !passwordVisible
            etPassword.inputType = if (passwordVisible)
                android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            else
                android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            etPassword.setSelection(etPassword.text.length)
            ivToggle.alpha = if (passwordVisible) 1f else 0.5f
        }

        btnLogin.setOnClickListener {
            viewModel.login(etEmail.text.toString(), etPassword.text.toString())
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        viewModel.state.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    btnLogin.isEnabled = false
                }
                is LoginState.Success -> {
                    progressBar.visibility = View.GONE
                    showToast("Welcome back!")
                    goToDashboard()
                }
                is LoginState.Error -> {
                    progressBar.visibility = View.GONE
                    btnLogin.isEnabled = true
                    showToast(state.message)
                }
                else -> {
                    progressBar.visibility = View.GONE
                    btnLogin.isEnabled = true
                }
            }
        }
    }

    private fun goToDashboard() {
        startActivity(Intent(this, DashboardActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        })
        finish()
    }
}