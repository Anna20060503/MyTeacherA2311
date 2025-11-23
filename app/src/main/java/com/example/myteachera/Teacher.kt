package com.example.myteachera

data class Teacher(
    val id: String,
    val name: String,
    val group: String,
    val position: String = "",
    val department: String = "",
    val email: String = "",
    val phone: String = "",
    val socialLinks: List<String> = emptyList(),
    val biography: String = "",
    val subjects: List<String> = emptyList()
)