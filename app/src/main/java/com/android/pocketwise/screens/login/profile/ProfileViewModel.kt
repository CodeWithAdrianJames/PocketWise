package com.android.pocketwise.screens.login.profile

import androidx.lifecycle.*
import com.android.pocketwise.data.local.entities.UserEntity
import com.android.pocketwise.data.local.preferences.SessionManager
import com.android.pocketwise.data.repositories.UserRepository
import kotlinx.coroutines.launch

sealed class ProfileState {
    object Idle : ProfileState()
    object Loading : ProfileState()
    object SaveSuccess : ProfileState()
    data class Error(val message: String) : ProfileState()
}

class ProfileViewModel(
    private val userId: Int,
    private val userRepository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _user = MutableLiveData<UserEntity>()
    val user: LiveData<UserEntity> = _user

    private val _state = MutableLiveData<ProfileState>(ProfileState.Idle)
    val state: LiveData<ProfileState> = _state

    init {
        viewModelScope.launch {
            _user.postValue(userRepository.getUserById(userId))
        }
    }

    fun saveProfile(firstName: String, lastName: String, budget: String) {
        if (firstName.isBlank() || lastName.isBlank()) {
            _state.value = ProfileState.Error("Name fields cannot be empty")
            return
        }
        val budgetValue = budget.toDoubleOrNull()
        if (budgetValue == null || budgetValue <= 0) {
            _state.value = ProfileState.Error("Enter a valid budget amount")
            return
        }
        _state.value = ProfileState.Loading
        viewModelScope.launch {
            userRepository.updateProfile(userId, firstName, lastName)
            userRepository.updateBudget(userId, budgetValue)
            _user.postValue(userRepository.getUserById(userId))
            _state.postValue(ProfileState.SaveSuccess)
        }
    }

    fun logout() {
        sessionManager.clearSession()
    }
}

class ProfileViewModelFactory(
    private val userId: Int,
    private val userRepository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ProfileViewModel(userId, userRepository, sessionManager) as T
    }
}