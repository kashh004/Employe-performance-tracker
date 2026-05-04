package com.sixthsense.ept.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Task
import com.sixthsense.ept.data.entity.TaskPriority
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.components.EPTTopBar
import com.sixthsense.ept.viewmodel.EPTViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    navController: NavController,
    employeeId: Long,
    vm: EPTViewModel = hiltViewModel()
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var deadline by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(TaskPriority.MEDIUM) }
    var titleError by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { EPTTopBar(title = "Assign Task", onBack = { navController.popBackStack() }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    titleError = title.isBlank()
                    if (!titleError) {
                        vm.insertTask(
                            Task(
                                employeeId = employeeId,
                                title = title.trim(),
                                description = description.trim(),
                                deadline = deadline.ifBlank { "Not set" },
                                priority = priority,
                                assignedDate = LocalDate.now().toString(),
                                status = TaskStatus.PENDING
                            )
                        )
                        navController.popBackStack()
                    }
                },
                icon = { Icon(Icons.Filled.Save, null) },
                text = { Text("Save Task") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(Modifier.height(8.dp))
            Text("Task Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

            OutlinedTextField(
                value = title,
                onValueChange = { title = it; titleError = false },
                label = { Text("Task Title *") },
                isError = titleError,
                supportingText = if (titleError) { { Text("Title is required") } } else null,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5
            )
            OutlinedTextField(
                value = deadline,
                onValueChange = { deadline = it },
                label = { Text("Deadline (e.g. 2024-12-31)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Text("Priority", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Medium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TaskPriority.values().forEach { p ->
                    FilterChip(
                        selected = priority == p,
                        onClick = { priority = p },
                        label = { Text(p.name) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            Spacer(Modifier.height(80.dp))
        }
    }
}
