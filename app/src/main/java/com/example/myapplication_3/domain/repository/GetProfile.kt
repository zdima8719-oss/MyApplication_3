package com.example.myapplication_3.domain.repository

import com.example.myapplication_3.domain.model.RegisterProfile

interface GetProfile {
    suspend fun getProfile(userId:Int): RegisterProfile?
}