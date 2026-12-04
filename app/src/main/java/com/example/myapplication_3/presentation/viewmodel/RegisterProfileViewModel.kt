package com.example.myapplication_3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication_3.domain.model.AuthError
import com.example.myapplication_3.domain.model.AuthResult
import com.example.myapplication_3.domain.model.RegisterProfile
import com.example.myapplication_3.domain.model.RegisterProfileError
import com.example.myapplication_3.domain.model.RegisterProfileResult

import com.example.myapplication_3.domain.repository.SaveProfile
import com.example.myapplication_3.domain.usecase.SaveProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RegisterProfileState {
    data object Idle : RegisterProfileState()            // Ничего не происходит
    data object Loading : RegisterProfileState()         // Идет загрузка
    data object Success : RegisterProfileState()         // Успех (вход или регистрация)
    data class Error(val error: RegisterProfileError) : RegisterProfileState()

}

class RegisterProfileViewModel(private val repository: SaveProfile):ViewModel() {
    private val saveProfileUseCase= SaveProfileUseCase(repository)

    private val _stateScreen = MutableStateFlow<RegisterProfileState>(RegisterProfileState.Idle)
    val stateScreen: StateFlow<RegisterProfileState> = _stateScreen

    fun onCreateProfile(first_name: String,last_name:String,gender:Int?,old:Int?,city:String,height:Int?,weight:Int?,selectedInterests: MutableSet<Int>){
        viewModelScope.launch {
            _stateScreen.value = RegisterProfileState.Loading

            when(val result=saveProfileUseCase(first_name,last_name,gender,old,city,height,weight,selectedInterests)){
                is RegisterProfileResult.Success->{
                    _stateScreen.value = RegisterProfileState.Success
                }
                is RegisterProfileResult.Error->{
                    _stateScreen.value = RegisterProfileState.Error(result.error)
                }
            }


        }
    }
}