package com.example.myteachera

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class TeachersListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teachers_list)

        val userData = UserData(this)
        val userGroup = userData.getUserGroup()

        val teachers = TeachersRepository.getTeachersForGroup(userGroup)

        val listView: ListView = findViewById(R.id.teachersListView)
        val teacherNames = teachers.map { it.name }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, teacherNames)
        listView.adapter = adapter

        listView.setOnItemClickListener { parent, view, position, id ->
            val selectedTeacher = teachers[position]
            val intent = Intent(this, TeacherProfileActivity::class.java)
            intent.putExtra("teacher_id", selectedTeacher.id)
            startActivity(intent)
        }
    }
}