package com.example.myapplication_3.data.model

data class ProfileUserDto(
    val id:Int?,
    val first_name: String,
    val last_name:String,
    val gender:Int,
    val old:Int,
    val city: String,
    val height: Int,
    val weight:Int,
    val interests: MutableSet<Int>
)
