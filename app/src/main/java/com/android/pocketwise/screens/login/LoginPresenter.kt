package com.android.pocketwise.screens.login

import com.android.pocketwise.data.repositories.LoginModel

class LoginPresenter(
    private val view: LoginContract.View,
    private val model: LoginModel
) : LoginContract.Presenter {

    override fun setRegisteredCredentials(name: String?, email: String?, password: String?) {
        model.saveCredentials(name, email, password)
    }

    override fun onLoginClicked(inputEmail: String, inputPassword: String) {
        if (model.validate(inputEmail, inputPassword)) {
            view.showLoginSuccessMessage()
            view.navigateToDashboard(
                model.registeredName,
                model.registeredEmail,
                model.registeredPassword
            )
        } else {
            view.showLoginErrorMessage()
        }
    }

    override fun onRegisterClicked() {
        view.navigateToRegisterScreen()
    }
}