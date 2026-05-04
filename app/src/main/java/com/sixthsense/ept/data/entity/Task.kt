package com.sixthsense.ept.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class TaskStatus { PENDING, IN_PROGRESS, COMPLETED, REVIEWED }
enum class TaskPriority { LOW, MEDIUM, HIGH, CRITICAL }

@Entity(
    tableName = "tasks",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = ["id"],
        childColumns = ["employeeId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("employeeId")]
)
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeId: Long,
    val title: String,
    val description: String,
    val deadline: String,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val assignedDate: String,
    val status: TaskStatus = TaskStatus.PENDING
)
