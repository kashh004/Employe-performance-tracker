package com.sixthsense.ept.data.dao

import androidx.room.*
import com.sixthsense.ept.data.entity.Task
import com.sixthsense.ept.data.entity.TaskStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task): Long

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)

    @Query("SELECT * FROM tasks WHERE employeeId = :employeeId ORDER BY deadline ASC")
    fun getTasksByEmployee(employeeId: Long): Flow<List<Task>>

    @Query("SELECT * FROM tasks ORDER BY deadline ASC")
    fun getAllTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE status = :status")
    fun getTasksByStatus(status: TaskStatus): Flow<List<Task>>

    @Query("SELECT COUNT(*) FROM tasks WHERE employeeId = :employeeId AND status = :status")
    fun getTaskCountByStatus(employeeId: Long, status: TaskStatus): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE employeeId = :employeeId")
    fun getTotalTaskCount(employeeId: Long): Flow<Int>

    @Query("UPDATE tasks SET status = :status WHERE id = :taskId")
    suspend fun updateTaskStatus(taskId: Long, status: TaskStatus)
}
