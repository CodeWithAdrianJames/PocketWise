package com.android.pocketwise.data.models

import com.android.customapplication.R

data class Expense(
    var category: String = "",
    var note: String = "",
    var amount: Double = 0.0,
    var photoRes: Int = R.drawable.ic_launcher_foreground,
    var date: Long = System.currentTimeMillis()
)