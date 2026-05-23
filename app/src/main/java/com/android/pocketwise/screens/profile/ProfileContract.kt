package com.android.pocketwise.screens.profile

interface ProfileContract {

    interface View {
        fun displayProfileData(
            firstName: String,
            lastName: String,
            email: String,
            weeklyBudget: Double
        )
        fun showMessage(message: String)
        fun navigateToLogin()
    }

    interface Presenter {
        fun loadProfileData()
        fun onSaveProfile(firstName: String, lastName: String)
        fun onUpdateBudget(amountText: String)
        fun onLogoutClicked()
    }
}