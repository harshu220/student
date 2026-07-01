package com.example.studentbirthdayapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.studentbirthdayapp.entity.Student
import com.example.studentbirthdayapp.viewmodel.StudentViewModel
import java.util.Calendar

class AddStudentActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etBirthDate: EditText
    private lateinit var btnSave: Button

    private val studentViewModel: StudentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        // Initialize Views
        etStudentName = findViewById(R.id.etStudentName)
        etBirthDate = findViewById(R.id.etBirthDate)
        btnSave = findViewById(R.id.btnSave)

        // Open Calendar
        etBirthDate.setOnClickListener {
            showDatePicker()
        }

        // Save Student
        btnSave.setOnClickListener {

            val name = etStudentName.text.toString().trim()
            val birthDate = etBirthDate.text.toString().trim()

            if (name.isEmpty()) {
                etStudentName.error = "Enter student name"
                return@setOnClickListener
            }

            if (birthDate.isEmpty()) {
                etBirthDate.error = "Select birth date"
                return@setOnClickListener
            }

            val student = Student(
                name = name,
                birthDate = birthDate
            )

            studentViewModel.insert(student)

            Toast.makeText(
                this,
                "Student Saved Successfully",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }

    private fun showDatePicker() {

        val calendar = Calendar.getInstance()

        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->

                // yyyy-MM-dd format
                val formattedDate = String.format(
                    "%04d-%02d-%02d",
                    selectedYear,
                    selectedMonth + 1,
                    selectedDay
                )

                etBirthDate.setText(formattedDate)

            },
            year,
            month,
            day
        )

        datePickerDialog.show()
    }
}