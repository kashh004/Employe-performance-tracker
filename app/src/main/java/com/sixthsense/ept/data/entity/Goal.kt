package com.sixthsense.ept.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class GoalStatus { ACTIVE, COMPLETED, CANCELLED }

@Entity(
    tableName = "goals",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = ["id"],
        childColumns = ["employeeId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("employeeId")]
)
data class Goal(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeId: Long,
    val title: String,
    val description: String = "",
    val targetValue: Float,
    val currentValue: Float = 0f,
    val unit: String = "", // e.g. "tasks", "rating", "%"
    val deadline: String,
    val status: GoalStatus = GoalStatus.ACTIVE
) {
    val progressPercent: Float
        get() = if (targetValue > 0f) (currentValue / targetValue * 100f).coerceIn(0f, 100f) else 0f
}
