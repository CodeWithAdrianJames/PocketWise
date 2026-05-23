package com.android.pocketwise.data.local

import android.content.Context
import android.content.SharedPreferences
import com.android.pocketwise.data.models.Expense
import com.android.pocketwise.data.models.UserInfo
import com.google.gson.Gson                          // ← ADD THIS
import com.google.gson.reflect.TypeToken

/**
 * Single source of truth for all persisted data.
 * Wraps SharedPreferences with typed helpers.
 */
class PrefsManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("pocketwise_prefs", Context.MODE_PRIVATE)

    private val gson = Gson()

    // ─── Auth ────────────────────────────────────────────────────────────────

    fun saveUser(user: UserInfo) {
        prefs.edit()
            .putString(KEY_USER_JSON, gson.toJson(user))
            .apply()
    }

    fun getUser(): UserInfo? {
        val json = prefs.getString(KEY_USER_JSON, null) ?: return null
        return gson.fromJson(json, UserInfo::class.java)
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_IS_LOGGED_IN, false)

    fun setLoggedIn(value: Boolean) {
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()
    }

    fun isBudgetSet(): Boolean = prefs.getBoolean(KEY_BUDGET_SET, false)

    fun setBudgetSet(value: Boolean) {
        prefs.edit().putBoolean(KEY_BUDGET_SET, value).apply()
    }

    // ─── Budget ──────────────────────────────────────────────────────────────

    fun setWeeklyBudget(amount: Double) {
        prefs.edit().putFloat(KEY_WEEKLY_BUDGET, amount.toFloat()).apply()
    }

    fun getWeeklyBudget(): Double =
        prefs.getFloat(KEY_WEEKLY_BUDGET, 0f).toDouble()

    // ─── Expenses ────────────────────────────────────────────────────────────

    fun saveExpenses(expenses: List<Expense>) {
        val json = gson.toJson(expenses)
        prefs.edit().putString(KEY_EXPENSES, json).apply()
    }

    fun getExpenses(): MutableList<Expense> {
        val json = prefs.getString(KEY_EXPENSES, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<Expense>>() {}.type
        return gson.fromJson(json, type)
    }

    fun addExpense(expense: Expense) {
        val list = getExpenses()
        list.add(0, expense) // newest first
        saveExpenses(list)
    }

    fun clearExpenses() {
        prefs.edit().remove(KEY_EXPENSES).apply()
    }

    // ─── Logout ──────────────────────────────────────────────────────────────

    fun logout() {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .apply()
        // Note: We intentionally keep user data so they can log back in.
    }

    companion object {
        private const val KEY_USER_JSON     = "user_json"
        private const val KEY_IS_LOGGED_IN  = "is_logged_in"
        private const val KEY_BUDGET_SET    = "budget_set"
        private const val KEY_WEEKLY_BUDGET = "weekly_budget"
        private const val KEY_EXPENSES      = "expenses"
    }
}