package com.android.pocketwise.screens.register

import androidx.lifecycle.*
import com.android.pocketwise.data.repositories.UserRepository
import kotlinx.coroutines.launch

sealed class RegisterState {
    object Idle : RegisterState()
    object Loading : RegisterState()
    object Success : RegisterState()
    data class Error(val message: String) : RegisterState()
}

class RegisterViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _state = MutableLiveData<RegisterState>(RegisterState.Idle)
    val state: LiveData<RegisterState> = _state

    fun register(email: String, password: String, confirmPassword: String,
                 firstName: String, lastName: String) {
        when {
            email.isBlank() || password.isBlank() || firstName.isBlank() || lastName.isBlank() ->
                _state.value = RegisterState.Error("All fields are required")
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                _state.value = RegisterState.Error("Enter a valid email address")
            password.length < 6 ->
                _state.value = RegisterState.Error("Password must be at least 6 characters")
            password != confirmPassword ->
                _state.value = RegisterState.Error("Passwords do not match")
            else -> {
                _state.value = RegisterState.Loading
                viewModelScope.launch {
                    val result = userRepository.register(email, password, firstName, lastName)
                    result.fold(
                        onSuccess = { _state.postValue(RegisterState.Success) },
                        onFailure = { _state.postValue(RegisterState.Error(it.message ?: "Registration failed")) }
                    )
                }
            }
        }
    }
}

class RegisterViewModelFactory(
    private val userRepository: UserRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return RegisterViewModel(userRepository) as T
    }
}