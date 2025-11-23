package com.example.myteachera

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var userData: UserData

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        userData = UserData(this)

        // Исправьте getUserFid на getUserFio
        val email = intent.getStringExtra("email") ?: userData.getUserEmail()
        val fio = intent.getStringExtra("fio") ?: userData.getUserFio() // ← ИСПРАВЛЕНО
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

        btnProfile.setOnClickListener {
            Toast.makeText(this, "Профиль пользователя", Toast.LENGTH_SHORT).show()
        }

        btnMyTeachers.setOnClickListener {
            val intent = Intent(this, TeachersListActivity::class.java)
            startActivity(intent)
        }

        btnSchedule.setOnClickListener {
            Toast.makeText(this, "Расписание", Toast.LENGTH_SHORT).show()
        }
    }
}