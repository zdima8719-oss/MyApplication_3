package com.example.myapplication_3.domain.model

sealed class RegisterProfileError {
    object Old: RegisterProfileError()
    object City: RegisterProfileError()
    object Height: RegisterProfileError()
    object Weight: RegisterProfileError()
    object FieldsEmpty:RegisterProfileError()

}