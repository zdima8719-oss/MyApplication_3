package com.example.myapplication_3.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.domain.model.AuthError
import com.example.myapplication_3.domain.model.AuthResult
import com.example.myapplication_3.domain.repository.AudificationRepository
import com.example.myapplication_3.domain.usecase.EnterAccountUseCase
import com.example.myapplication_3.domain.usecase.RegisterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


sealed class AuthState {
    data object Idle : AuthState()            // Ничего не происходит
    data object Loading : AuthState()         // Идет загрузка
    data object Success : AuthState()         // Успех (вход или регистрация)
    data class Error(val error: AuthError) : AuthState()

}

class AccountViewModel(private val repository: AudificationRepository,private val sessionManager: SessionManager): ViewModel() {
    private val enterUseCase = EnterAccountUseCase(repository)
    private val registerUseCase = RegisterUseCase(repository)

    private val _stateScreen = MutableStateFlow<AuthState>(AuthState.Idle)
    val stateScreen: StateFlow<AuthState> = _stateScreen

    fun onRegisterClick(login: String, password: String) {
        viewModelScope.launch {
            _stateScreen.value = AuthState.Loading

            when (val result = registerUseCase(login, password)) {
                is AuthResult.Success -> {
                    _stateScreen.value = AuthState.Success
                }

                is AuthResult.Error -> {
                    _stateScreen.value = AuthState.Error(result.error)
                }

            }
        }

    }

    fun onEnterClick(login: String, password: String) {
        viewModelScope.launch {
            _stateScreen.value = AuthState.Loading

            // Use Case возвращает Int? (ID или null)
            val userId = enterUseCase(login, password)

            if (userId != null) {
                // Успех: сохраняем сессию и меняем состояние
                sessionManager.saveUserId(userId)
                _stateScreen.value = AuthState.Success
            } else {
                // Ошибка: пользователь не найден или поля пусты
                _stateScreen.value = AuthState.Error(AuthError.WrongCredentials)
            }

        }
    }
    fun onLogoutClick() {
        sessionManager.clearSession() // Очищаем сессию
        // Здесь можно добавить переход на экран входа
    }
}





