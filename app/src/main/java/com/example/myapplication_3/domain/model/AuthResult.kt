package com.example.myapplication_3.domain.model

sealed class AuthResult {
    data class Success(val userId: Int): AuthResult()
    data class Error(val error: AuthError): AuthResult()

}