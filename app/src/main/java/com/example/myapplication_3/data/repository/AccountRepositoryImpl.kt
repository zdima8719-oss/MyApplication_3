package com.example.myapplication_3.data.repository

import android.content.Context
import android.util.Log
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.data.local.UserJsonDataSource
import com.example.myapplication_3.data.model.AccountDto
import com.example.myapplication_3.domain.model.AuthError
import com.example.myapplication_3.domain.model.AuthResult
import com.example.myapplication_3.domain.repository.AudificationRepository


class AccountRepositoryImpl(context: Context,private val sessionManager: SessionManager): AudificationRepository{
    private val dataSource= UserJsonDataSource(context)

    private val localAccount=mutableListOf<AccountDto>()

    private fun loadProfilesIfNeeded(){
        if(localAccount.isEmpty()){
            val dto=dataSource.getUsers()
            localAccount.addAll(dto.map{ AccountDto(it.id,it.login,it.password)})

        }

    }
    private fun creatureId():Int{
        return System.currentTimeMillis().toInt()
    }

    private fun checkLogin(login: String): Boolean{

        return localAccount.any { it.login == login }

    }

    override suspend fun registerAccount(login: String,password:String): AuthResult{
        loadProfilesIfNeeded()
        if(checkLogin(login)) return AuthResult.Error(AuthError.WrongCredentials)
        val id=creatureId()
        sessionManager.saveUserId(id)

        val newAccount= AccountDto(id=id,login=login,password = password)
        localAccount.add(newAccount)
        dataSource.saveUser(newAccount)

        return AuthResult.Success(newAccount.id)


        }
    override suspend fun enterAccount(login: String, password: String): Int?{
        loadProfilesIfNeeded()
        val foundAccount=localAccount.find{it.login==login && it.password==password}
        val foundId=foundAccount?.id
        Log.d("localAccount",localAccount.toString())
        return foundId


    }

    }


