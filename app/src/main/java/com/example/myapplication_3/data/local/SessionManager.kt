package com.example.myapplication_3.data.local

import android.content.Context

class SessionManager(context: Context) {
    // Используем SharedPreferences для простоты
    private val prefs = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    // Сохранить ID пользователя после успешного входа
    fun saveUserId(userId: Int) {
        prefs.edit().putInt("USER_ID", userId).apply()
    }

    // Получить ID (если пользователь вошел) или null (если нет)
    fun getUserId(): Int? {
        val id = prefs.getInt("USER_ID", -1)
        return if (id != -1) id else null
    }

    // Очистить сессию (при выходе из аккаунта)
    fun clearSession() {
        prefs.edit().remove("USER_ID").apply()
    }


}