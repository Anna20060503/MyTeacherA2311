package com.example.myteachera

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TeacherProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_profile)

        val teacherId = intent.getStringExtra("teacher_id") ?: ""
        val teacher = TeachersRepository.getTeacherById(teacherId)

        if (teacher != null) {
            findViewById<TextView>(R.id.tvTeacherName).text = teacher.name
            findViewById<TextView>(R.id.tvPosition).text = "Должность: ${teacher.position}"
            findViewById<TextView>(R.id.tvDepartment).text = "Кафедра: ${teacher.department}"
            findViewById<TextView>(R.id.tvEmail).text = "Email: ${teacher.email}"
            findViewById<TextView>(R.id.tvPhone).text = "Телефон: ${teacher.phone}"
            findViewById<TextView>(R.id.tvBiography).text = "Биография: ${teacher.biography}"

            val socialLinksText = teacher.socialLinks.joinToString("\n")
            findViewById<TextView>(R.id.tvSocialLinks).text = "Соцсети:\n$socialLinksText"

            val subjectsText = teacher.subjects.joinToString("\n")
            findViewById<TextView>(R.id.tvSubjects).text = "Дисциплины:\n$subjectsText"
        }
    }
}