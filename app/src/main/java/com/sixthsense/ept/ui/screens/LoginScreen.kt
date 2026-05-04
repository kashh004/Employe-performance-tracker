package com.sixthsense.ept.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.UserRole
import com.sixthsense.ept.ui.navigation.Screen
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun LoginScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val loginState by authViewModel.loginState.collectAsState()
    val focusManager = LocalFocusManager.current
    val (savedUser, savedPass, savedRemember) = remember { authViewModel.getSavedCredentials() }
    var username       by remember { mutableStateOf(savedUser) }
    var password       by remember { mutableStateOf(savedPass) }
    var pwVisible      by remember { mutableStateOf(false) }
    var isAdminMode    by remember { mutableStateOf(true) }
    var rememberMe     by remember { mutableStateOf(savedRemember) }
    var visible        by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { delay(80); visible = true }

    LaunchedEffect(loginState.isLoggedIn) {
        if (loginState.isLoggedIn) {
            val user = loginState.user!!
            if (user.role == UserRole.ADMIN) {
                navController.navigate(Screen.Dashboard.route) { popUpTo(Screen.Login.route) { inclusive = true } }
            } else {
                navController.navigate(Screen.EmployeeDashboard.createRoute(user.employeeId ?: 0L)) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            }
        }
    }

    val bgBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF060012), DeepPurple900, Color(0xFF0A0520))
    )

    Box(Modifier.fillMaxSize().background(bgBrush)) {
        // Ambient glows
        Box(Modifier.size(350.dp).offset((-100).dp, (-80).dp).blur(120.dp)
            .background(Brush.radialGradient(listOf(DeepPurple600.copy(.5f), Color.Transparent)), CircleShape))
        Box(Modifier.size(280.dp).offset(150.dp, 500.dp).blur(100.dp)
            .background(Brush.radialGradient(listOf(Teal400.copy(.3f), Color.Transparent)), CircleShape))
        Box(Modifier.size(200.dp).offset(250.dp, 150.dp).blur(90.dp)
            .background(Brush.radialGradient(listOf(ElectricBlue.copy(.2f), Color.Transparent)), CircleShape))

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(56.dp))

            // Logo + title
            AnimatedVisibility(visible, enter = fadeIn(tween(600)) + slideInVertically(animationSpec = tween(600)) { -60 }) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Gloss logo
                    Box(
                        Modifier.size(88.dp).clip(CircleShape)
                            .background(Brush.linearGradient(listOf(Teal400, ElectricBlue, DeepPurple500))),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(Modifier.fillMaxSize().background(
                            Brush.verticalGradient(listOf(Color.White.copy(.25f), Color.Transparent))
                        ))
                        Icon(Icons.Filled.Assessment, null, tint = Color.White, modifier = Modifier.size(48.dp))
                    }
                    Text("Welcome Back", style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Black, color = Color.White)
                    Text("Sign in to your workspace",
                        style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(.55f))
                }
            }

            Spacer(Modifier.height(32.dp))

            // Login card
            AnimatedVisibility(visible, enter = fadeIn(tween(600, 200)) + slideInVertically(animationSpec = tween(600, 200)) { 80 }) {
                // Glass card
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(Color.White.copy(.07f))
                        .border(1.dp, Color.White.copy(.12f), RoundedCornerShape(28.dp))
                ) {
                    // Top gloss strip
                    Box(Modifier.fillMaxWidth().height(1.dp).background(
                        Brush.horizontalGradient(listOf(Color.Transparent, Color.White.copy(.2f), Color.Transparent))
                    ))
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {

                        // Role toggle
                        Box(
                            modifier = Modifier.fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White.copy(.06f))
                                .border(1.dp, Color.White.copy(.1f), RoundedCornerShape(14.dp))
                                .padding(4.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                RoleToggleButton("Admin", Icons.Filled.AdminPanelSettings, isAdminMode, { isAdminMode = true }, Modifier.weight(1f))
                                RoleToggleButton("Employee", Icons.Filled.Person, !isAdminMode, { isAdminMode = false }, Modifier.weight(1f))
                            }
                        }

                        // Username
                        GlassTextField(
                            value = username,
                            onValueChange = { username = it; authViewModel.clearError() },
                            label = "Username",
                            leadingIcon = Icons.Filled.Person,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
                        )

                        // Password
                        GlassTextField(
                            value = password,
                            onValueChange = { password = it; authViewModel.clearError() },
                            label = "Password",
                            leadingIcon = Icons.Filled.Lock,
                            visualTransformation = if (pwVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(onDone = {
                                focusManager.clearFocus()
                                authViewModel.login(username, password, rememberMe)
                            }),
                            trailingIcon = {
                                IconButton(onClick = { pwVisible = !pwVisible }) {
                                    Icon(if (pwVisible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                        null, tint = Color.White.copy(.5f))
                                }
                            }
                        )

                        // Remember Me
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it },
                                    colors = CheckboxDefaults.colors(checkedColor = Teal500,
                                        uncheckedColor = Color.White.copy(.4f), checkmarkColor = Color.White))
                                Text("Remember me", style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(.7f))
                            }
                            Icon(Icons.Filled.Security, null, tint = Color.White.copy(.25f), modifier = Modifier.size(18.dp))
                        }

                        // Error banner
                        AnimatedVisibility(loginState.error != null) {
                            Box(
                                Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                                    .background(Red500.copy(.15f)).border(1.dp, Red500.copy(.3f), RoundedCornerShape(12.dp))
                            ) {
                                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Filled.ErrorOutline, null, tint = Red500, modifier = Modifier.size(18.dp))
                                    Text(loginState.error ?: "", color = Red500, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

                        // Sign in button
                        Button(
                            onClick = { authViewModel.login(username, password, rememberMe) },
                            modifier = Modifier.fillMaxWidth().height(54.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            contentPadding = PaddingValues(0.dp),
                            enabled = !loginState.isLoading
                        ) {
                            Box(
                                Modifier.fillMaxSize()
                                    .background(
                                        if (!loginState.isLoading)
                                            Brush.horizontalGradient(listOf(Teal500, ElectricBlue))
                                        else Brush.horizontalGradient(listOf(Gray600, Gray700))
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (loginState.isLoading) {
                                    CircularProgressIndicator(Modifier.size(22.dp), Color.White, 2.dp)
                                } else {
                                    Row(verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.AutoMirrored.Filled.Login, null, tint = Color.White)
                                        Text("Sign In", style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Credentials hint card
            AnimatedVisibility(visible, enter = fadeIn(tween(600, 450))) {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color.White.copy(.05f))
                        .border(1.dp, Color.White.copy(.08f), RoundedCornerShape(18.dp))
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("💡 Demo Credentials", style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold, color = Teal300)
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                Text("Admin: admin / admin123", style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(.7f))
                                HorizontalDivider(color = Color.White.copy(.08f))
                                Text("Employees use: pass123", style = MaterialTheme.typography.bodySmall,
                                    color = Teal300.copy(.8f))
                                Text("Username = firstname.lastname", style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(.4f))
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun GlassTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    trailingIcon: (@Composable () -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = Color.White.copy(.6f)) },
        leadingIcon = { Icon(leadingIcon, null, tint = Teal400) },
        trailingIcon = trailingIcon,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Teal400,
            unfocusedBorderColor = Color.White.copy(.2f),
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = Teal400,
            focusedLabelColor = Teal400,
            unfocusedLabelColor = Color.White.copy(.4f),
            focusedContainerColor = Color.White.copy(.05f),
            unfocusedContainerColor = Color.White.copy(.03f)
        )
    )
}

@Composable
fun RoleToggleButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg    = if (selected) Brush.horizontalGradient(listOf(Teal500, ElectricBlue)) else Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))
    val color = if (selected) Color.White else Color.White.copy(.5f)
    
    // Wrap in Surface for clickability
    Surface(onClick = onClick, modifier = modifier, color = Color.Transparent, shape = RoundedCornerShape(10.dp)) {
        Box(
            Modifier.clip(RoundedCornerShape(10.dp)).background(bg).padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(icon, null, tint = color, modifier = Modifier.size(18.dp))
                Text(text, color = color, style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium)
            }
        }
    }
}
