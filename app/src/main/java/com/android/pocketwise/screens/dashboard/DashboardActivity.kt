package com.android.pocketwise.screens.dashboard

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ProgressBar
import android.widget.TextView
import com.android.customapplication.R
import com.android.pocketwise.data.repositories.DashboardModel
import com.android.pocketwise.screens.login.LoginActivity
import com.android.pocketwise.screens.profile.ProfileActivity

class DashboardActivity : Activity(), DashboardContract.View {

    private lateinit var presenter: DashboardContract.Presenter

    private lateinit var tvRemainingAmount: TextView
    private lateinit var pbRemaining: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        presenter = DashboardPresenter(this, DashboardModel())

        tvRemainingAmount = findViewById(R.id.tvRemainingAmount)
        pbRemaining = findViewById(R.id.pbRemaining)
        val btnProfile = findViewById<ImageButton>(R.id.btnProfile)
        val btnLogout = findViewById<TextView>(R.id.btnLogout)

        btnProfile.setOnClickListener { presenter.onProfileClicked() }
        btnLogout.setOnClickListener { presenter.onLogoutClicked() }

        presenter.loadDashboardData()
    }

    override fun showRemainingBudget(remaining: Double) {
        tvRemainingAmount.text = "₱%.2f".format(remaining)
    }

    override fun showTotalBudget(total: Double) {
    }

    override fun updateProgressBar(currentProgress: Int, maxProgress: Int) {
        pbRemaining.max = maxProgress
        pbRemaining.progress = currentProgress
    }

    override fun navigateToProfileScreen() {
        val intent = Intent(this, ProfileActivity::class.java)
        startActivity(intent)
    }

    override fun navigateToLoginScreen() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}