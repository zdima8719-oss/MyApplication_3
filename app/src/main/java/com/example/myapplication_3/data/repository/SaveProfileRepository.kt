package com.example.myapplication_3.data.repository

import android.content.Context
import android.util.Log
import com.example.myapplication_3.data.local.ProfileUserJsonDataSource

import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.data.local.UserJsonDataSource
import com.example.myapplication_3.data.mapper.toDomain
import com.example.myapplication_3.data.mapper.toDto

import com.example.myapplication_3.data.model.ProfileUserDto
import com.example.myapplication_3.domain.model.RegisterProfile
import com.example.myapplication_3.domain.model.RegisterProfileResult
import com.example.myapplication_3.domain.repository.GetProfile
import com.example.myapplication_3.domain.repository.SaveProfile

class SaveProfileRepository(context: Context,private val sessionManager: SessionManager): SaveProfile,
    GetProfile {
    private val dataSource= ProfileUserJsonDataSource(context)
    private val localProfile=mutableListOf<ProfileUserDto>()

    private fun loadProfilesIfNeeded(){
        if(localProfile.isEmpty()){
            val dto=dataSource.getUsers()
            localProfile.addAll(dto.map{ ProfileUserDto(it.id,it.first_name,it.last_name,it.gender,it.old,it.city,it.height,it.weight,it.interests)})

        }

    }

    override suspend fun saveProfile(profile: RegisterProfile): RegisterProfileResult {
        loadProfilesIfNeeded()
        Log.d("profile","$profile")
        val currentUserId = sessionManager.getUserId()
        Log.d("currentUserId",currentUserId.toString())
        val newDto = profile.toDto(id = currentUserId)
        dataSource.saveUser(newDto)
        return RegisterProfileResult.Success(userId = currentUserId)
    }

    override suspend fun getProfile(userId: Int): RegisterProfile? {
        loadProfilesIfNeeded()
        Log.d("Profile__dto",localProfile.toString())
        val dto=localProfile.find{it.id==userId}?:return null

        return dto.toDomain()

    }

}