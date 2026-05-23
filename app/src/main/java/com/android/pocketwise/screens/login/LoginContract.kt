package com.android.pocketwise.screens.login

interface LoginContract {

    interface View {
        fun showLoginSuccessMessage()
        fun showLoginErrorMessage()
        fun showEmptyFieldsError()
        fun navigateToDashboard()
        fun navigateToBudgetSetup()
        fun navigateToRegisterScreen()
    }

    interface Presenter {
        fun onLoginClicked(email: String, password: String)
        fun onRegisterClicked()
    }
}