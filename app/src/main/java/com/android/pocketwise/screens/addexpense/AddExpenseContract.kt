package com.android.pocketwise.screens.addexpense

interface AddExpenseContract {

    interface View {
        fun showError(message: String)
        fun onExpenseSaved()
    }

    interface Presenter {
        fun onSaveExpense(amountText: String, category: String, note: String)
    }
}