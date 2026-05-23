package com.android.pocketwise.utils

import java.security.MessageDigest

/**
 * Lightweight SHA-256 hashing.
 * For production, replace with BCrypt via a proper security library.
 */
object PasswordUtils {

    fun hash(password: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val bytes = digest.digest(password.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    fun verify(password: String, hash: String): Boolean =
        hash(password) == hash
}