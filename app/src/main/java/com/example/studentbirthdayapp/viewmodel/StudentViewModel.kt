package com.example.studentbirthdayapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.studentbirthdayapp.database.StudentDatabase
import com.example.studentbirthdayapp.entity.Student
import com.example.studentbirthdayapp.repository.StudentRepository
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudentRepository
    val allStudents: LiveData<List<Student>>

    init {
        val studentDao = StudentDatabase.getDatabase(application).studentDao()
        repository = StudentRepository(studentDao)
        allStudents = repository.allStudents
    }

    fun insert(student: Student) = viewModelScope.launch {
        repository.insert(student)
    }

    fun delete(studentId: Int) = viewModelScope.launch {
        repository.delete(studentId)
    }

    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }
}