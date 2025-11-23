package com.example.myteachera

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class TeachersAdapter(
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

        tvName.text = teacher.name
        tvPosition.text = teacher.position
        tvDepartment.text = teacher.department

        return view
    }
}