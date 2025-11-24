package com.example.myteachera

// Единственное объявление класса TeacherSchedule
data class TeacherSchedule(
    val day: String,   // День недели
    val time: String   // Время, например "09:00–13:00"
)