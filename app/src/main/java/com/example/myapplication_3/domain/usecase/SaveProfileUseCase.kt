package com.example.myapplication_3.domain.usecase


import com.example.myapplication_3.domain.model.RegisterProfile
import com.example.myapplication_3.domain.model.RegisterProfileError
import com.example.myapplication_3.domain.model.RegisterProfileResult
import com.example.myapplication_3.domain.repository.SaveProfile


class SaveProfileUseCase(private val repository: SaveProfile) {
    suspend operator fun invoke (
        first_name: String,
        last_name: String,
        gender: Int?,
        old: Int?,
        city: String,
        height: Int?,
        weight: Int?,
        interests: MutableSet<Int>
    ): RegisterProfileResult {
        // 1. Проверка на пустоту (String и коллекции)
        if (first_name.isBlank() || last_name.isBlank() || city.isBlank() || interests.isEmpty()) {
            return RegisterProfileResult.Error(RegisterProfileError.FieldsEmpty)
        }

        // 2. Проверка на null для числовых полей (возраст, рост, вес)
        // Так как в Domain-модели они строгие, мы не можем создать её с null.
        if (old == null || height == null || weight == null || gender==null) {
            return RegisterProfileResult.Error(RegisterProfileError.FieldsEmpty)
        }

        // 3. Бизнес-правила (проверяем диапазоны)
        if (old !in 18..100) {
            return RegisterProfileResult.Error(RegisterProfileError.Old)
        }
        if (height > 230) {
            return RegisterProfileResult.Error(RegisterProfileError.Height)
        }
        if (weight > 200) {
            return RegisterProfileResult.Error(RegisterProfileError.Weight)
        }
        if (city.length > 20) {
            return RegisterProfileResult.Error(RegisterProfileError.City)
        }

        // 4. Если ВСЕ проверки пройдены — создаем строгую Domain-модель
        // Компилятор теперь точно знает, что old, height и weight не null,
        // потому что мы прервали выполнение в шаге 2.
        val profile = RegisterProfile(
            first_name = first_name,
            last_name = last_name,
            gender = gender,
            old = old,       // Теперь это Int
            city = city,
            height = height, // Теперь это Int
            weight = weight, // Теперь это Int
            interests = interests
        )




        return repository.saveProfile(profile)
    }
}