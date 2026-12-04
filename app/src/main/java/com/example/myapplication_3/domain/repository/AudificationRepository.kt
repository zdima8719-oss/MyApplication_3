package com.example.myapplication_3.domain.repository

import com.example.myapplication_3.domain.model.AuthResult

interface AudificationRepository {
    suspend fun registerAccount(login: String,password:String): AuthResult
    suspend fun enterAccount(login: String,password:String):Int?
}