package com.android.pocketwise.screens.dashboard

import com.android.pocketwise.data.local.PrefsManager
import java.util.Calendar

class DashboardPresenter(
    private val view: DashboardContract.View,
    private val prefs: PrefsManager
) : DashboardContract.Presenter {

    override fun loadDashboardData() {
        val user     = prefs.getUser()
        val budget   = prefs.getWeeklyBudget()
        val expenses = prefs.getExpenses()

        // Greeting
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val greeting = when {
            hour < 12 -> "Good morning,"
            hour < 17 -> "Good afternoon,"
            else      -> "Good evening,"
        }
        view.showGreeting(greeting)
        view.showUserName(user?.firstname ?: "there")

        // Budget math
        val totalSpent   = expenses.sumOf { it.amount }
        val remaining    = (budget - totalSpent).coerceAtLeast(0.0)
        val percentUsed  = if (budget > 0) ((totalSpent / budget) * 100).toInt().coerceIn(0, 100) else 0

        view.showTotalBudget(budget)
        view.showRemainingBudget(remaining)
        view.showSpentAmount(totalSpent)
        view.updateProgressBar(percentUsed)

        // Today's spending
        val todayStart  = getTodayStartMillis()
        val todaySpent  = expenses
            .filter { it.date >= todayStart }
            .sumOf { it.amount }
        view.showTodaySpent(todaySpent)
        view.showExpenseCount(expenses.size)

        // 80% alert
        if (percentUsed >= 80) {
            view.showAlertBanner(
                "⚠️ You've used $percentUsed% of your weekly budget!"
            )
        } else {
            view.hideAlertBanner()
        }

        view.showExpenseList(expenses)
    }

    override fun onAddExpenseClicked() = view.navigateToAddExpense()

    override fun onProfileClicked() = view.navigateToProfileScreen()

    override fun onLogoutClicked() {
        prefs.logout()
        view.navigateToLoginScreen()
    }

    override fun onClearAllClicked() {
        prefs.clearExpenses()
        loadDashboardData()
    }

    private fun getTodayStartMillis(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }
}