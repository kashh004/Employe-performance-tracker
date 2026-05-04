package com.sixthsense.ept.data.repository

import com.sixthsense.ept.data.dao.*
import com.sixthsense.ept.data.entity.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EPTRepository @Inject constructor(
    private val employeeDao: EmployeeDao,
    private val taskDao: TaskDao,
    private val performanceDao: PerformanceDao,
    private val attendanceDao: AttendanceDao,
    private val userDao: UserDao,
    private val goalDao: GoalDao
) {
    // ── Authentication ────────────────────────────────────────
    suspend fun login(username: String, password: String): User? = userDao.login(username, password)
    suspend fun getUserByEmployeeId(employeeId: Long): User? = userDao.getUserByEmployeeId(employeeId)
    fun getUserById(id: Long): Flow<User?> = userDao.getUserById(id)

    // ── Employee operations ───────────────────────────────────
    fun getAllEmployees(): Flow<List<Employee>> = employeeDao.getAllEmployees()
    fun getEmployeeById(id: Long): Flow<Employee?> = employeeDao.getEmployeeById(id)
    fun getEmployeesByDepartment(dept: String): Flow<List<Employee>> = employeeDao.getEmployeesByDepartment(dept)
    fun getAllDepartments(): Flow<List<String>> = employeeDao.getAllDepartments()
    fun getEmployeeCount(): Flow<Int> = employeeDao.getEmployeeCount()
    fun searchEmployees(query: String): Flow<List<Employee>> = employeeDao.searchEmployees(query)
    suspend fun insertEmployee(employee: Employee): Long = employeeDao.insert(employee)
    suspend fun updateEmployee(employee: Employee) = employeeDao.update(employee)
    suspend fun deleteEmployee(employee: Employee) = employeeDao.delete(employee)

    // ── Task operations ───────────────────────────────────────
    fun getTasksByEmployee(employeeId: Long): Flow<List<Task>> = taskDao.getTasksByEmployee(employeeId)
    fun getAllTasks(): Flow<List<Task>> = taskDao.getAllTasks()
    fun getTasksByStatus(status: TaskStatus): Flow<List<Task>> = taskDao.getTasksByStatus(status)
    fun getTaskCountByStatus(employeeId: Long, status: TaskStatus): Flow<Int> = taskDao.getTaskCountByStatus(employeeId, status)
    fun getTotalTaskCount(employeeId: Long): Flow<Int> = taskDao.getTotalTaskCount(employeeId)
    suspend fun insertTask(task: Task): Long = taskDao.insert(task)
    suspend fun updateTask(task: Task) = taskDao.update(task)
    suspend fun deleteTask(task: Task) = taskDao.delete(task)
    suspend fun updateTaskStatus(taskId: Long, status: TaskStatus) = taskDao.updateTaskStatus(taskId, status)

    // ── Performance operations ────────────────────────────────
    fun getPerformanceByEmployee(employeeId: Long): Flow<List<Performance>> = performanceDao.getPerformanceByEmployee(employeeId)
    fun getAverageRating(employeeId: Long): Flow<Float?> = performanceDao.getAverageRating(employeeId)
    fun getTopPerformers(limit: Int = 5): Flow<List<EmployeeRating>> = performanceDao.getTopPerformers(limit)
    fun getLowPerformers(limit: Int = 3): Flow<List<EmployeeRating>> = performanceDao.getLowPerformers(limit)
    fun getDepartmentRatings(): Flow<List<DepartmentRating>> = performanceDao.getDepartmentRatings()
    fun getAllPerformance(): Flow<List<Performance>> = performanceDao.getAllPerformance()
    suspend fun insertPerformance(performance: Performance): Long = performanceDao.insert(performance)
    suspend fun updatePerformance(performance: Performance) = performanceDao.update(performance)
    suspend fun deletePerformance(performance: Performance) = performanceDao.delete(performance)

    // ── Attendance operations ─────────────────────────────────
    fun getAttendanceByEmployee(employeeId: Long): Flow<List<Attendance>> = attendanceDao.getAttendanceByEmployee(employeeId)
    fun getAttendanceCountByStatus(employeeId: Long, status: AttendanceStatus): Flow<Int> = attendanceDao.getAttendanceCountByStatus(employeeId, status)
    suspend fun insertAttendance(attendance: Attendance): Long = attendanceDao.insert(attendance)
    suspend fun updateAttendance(attendance: Attendance) = attendanceDao.update(attendance)
    suspend fun deleteAttendance(attendance: Attendance) = attendanceDao.delete(attendance)

    // ── Goal operations ───────────────────────────────────────
    fun getGoalsByEmployee(employeeId: Long): Flow<List<Goal>> = goalDao.getGoalsByEmployee(employeeId)
    fun getAllGoals(): Flow<List<Goal>> = goalDao.getAllGoals()
    fun getGoalsByStatus(status: GoalStatus): Flow<List<Goal>> = goalDao.getGoalsByStatus(status)
    fun getGoalCountByStatus(employeeId: Long, status: GoalStatus): Flow<Int> = goalDao.getGoalCountByStatus(employeeId, status)
    suspend fun insertGoal(goal: Goal): Long = goalDao.insert(goal)
    suspend fun updateGoal(goal: Goal) = goalDao.update(goal)
    suspend fun deleteGoal(goal: Goal) = goalDao.delete(goal)
    suspend fun updateGoalProgress(goalId: Long, value: Float) = goalDao.updateProgress(goalId, value)
    suspend fun updateGoalStatus(goalId: Long, status: GoalStatus) = goalDao.updateGoalStatus(goalId, status)
}
