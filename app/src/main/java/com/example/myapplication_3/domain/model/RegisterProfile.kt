package com.example.myapplication_3.domain.model

data class RegisterProfile(
    val first_name: String,
    val last_name:String,
    val gender:Int,
    val old:Int,
    val city: String,
    val height: Int,
    val weight:Int,
    val interests: MutableSet<Int>


){
    fun isAllFieldsFilled(): Boolean {
        return first_name.isNotBlank() &&
                last_name.isNotBlank() &&
                city.isNotBlank() &&
                interests.isNotEmpty() // для коллекций используем isNotEmpty
        // Для чисел (old, height, weight, gender) проверка зависит от бизнес-логики.
        // Если они не могут быть 0 или отрицательными, добавьте: old > 0 && height > 0 и т.д.
    }
}
