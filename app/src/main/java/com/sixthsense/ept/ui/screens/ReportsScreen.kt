package com.sixthsense.ept.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import java.time.LocalDate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Employee
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.components.*
import com.sixthsense.ept.viewmodel.EPTViewModel

@Composable
fun ReportsScreen(navController: NavController, vm: EPTViewModel = hiltViewModel()) {
    val allEmployees by vm.allEmployees.collectAsState()
    val allTasks by vm.allTasks.collectAsState()
    val allPerformance by vm.allPerformance.collectAsState()
    val departments by vm.departments.collectAsState()
    val context = LocalContext.current

    var selectedDept by remember { mutableStateOf<String?>(null) }
    var exportMessage by remember { mutableStateOf<String?>(null) }

    val filteredEmployees = if (selectedDept != null)
        allEmployees.filter { it.department == selectedDept }
    else allEmployees

    // Generate CSV-like text report
    fun generateReport(): String {
        val sb = StringBuilder()
        sb.appendLine("=== EMPLOYEE PERFORMANCE REPORT ===")
        sb.appendLine("Department: ${selectedDept ?: "All"}")
        sb.appendLine("Generated: ${java.time.LocalDate.now()}")
        sb.appendLine()
        filteredEmployees.forEach { emp ->
            val empTasks = allTasks.filter { it.employeeId == emp.id }
            val empPerf = allPerformance.filter { it.employeeId == emp.id }
            val avg = if (empPerf.isNotEmpty()) empPerf.map { it.overallRating }.average() else 0.0
            sb.appendLine("Employee: ${emp.name} (${emp.employeeId})")
            sb.appendLine("  Department: ${emp.department} | Role: ${emp.role}")
            sb.appendLine("  Tasks Total: ${empTasks.size} | Completed: ${empTasks.count { it.status == TaskStatus.COMPLETED }}")
            sb.appendLine("  Performance Reviews: ${empPerf.size} | Avg Rating: ${"%.2f".format(avg)}/5.0")
            sb.appendLine("---")
        }
        sb.appendLine()
        sb.appendLine("SUMMARY")
        sb.appendLine("Total Employees: ${filteredEmployees.size}")
        sb.appendLine("Total Tasks: ${allTasks.filter { t -> filteredEmployees.any { it.id == t.employeeId } }.size}")
        return sb.toString()
    }

    if (exportMessage != null) {
        Snackbar(
            modifier = Modifier.padding(16.dp),
            action = { TextButton(onClick = { exportMessage = null }) { Text("OK") } }
        ) { Text(exportMessage!!) }
    }

    Scaffold(
        topBar = { EPTTopBar(title = "Reports", onBack = { navController.popBackStack() }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Filters
            item {
                SectionHeader("Filter by Department")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedDept == null,
                        onClick = { selectedDept = null },
                        label = { Text("All") }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    departments.forEach { dept ->
                        FilterChip(
                            selected = selectedDept == dept,
                            onClick = { selectedDept = if (selectedDept == dept) null else dept },
                            label = { Text(dept) }
                        )
                    }
                }
            }

            // Export button
            item {
                Button(
                    onClick = {
                        val report = generateReport()
                        // Save to external files dir
                        try {
                            val file = java.io.File(context.getExternalFilesDir(null), "ept_report_${System.currentTimeMillis()}.txt")
                            file.writeText(report)
                            exportMessage = "Report saved to: ${file.absolutePath}"
                        } catch (e: Exception) {
                            exportMessage = "Export failed: ${e.message}"
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Icon(Icons.Filled.Download, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Export Report as TXT")
                }
            }

            // Employee summary table
            item { SectionHeader("Employee Summary (${filteredEmployees.size})") }

            items(filteredEmployees) { emp ->
                ReportEmployeeCard(
                    employee = emp,
                    taskCount = allTasks.count { it.employeeId == emp.id },
                    completedCount = allTasks.count { it.employeeId == emp.id && it.status == TaskStatus.COMPLETED },
                    reviewCount = allPerformance.count { it.employeeId == emp.id },
                    avgRating = allPerformance.filter { it.employeeId == emp.id }.let { perfs ->
                        if (perfs.isNotEmpty()) perfs.map { it.overallRating }.average().toFloat() else null
                    }
                )
            }

            if (filteredEmployees.isEmpty()) {
                item { EmptyState("No employees found.", Icons.Filled.Description) }
            }

            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun ReportEmployeeCard(
    employee: Employee,
    taskCount: Int,
    completedCount: Int,
    reviewCount: Int,
    avgRating: Float?
) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                AvatarCircle(name = employee.name, size = 40.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(employee.name, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyLarge)
                    Text("${employee.department} • ${employee.role}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                avgRating?.let {
                    Text(
                        String.format("%.1f★", it),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            HorizontalDivider()
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                ReportStat("Tasks", "$completedCount/$taskCount")
                ReportStat("Reviews", reviewCount.toString())
                ReportStat("Rating", if (avgRating != null) String.format("%.1f/5", avgRating) else "N/A")
            }
        }
    }
}

@Composable
fun ReportStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
