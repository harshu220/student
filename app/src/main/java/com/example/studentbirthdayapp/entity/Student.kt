package com.example.studentbirthdayapp.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_table")
data class Student(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    // Store date in yyyy-MM-dd format (Example: 2005-07-15)
    val birthDate: String
)