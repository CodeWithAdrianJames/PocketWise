package com.android.pocketwise.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.android.pocketwise.data.local.dao.ExpenseDao
import com.android.pocketwise.data.local.dao.UserDao
import com.android.pocketwise.data.local.entities.ExpenseEntity
import com.android.pocketwise.data.local.entities.UserEntity

@Database(
    entities = [UserEntity::class, ExpenseEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun expenseDao(): ExpenseDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pocketwise.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}