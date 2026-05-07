package com.android.pocketwise.screens.profile

import com.android.pocketwise.data.repositories.ProfileModel

class ProfilePresenter(
    private val view: ProfileContract.View,
    private val model: ProfileModel
) : ProfileContract.Presenter {

    override fun loadProfileData(name: String?, email: String?) {
        model.saveUserData(name, email)
        view.displayProfileData(model.currentName, model.currentEmail)
    }

    override fun onBackClicked() {
        view.navigateToDashboard(model.currentName, model.currentEmail)
    }
}