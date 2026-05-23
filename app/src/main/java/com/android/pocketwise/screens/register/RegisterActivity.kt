package com.android.pocketwise.screens.register

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.FrameLayout
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.utils.getEditTextValue
import com.android.pocketwise.utils.showToast

class RegisterActivity : Activity(), RegisterContract.View {

    private lateinit var presenter: RegisterContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val app = application as PocketWise
        presenter = RegisterPresenter(this, app.prefsManager)

        findViewById<android.widget.Button>(R.id.registerButton).setOnClickListener {

            // etFullName holds the full name — split into first and last
            val fullName  = getEditTextValue(R.id.etFullName).trim()
            val nameParts = fullName.split(" ", limit = 2)
            val firstName = nameParts.getOrElse(0) { "" }
            val lastName  = nameParts.getOrElse(1) { "" }

            presenter.onRegisterClicked(
                firstName       = firstName,
                lastName        = lastName,
                email           = getEditTextValue(R.id.etEmail),
                password        = getEditTextValue(R.id.etPassword),
                confirmPassword = getEditTextValue(R.id.etConfirmPassword)
            )
        }

        findViewById<android.widget.TextView>(R.id.tvLoginLink).setOnClickListener {
            presenter.onLoginLinkClicked()
        }

        findViewById<FrameLayout>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    override fun showError(message: String) = showToast(message)

    override fun showSuccessAndRedirect() {
        showToast("Account created! Please log in.")
        navigateToLogin()
    }

    override fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}