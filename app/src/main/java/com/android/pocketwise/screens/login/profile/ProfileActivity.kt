package com.android.pocketwise.screens.login.profile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.android.customapplication.R
import com.android.pocketwise.app.PocketWise
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.utils.showToast

class ProfileActivity : AppCompatActivity() {

    private val viewModel: ProfileViewModel by viewModels {
        val app = application as PocketWise
        ProfileViewModelFactory(app.sessionManager.getUserId(), app.userRepository, app.sessionManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val etFirstName = findViewById<EditText>(R.id.etFirstName)
        val etLastName = findViewById<EditText>(R.id.etLastName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etBudget = findViewById<EditText>(R.id.etWeeklyBudget)
        val btnSave = findViewById<Button>(R.id.btnSaveProfile)
        val btnBack = findViewById<TextView>(R.id.backBtn)
        val btnLogout = findViewById<Button>(R.id.btnLogoutProfile)
        val progressBar = findViewById<ProgressBar>(R.id.profileProgress)

        viewModel.user.observe(this) { user ->
            user ?: return@observe
            etFirstName.setText(user.firstName)
            etLastName.setText(user.lastName)
            etEmail.setText(user.email)
            etEmail.isEnabled = false
            etBudget.setText(if (user.weeklyBudget > 0) "%.2f".format(user.weeklyBudget) else "")
        }

        viewModel.state.observe(this) { state ->
            when (state) {
                is ProfileState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    btnSave.isEnabled = false
                }
                is ProfileState.SaveSuccess -> {
                    progressBar.visibility = View.GONE
                    btnSave.isEnabled = true
                    showToast("Profile updated!")
                }
                is ProfileState.Error -> {
                    progressBar.visibility = View.GONE
                    btnSave.isEnabled = true
                    showToast(state.message)
                }
                else -> {
                    progressBar.visibility = View.GONE
                    btnSave.isEnabled = true
                }
            }
        }

        btnSave.setOnClickListener {
            viewModel.saveProfile(
                etFirstName.text.toString(),
                etLastName.text.toString(),
                etBudget.text.toString()
            )
        }

        btnBack.setOnClickListener { finish() }

        btnLogout.setOnClickListener {
            viewModel.logout()
            startActivity(Intent(this, LoginActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            })
            finish()
        }
    }
}