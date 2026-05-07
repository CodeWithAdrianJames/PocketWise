package com.android.pocketwise.screens.login

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.data.models.UserInfo
import com.android.pocketwise.screens.dashboard.DashboardActivity
import com.android.pocketwise.utils.getEditTextValue
import com.android.pocketwise.utils.showToast

class LoginActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val buttonLogin = findViewById<Button>(R.id.loginButton)

        buttonLogin.setOnClickListener {
            val emailInput = getEditTextValue(R.id.etEmail)
            val passwordInput = getEditTextValue(R.id.etPassword)

            if (emailInput.isNotEmpty() && passwordInput.isNotEmpty()) {
                val myApplication = application as PocketWise

                // input validation og comparison
                if (emailInput.equals(myApplication.username, ignoreCase = true)
                    && passwordInput.equals(myApplication.password, ignoreCase = true)) {

                    val userInfo = UserInfo(username = emailInput, password = passwordInput)
                    myApplication.setUserInfo(userInfo)

                    startActivity(Intent(this, DashboardActivity::class.java))
                    showToast("Login successful!")

                    finish()
                } else {
                    showToast("Login failed! Invalid credentials.")
                }
            } else {
                showToast("Fields must not be empty")
            }
        }
    }
}