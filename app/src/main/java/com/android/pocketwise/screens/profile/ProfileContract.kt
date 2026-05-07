package com.android.pocketwise.screens.profile

interface ProfileContract {
    interface View {
        fun displayProfileData(name: String, email: String)
        fun navigateToDashboard(name: String, email: String)
    }

    interface Presenter {
        fun loadProfileData(name: String?, email: String?)
        fun onBackClicked()
    }
}