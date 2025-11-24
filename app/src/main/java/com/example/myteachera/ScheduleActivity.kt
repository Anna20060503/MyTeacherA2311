package com.example.myteachera

import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScheduleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_schedule)

        val userData = UserData(this)
        val group = userData.getUserGroup()          // группа студента: 411ис / 412ис / ...

        val tvTitle: TextView = findViewById(R.id.tvScheduleTitle)
        val lvSchedule: ListView = findViewById(R.id.lvSchedule)

        tvTitle.text = "Расписание преподавателей группы $group"

        // Берём только преподавателей этой группы
        val teachers = TeachersRepository.getTeachersForGroup(group)

        // Если вдруг для группы нет преподавателей
        if (teachers.isEmpty()) {
            tvTitle.text = "Для группы $group нет данных по преподавателям"
            lvSchedule.adapter = null
            return
        }

        // Показываем список как в TeachersListActivity, но с расписанием
        val adapter = TeacherScheduleAdapter(this, teachers)
        lvSchedule.adapter = adapter
    }
}