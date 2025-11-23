package com.example.myteachera

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_USER_NAME = "extra_user_name"
        const val EXTRA_USER_GROUP = "extra_user_group"
        const val EXTRA_USER_EMAIL = "extra_user_email"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val userData = UserData(this)

        // Имя, группа, почта – часть можно передавать через Intent, часть брать из UserData
        val userName = intent.getStringExtra(EXTRA_USER_NAME) ?: "Студент"
        val userGroup = intent.getStringExtra(EXTRA_USER_GROUP) ?: userData.getUserGroup()
        val userEmail = intent.getStringExtra(EXTRA_USER_EMAIL) ?: "Не указан"

        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        val tvUserGroup = findViewById<TextView>(R.id.tvUserGroup)
        val tvUserEmail = findViewById<TextView>(R.id.tvUserEmail)
        val tvUserAbout = findViewById<TextView>(R.id.tvUserAbout)

        tvUserName.text = userName
        tvUserGroup.text = "Группа: $userGroup"
        tvUserEmail.text = "Email: $userEmail"

        tvUserAbout.text =
            "Вы авторизованы как студент группы $userGroup.\n\n" +
                    "В этом разделе можно хранить основную информацию о себе: " +
                    "контакты, интересующие дисциплины и заметки. " +
                    "Пока здесь просто пример текста, чтобы экран профиля не был пустым."
    }
}