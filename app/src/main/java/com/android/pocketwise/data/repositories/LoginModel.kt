package com.android.pocketwise.data.repositories

class LoginModel {
    var registeredName: String? = null
    var registeredEmail: String? = null
    var registeredPassword: String? = null

    fun saveCredentials(name: String?, email: String?, password: String?) {
        registeredName = name
        registeredEmail = email
        registeredPassword = password
    }

    fun validate(emailInput: String, passwordInput: String): Boolean {
        return emailInput == registeredEmail && passwordInput == registeredPassword
    }
}