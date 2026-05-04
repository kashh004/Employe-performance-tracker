package com.sixthsense.ept.data.dao

import androidx.room.*
import com.sixthsense.ept.data.entity.Attendance
import com.sixthsense.ept.data.entity.AttendanceStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface AttendanceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attendance: Attendance): Long

    @Update
    suspend fun update(attendance: Attendance)

    @Delete
    suspend fun delete(attendance: Attendance)

    @Query("SELECT * FROM attendance WHERE employeeId = :employeeId ORDER BY date DESC")
    fun getAttendanceByEmployee(employeeId: Long): Flow<List<Attendance>>

    @Query("SELECT COUNT(*) FROM attendance WHERE employeeId = :employeeId AND status = :status")
    fun getAttendanceCountByStatus(employeeId: Long, status: AttendanceStatus): Flow<Int>

    @Query("SELECT * FROM attendance WHERE date = :date")
    fun getAttendanceByDate(date: String): Flow<List<Attendance>>
}
