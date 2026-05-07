package com.android.pocketwise.screens.profile

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import com.android.customapplication.R
import com.android.pocketwise.data.repositories.ProfileModel
import com.android.pocketwise.screens.dashboard.DashboardActivity

class ProfileActivity : Activity(), ProfileContract.View {

    private lateinit var presenter: ProfileContract.Presenter

    private lateinit var textviewUsername: TextView
    private lateinit var textviewEmail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize Presenter
        presenter = ProfilePresenter(this, ProfileModel())

        // Bind Views
        textviewUsername = findViewById(R.id.profileName)
        textviewEmail = findViewById(R.id.profileEmail)
        val buttonBack = findViewById<TextView>(R.id.backBtn)

        // Delegate click to Presenter
        buttonBack.setOnClickListener {
            presenter.onBackClicked()
        }

        // Grab intent data and pass it to Presenter
        val name = intent?.getStringExtra("name")
        val email = intent?.getStringExtra("email")
        presenter.loadProfileData(name, email)
    }

    // --- Contract Implementation ---

    override fun displayProfileData(name: String, email: String) {
        textviewUsername.text = name
        textviewEmail.text = email
    }

    override fun navigateToDashboard(name: String, email: String) {
        val intent = Intent(this, DashboardActivity::class.java).apply {
            putExtra("name", name)
            putExtra("email", email)
        }
        startActivity(intent)
        finish()
    }
}