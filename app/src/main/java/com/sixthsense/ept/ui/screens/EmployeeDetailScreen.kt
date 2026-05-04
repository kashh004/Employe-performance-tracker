package com.sixthsense.ept.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Employee
import com.sixthsense.ept.data.entity.Goal
import com.sixthsense.ept.data.entity.Performance
import com.sixthsense.ept.data.entity.Task
import com.sixthsense.ept.ui.components.*
import com.sixthsense.ept.ui.navigation.Screen
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.EPTViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDetailScreen(
    navController: NavController,
    employeeId: Long,
    vm: EPTViewModel = hiltViewModel()
) {
    val employee by vm.getEmployeeById(employeeId).collectAsState(initial = null)
    val tasks by vm.getTasksByEmployee(employeeId).collectAsState(initial = emptyList())
    val performances by vm.getPerformanceByEmployee(employeeId).collectAsState(initial = emptyList())
    val avgRating by vm.getAverageRating(employeeId).collectAsState(initial = null)
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Profile", "Tasks", "Perf", "Goals")

    Scaffold(
        topBar = {
            EPTTopBar(
                title = employee?.name ?: "Employee",
                onBack = { navController.popBackStack() },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.Goals.createRoute(employeeId, true))
                    }) {
                        Icon(Icons.Filled.FlagCircle, "Goals", tint = Color.White)
                    }
                    IconButton(onClick = {
                        navController.navigate(Screen.Attendance.createRoute(employeeId))
                    }) {
                        Icon(Icons.Filled.EventNote, "Attendance", tint = Color.White)
                    }
                    IconButton(onClick = { navController.navigate(Screen.EditEmployee.createRoute(employeeId)) }) {
                        Icon(Icons.Filled.Edit, "Edit", tint = Color.White)
                    }
                }
            )
        },
        floatingActionButton = {
            when (selectedTab) {
                1 -> FloatingActionButton(
                    onClick = { navController.navigate(Screen.AddTask.createRoute(employeeId)) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.shadow(
                        elevation = 12.dp,
                        shape = CircleShape,
                        ambientColor = ShadowColored,
                        spotColor = ShadowColored
                    )
                ) {
                    Icon(Icons.Filled.Add, null, tint = Color.White)
                }
                2 -> FloatingActionButton(
                    onClick = { navController.navigate(Screen.AddPerformance.createRoute(employeeId)) },
                    containerColor = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.shadow(
                        elevation = 12.dp,
                        shape = CircleShape,
                        ambientColor = ShadowColored,
                        spotColor = ShadowColored
                    )
                ) {
                    Icon(Icons.Filled.Add, null, tint = Color.White)
                }
                else -> {}
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Gradient background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                DeepPurple950,
                                DeepPurple900,
                                DeepPurple800
                            )
                        )
                    )
            )
            
            // Glass overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.02f),
                                Color.Transparent
                            ),
                            radius = 1.5f
                        )
                    )
            )
            
            // Content
            Column(modifier = Modifier.fillMaxSize()) {
                // Header card with enhanced styling
                employee?.let { emp ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = GlassSurface
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            Color.White.copy(alpha = 0.1f),
                                            Color.Transparent,
                                            Color.White.copy(alpha = 0.05f)
                                        )
                                    )
                                )
                                .padding(20.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(20.dp)
                            ) {
                                AvatarCircle(name = emp.name, size = 72.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        emp.name, 
                                        style = MaterialTheme.typography.titleLarge, 
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        emp.role, 
                                        style = MaterialTheme.typography.bodyMedium, 
                                        color = MaterialTheme.colorScheme.onSurface.copy(0.8f)
                                    )
                                    Text(
                                        "${emp.department} • ID: ${emp.employeeId}", 
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface.copy(0.6f)
                                    )
                                }
                                avgRating?.let { rating ->
                                    Card(
                                        shape = RoundedCornerShape(16.dp),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                                        )
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                String.format("%.1f", rating), 
                                                style = MaterialTheme.typography.headlineSmall,
                                                fontWeight = FontWeight.Bold, 
                                                color = MaterialTheme.colorScheme.secondary
                                            )
                                            Text(
                                                "avg", 
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurface.copy(0.7f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Enhanced TabRow with glass effect
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = GlassSurface.copy(alpha = 0.5f)
                    )
                ) {
                    ScrollableTabRow(
                        selectedTabIndex = selectedTab, 
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        indicator = { tabPositions ->
                            TabRowDefaults.Indicator(
                                modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                height = 3.dp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        },
                        divider = { }
                    ) {
                        tabs.forEachIndexed { index, title ->
                            Tab(
                                selected = selectedTab == index, 
                                onClick = { selectedTab = index },
                                selectedContentColor = MaterialTheme.colorScheme.primary,
                                unselectedContentColor = MaterialTheme.colorScheme.onSurface.copy(0.6f),
                                text = { 
                                    Text(
                                        text = title,
                                        maxLines = 1,
                                        fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                                    ) 
                                }
                            )
                        }
                    }
                }

                // Tab content
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {
                    when (selectedTab) {
                        0 -> employee?.let { ProfileTab(emp = it, navController = navController, employeeId = employeeId) }
                        1 -> TasksTab(tasks = tasks, vm = vm, navController = navController, employeeId = employeeId)
                        2 -> PerformanceTab(performances = performances, vm = vm, navController = navController, employeeId = employeeId)
                        3 -> GoalsTab(employeeId = employeeId, vm = vm)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileTab(emp: Employee, navController: NavController, employeeId: Long) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            InfoRow(Icons.Filled.Badge, "Employee ID", emp.employeeId)
            InfoRow(Icons.Filled.Business, "Department", emp.department)
            InfoRow(Icons.Filled.Work, "Role", emp.role)
            InfoRow(Icons.Filled.CalendarToday, "Joining Date", emp.joiningDate)
            InfoRow(Icons.Filled.Email, "Email", emp.email)
            InfoRow(Icons.Filled.Phone, "Contact", emp.contact)
        }
        item {
            Spacer(Modifier.height(8.dp))
            SectionHeader("Attendance")
            OutlinedButton(
                onClick = { navController.navigate(Screen.Attendance.createRoute(employeeId)) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.CalendarViewMonth, null)
                Spacer(Modifier.width(8.dp))
                Text("View & Manage Attendance")
            }
        }
    }
}

