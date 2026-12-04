package com.example.myapplication_3.data.local

import android.content.Context
import com.example.myapplication_3.data.model.AccountDto
import com.example.myapplication_3.data.model.ProfileUserDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ProfileUserJsonDataSource(private val context: Context) {
    private val gson = Gson()
    private val fileName = "UserProfile.json"

    // --- ЧТЕНИЕ ---
    fun getUsers(): List<ProfileUserDto> {
        return try {
            // 1. Сначала пытаемся прочитать из внутренней памяти (там новые пользователи)
            val json = context.openFileInput(fileName).bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<ProfileUserDto>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            // 2. Если файла во внутренней памяти нет, читаем из assets (начальные данные)
            try {
                val json = context.assets.open("UserProfile").bufferedReader().use { it.readText() }
                val type = object : TypeToken<List<ProfileUserDto>>() {}.type
                gson.fromJson(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    // --- ЗАПИСЬ (только во внутреннюю память) ---
    fun saveUser(user: ProfileUserDto) {
        val users = getUsers().toMutableList()
        users.add(user)
        val json = gson.toJson(users)
        context.openFileOutput(fileName, Context.MODE_PRIVATE).use {
            it.write(json.toByteArray())
        }
    }
}