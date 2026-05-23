package com.android.pocketwise.screens.register

interface RegisterContract {

    interface View {
        fun showError(message: String)
        fun showSuccessAndRedirect()
        fun navigateToLogin()
    }

    interface Presenter {
        fun onRegisterClicked(
            firstName: String,
            lastName: String,
            email: String,
            password: String,
            confirmPassword: String
        )
        fun onLoginLinkClicked()
    }
}