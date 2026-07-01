package com.example.studentbirthdayapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.studentbirthdayapp.adapter.StudentAdapter
import com.example.studentbirthdayapp.viewmodel.StudentViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var btnAddStudent: Button
    private lateinit var adapter: StudentAdapter

    private val studentViewModel: StudentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Views
        recyclerView = findViewById(R.id.recyclerViewStudents)
        btnAddStudent = findViewById(R.id.btnAddStudent)

        // Setup RecyclerView
        adapter = StudentAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = adapter

        // Observe Room Database
        studentViewModel.allStudents.observe(this) { studentList ->
            adapter.setStudentList(studentList)
        }

        // Open AddStudentActivity
        btnAddStudent.setOnClickListener {
            val intent = Intent(this, AddStudentActivity::class.java)
            startActivity(intent)
        }
    }
}