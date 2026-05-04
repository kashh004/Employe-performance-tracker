package com.sixthsense.ept.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.AttendanceStatus
import com.sixthsense.ept.data.entity.GoalStatus
import com.sixthsense.ept.data.entity.Task
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.components.*
import com.sixthsense.ept.ui.navigation.Screen
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.AuthViewModel
import com.sixthsense.ept.viewmodel.EPTViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDashboardScreen(
    navController: NavController,
    employeeId: Long,
    vm: EPTViewModel = hiltViewModel(),
    authVm: AuthViewModel = hiltViewModel()
) {
    val employee by vm.getEmployeeById(employeeId).collectAsState(initial = null)
    val tasks by vm.getTasksByEmployee(employeeId).collectAsState(initial = emptyList())
    val performances by vm.getPerformanceByEmployee(employeeId).collectAsState(initial = emptyList())
    val avgRating by vm.getAverageRating(employeeId).collectAsState(initial = null)
    val attendance by vm.getAttendanceByEmployee(employeeId).collectAsState(initial = emptyList())
    val goals by vm.getGoalsByEmployee(employeeId).collectAsState(initial = emptyList())

    val completedTasks = tasks.count { it.status == TaskStatus.COMPLETED }
    val pendingTasks = tasks.count { it.status == TaskStatus.PENDING }
    val inProgressTasks = tasks.count { it.status == TaskStatus.IN_PROGRESS }
    val presentDays = attendance.count { it.status == AttendanceStatus.PRESENT }
    val totalDays = attendance.size
    val activeGoals = goals.count { it.status == GoalStatus.ACTIVE }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "My Dashboard",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        employee?.let {
                            Text(
                                "${it.role} • ${it.department}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.Goals.createRoute(employeeId, false))
                    }) {
                        Icon(Icons.Filled.FlagCircle, "Goals", tint = Teal400)
                    }
                    IconButton(onClick = {
                        navController.navigate(Screen.Settings.route)
                    }) {
                        Icon(Icons.Filled.Settings, "Settings", tint = Color.White)
                    }
                    IconButton(onClick = {
                        authVm.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Filled.Logout, "Logout", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DeepPurple700
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Welcome card with gradient
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(500)) + slideInVertically(
                        initialOffsetY = { -30 },
                        animationSpec = tween(500)
                    )
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(GradientCardStart, GradientCardEnd),
                                        start = Offset.Zero,
                                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                                    )
                                )
                                .padding(20.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = (employee?.name ?: "?").take(2).uppercase(),
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        "Hello, ${employee?.name?.split(" ")?.firstOrNull() ?: ""}! 👋",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        "Here's your performance overview",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                }
                                avgRating?.let { r ->
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            String.format("%.1f", r),
                                            style = MaterialTheme.typography.headlineMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Teal400
                                        )
                                        Text(
                                            "Rating",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color.White.copy(alpha = 0.7f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Quick stats
            item {
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(500, 200)) + slideInVertically(
                        initialOffsetY = { 30 },
                        animationSpec = tween(500, 200)
                    )
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionHeader("📊 Quick Stats")
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            EmpStatCard(
                                title = "Tasks Done",
                                value = "$completedTasks/${tasks.size}",
                                icon = Icons.Filled.CheckCircle,
                                color = Green500,
                                modifier = Modifier.weight(1f)
                            )
                            EmpStatCard(
                                title = "In Progress",
                                value = inProgressTasks.toString(),
                                icon = Icons.Filled.PlayCircle,
                                color = ElectricBlue,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            EmpStatCard(
                                title = "Attendance",
                                value = "$presentDays/$totalDays",
                                icon = Icons.Filled.EventAvailable,
                                color = Teal500,
                                modifier = Modifier.weight(1f)
                            )
                            EmpStatCard(
                                title = "Active Goals",
                                value = activeGoals.toString(),
                                icon = Icons.Filled.FlagCircle,
                                color = Amber500,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // My Tasks with status update
            item { SectionHeader("📋 My Tasks") }
            if (tasks.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "No tasks assigned yet.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(tasks) { task ->
                    EmployeeTaskCard(
                        task = task,
                        onStatusChange = { newStatus ->
                            vm.updateTaskStatus(task.id, newStatus)
                        }
                    )
                }
            }

            // Goals Summary
            if (goals.isNotEmpty()) {
                item { SectionHeader("🎯 My Goals") }
                items(goals.filter { it.status == GoalStatus.ACTIVE }.take(3)) { goal ->
                    GoalCard(goal = goal, isAdmin = false)
                }
                if (goals.size > 3) {
                    item {
                        TextButton(
                            onClick = {
                                navController.navigate(Screen.Goals.createRoute(employeeId, false))
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("View All Goals →")
                        }
                    }
                }
            }

            // Performance History
            if (performances.isNotEmpty()) {
                item { SectionHeader("⭐ Performance History") }
                items(performances) { perf ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Review – ${perf.date}",
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    String.format("%.1f★", perf.overallRating),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            MetricRow("Quality", perf.qualityScore)
                            MetricRow("Timeliness", perf.timelinessScore)
                            MetricRow("Communication", perf.communicationScore)
                            MetricRow("Innovation", perf.innovationScore)
                            if (perf.remarks.isNotBlank()) {
                                HorizontalDivider()
                                Text(
                                    "💬 ${perf.remarks}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Profile info
            item {
                employee?.let { emp ->
                    SectionHeader("👤 My Profile")
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ProfileInfoRow(Icons.Filled.Badge, "Employee ID", emp.employeeId)
                            ProfileInfoRow(Icons.Filled.Business, "Department", emp.department)
                            ProfileInfoRow(Icons.Filled.Work, "Role", emp.role)
                            ProfileInfoRow(Icons.Filled.CalendarToday, "Joining Date", emp.joiningDate)
                            ProfileInfoRow(Icons.Filled.Email, "Email", emp.email)
                            ProfileInfoRow(Icons.Filled.Phone, "Contact", emp.contact)
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}

// ── Task card with status update dropdown ─────────────────────
@Composable
fun EmployeeTaskCard(
    task: Task,
    onStatusChange: (TaskStatus) -> Unit
) {
    var showStatusMenu by remember { mutableStateOf(false) }

    val cardBorderColor = when (task.status) {
        TaskStatus.COMPLETED -> Green500
        TaskStatus.IN_PROGRESS -> ElectricBlue
        TaskStatus.PENDING -> Amber500
        TaskStatus.REVIEWED -> DeepPurple500
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardBorderColor.copy(alpha = 0.06f)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        task.title,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    if (task.description.isNotBlank()) {
                        Text(
                            task.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                    }
                }
                PriorityChip(task.priority)
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Due: ${task.deadline}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )
                Spacer(Modifier.weight(1f))

                // Status update button
                Box {
                    AssistChip(
                        onClick = { showStatusMenu = true },
                        label = {
                            Text(
                                when (task.status) {
                                    TaskStatus.PENDING -> "Pending"
                                    TaskStatus.IN_PROGRESS -> "In Progress"
                                    TaskStatus.COMPLETED -> "Completed"
                                    TaskStatus.REVIEWED -> "Reviewed"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        },
                        leadingIcon = {
                            Icon(
                                when (task.status) {
                                    TaskStatus.PENDING -> Icons.Filled.Schedule
                                    TaskStatus.IN_PROGRESS -> Icons.Filled.PlayCircle
                                    TaskStatus.COMPLETED -> Icons.Filled.CheckCircle
                                    TaskStatus.REVIEWED -> Icons.Filled.Verified
                                },
                                null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        trailingIcon = {
                            Icon(
                                Icons.Filled.ArrowDropDown,
                                null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = cardBorderColor.copy(alpha = 0.15f),
                            labelColor = cardBorderColor,
                            leadingIconContentColor = cardBorderColor
                        ),
                        border = AssistChipDefaults.assistChipBorder(
                            borderColor = cardBorderColor.copy(alpha = 0.4f),
                            enabled = true
                        )
                    )

                    DropdownMenu(
                        expanded = showStatusMenu,
                        onDismissRequest = { showStatusMenu = false }
                    ) {
                        TaskStatus.entries.filter { it != TaskStatus.REVIEWED }.forEach { status ->
                            DropdownMenuItem(
                                text = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            when (status) {
                                                TaskStatus.PENDING -> Icons.Filled.Schedule
                                                TaskStatus.IN_PROGRESS -> Icons.Filled.PlayCircle
                                                TaskStatus.COMPLETED -> Icons.Filled.CheckCircle
                                                TaskStatus.REVIEWED -> Icons.Filled.Verified
                                            },
                                            null,
                                            modifier = Modifier.size(18.dp),
                                            tint = when (status) {
                                                TaskStatus.PENDING -> Amber500
                                                TaskStatus.IN_PROGRESS -> ElectricBlue
                                                TaskStatus.COMPLETED -> Green500
                                                TaskStatus.REVIEWED -> DeepPurple500
                                            }
                                        )
                                        Text(
                                            when (status) {
                                                TaskStatus.PENDING -> "Mark as Pending"
                                                TaskStatus.IN_PROGRESS -> "Start Working"
                                                TaskStatus.COMPLETED -> "Mark Complete"
                                                TaskStatus.REVIEWED -> "Reviewed"
                                            },
                                            fontWeight = if (task.status == status) FontWeight.Bold else FontWeight.Normal
                                        )
                                        if (task.status == status) {
                                            Spacer(Modifier.weight(1f))
                                            Icon(
                                                Icons.Filled.Check, null,
                                                modifier = Modifier.size(16.dp),
                                                tint = Green500
                                            )
                                        }
                                    }
                                },
                                onClick = {
                                    onStatusChange(status)
                                    showStatusMenu = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

// ── Supporting composables ────────────────────────────────────
@Composable
fun EmpStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(28.dp))
            Text(
                value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                title,
                style = MaterialTheme.typography.bodySmall,
                color = color.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun ProfileInfoRow(icon: ImageVector, label: String, value: String) {
    if (value.isBlank()) return
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, Modifier.size(20.dp), tint = MaterialTheme.colorScheme.primary)
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        }
    }
}
