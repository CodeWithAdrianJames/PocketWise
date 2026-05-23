package com.android.pocketwise.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.budgetsetup.BudgetSetupActivity
import com.android.pocketwise.screens.dashboard.DashboardActivity
import com.android.pocketwise.screens.register.RegisterActivity
import com.android.pocketwise.utils.getEditTextValue
import com.android.pocketwise.utils.showToast

class LoginActivity : Activity(), LoginContract.View {

    private lateinit var presenter: LoginContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val app = application as PocketWise

        if (app.prefsManager.isLoggedIn()) {
            if (app.prefsManager.isBudgetSet()) {
                navigateToDashboard()
            } else {
                navigateToBudgetSetup()
            }
            return
        }

        presenter = LoginPresenter(this, app.prefsManager)

        findViewById<android.widget.Button>(R.id.loginButton).setOnClickListener {
            presenter.onLoginClicked(
                getEditTextValue(R.id.etEmail),
                getEditTextValue(R.id.etPassword)
            )
        }

        findViewById<TextView>(R.id.tvRegisterLink).setOnClickListener {
            presenter.onRegisterClicked()
        }
    }

    override fun showLoginSuccessMessage() = showToast("Welcome back!")

    override fun showLoginErrorMessage() =
        showToast("Invalid email or password.")

    override fun showEmptyFieldsError() =
        showToast("Please fill in all fields.")

    override fun navigateToDashboard() {
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }

    override fun navigateToBudgetSetup() {
        startActivity(Intent(this, BudgetSetupActivity::class.java))
        finish()
    }

    override fun navigateToRegisterScreen() {
        startActivity(Intent(this, RegisterActivity::class.java))
    }
}