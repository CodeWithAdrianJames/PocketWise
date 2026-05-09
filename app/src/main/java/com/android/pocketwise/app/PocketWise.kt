package com.android.pocketwise.app

import android.app.Application
import com.android.pocketwise.data.local.AppDatabase
import com.android.pocketwise.data.local.preferences.SessionManager
import com.android.pocketwise.data.repositories.ExpenseRepository
import com.android.pocketwise.data.repositories.UserRepository

class PocketWise : Application() {

    val database by lazy { AppDatabase.getInstance(this) }
    val userRepository by lazy { UserRepository(database.userDao()) }
    val expenseRepository by lazy { ExpenseRepository(database.expenseDao()) }
    val sessionManager by lazy { SessionManager(this) }
}