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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Attendance
import com.sixthsense.ept.data.entity.AttendanceStatus
import com.sixthsense.ept.data.entity.Employee
import com.sixthsense.ept.ui.components.AvatarCircle
import com.sixthsense.ept.ui.components.SectionHeader
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.EPTViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BatchAttendanceScreen(
    navController: NavController,
    vm: EPTViewModel = hiltViewModel()
) {
    val allEmployees by vm.allEmployees.collectAsState()
    var selectedDate by remember { mutableStateOf("2026-03-26") }
    val attendanceMap = remember { mutableStateMapOf<Long, AttendanceStatus>() }
    var saved by remember { mutableStateOf(false) }

    // Initialize all as PRESENT
    LaunchedEffect(allEmployees) {
        allEmployees.forEach { emp ->
            if (!attendanceMap.containsKey(emp.id)) {
                attendanceMap[emp.id] = AttendanceStatus.PRESENT
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Batch Attendance", fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            selectedDate,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                actions = {
                    // Mark all present
                    TextButton(onClick = {
                        allEmployees.forEach { attendanceMap[it.id] = AttendanceStatus.PRESENT }
                    }) {
                        Text("All Present", color = Teal400, fontWeight = FontWeight.SemiBold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepPurple700)
            )
        },
        bottomBar = {
            Surface(shadowElevation = 8.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            val records = attendanceMap.map { (empId, status) ->
                                Attendance(employeeId = empId, date = selectedDate, status = status)
                            }
                            vm.insertAttendanceBatch(records)
                            saved = true
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Teal500),
                        enabled = !saved
                    ) {
                        if (saved) {
                            Icon(Icons.Filled.Check, null)
                            Spacer(Modifier.width(4.dp))
                            Text("Saved!")
                        } else {
                            Icon(Icons.Filled.Save, null)
                            Spacer(Modifier.width(4.dp))
                            Text("Save All")
                        }
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Date input
            item {
                OutlinedTextField(
                    value = selectedDate,
                    onValueChange = { selectedDate = it; saved = false },
                    label = { Text("Date (YYYY-MM-DD)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Filled.CalendarToday, null) },
                    shape = RoundedCornerShape(12.dp)
                )
            }

            item {
                SectionHeader("${allEmployees.size} Employees")
            }

            items(allEmployees) { employee ->
                AttendanceRow(
                    employee = employee,
                    status = attendanceMap[employee.id] ?: AttendanceStatus.PRESENT,
                    onStatusChange = { attendanceMap[employee.id] = it; saved = false }
                )
            }

            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun AttendanceRow(
    employee: Employee,
    status: AttendanceStatus,
    onStatusChange: (AttendanceStatus) -> Unit
) {
    val statusColor = when (status) {
        AttendanceStatus.PRESENT -> Green500
        AttendanceStatus.ABSENT -> Red500
        AttendanceStatus.HALF_DAY -> Amber500
        AttendanceStatus.LEAVE -> ElectricBlue
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = statusColor.copy(alpha = 0.06f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AvatarCircle(name = employee.name, size = 40.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text(employee.name, fontWeight = FontWeight.Medium)
                Text(
                    employee.department,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            // Status chips
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                AttendanceStatus.entries.forEach { s ->
                    FilterChip(
                        selected = status == s,
                        onClick = { onStatusChange(s) },
                        label = {
                            Text(
                                when (s) {
                                    AttendanceStatus.PRESENT -> "P"
                                    AttendanceStatus.ABSENT -> "A"
                                    AttendanceStatus.HALF_DAY -> "H"
                                    AttendanceStatus.LEAVE -> "L"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (status == s) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = when (s) {
                                AttendanceStatus.PRESENT -> Green500
                                AttendanceStatus.ABSENT -> Red500
                                AttendanceStatus.HALF_DAY -> Amber500
                                AttendanceStatus.LEAVE -> ElectricBlue
                            },
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.height(28.dp)
                    )
                }
            }
        }
    }
}
