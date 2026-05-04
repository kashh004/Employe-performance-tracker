package com.sixthsense.ept.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class UserRole { ADMIN, EMPLOYEE }

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val username: String,
    val passwordHash: String,
    val role: UserRole = UserRole.EMPLOYEE,
    val employeeId: Long? = null // links EMPLOYEE users to their Employee record
)
