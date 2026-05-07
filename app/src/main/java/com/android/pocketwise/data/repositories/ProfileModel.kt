package com.android.pocketwise.data.repositories

class ProfileModel {
    var currentName: String = ""
    var currentEmail: String = ""

    fun saveUserData(name: String?, email: String?) {
        currentName = name ?: "Unknown User"
        currentEmail = email ?: "No Email Provided"
    }
}