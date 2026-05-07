package com.android.pocketwise.screens.dashboard

interface DashboardContract {
    interface View {
        fun showRemainingBudget(remaining: Double)
        fun showTotalBudget(total: Double)
        fun updateProgressBar(currentProgress: Int, maxProgress: Int)
        fun navigateToProfileScreen()
        fun navigateToLoginScreen()
    }

    interface Presenter {
        fun loadDashboardData()
        fun onProfileClicked()
        fun onLogoutClicked()
    }
}