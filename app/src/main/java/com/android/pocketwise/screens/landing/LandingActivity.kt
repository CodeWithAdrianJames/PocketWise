package com.android.pocketwise.screens.landing

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.android.customapplication.R
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.screens.register.RegisterActivity

class LandingActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landing)

        findViewById<android.widget.Button>(R.id.btnGetStarted).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
            finish()
        }

        findViewById<android.widget.TextView>(R.id.tvLoginLink).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}