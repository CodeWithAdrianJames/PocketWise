package com.android.pocketwise.screens.profile

import com.android.pocketwise.data.local.PrefsManager
import com.android.pocketwise.data.models.UserInfo

class ProfilePresenter(
    private val view: ProfileContract.View,
    private val prefs: PrefsManager
) : ProfileContract.Presenter {

    override fun loadProfileData() {
        val user   = prefs.getUser() ?: UserInfo()
        val budget = prefs.getWeeklyBudget()
        view.displayProfileData(user.firstname, user.lastname, user.email, budget)
    }

    override fun onSaveProfile(firstName: String, lastName: String) {
        if (firstName.isEmpty() || lastName.isEmpty()) {
            view.showMessage("Name fields cannot be empty.")
            return
        }
        val user = prefs.getUser()?.copy(
            firstname = firstName,
            lastname  = lastName
        ) ?: return
        prefs.saveUser(user)
        view.showMessage("Profile updated!")
        loadProfileData()
    }

    override fun onUpdateBudget(amountText: String) {
        val amount = amountText.toDoubleOrNull()
        when {
            amountText.isEmpty() -> view.showMessage("Please enter a budget amount.")
            amount == null || amount <= 0 -> view.showMessage("Enter a valid amount.")
            else -> {
                prefs.setWeeklyBudget(amount)
                view.showMessage("Budget updated to ₱%.2f".format(amount))
            }
        }
    }

    override fun onLogoutClicked() {
        prefs.logout()
        view.navigateToLogin()
    }
}