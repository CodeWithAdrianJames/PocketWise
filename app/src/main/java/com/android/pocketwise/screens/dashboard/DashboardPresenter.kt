package com.android.pocketwise.screens.dashboard

import com.android.pocketwise.data.repositories.DashboardModel

class DashboardPresenter(
    private val view: DashboardContract.View,
    private val model: DashboardModel
) : DashboardContract.Presenter {

    override fun loadDashboardData() {
        val total = model.getDailyAllowance()
        val remaining = model.getRemainingAllowance()

        view.showRemainingBudget(remaining)
        view.showTotalBudget(total)

        view.updateProgressBar(remaining.toInt(), total.toInt())
    }

    override fun onProfileClicked() {
        view.navigateToProfileScreen()
    }

    override fun onLogoutClicked() {
        view.navigateToLoginScreen()
    }
}