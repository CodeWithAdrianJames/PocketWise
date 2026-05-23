package com.android.pocketwise.data.models

data class UserInfo(
    var email: String = "",
    var passwordHash: String = "",   // store BCrypt hash, not plaintext
    var firstname: String = "",
    var lastname: String = ""
)