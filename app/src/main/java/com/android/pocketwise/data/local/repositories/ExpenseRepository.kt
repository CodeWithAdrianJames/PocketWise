package com.android.pocketwise.data.repositories

import androidx.lifecycle.LiveData
import com.android.pocketwise.data.local.dao.ExpenseDao
import com.android.pocketwise.data.local.entities.ExpenseEntity
import java.util.Calendar

class ExpenseRepository(private val expenseDao: ExpenseDao) {

    fun getWeeklyExpenses(userId: Int): LiveData<List<ExpenseEntity>> {
        return expenseDao.getWeeklyExpenses(userId, getWeekStart())
    }

    fun getWeeklyTotal(userId: Int): LiveData<Double> {
        return expenseDao.getWeeklyTotal(userId, getWeekStart())
    }

    suspend fun addExpense(userId: Int, amount: Double, category: String, note: String) {
        expenseDao.insertExpense(
            ExpenseEntity(userId = userId, amount = amount, category = category, note = note)
        )
    }

    suspend fun deleteExpense(expense: ExpenseEntity) {
        expenseDao.deleteExpense(expense)
    }

    private fun getWeekStart(): Long {
        return Calendar.getInstance().apply {
            set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }
}