package com.sixthsense.ept.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class Employee(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val employeeId: String,
    val department: String,
    val role: String,
    val joiningDate: String,
    val email: String,
    val contact: String,
    val profilePictureUri: String? = null
)
