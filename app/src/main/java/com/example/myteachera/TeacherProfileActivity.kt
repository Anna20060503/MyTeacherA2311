package com.example.myteachera

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class TeacherProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_profile)

        val teacherId = intent.getStringExtra("teacher_id")
        if (teacherId.isNullOrEmpty()) {
            finish()
            return
        }

        val teacher = TeachersRepository.getTeacherById(teacherId)
        if (teacher == null) {
            finish()
            return
        }

        val tvTeacherName = findViewById<TextView>(R.id.tvTeacherName)
        val tvPosition = findViewById<TextView>(R.id.tvPosition)
        val tvDepartment = findViewById<TextView>(R.id.tvDepartment)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvPhone = findViewById<TextView>(R.id.tvPhone)
        val tvBiography = findViewById<TextView>(R.id.tvBiography)
        val tvSocialLinks = findViewById<TextView>(R.id.tvSocialLinks)
        val tvSubjects = findViewById<TextView>(R.id.tvSubjects)

        val tvSchedule = findViewById<TextView>(R.id.tvSchedule)

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val etReview = findViewById<EditText>(R.id.etReview)
        val btnSendReview = findViewById<Button>(R.id.btnSendReview)
        val tvReviews = findViewById<TextView>(R.id.tvReviews)

        // ---- данные преподавателя ----
        tvTeacherName.text = teacher.name
        tvPosition.text = "Должность: ${teacher.position}"
        tvDepartment.text = "Кафедра: ${teacher.department}"
        tvEmail.text = "Email: ${teacher.email}"
        tvPhone.text = "Телефон: ${teacher.phone}"
        tvBiography.text = teacher.biography

        val socialLinksText = if (teacher.socialLinks.isEmpty()) {
            "Нет ссылок"
        } else {
            teacher.socialLinks.joinToString("\n")
        }
        tvSocialLinks.text = "Ссылки:\n$socialLinksText"

        val subjectsText = if (teacher.subjects.isEmpty()) {
            "Нет данных"
        } else {
            teacher.subjects.joinToString("\n")
        }
        tvSubjects.text = subjectsText

        // ---- расписание преподавателя ----
        val schedule = TeacherScheduleRepository.getScheduleForTeacher(teacher.id)
        tvSchedule.text = if (schedule.isEmpty()) {
            "Нет данных"
        } else {
            schedule.joinToString("\n") { "${it.day}: ${it.time}" }
        }

        // ---- отзывы ----
        fun updateReviews() {
            val reviews = TeachersRepository.getReviewsForTeacher(teacher.id)
            tvReviews.text = if (reviews.isEmpty()) {
                "Пока нет отзывов"
            } else {
                reviews.joinToString("\n\n") { review ->
                    if (review.rating > 0f) {
                        "Оценка: ${review.rating.toInt()} ★\n${review.text}"
                    } else {
                        review.text
                    }
                }
            }
        }

        updateReviews()

        btnSendReview.setOnClickListener {
            val rating = ratingBar.rating
            val text = etReview.text.toString().trim()

            if (text.isEmpty()) {
                Toast.makeText(this, "Напишите отзыв", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            TeachersRepository.addReview(teacher.id, rating, text)

            ratingBar.rating = 0f
            etReview.text.clear()
            updateReviews()

            Toast.makeText(this, "Отзыв отправлен", Toast.LENGTH_SHORT).show()
        }
    }
}