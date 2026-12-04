package com.example.myapplication_3.data.mapper

import androidx.compose.ui.platform.LocalContext
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.data.model.ProfileUserDto
import com.example.myapplication_3.domain.model.RegisterProfile




fun RegisterProfile.toDto(id: Int?): ProfileUserDto {

    return ProfileUserDto(
        id = id,
        first_name = this.first_name,
        last_name = this.last_name,
        gender = this.gender,
        old = this.old,
        city = this.city,
        height = this.height,
        weight = this.weight,
        interests = this.interests
    )
}