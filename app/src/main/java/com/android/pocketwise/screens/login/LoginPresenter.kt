package com.android.pocketwise.screens.login

import com.android.pocketwise.data.local.PrefsManager
import com.android.pocketwise.utils.PasswordUtils

class LoginPresenter(
    private val view: LoginContract.View,
    private val prefs: PrefsManager
) : LoginContract.Presenter {

    override fun onLoginClicked(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            view.showEmptyFieldsError()
            return
        }

        val user = prefs.getUser()

        if (user != null
            && user.email.equals(email, ignoreCase = true)
            && PasswordUtils.verify(password, user.passwordHash)
        ) {
            prefs.setLoggedIn(true)
            view.showLoginSuccessMessage()

            if (prefs.isBudgetSet()) {
                view.navigateToDashboard()
            } else {
                view.navigateToBudgetSetup()
            }
        } else {
            view.showLoginErrorMessage()
        }
    }

    override fun onRegisterClicked() {
        view.navigateToRegisterScreen()
    }
}