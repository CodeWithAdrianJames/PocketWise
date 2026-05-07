package com.android.pocketwise.app

import android.app.Application
import android.util.Log
import com.android.pocketwise.data.models.UserInfo

class PocketWise : Application() {
    val username = "admin"
    val password = "123456"

    private var userInfo = UserInfo()

    override fun onCreate() {
        super.onCreate()
        Log.e("PocketWiseApp", "onCreate() - Application Initialized")
    }
    fun getUserInfo(): UserInfo = this.userInfo

    fun setUserInfo(userInfo: UserInfo) {
        this.userInfo = userInfo
    }
}