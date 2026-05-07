package com.android.pocketwise.screens.login

interface LoginContract {
    interface View {
        fun showLoginSuccessMessage()
        fun showLoginErrorMessage()
        fun navigateToDashboard(name: String?, email: String?, password: String?)
        fun navigateToRegisterScreen()
    }

    interface Presenter {
        fun setRegisteredCredentials(name: String?, email: String?, password: String?)
        fun onLoginClicked(inputEmail: String, inputPassword: String)
        fun onRegisterClicked()
    }
}