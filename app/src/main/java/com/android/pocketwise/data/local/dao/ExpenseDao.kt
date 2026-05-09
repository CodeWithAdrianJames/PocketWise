package com.android.pocketwise.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.android.pocketwise.data.local.entities.ExpenseEntity

@Dao
interface ExpenseDao {
    @Insert
    suspend fun insertExpense(expense: ExpenseEntity)

    // Expenses for current week (Monday 00:00 to now)
    @Query("""
        SELECT * FROM expenses 
        WHERE userId = :userId AND timestamp >= :weekStart 
        ORDER BY timestamp DESC
    """)
    fun getWeeklyExpenses(userId: Int, weekStart: Long): LiveData<List<ExpenseEntity>>

    @Query("""
        SELECT COALESCE(SUM(amount), 0.0) FROM expenses 
        WHERE userId = :userId AND timestamp >= :weekStart
    """)
    fun getWeeklyTotal(userId: Int, weekStart: Long): LiveData<Double>

    @Delete
    suspend fun deleteExpense(expense: ExpenseEntity)
}