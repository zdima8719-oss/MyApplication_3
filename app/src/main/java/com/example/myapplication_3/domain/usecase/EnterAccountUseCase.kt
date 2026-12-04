package com.example.myapplication_3.domain.usecase

import android.R
import com.example.myapplication_3.domain.model.AuthError
import com.example.myapplication_3.domain.model.AuthResult
import com.example.myapplication_3.domain.repository.AudificationRepository

class EnterAccountUseCase(private val repository: AudificationRepository) {
    suspend operator fun invoke(login: String,password: String): Int?{
        if (login.isBlank()) return null
        if (password.isBlank()) return null

        return repository.enterAccount(login,password)
    }
}