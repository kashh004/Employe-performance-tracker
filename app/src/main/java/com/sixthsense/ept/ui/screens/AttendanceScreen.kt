package com.sixthsense.ept.ui.screens

import androidx.compose.foundation.background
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
import com.sixthsense.ept.ui.components.EPTTopBar
import com.sixthsense.ept.ui.components.SectionHeader
import com.sixthsense.ept.viewmodel.EPTViewModel
import java.time.LocalDate

@Composable
fun AttendanceScreen(
    navController: NavController,
    employeeId: Long,
    vm: EPTViewModel = hiltViewModel()
) {
    val attendanceList by vm.getAttendanceByEmployee(employeeId).collectAsState(initial = emptyList())
    var showAddDialog by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf(LocalDate.now().toString()) }
    var selectedStatus by remember { mutableStateOf(AttendanceStatus.PRESENT) }

    val presentCount = attendanceList.count { it.status == AttendanceStatus.PRESENT }
    val absentCount = attendanceList.count { it.status == AttendanceStatus.ABSENT }
    val halfDayCount = attendanceList.count { it.status == AttendanceStatus.HALF_DAY }
    val leaveCount = attendanceList.count { it.status == AttendanceStatus.LEAVE }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Mark Attendance") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = selectedDate,
                        onValueChange = { selectedDate = it },
                        label = { Text("Date (YYYY-MM-DD)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Text("Status:", style = MaterialTheme.typography.labelMedium)
                    Column {
                        AttendanceStatus.values().forEach { status ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                RadioButton(
                                    selected = selectedStatus == status,
                                    onClick = { selectedStatus = status }
                                )
                                Text(status.name.replace("_", " "))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    vm.insertAttendance(Attendance(
                        employeeId = employeeId,
                        date = selectedDate,
                        status = selectedStatus
                    ))
                    showAddDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
            }
        )
    }

    Scaffold(
        topBar = { EPTTopBar(title = "Attendance", onBack = { navController.popBackStack() }) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Filled.Add, null, tint = Color.White)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Stats
            item {
                SectionHeader("Attendance Summary")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AttendanceStat("Present", presentCount, Color(0xFF43A047), Modifier.weight(1f))
                    AttendanceStat("Absent", absentCount, Color(0xFFF44336), Modifier.weight(1f))
                    AttendanceStat("Half Day", halfDayCount, Color(0xFFFFA000), Modifier.weight(1f))
                    AttendanceStat("Leave", leaveCount, Color(0xFF7B1FA2), Modifier.weight(1f))
                }
            }

            item { SectionHeader("Attendance Log") }

            if (attendanceList.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("No attendance records yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            } else {
                items(attendanceList.sortedByDescending { it.date }, key = { it.id }) { record ->
                    AttendanceRecordCard(
                        attendance = record,
                        onDelete = { vm.deleteAttendance(record) }
                    )
                }
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun AttendanceStat(label: String, count: Int, color: Color, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(10.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.12f))) {
        Column(Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(count.toString(), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, color = color)
        }
    }
}

@Composable
fun AttendanceRecordCard(attendance: Attendance, onDelete: () -> Unit) {
    val (color, icon) = when (attendance.status) {
        AttendanceStatus.PRESENT -> Color(0xFF43A047) to Icons.Filled.CheckCircle
        AttendanceStatus.ABSENT -> Color(0xFFF44336) to Icons.Filled.Cancel
        AttendanceStatus.HALF_DAY -> Color(0xFFFFA000) to Icons.Filled.WatchLater
        AttendanceStatus.LEAVE -> Color(0xFF7B1FA2) to Icons.Filled.EventBusy
    }
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp)) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(attendance.date, fontWeight = FontWeight.Medium)
                Text(attendance.status.name.replace("_", " "), style = MaterialTheme.typography.bodySmall, color = color)
            }
            IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Filled.Delete, null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
            }
        }
    }
}
