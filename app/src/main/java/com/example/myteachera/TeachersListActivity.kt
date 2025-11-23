package com.example.myteachera

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TeachersListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teachers_list)

        val userData = UserData(this)
        val userGroup = userData.getUserGroup()  // например "411ис"

        val teachers = TeachersRepository.getTeachersForGroup(userGroup)

        val tvGroupName: TextView = findViewById(R.id.tvGroupName)
        tvGroupName.text = "Преподаватели группы $userGroup"

        val listView: ListView = findViewById(R.id.teachersListView)
        listView.adapter = TeachersAdapter(this, teachers)

        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedTeacher = teachers[position]
            val intent = Intent(this, TeacherProfileActivity::class.java)
            intent.putExtra("teacher_id", selectedTeacher.id)
            startActivity(intent)
        }
    }
}