package com.sixthsense.ept.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Goal
import com.sixthsense.ept.data.entity.GoalStatus
import com.sixthsense.ept.ui.components.SectionHeader
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.EPTViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoalScreen(
    navController: NavController,
    employeeId: Long,
    isAdmin: Boolean = false,
    vm: EPTViewModel = hiltViewModel()
) {
    val goals by vm.getGoalsByEmployee(employeeId).collectAsState(initial = emptyList())
    val employee by vm.getEmployeeById(employeeId).collectAsState(initial = null)

    val activeGoals = goals.filter { it.status == GoalStatus.ACTIVE }
    val completedGoals = goals.filter { it.status == GoalStatus.COMPLETED }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Goals & KPIs", fontWeight = FontWeight.Bold, color = Color.White)
                        employee?.let {
                            Text(
                                it.name,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepPurple700)
            )
        },
        floatingActionButton = {
            if (isAdmin) {
                var showDialog by remember { mutableStateOf(false) }
                FloatingActionButton(
                    onClick = { showDialog = true },
                    containerColor = Teal500,
                    contentColor = Color.White
                ) {
                    Icon(Icons.Filled.Add, "Add Goal")
                }
                if (showDialog) {
                    AddGoalDialog(
                        employeeId = employeeId,
                        onDismiss = { showDialog = false },
                        onSave = { goal ->
                            vm.insertGoal(goal)
                            showDialog = false
                        }
                    )
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Overall progress summary
            item {
                val totalProgress = if (goals.isNotEmpty())
                    goals.sumOf { it.progressPercent.toDouble() }.toFloat() / goals.size else 0f

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = DeepPurple50)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ProgressRing(
                            progress = totalProgress / 100f,
                            label = "Overall",
                            value = "${totalProgress.toInt()}%",
                            color = Teal500,
                            size = 80.dp
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                activeGoals.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = ElectricBlue
                            )
                            Text("Active", style = MaterialTheme.typography.labelSmall)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                completedGoals.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Green500
                            )
                            Text("Done", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            // Active goals
            if (activeGoals.isNotEmpty()) {
                item { SectionHeader("🎯 Active Goals") }
                items(activeGoals) { goal ->
                    GoalCard(
                        goal = goal,
                        isAdmin = isAdmin,
                        onUpdateProgress = { newVal ->
                            vm.updateGoalProgress(goal.id, newVal)
                            if (newVal >= goal.targetValue) {
                                vm.updateGoalStatus(goal.id, GoalStatus.COMPLETED)
                            }
                        }
                    )
                }
            }

            // Completed goals
            if (completedGoals.isNotEmpty()) {
                item { SectionHeader("✅ Completed") }
                items(completedGoals) { goal ->
                    GoalCard(goal = goal, isAdmin = isAdmin)
                }
            }

            if (goals.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Filled.FlagCircle, null,
                                modifier = Modifier.size(64.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(16.dp))
                            Text("No goals set yet", style = MaterialTheme.typography.titleMedium)
                            if (isAdmin) {
                                Text(
                                    "Tap + to create a KPI target",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun ProgressRing(
    progress: Float,
    label: String,
    value: String,
    color: Color,
    size: androidx.compose.ui.unit.Dp
) {
    val animatedProgress = remember { Animatable(0f) }
    LaunchedEffect(progress) {
        animatedProgress.animateTo(progress, tween(1000, easing = FastOutSlowInEasing))
    }

    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(size)) {
        Canvas(modifier = Modifier.size(size)) {
            val stroke = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
            val arcSize = Size(this.size.width, this.size.height)
            drawArc(
                color = color.copy(alpha = 0.15f),
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke,
                size = arcSize
            )
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * animatedProgress.value,
                useCenter = false,
                style = stroke,
                size = arcSize
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun GoalCard(
    goal: Goal,
    isAdmin: Boolean = false,
    onUpdateProgress: ((Float) -> Unit)? = null
) {
    val progressColor = when {
        goal.progressPercent >= 100f -> Green500
        goal.progressPercent >= 60f -> Teal500
        goal.progressPercent >= 30f -> Amber500
        else -> Red500
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        goal.title,
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    if (goal.description.isNotBlank()) {
                        Text(
                            goal.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                    }
                }
                ProgressRing(
                    progress = goal.progressPercent / 100f,
                    label = goal.unit,
                    value = "${goal.progressPercent.toInt()}%",
                    color = progressColor,
                    size = 56.dp
                )
            }

            // Progress bar
            LinearProgressIndicator(
                progress = { goal.progressPercent / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = progressColor,
                trackColor = progressColor.copy(alpha = 0.15f),
                strokeCap = StrokeCap.Round
            )

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "${goal.currentValue.toInt()} / ${goal.targetValue.toInt()} ${goal.unit}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "Due: ${goal.deadline}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }

            // Admin can update progress
            if (isAdmin && goal.status == GoalStatus.ACTIVE && onUpdateProgress != null) {
                OutlinedButton(
                    onClick = { onUpdateProgress(goal.currentValue + 1f) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Filled.Add, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Update Progress", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
fun AddGoalDialog(
    employeeId: Long,
    onDismiss: () -> Unit,
    onSave: (Goal) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var targetValue by remember { mutableStateOf("") }
    var unit by remember { mutableStateOf("") }
    var deadline by remember { mutableStateOf("2026-06-30") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Goal", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title, onValueChange = { title = it },
                    label = { Text("Goal Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = description, onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = targetValue, onValueChange = { targetValue = it },
                        label = { Text("Target") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = unit, onValueChange = { unit = it },
                        label = { Text("Unit") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                OutlinedTextField(
                    value = deadline, onValueChange = { deadline = it },
                    label = { Text("Deadline (YYYY-MM-DD)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val target = targetValue.toFloatOrNull() ?: 0f
                    if (title.isNotBlank() && target > 0f) {
                        onSave(
                            Goal(
                                employeeId = employeeId,
                                title = title,
                                description = description,
                                targetValue = target,
                                unit = unit,
                                deadline = deadline
                            )
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Teal500)
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
