package com.example.myteachera

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class TeacherScheduleAdapter(
    context: Context,
    private val teachers: List<Teacher>
) : ArrayAdapter<Teacher>(context, 0, teachers) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_teacher, parent, false)

        val teacher = teachers[position]

        val tvName = view.findViewById<TextView>(R.id.tvNameItem)
        val tvPosition = view.findViewById<TextView>(R.id.tvPositionItem)
        val tvDepartment = view.findViewById<TextView>(R.id.tvDepartmentItem)

        // Имя преподавателя
        tvName.text = teacher.name

        // Можно оставить должность, чтобы выглядело как в списке преподавателей
        tvPosition.text = teacher.position

        // Расписание этого преподавателя
        val schedule = TeacherScheduleRepository.getScheduleForTeacher(teacher.id)
        val scheduleText = if (schedule.isEmpty()) {
            "Расписание не указано"
        } else {
            schedule.joinToString("\n") { "${it.day}: ${it.time}" }
        }

        tvDepartment.text = scheduleText

        return view
    }
}