@Composable
fun InfoRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String) {
    if (value.isBlank()) return
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, Modifier.size(20.dp), tint = MaterialTheme.colorScheme.primary)
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        }
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
}

@Composable
fun TasksTab(
    tasks: List<Task>,
    vm: EPTViewModel,
    navController: NavController,
    employeeId: Long
) {
    if (tasks.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            EmptyState("No tasks assigned yet", Icons.Filled.TaskAlt)
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(tasks, key = { it.id }) { task ->
                TaskDetailCard(task = task, vm = vm)
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun TaskDetailCard(task: Task, vm: EPTViewModel) {
    var showStatusMenu by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Task") },
            text = { Text("Delete task \"${task.title}\"?") },
            confirmButton = {
                TextButton(onClick = { vm.deleteTask(task); showDeleteDialog = false }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = { TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") } }
        )
    }

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(task.title, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                IconButton(onClick = { showDeleteDialog = true }, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Filled.Delete, null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                }
            }
            if (task.description.isNotBlank()) {
                Text(task.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                TaskStatusChip(task.status)
                PriorityChip(task.priority)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Schedule, null, Modifier.size(14.dp), tint = MaterialTheme.colorScheme.outline)
                    Text("Due: ${task.deadline}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                }
                Box {
                    TextButton(onClick = { showStatusMenu = true }) {
                        Text("Update Status", style = MaterialTheme.typography.labelSmall)
                    }
                    DropdownMenu(expanded = showStatusMenu, onDismissRequest = { showStatusMenu = false }) {
                        com.sixthsense.ept.data.entity.TaskStatus.values().forEach { status ->
                            DropdownMenuItem(
                                text = { Text(status.name.replace("_", " ")) },
                                onClick = { vm.updateTaskStatus(task.id, status); showStatusMenu = false }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PerformanceTab(
    performances: List<Performance>,
    vm: EPTViewModel,
    navController: NavController,
    employeeId: Long
) {
    var showAnalyticsView by remember { mutableStateOf(false) }
    
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            // Performance Summary Card
            PerformanceSummaryCard(performances = performances)
        }
        
        item {
            // Toggle Analytics View
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Performance Analytics",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            if (showAnalyticsView) "Show List View" else "Show Charts & Trends",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { showAnalyticsView = !showAnalyticsView }) {
                        Icon(
                            if (showAnalyticsView) Icons.Filled.List else Icons.Filled.BarChart,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
        
        if (showAnalyticsView) {
            item {
                // Performance Charts
                PerformanceChartsSection(performances = performances)
            }
            
            item {
                // Achievement Badges
                AchievementBadgesSection(performances = performances)
            }
            
            item {
                // Performance Comparison
                PerformanceComparisonSection(performances = performances, employeeId = employeeId, vm = vm)
            }
        } else {
            // List View
            if (performances.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                        EmptyState("No performance evaluations yet", Icons.Filled.Assessment)
                    }
                }
            } else {
                items(performances, key = { it.id }) { perf ->
                    EnhancedPerformanceCard(perf = perf, onDelete = { vm.deletePerformance(perf) }, navController = navController)
                }
            }
        }
        
        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun PerformanceSummaryCard(performances: List<Performance>) {
    val avgRating = if (performances.isNotEmpty()) {
        performances.map { it.overallRating }.average().toFloat()
    } else 0f
    
    val latestPerformance = performances.maxByOrNull { it.date }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Performance Summary",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        String.format("%.1f", avgRating),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        "Average Rating",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                
                VerticalDivider(
                    modifier = Modifier.height(40.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.3f)
                )
                
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "${performances.size}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Total Reviews",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                
                VerticalDivider(
                    modifier = Modifier.height(40.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.3f)
                )
                
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    latestPerformance?.let { latest ->
                        Text(
                            String.format("%.1f", latest.overallRating),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            "Latest Rating",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    } ?: Text(
                        "No Data",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

@Composable
fun PerformanceChartsSection(performances: List<Performance>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Performance Trends",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            if (performances.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No data available",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                // Simple bar chart visualization
                PerformanceBarChart(performances = performances)
            }
        }
    }
}

@Composable
fun PerformanceBarChart(performances: List<Performance>) {
    val sortedPerformances = performances.sortedBy { it.date }.takeLast(6)
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            sortedPerformances.forEach { perf ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier.run {
                            width(20.dp)
                                                .height(
                                                    ((perf.overallRating / 5f) * 100.dp).coerceAtLeast(20.dp)
                                                )
                                                .background(
                                                    color = when {
                                                        perf.overallRating >= 4.5f -> MaterialTheme.colorScheme.primary
                                                        perf.overallRating >= 3.5f -> MaterialTheme.colorScheme.secondary
                                                        else -> MaterialTheme.colorScheme.tertiary
                                                    },
                                                    shape = RoundedCornerShape(4.dp)
                                                )
                        }
                    )
                    Text(
                        perf.date.takeLast(5),
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

@Composable
fun AchievementBadgesSection(performances: List<Performance>) {
    val badges = calculateAchievements(performances)
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Achievements",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 4.dp)
            ) {
                items(badges) { badge ->
                    AchievementBadge(badge = badge)
                }
            }
        }
    }
}

@Composable
fun AchievementBadge(badge: Achievement) {
    Card(
        modifier = Modifier.width(80.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (badge.unlocked) {
                MaterialTheme.colorScheme.primaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = badge.icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = if (badge.unlocked) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                }
            )
            Text(
                text = badge.name,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                color = if (badge.unlocked) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                }
            )
        }
    }
}

@Composable
fun PerformanceComparisonSection(
    performances: List<Performance>,
    employeeId: Long,
    vm: EPTViewModel
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Performance Comparison",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Text(
                "Compare your performance with team averages",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            // Placeholder for comparison data
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        Icons.Filled.Leaderboard,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "Team comparison coming soon",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun EnhancedPerformanceCard(
    perf: Performance,
    onDelete: () -> Unit,
    navController: NavController
) {
    var showDelete by remember { mutableStateOf(false) }
    var showDetails by remember { mutableStateOf(false) }
    
    if (showDelete) {
        AlertDialog(
            onDismissRequest = { showDelete = false },
            title = { Text("Delete Review") },
            text = { Text("Delete performance review from ${perf.date}?") },
            confirmButton = {
                TextButton(onClick = { onDelete(); showDelete = false }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = { TextButton(onClick = { showDelete = false }) { Text("Cancel") } }
        )
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { showDetails = !showDetails },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (showDetails) 4.dp else 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Review – ${perf.date}",
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            String.format("%.1f★", perf.overallRating),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        PerformanceTrendIndicator(perf = perf)
                    }
                }
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { showDetails = !showDetails },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            if (showDetails) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    IconButton(
                        onClick = { showDelete = true },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            Icons.Filled.Delete,
                            null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            
            if (showDetails) {
                HorizontalDivider()
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricRow("Quality", perf.qualityScore)
                    MetricRow("Timeliness", perf.timelinessScore)
                    MetricRow("Attendance", perf.attendanceScore)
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
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = {
                                // Navigate to detailed performance view
                            }
                        ) {
                            Text("View Details", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PerformanceTrendIndicator(perf: Performance) {
    // This would compare with previous performance
    // For now, showing a placeholder
    Box(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(
            "New",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onTertiaryContainer
        )
    }
}

data class Achievement(
    val name: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val unlocked: Boolean,
    val description: String
)

fun calculateAchievements(performances: List<Performance>): List<Achievement> {
    val avgRating = if (performances.isNotEmpty()) {
        performances.map { it.overallRating }.average()
    } else 0.0
    
    return listOf(
        Achievement(
            name = "Star Performer",
            icon = Icons.Filled.Star,
            unlocked = avgRating >= 4.5,
            description = "Maintain 4.5+ average rating"
        ),
        Achievement(
            name = "Consistent",
            icon = Icons.Filled.TrendingUp,
            unlocked = performances.size >= 3,
            description = "Complete 3+ reviews"
        ),
        Achievement(
            name = "Innovator",
            icon = Icons.Filled.Lightbulb,
            unlocked = performances.any { it.innovationScore >= 4 },
            description = "Score 4+ in innovation"
        ),
        Achievement(
            name = "Team Player",
            icon = Icons.Filled.Groups,
            unlocked = performances.any { it.communicationScore >= 4 },
            description = "Score 4+ in communication"
        ),
        Achievement(
            name = "Perfect Attendance",
            icon = Icons.Filled.EventAvailable,
            unlocked = performances.any { it.attendanceScore >= 4.5 },
            description = "Score 4.5+ in attendance"
        ),
        Achievement(
            name = "Quality Master",
            icon = Icons.Filled.Verified,
            unlocked = performances.any { it.qualityScore >= 4.5 },
            description = "Score 4.5+ in quality"
        )
    )
}

@Composable
fun PerformanceCard(perf: Performance, onDelete: () -> Unit) {
    var showDelete by remember { mutableStateOf(false) }
    if (showDelete) {
        AlertDialog(
            onDismissRequest = { showDelete = false },
            title = { Text("Delete Review") },
            text = { Text("Delete performance review from ${perf.date}?") },
            confirmButton = {
                TextButton(onClick = { onDelete(); showDelete = false }) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = { TextButton(onClick = { showDelete = false }) { Text("Cancel") } }
        )
    }
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Review – ${perf.date}", fontWeight = FontWeight.SemiBold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        String.format("%.1f★", perf.overallRating),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    IconButton(onClick = { showDelete = true }, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Filled.Delete, null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                    }
                }
            }
            MetricRow("Quality", perf.qualityScore)
            MetricRow("Timeliness", perf.timelinessScore)
            MetricRow("Attendance", perf.attendanceScore)
            MetricRow("Communication", perf.communicationScore)
            MetricRow("Innovation", perf.innovationScore)
            if (perf.remarks.isNotBlank()) {
                HorizontalDivider()
                Text("💬 ${perf.remarks}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun GoalsTab(employeeId: Long, vm: EPTViewModel) {
    val goals by vm.getGoalsByEmployee(employeeId).collectAsState(initial = emptyList())
    var showAddDialog by remember { mutableStateOf(false) }

    if (showAddDialog) {
        AddGoalDialog(
            employeeId = employeeId,
            onDismiss = { showAddDialog = false },
            onSave = { goal ->
                vm.insertGoal(goal)
                showAddDialog = false
            }
        )
    }

    if (goals.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                EmptyState("No goals set yet", Icons.Filled.FlagCircle)
                Spacer(Modifier.height(8.dp))
                Button(onClick = { showAddDialog = true }) {
                    Icon(Icons.Filled.Add, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Add Goal")
                }
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Button(
                    onClick = { showAddDialog = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Filled.Add, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Add New Goal")
                }
            }
            items(goals) { goal ->
                GoalCard(
                    goal = goal,
                    isAdmin = true,
                    onUpdateProgress = { newVal ->
                        vm.updateGoalProgress(goal.id, newVal)
                        if (newVal >= goal.targetValue) {
                            vm.updateGoalStatus(goal.id, com.sixthsense.ept.data.entity.GoalStatus.COMPLETED)
                        }
                    }
                )
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

