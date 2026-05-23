package com.android.pocketwise.screens.addexpense

import com.android.pocketwise.data.local.PrefsManager
import com.android.pocketwise.data.models.Expense

class AddExpensePresenter(
    private val view: AddExpenseContract.View,
    private val prefs: PrefsManager
) : AddExpenseContract.Presenter {

    override fun onSaveExpense(amountText: String, category: String, note: String) {
        val amount = amountText.toDoubleOrNull()
        when {
            amountText.isEmpty()      -> view.showError("Please enter an amount.")
            amount == null || amount <= 0 -> view.showError("Enter a valid amount greater than 0.")
            category.isEmpty()        -> view.showError("Please select a category.")
            else -> {
                prefs.addExpense(
                    Expense(amount = amount, category = category, note = note)
                )
                view.onExpenseSaved()
            }
        }
    }
}