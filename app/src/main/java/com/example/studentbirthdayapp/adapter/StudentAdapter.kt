package com.example.studentbirthdayapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.studentbirthdayapp.R
import com.example.studentbirthdayapp.entity.Student

class StudentAdapter(
    private var studentList: List<Student>
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvBirthDate: TextView = itemView.findViewById(R.id.tvBirthDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.student_item, parent, false)

        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {

        val student = studentList[position]

        holder.tvName.text = student.name
        holder.tvBirthDate.text = student.birthDate
    }

    override fun getItemCount(): Int {
        return studentList.size
    }

    fun setStudentList(list: List<Student>) {
        studentList = list
        notifyDataSetChanged()
    }
}