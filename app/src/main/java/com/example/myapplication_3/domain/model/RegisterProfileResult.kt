package com.example.myapplication_3.domain.model

sealed class RegisterProfileResult {
    data class Success(val userId: Int?): RegisterProfileResult()
    data class Error(val error: RegisterProfileError): RegisterProfileResult()


}