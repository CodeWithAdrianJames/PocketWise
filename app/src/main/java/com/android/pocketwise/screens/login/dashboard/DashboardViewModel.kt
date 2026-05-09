package com.android.pocketwise.screens.dashboard

import androidx.lifecycle.*
import com.android.pocketwise.data.local.entities.ExpenseEntity
import com.android.pocketwise.data.local.entities.UserEntity
import com.android.pocketwise.data.repositories.ExpenseRepository
import com.android.pocketwise.data.repositories.UserRepository
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val userId: Int,
    private val userRepository: UserRepository,
    private val expenseRepository: ExpenseRepository
) : ViewModel() {

    private val _user = MutableLiveData<UserEntity>()
    val user: LiveData<UserEntity> = _user

    val weeklyExpenses: LiveData<List<ExpenseEntity>> =
        expenseRepository.getWeeklyExpenses(userId)

    val weeklyTotal: LiveData<Double> =
        expenseRepository.getWeeklyTotal(userId)

    // Computed remaining budget — updated whenever user or total changes
    val remaining: LiveData<Double> = MediatorLiveData<Double>().apply {
        fun update() {
            val budget = _user.value?.weeklyBudget ?: 0.0
            val spent = weeklyTotal.value ?: 0.0
            value = (budget - spent).coerceAtLeast(0.0)
        }
        addSource(_user) { update() }
        addSource(weeklyTotal) { update() }
    }

    // Alert trigger: true when spending >= 80% of budget
    val shouldShowAlert: LiveData<Boolean> = MediatorLiveData<Boolean>().apply {
        fun check() {
            val budget = _user.value?.weeklyBudget ?: 0.0
            val spent = weeklyTotal.value ?: 0.0
            value = budget > 0 && (spent / budget) >= 0.80
        }
        addSource(_user) { check() }
        addSource(weeklyTotal) { check() }
    }

    init {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            _user.postValue(userRepository.getUserById(userId))
        }
    }

    fun addExpense(amount: Double, category: String, note: String) {
        viewModelScope.launch {
            expenseRepository.addExpense(userId, amount, category, note)
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            expenseRepository.deleteExpense(expense)
        }
    }

    fun refreshUser() { loadUser() }
}

class DashboardViewModelFactory(
    private val userId: Int,
    private val userRepository: UserRepository,
    private val expenseRepository: ExpenseRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return DashboardViewModel(userId, userRepository, expenseRepository) as T
    }
}