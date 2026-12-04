package com.example.myapplication_3.presentation.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import com.example.myapplication_3.presentation.viewmodel.RegisterProfileViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication_3.domain.model.RegisterProfileError
import com.example.myapplication_3.presentation.viewmodel.RegisterProfileState

@Composable
fun RegisterProfile(
    regViewModel: RegisterProfileViewModel,
    onCreateProfile: () -> Unit
) {
    var first_name by remember { mutableStateOf("") }
    var last_name by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf(0) }
    var old by remember { mutableStateOf<Int?>(null) } // Указал тип Int?
    var city by remember { mutableStateOf("") }
    var height by remember { mutableStateOf<Int?>(null) }
    var weight by remember { mutableStateOf<Int?>(null) }


    // Храним ID выбранных интересов
    var selectedInterests by remember { mutableStateOf(setOf<Int>()) }

    val options = listOf("я парень", "я девшка") // (Это выглядит как заглушка, оставил как было)

    // Список доступных интересов: ID к названию
    val interestsMap = mapOf(
        1 to "Тусовки",
        2 to "Походы",
        3 to "Путешествия",
        4 to "Кино",
        5 to "Спорт",
        6 to "Игры"
    )

    val state by regViewModel.stateScreen.collectAsState()

    LaunchedEffect(state) {
        if (state is RegisterProfileState.Success) {
            onCreateProfile()
        }
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF380625), Color(0xFF680724))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .verticalScroll(rememberScrollState()), // Добавил скролл, чтобы все влезло
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Заполните анкету",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))

            // ИМЯ и ФАМИЛИЯ
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Добавил отступ между полями
            ) {
                OutlinedTextField(
                    value = first_name,
                    onValueChange = { first_name = it },
                    label = { Text("Имя") },
                    modifier = Modifier.weight(1f), // Растягиваем на половину
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Green,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        cursorColor = Color.White
                    )
                )
                OutlinedTextField(
                    value = last_name,
                    onValueChange = { last_name = it },
                    label = { Text("Фамилия") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Green,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        cursorColor = Color.White
                    )
                )
            }

            // ПОЛ
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier.padding(vertical = 10.dp)
            ) {
                options.forEachIndexed { index, label ->
                    SegmentedButton(
                        shape = SegmentedButtonDefaults.itemShape(
                            index = index,
                            count = options.size
                        ),
                        onClick = { gender = index },
                        selected = index == gender,
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = Color.Green,
                            activeContentColor = Color.White,
                            inactiveContainerColor = Color.Transparent,
                            inactiveContentColor = Color.White,
                            activeBorderColor = Color.Green,
                            inactiveBorderColor = Color.White
                        )
                    ) {
                        Text(label.ifEmpty { "Не указан" })
                    }
                }
            }

            // ВОЗРАСТ, РОСТ, ВЕС (В одну строку для экономии места)
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Возраст
                OutlinedTextField(
                    value = old?.toString() ?: "",
                    onValueChange = { old = it.toIntOrNull() },
                    label = { Text("Возраст") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Green,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        cursorColor = Color.White
                    )
                )
                // Рост
                OutlinedTextField(
                    value = height?.toString() ?: "",
                    onValueChange = { height = it.toIntOrNull() },
                    label = { Text("Рост") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Green,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        cursorColor = Color.White
                    )
                )
                // Вес
                OutlinedTextField(
                    value = weight?.toString() ?: "",
                    onValueChange = { weight = it.toIntOrNull() },
                    label = { Text("Вес") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Green,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        cursorColor = Color.White
                    )
                )
            }

            // ГОРОД
            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("Город") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Green,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                    cursorColor = Color.White
                )
            )

            // --- БЛОК ИНТЕРЕСОВ ---
            Text(
                text = "Ваши интересы",
                color = Color.White,
                fontSize = 20.sp,
                modifier = Modifier.align(Alignment.Start).padding(top = 16.dp, bottom = 8.dp)
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp), // Отступы между карточками по горизонтали
                verticalArrangement = Arrangement.spacedBy(8.dp)    // Отступы между строками по вертикали
            ) {
                interestsMap.forEach { (interestId, interestName) ->
                    val isSelected = selectedInterests.contains(interestId)

                    Card(
                        // Убрали weight(1f), теперь карточка занимает столько места, сколько нужно контенту
                        modifier = Modifier.clickable {
                            selectedInterests = if (isSelected) {
                                selectedInterests - interestId
                            } else {
                                selectedInterests + interestId
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color.Green else Color.White.copy(alpha = 0.1f)
                        ),
                        border = if (isSelected) null else BorderStroke(
                            1.dp,
                            Color.White.copy(alpha = 0.3f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically, // Выравниваем по центру по вертикали
                            horizontalArrangement = Arrangement.spacedBy(8.dp) // Отступ между иконкой и текстом
                        ) {
                            val icon = when (interestId) {
                                1 -> Icons.Default.Celebration  // Тусовки
                                2 -> Icons.Default.Hiking       // Походы
                                3 -> Icons.Default.Flight       // Путешествия
                                4 -> Icons.Default.Movie        // Кино
                                5 -> Icons.Default.SportsSoccer // Спорт
                                6 -> Icons.Default.SportsEsports
                                else -> Icons.Default.Star      // Иконка по умолчанию


                            }
                            Icon(
                                imageVector = icon,
                                contentDescription = null,

                            )

                            Text(
                                text = interestName,
                                color = if (isSelected) Color.Black else Color.White,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // КНОПКА СОХРАНЕНИЯ
                Button(
                    onClick = {
                        regViewModel.onCreateProfile(
                            first_name,
                            last_name,
                            gender,
                            old,
                            city,
                            height,
                            weight,
                            selectedInterests.toMutableSet()
                        )
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
                ) {
                    Text("Сохранить", fontSize = 18.sp, fontWeight = FontWeight.Bold)


                }
                if (state is RegisterProfileState.Error) {
                    Spacer(modifier = Modifier.height(16.dp))
                    val error = (state as RegisterProfileState.Error).error
                    val errrMessage = when (error) {
                        is RegisterProfileError.Old -> ("Возраст от 18 до 100 лет")
                        is RegisterProfileError.Weight -> ("не коректный вес")
                        is RegisterProfileError.Height -> "не коректный рост"
                        is RegisterProfileError.City -> "не коректный город"
                        is RegisterProfileError.FieldsEmpty -> "все поля должны быть заполнены"
                    }
                    Text(
                        text = errrMessage,
                        color = Color(0xFFFF6B6B),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }


            }
        }
    }
}