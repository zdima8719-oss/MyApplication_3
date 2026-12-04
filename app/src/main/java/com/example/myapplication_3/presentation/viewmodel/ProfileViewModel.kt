package com.example.myapplication_3.presentation.viewmodel

import android.se.omapi.Session
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.domain.model.RegisterProfile
import com.example.myapplication_3.domain.repository.GetProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: GetProfile,private val session: SessionManager
) : ViewModel(){


    private val _profile = MutableStateFlow<RegisterProfile?>(null)
    val profile = _profile.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile(){
        viewModelScope.launch{
            val userId=session.getUserId()?:return@launch

            _profile.value = repository.getProfile(userId)

        }
    }
}