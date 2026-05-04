package com.sixthsense.ept.data.dao

import androidx.room.*
import com.sixthsense.ept.data.entity.Performance
import kotlinx.coroutines.flow.Flow

@Dao
interface PerformanceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(performance: Performance): Long

    @Update
    suspend fun update(performance: Performance)

    @Delete
    suspend fun delete(performance: Performance)

    @Query("SELECT * FROM performance WHERE employeeId = :employeeId ORDER BY date DESC")
    fun getPerformanceByEmployee(employeeId: Long): Flow<List<Performance>>

    @Query("SELECT AVG(overallRating) FROM performance WHERE employeeId = :employeeId")
    fun getAverageRating(employeeId: Long): Flow<Float?>

    @Query("""
        SELECT e.id, e.name, e.department, AVG(p.overallRating) as avgRating
        FROM employees e 
        LEFT JOIN performance p ON e.id = p.employeeId
        GROUP BY e.id
        ORDER BY avgRating DESC
        LIMIT :limit
    """)
    fun getTopPerformers(limit: Int = 5): Flow<List<EmployeeRating>>

    @Query("""
        SELECT e.id, e.name, e.department, AVG(p.overallRating) as avgRating
        FROM employees e 
        LEFT JOIN performance p ON e.id = p.employeeId
        GROUP BY e.id
        ORDER BY avgRating ASC
        LIMIT :limit
    """)
    fun getLowPerformers(limit: Int = 3): Flow<List<EmployeeRating>>

    @Query("""
        SELECT e.department, AVG(p.overallRating) as avgRating
        FROM employees e
        LEFT JOIN performance p ON e.id = p.employeeId
        GROUP BY e.department
    """)
    fun getDepartmentRatings(): Flow<List<DepartmentRating>>

    @Query("SELECT * FROM performance ORDER BY date DESC")
    fun getAllPerformance(): Flow<List<Performance>>
}

data class EmployeeRating(
    val id: Long,
    val name: String,
    val department: String,
    val avgRating: Float?
)

data class DepartmentRating(
    val department: String,
    val avgRating: Float?
)
