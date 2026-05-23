package com.android.pocketwise.utils

import android.app.Activity
import android.widget.EditText
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Activity.getEditTextValue(id: Int): String =
    (findViewById<EditText>(id)).text.toString().trim()

fun Activity.showToast(message: String) =
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

fun Double.toPesosString(): String = "₱%.2f".format(this)

fun Long.toDisplayDate(): String {
    val sdf = SimpleDateFormat("EEE, MMM d", Locale.getDefault())
    return sdf.format(Date(this))
}

fun String.categoryEmoji(): String = when (this) {
    "Food"      -> "🍱"
    "Transport" -> "🚌"
    "School"    -> "🏫"
    "Shopping"  -> "🛍️"
    "Health"    -> "💊"
    else        -> "📦"
}