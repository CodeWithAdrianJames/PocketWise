package com.android.pocketwise.screens.budgetsetup

interface BudgetSetupContract {

    interface View {
        fun showError(message: String)
        fun navigateToDashboard()
    }

    interface Presenter {
        fun onSaveBudget(amountText: String)
    }
}