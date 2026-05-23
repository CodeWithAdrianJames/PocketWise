package com.android.pocketwise.app

import android.app.Application
import com.android.pocketwise.data.local.PrefsManager

class PocketWise : Application() {

    lateinit var prefsManager: PrefsManager
        private set

    override fun onCreate() {
        super.onCreate()
        prefsManager = PrefsManager(this)
    }
}