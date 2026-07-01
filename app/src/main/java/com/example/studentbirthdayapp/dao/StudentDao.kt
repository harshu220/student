package com.example.studentbirthdayapp.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.studentbirthdayapp.entity.Student

@Dao
interface StudentDao {

    // Insert Student
    @Insert
    suspend fun insertStudent(student: Student)

    // Get all students sorted by birth date (Ascending)
    @Query("SELECT * FROM student_table ORDER BY birthDate ASC")
    fun getAllStudents(): LiveData<List<Student>>

    // Delete a student
    @Query("DELETE FROM student_table WHERE id = :studentId")
    suspend fun deleteStudent(studentId: Int)

    // Delete all students
    @Query("DELETE FROM student_table")
    suspend fun deleteAllStudents()
}