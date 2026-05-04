package com.sixthsense.ept.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Employee
import com.sixthsense.ept.ui.components.EPTTopBar
import com.sixthsense.ept.viewmodel.EPTViewModel

@Composable
fun AddEditEmployeeScreen(
    navController: NavController,
    employeeId: Long?,
    vm: EPTViewModel = hiltViewModel()
) {
    val isEdit = employeeId != null

    var name by remember { mutableStateOf("") }
    var empId by remember { mutableStateOf("") }
    var department by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("") }
    var joiningDate by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var contact by remember { mutableStateOf("") }
    var existingEmployee by remember { mutableStateOf<Employee?>(null) }

    // Load employee data if editing
    if (isEdit) {
        LaunchedEffect(employeeId) {
            vm.getEmployeeById(employeeId!!).collect { emp ->
                emp?.let {
                    existingEmployee = it
                    name = it.name
                    empId = it.employeeId
                    department = it.department
                    role = it.role
                    joiningDate = it.joiningDate
                    email = it.email
                    contact = it.contact
                }
            }
        }
    }

    var nameError by remember { mutableStateOf(false) }
    var empIdError by remember { mutableStateOf(false) }

    fun validate(): Boolean {
        nameError = name.isBlank()
        empIdError = empId.isBlank()
        return !nameError && !empIdError
    }

    Scaffold(
        topBar = {
            EPTTopBar(
                title = if (isEdit) "Edit Employee" else "Add Employee",
                onBack = { navController.popBackStack() }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    if (validate()) {
                        val employee = Employee(
                            id = existingEmployee?.id ?: 0L,
                            name = name.trim(),
                            employeeId = empId.trim(),
                            department = department.trim(),
                            role = role.trim(),
                            joiningDate = joiningDate.trim(),
                            email = email.trim(),
                            contact = contact.trim()
                        )
                        if (isEdit) vm.updateEmployee(employee)
                        else vm.insertEmployee(employee)
                        navController.popBackStack()
                    }
                },
                icon = { Icon(Icons.Filled.Save, null) },
                text = { Text(if (isEdit) "Update" else "Save") },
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
            Text("Employee Information", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)

            FormField(
                value = name,
                onValueChange = { name = it; nameError = false },
                label = "Full Name *",
                isError = nameError,
                errorText = "Name is required"
            )
            FormField(
                value = empId,
                onValueChange = { empId = it; empIdError = false },
                label = "Employee ID *",
                isError = empIdError,
                errorText = "Employee ID is required"
            )
            FormField(value = department, onValueChange = { department = it }, label = "Department")
            FormField(value = role, onValueChange = { role = it }, label = "Role / Designation")
            FormField(value = joiningDate, onValueChange = { joiningDate = it }, label = "Joining Date (e.g. 2024-01-15)")
            FormField(value = email, onValueChange = { email = it }, label = "Email Address",
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Email)
            FormField(value = contact, onValueChange = { contact = it }, label = "Contact Number",
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone)

            Spacer(Modifier.height(80.dp))
        }
    }
}

@Composable
fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isError: Boolean = false,
    errorText: String = "",
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = isError,
        supportingText = if (isError) { { Text(errorText, color = MaterialTheme.colorScheme.error) } } else null,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}
