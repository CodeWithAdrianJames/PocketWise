package com.android.pocketwise.screens.budgetsetup

import com.android.pocketwise.data.local.PrefsManager

class BudgetSetupPresenter(
    private val view: BudgetSetupContract.View,
    private val prefs: PrefsManager
) : BudgetSetupContract.Presenter {

    override fun onSaveBudget(amountText: String) {
        val amount = amountText.toDoubleOrNull()
        when {
            amountText.isEmpty()  -> view.showError("Please enter your weekly budget.")
            amount == null        -> view.showError("Please enter a valid number.")
            amount <= 0           -> view.showError("Budget must be greater than zero.")
            else -> {
                prefs.setWeeklyBudget(amount)
                prefs.setBudgetSet(true)
                view.navigateToDashboard()
            }
        }
    }
}