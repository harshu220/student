package com.example.studentbirthdayapp.repository

import androidx.lifecycle.LiveData
import com.example.studentbirthdayapp.dao.StudentDao
import com.example.studentbirthdayapp.entity.Student

class StudentRepository(private val studentDao: StudentDao) {

    // Get all students sorted by birth date (Ascending)
    val allStudents: LiveData<List<Student>> =
        studentDao.getAllStudents()

    // Insert Student
    suspend fun insert(student: Student) {
        studentDao.insertStudent(student)
    }

    // Delete Student
    suspend fun delete(studentId: Int) {
        studentDao.deleteStudent(studentId)
    }

    // Delete All Students
    suspend fun deleteAll() {
        studentDao.deleteAllStudents()
    }
}