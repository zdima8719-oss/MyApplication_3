package com.example.myapplication_3.domain.usecase

import com.example.myapplication_3.domain.model.AuthError
import com.example.myapplication_3.domain.model.AuthResult
import com.example.myapplication_3.domain.repository.AudificationRepository

class RegisterUseCase(private val repository: AudificationRepository) {
    suspend operator fun invoke(login:String,password:String): AuthResult{
        if (login.isBlank()) return AuthResult.Error(AuthError.EmptyLogin)
        if (password.isBlank()) return AuthResult.Error(AuthError.EmptyPassword)

        return repository.registerAccount(login,password)



    }
}