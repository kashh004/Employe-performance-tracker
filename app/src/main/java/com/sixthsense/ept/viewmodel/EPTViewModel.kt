package com.sixthsense.ept.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sixthsense.ept.data.dao.DepartmentRating
import com.sixthsense.ept.data.dao.EmployeeRating
import com.sixthsense.ept.data.entity.*
import com.sixthsense.ept.data.repository.EPTRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EPTViewModel @Inject constructor(
    private val repository: EPTRepository
) : ViewModel() {

    // ── Employee ──────────────────────────────────────────────
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedDepartment = MutableStateFlow<String?>(null)
    val selectedDepartment = _selectedDepartment.asStateFlow()

    val allEmployees: StateFlow<List<Employee>> = repository.getAllEmployees()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val departments: StateFlow<List<String>> = repository.getAllDepartments()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val employeeCount: StateFlow<Int> = repository.getEmployeeCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val filteredEmployees: StateFlow<List<Employee>> = combine(
        _searchQuery, _selectedDepartment
    ) { query, dept -> Pair(query, dept) }
        .flatMapLatest { (query, dept) ->
            when {
                query.isNotBlank() -> repository.searchEmployees(query)
                dept != null -> repository.getEmployeesByDepartment(dept)
                else -> repository.getAllEmployees()
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(q: String) { _searchQuery.value = q }
    fun setSelectedDepartment(dept: String?) { _selectedDepartment.value = dept }

    fun insertEmployee(employee: Employee, onResult: (Long) -> Unit = {}) {
        viewModelScope.launch { onResult(repository.insertEmployee(employee)) }
    }

    fun updateEmployee(employee: Employee) {
        viewModelScope.launch { repository.updateEmployee(employee) }
    }

    fun deleteEmployee(employee: Employee) {
        viewModelScope.launch { repository.deleteEmployee(employee) }
    }

    fun getEmployeeById(id: Long): Flow<Employee?> = repository.getEmployeeById(id)

    // ── Task ──────────────────────────────────────────────────
    val allTasks: StateFlow<List<Task>> = repository.getAllTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getTasksByEmployee(employeeId: Long): Flow<List<Task>> =
        repository.getTasksByEmployee(employeeId)

    fun insertTask(task: Task) {
        viewModelScope.launch { repository.insertTask(task) }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repository.updateTask(task) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.deleteTask(task) }
    }

    fun updateTaskStatus(taskId: Long, status: TaskStatus) {
        viewModelScope.launch { repository.updateTaskStatus(taskId, status) }
    }

    // ── Performance ───────────────────────────────────────────
    val topPerformers: StateFlow<List<EmployeeRating>> = repository.getTopPerformers(5)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val lowPerformers: StateFlow<List<EmployeeRating>> = repository.getLowPerformers(3)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val departmentRatings: StateFlow<List<DepartmentRating>> = repository.getDepartmentRatings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allPerformance: StateFlow<List<Performance>> = repository.getAllPerformance()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getPerformanceByEmployee(employeeId: Long): Flow<List<Performance>> =
        repository.getPerformanceByEmployee(employeeId)

    fun getAverageRating(employeeId: Long): Flow<Float?> =
        repository.getAverageRating(employeeId)

    fun insertPerformance(performance: Performance) {
        viewModelScope.launch { repository.insertPerformance(performance) }
    }

    fun deletePerformance(performance: Performance) {
        viewModelScope.launch { repository.deletePerformance(performance) }
    }

    // ── Attendance ────────────────────────────────────────────
    fun getAttendanceByEmployee(employeeId: Long): Flow<List<Attendance>> =
        repository.getAttendanceByEmployee(employeeId)

    fun insertAttendance(attendance: Attendance) {
        viewModelScope.launch { repository.insertAttendance(attendance) }
    }

    fun updateAttendance(attendance: Attendance) {
        viewModelScope.launch { repository.updateAttendance(attendance) }
    }

    fun deleteAttendance(attendance: Attendance) {
        viewModelScope.launch { repository.deleteAttendance(attendance) }
    }

    fun insertAttendanceBatch(records: List<Attendance>) {
        viewModelScope.launch {
            records.forEach { repository.insertAttendance(it) }
        }
    }

    // ── Goals / KPIs ─────────────────────────────────────────
    val allGoals: StateFlow<List<Goal>> = repository.getAllGoals()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getGoalsByEmployee(employeeId: Long): Flow<List<Goal>> =
        repository.getGoalsByEmployee(employeeId)

    fun insertGoal(goal: Goal) {
        viewModelScope.launch { repository.insertGoal(goal) }
    }

    fun updateGoal(goal: Goal) {
        viewModelScope.launch { repository.updateGoal(goal) }
    }

    fun deleteGoal(goal: Goal) {
        viewModelScope.launch { repository.deleteGoal(goal) }
    }

    fun updateGoalProgress(goalId: Long, value: Float) {
        viewModelScope.launch { repository.updateGoalProgress(goalId, value) }
    }

    fun updateGoalStatus(goalId: Long, status: GoalStatus) {
        viewModelScope.launch { repository.updateGoalStatus(goalId, status) }
    }
}
