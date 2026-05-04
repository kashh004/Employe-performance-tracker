package com.sixthsense.ept.data.dao

import androidx.room.*
import com.sixthsense.ept.data.entity.Goal
import com.sixthsense.ept.data.entity.GoalStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(goal: Goal): Long

    @Update
    suspend fun update(goal: Goal)

    @Delete
    suspend fun delete(goal: Goal)

    @Query("SELECT * FROM goals WHERE employeeId = :employeeId ORDER BY deadline ASC")
    fun getGoalsByEmployee(employeeId: Long): Flow<List<Goal>>

    @Query("SELECT * FROM goals ORDER BY deadline ASC")
    fun getAllGoals(): Flow<List<Goal>>

    @Query("SELECT * FROM goals WHERE status = :status ORDER BY deadline ASC")
    fun getGoalsByStatus(status: GoalStatus): Flow<List<Goal>>

    @Query("SELECT COUNT(*) FROM goals WHERE employeeId = :employeeId AND status = :status")
    fun getGoalCountByStatus(employeeId: Long, status: GoalStatus): Flow<Int>

    @Query("UPDATE goals SET currentValue = :value WHERE id = :goalId")
    suspend fun updateProgress(goalId: Long, value: Float)

    @Query("UPDATE goals SET status = :status WHERE id = :goalId")
    suspend fun updateGoalStatus(goalId: Long, status: GoalStatus)
}
