package com.sixthsense.ept.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.sixthsense.ept.data.dao.AttendanceDao
import com.sixthsense.ept.data.dao.EmployeeDao
import com.sixthsense.ept.data.dao.GoalDao
import com.sixthsense.ept.data.dao.PerformanceDao
import com.sixthsense.ept.data.dao.TaskDao
import com.sixthsense.ept.data.dao.UserDao
import com.sixthsense.ept.data.entity.*

class Converters {
    @TypeConverter
    fun fromTaskStatus(status: TaskStatus): String = status.name
    @TypeConverter
    fun toTaskStatus(name: String): TaskStatus = TaskStatus.valueOf(name)

    @TypeConverter
    fun fromTaskPriority(priority: TaskPriority): String = priority.name
    @TypeConverter
    fun toTaskPriority(name: String): TaskPriority = TaskPriority.valueOf(name)

    @TypeConverter
    fun fromAttendanceStatus(status: AttendanceStatus): String = status.name
    @TypeConverter
    fun toAttendanceStatus(name: String): AttendanceStatus = AttendanceStatus.valueOf(name)

    @TypeConverter
    fun fromUserRole(role: UserRole): String = role.name
    @TypeConverter
    fun toUserRole(name: String): UserRole = UserRole.valueOf(name)

    @TypeConverter
    fun fromGoalStatus(status: GoalStatus): String = status.name
    @TypeConverter
    fun toGoalStatus(name: String): GoalStatus = GoalStatus.valueOf(name)
}

@Database(
    entities = [Employee::class, Task::class, Performance::class, Attendance::class, User::class, Goal::class],
    version = 4,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class EPTDatabase : RoomDatabase() {
    abstract fun employeeDao(): EmployeeDao
    abstract fun taskDao(): TaskDao
    abstract fun performanceDao(): PerformanceDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun userDao(): UserDao
    abstract fun goalDao(): GoalDao
}
