package com.android.pocketwise.screens.register

import com.android.pocketwise.data.local.PrefsManager
import com.android.pocketwise.data.models.UserInfo
import com.android.pocketwise.utils.PasswordUtils

class RegisterPresenter(
    private val view: RegisterContract.View,
    private val prefs: PrefsManager
) : RegisterContract.Presenter {

    override fun onRegisterClicked(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {
        when {
            // Only require firstName — lastName optional if user typed one word
            firstName.isEmpty() || email.isEmpty() || password.isEmpty() ->
                view.showError("All fields are required.")

            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                view.showError("Please enter a valid email address.")

            password.length < 6 ->
                view.showError("Password must be at least 6 characters.")

            password != confirmPassword ->
                view.showError("Passwords do not match.")

            else -> {
                val user = UserInfo(
                    email        = email.trim().lowercase(),
                    passwordHash = PasswordUtils.hash(password),
                    firstname    = firstName,
                    lastname     = lastName   // may be empty if single-word name
                )
                prefs.saveUser(user)
                view.showSuccessAndRedirect()
            }
        }
    }

    override fun onLoginLinkClicked() = view.navigateToLogin()
}