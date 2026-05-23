package com.android.pocketwise.screens.profile

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.login.LoginActivity
import android.content.Intent
import android.widget.FrameLayout
import com.android.pocketwise.utils.getEditTextValue
import com.android.pocketwise.utils.showToast

class ProfileActivity : Activity(), ProfileContract.View {

    private lateinit var presenter: ProfileContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val app = application as PocketWise
        presenter = ProfilePresenter(this, app.prefsManager)

        // backBtn is a FrameLayout in the XML, not ImageButton
        findViewById<FrameLayout>(R.id.backBtn).setOnClickListener {
            finish()
        }

        findViewById<android.widget.Button>(R.id.btnSaveProfile).setOnClickListener {
            presenter.onSaveProfile(
                firstName = getEditTextValue(R.id.etFirstName),
                lastName  = getEditTextValue(R.id.etLastName)
            )
        }

        findViewById<android.widget.Button>(R.id.btnUpdateBudget).setOnClickListener {
            presenter.onUpdateBudget(getEditTextValue(R.id.etWeeklyBudget))
        }

        findViewById<android.widget.Button>(R.id.btnLogout).setOnClickListener {
            presenter.onLogoutClicked()
        }

        presenter.loadProfileData()
    }

    override fun displayProfileData(
        firstName: String,
        lastName: String,
        email: String,
        weeklyBudget: Double
    ) {
        findViewById<TextView>(R.id.profileName).text = "$firstName $lastName"
        findViewById<TextView>(R.id.profileEmail).text = email

        val initials = "${firstName.firstOrNull() ?: ""}${lastName.firstOrNull() ?: ""}"
            .uppercase()
        findViewById<TextView>(R.id.tvAvatarInitials).text = initials

        (findViewById<android.widget.EditText>(R.id.etFirstName)).setText(firstName)
        (findViewById<android.widget.EditText>(R.id.etLastName)).setText(lastName)
        (findViewById<android.widget.EditText>(R.id.etWeeklyBudget))
            .setText("%.2f".format(weeklyBudget))
    }

    override fun showMessage(message: String) = showToast(message)

    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}