package com.android.pocketwise.screens.dashboard

import com.android.pocketwise.data.models.Expense

interface DashboardContract {

    interface View {
        fun showUserName(name: String)
        fun showGreeting(greeting: String)
        fun showRemainingBudget(remaining: Double)
        fun showTotalBudget(total: Double)
        fun showSpentAmount(spent: Double)
        fun updateProgressBar(percent: Int)
        fun showTodaySpent(amount: Double)
        fun showExpenseCount(count: Int)
        fun showAlertBanner(message: String)
        fun hideAlertBanner()
        fun showExpenseList(expenses: List<Expense>)
        fun navigateToAddExpense()
        fun navigateToProfileScreen()
        fun navigateToLoginScreen()
    }

    interface Presenter {
        fun loadDashboardData()
        fun onAddExpenseClicked()
        fun onProfileClicked()
        fun onLogoutClicked()
        fun onClearAllClicked()
    }
}