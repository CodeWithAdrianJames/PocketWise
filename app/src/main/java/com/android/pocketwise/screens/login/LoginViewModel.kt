package com.android.pocketwise.screens.login

import androidx.lifecycle.*
import com.android.pocketwise.data.local.entities.UserEntity
import com.android.pocketwise.data.local.preferences.SessionManager
import com.android.pocketwise.data.repositories.UserRepository
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val user: UserEntity) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(
    private val userRepository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _state = MutableLiveData<LoginState>(LoginState.Idle)
    val state: LiveData<LoginState> = _state

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _state.value = LoginState.Error("Fields must not be empty")
            return
        }
        _state.value = LoginState.Loading
        viewModelScope.launch {
            val result = userRepository.login(email, password)
            result.fold(
                onSuccess = { user ->
                    sessionManager.saveSession(user.id, user.email)
                    _state.postValue(LoginState.Success(user))
                },
                onFailure = { _state.postValue(LoginState.Error(it.message ?: "Login failed")) }
            )
        }
    }
}

class LoginViewModelFactory(
    private val userRepository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return LoginViewModel(userRepository, sessionManager) as T
    }
}