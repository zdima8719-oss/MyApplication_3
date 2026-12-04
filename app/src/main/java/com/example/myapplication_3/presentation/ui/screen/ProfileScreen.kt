package com.example.myapplication_3.presentation.ui.screen

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication_3.data.local.SessionManager
import com.example.myapplication_3.presentation.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onLogout: () -> Unit){
    val profileState by viewModel.profile.collectAsState()

    var first_name by remember { mutableStateOf("") }
    var last_name by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf(0) }
    var old by remember { mutableStateOf<Int>(0) } // Указал тип Int?
    var city by remember { mutableStateOf("") }
    var height by remember { mutableStateOf<Int>(0) }
    var weight by remember { mutableStateOf<Int>(0) }
    var selectedInterests by remember { mutableStateOf(setOf<Int>()) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {

        // 2. Проверяем состояние
        when (val profile = profileState) {
            // ЕСЛИ NULL (идет загрузка)
            null -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator() // Крутилка
                }
            }
            // ЕСЛИ ДАННЫЕ ЕСТЬ
            else -> {
                // Внутри этого блока переменная `profile` УЖЕ НЕ NULL (тип RegisterProfile)
                // Мы можем спокойно обращаться к её полям!


                Text(text = "Имя: ${profile.first_name}", color = Color.Red)
                Text(text = "Фамилия: ${profile.last_name}", color = Color.Red)
                Text(text = "Возраст: ${profile.old}", color = Color.Red)
                Text(text = "Город: ${profile.city}", color = Color.Red)
                Log.d("TEXT","Имя: ${profile.first_name}")
                // Вывод списка интересов
                Text(text = "Интересы:", color = Color.White)
                profile.interests.forEach { interestId ->
                    Text(text = "- Интерес ID: $interestId", color = Color.Gray)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(onClick = onLogout) {
                    Text("Выйти из аккаунта")
                }
            }
        }


    }
}