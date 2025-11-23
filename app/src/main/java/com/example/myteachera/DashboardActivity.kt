package com.example.myteachera

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var userData: UserData

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        userData = UserData(this)

        val email = intent.getStringExtra("email") ?: userData.getUserEmail()
        val fio = intent.getStringExtra("fio") ?: userData.getUserFio()
        val group = intent.getStringExtra("group") ?: userData.getUserGroup()

        val tvWelcome: TextView = findViewById(R.id.tvWelcome)
        val btnLogout: Button = findViewById(R.id.btnLogout)
        val btnProfile: Button = findViewById(R.id.btnProfile)
        val btnMyTeachers: Button = findViewById(R.id.btnMyTeachers)
        val btnSchedule: Button = findViewById(R.id.btnSchedule)

        tvWelcome.text = "Добро пожаловать, $fio!\nГруппа: $group\nEmail: $email"

        btnLogout.setOnClickListener {
            userData.logout()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Переход в профиль пользователя
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra(ProfileActivity.EXTRA_USER_NAME, fio)
            intent.putExtra(ProfileActivity.EXTRA_USER_GROUP, group)
            intent.putExtra(ProfileActivity.EXTRA_USER_EMAIL, email)
            startActivity(intent)
        }

        // Список моих преподавателей
        btnMyTeachers.setOnClickListener {
            val intent = Intent(this, TeachersListActivity::class.java)
            startActivity(intent)
        }

        // Пока расписание не реализовано
        btnSchedule.setOnClickListener {
            // здесь потом можно открыть Activity с расписанием
            // сейчас можно оставить тост или убрать
            // Toast.makeText(this, "Расписание", Toast.LENGTH_SHORT).show()
        }
    }
}