package com.example.myapplication_3.data.mapper

import com.example.myapplication_3.data.model.ProfileUserDto
import com.example.myapplication_3.domain.model.RegisterProfile

fun ProfileUserDto.toDomain(): RegisterProfile{
    return RegisterProfile(
        first_name=first_name,
        last_name=last_name,
        gender=gender,
        old = old,
        city = city,
        height=height,
        weight=weight,
        interests=interests
    )
}