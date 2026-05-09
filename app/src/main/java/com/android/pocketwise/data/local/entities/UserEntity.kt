package com.android.pocketwise.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val passwordHash: String,
    val firstName: String,
    val lastName: String,
    val weeklyBudget: Double = 0.0,
    val budgetSetupComplete: Boolean = false
)