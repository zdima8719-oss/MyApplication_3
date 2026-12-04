package com.example.myapplication_3.domain.model

sealed class AuthError {
    object EmptyLogin: AuthError()
    object EmptyPassword: AuthError()
    object WrongCredentials: AuthError()


}