package com.android.pocketwise.data.repositories

import com.android.pocketwise.data.local.dao.UserDao
import com.android.pocketwise.data.local.entities.UserEntity
import com.android.pocketwise.utils.PasswordUtils

class UserRepository(private val userDao: UserDao) {

    suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String
    ): Result<UserEntity> {
        val existing = userDao.getUserByEmail(email)
        if (existing != null) return Result.failure(Exception("Email already registered"))

        val entity = UserEntity(
            email = email.trim().lowercase(),
            passwordHash = PasswordUtils.hash(password),
            firstName = firstName.trim(),
            lastName = lastName.trim()
        )
        val id = userDao.insertUser(entity)
        return Result.success(entity.copy(id = id.toInt()))
    }

    suspend fun login(email: String, password: String): Result<UserEntity> {
        val user = userDao.getUserByEmail(email.trim().lowercase())
            ?: return Result.failure(Exception("No account found with that email"))

        if (!PasswordUtils.verify(password, user.passwordHash)) {
            return Result.failure(Exception("Incorrect password"))
        }
        return Result.success(user)
    }

    suspend fun getUserById(id: Int): UserEntity? = userDao.getUserById(id)

    suspend fun updateBudget(userId: Int, budget: Double) {
        val user = userDao.getUserById(userId) ?: return
        userDao.updateUser(user.copy(weeklyBudget = budget, budgetSetupComplete = true))
    }

    suspend fun updateProfile(userId: Int, firstName: String, lastName: String) {
        val user = userDao.getUserById(userId) ?: return
        userDao.updateUser(user.copy(firstName = firstName, lastName = lastName))
    }
}