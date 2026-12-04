package com.example.myapplication_3.domain.repository

import com.example.myapplication_3.domain.model.RegisterProfile
import com.example.myapplication_3.domain.model.RegisterProfileResult

interface SaveProfile{
    suspend fun saveProfile(profile: RegisterProfile): RegisterProfileResult
}