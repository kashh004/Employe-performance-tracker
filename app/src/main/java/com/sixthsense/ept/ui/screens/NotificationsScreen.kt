package com.sixthsense.ept.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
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
import com.sixthsense.ept.data.entity.Task
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.components.SectionHeader
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.EPTViewModel
import kotlinx.coroutines.delay

data class NotificationItem(
    val title: String,
    val subtitle: String,
    val type: NotificationType,
    val task: Task? = null
)

enum class NotificationType { OVERDUE, UPCOMING, INFO }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    navController: NavController,
    vm: EPTViewModel = hiltViewModel()
) {
    val allTasks by vm.allTasks.collectAsState()
    val allEmployees by vm.allEmployees.collectAsState()
    val allPerformance by vm.allPerformance.collectAsState()

    // Build notifications
    val notifications = remember(allTasks, allEmployees, allPerformance) {
        val items = mutableListOf<NotificationItem>()

        // Overdue tasks
        val overdueTasks = allTasks.filter {
            it.status != TaskStatus.COMPLETED && it.deadline < "2026-03-26"
        }
        overdueTasks.forEach { task ->
            val empName = allEmployees.find { it.id == task.employeeId }?.name ?: "Unknown"
            items.add(
                NotificationItem(
                    title = "⚠️ Overdue: ${task.title}",
                    subtitle = "Assigned to $empName • Due: ${task.deadline}",
                    type = NotificationType.OVERDUE,
                    task = task
                )
            )
        }

        // Upcoming deadlines (within 7 days)
        val upcomingTasks = allTasks.filter {
            it.status != TaskStatus.COMPLETED &&
            it.deadline >= "2026-03-26" && it.deadline <= "2026-04-02"
        }
        upcomingTasks.forEach { task ->
            val empName = allEmployees.find { it.id == task.employeeId }?.name ?: "Unknown"
            items.add(
                NotificationItem(
                    title = "📅 Due Soon: ${task.title}",
                    subtitle = "Assigned to $empName • Due: ${task.deadline}",
                    type = NotificationType.UPCOMING,
                    task = task
                )
            )
        }

        // Employees without recent reviews
        val reviewedEmployeeIds = allPerformance
            .filter { it.date >= "2026-03-01" }
            .map { it.employeeId }
            .toSet()
        val unreviewedEmployees = allEmployees.filter { it.id !in reviewedEmployeeIds }
        unreviewedEmployees.forEach { emp ->
            items.add(
                NotificationItem(
                    title = "📋 Review Pending: ${emp.name}",
                    subtitle = "No performance review this month • ${emp.department}",
                    type = NotificationType.INFO
                )
            )
        }

        items
    }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(100); visible = true }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Notifications", fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            "${notifications.size} items",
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
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepPurple700)
            )
        }
    ) { padding ->
        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.NotificationsOff, null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))
                    Text("All caught up!", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "No pending notifications",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                val overdueItems = notifications.filter { it.type == NotificationType.OVERDUE }
                val upcomingItems = notifications.filter { it.type == NotificationType.UPCOMING }
                val infoItems = notifications.filter { it.type == NotificationType.INFO }

                if (overdueItems.isNotEmpty()) {
                    item { SectionHeader("🔴 Overdue") }
                    items(overdueItems) { NotificationCard(it) }
                }
                if (upcomingItems.isNotEmpty()) {
                    item { SectionHeader("🟡 Upcoming Deadlines") }
                    items(upcomingItems) { NotificationCard(it) }
                }
                if (infoItems.isNotEmpty()) {
                    item { SectionHeader("🔵 Reminders") }
                    items(infoItems) { NotificationCard(it) }
                }
                item { Spacer(Modifier.height(32.dp)) }
            }
        }
    }
}

@Composable
fun NotificationCard(item: NotificationItem) {
    val borderColor = when (item.type) {
        NotificationType.OVERDUE -> Red500
        NotificationType.UPCOMING -> Amber500
        NotificationType.INFO -> ElectricBlue
    }
    val icon = when (item.type) {
        NotificationType.OVERDUE -> Icons.Filled.Error
        NotificationType.UPCOMING -> Icons.Filled.Schedule
        NotificationType.INFO -> Icons.Filled.Info
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = borderColor.copy(alpha = 0.08f)
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(icon, null, tint = borderColor, modifier = Modifier.size(24.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    item.title,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyLarge
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
