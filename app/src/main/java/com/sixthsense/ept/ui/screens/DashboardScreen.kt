package com.sixthsense.ept.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.dao.EmployeeRating
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.components.*
import com.sixthsense.ept.ui.navigation.Screen
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.AuthViewModel
import com.sixthsense.ept.viewmodel.EPTViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    vm: EPTViewModel = hiltViewModel(),
    authVm: AuthViewModel = hiltViewModel()
) {
    val employeeCount  by vm.employeeCount.collectAsState()
    val allTasks       by vm.allTasks.collectAsState()
    val topPerformers  by vm.topPerformers.collectAsState()
    val allPerformance by vm.allPerformance.collectAsState()

    val completedTasks = allTasks.count { it.status == TaskStatus.COMPLETED }
    val pendingTasks   = allTasks.count { it.status == TaskStatus.PENDING }
    val inProgressTasks= allTasks.count { it.status == TaskStatus.IN_PROGRESS }
    val avgRating      = if (allPerformance.isNotEmpty())
        allPerformance.map { it.overallRating }.average().toFloat() else 0f

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(80); visible = true }

    val bg = Brush.verticalGradient(
        colors = listOf(DeepPurple900, Color(0xFF0F0820), Color(0xFF080415))
    )

    Box(Modifier.fillMaxSize().background(bg)) {
        // Ambient glow blobs
        Box(Modifier.size(300.dp).offset((-60).dp, (-60).dp).blur(100.dp)
            .background(Brush.radialGradient(listOf(DeepPurple600.copy(.4f), Color.Transparent)), CircleShape))
        Box(Modifier.size(200.dp).offset(200.dp, 300.dp).blur(80.dp)
            .background(Brush.radialGradient(listOf(Teal400.copy(.2f), Color.Transparent)), CircleShape))

        Scaffold(containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("PulseBoard", fontWeight = FontWeight.Black, color = Color.White,
                                style = MaterialTheme.typography.titleLarge)
                            Text("Smart Workforce Management",
                                style = MaterialTheme.typography.labelSmall,
                                color = Teal300.copy(alpha = 0.9f))
                        }
                    },
                    actions = {
                        IconButton(onClick = { navController.navigate(Screen.Notifications.route) }) {
                            Icon(Icons.Filled.Notifications, null, tint = Color.White)
                        }
                        IconButton(onClick = { navController.navigate(Screen.Settings.route) }) {
                            Icon(Icons.Filled.Settings, null, tint = Color.White)
                        }
                        IconButton(onClick = {
                            authVm.logout()
                            navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
                        }) {
                            Icon(Icons.AutoMirrored.Filled.Logout, null, tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            floatingActionButton = {
                ExtendedFloatingActionButton(
                    onClick = { navController.navigate(Screen.EmployeeList.route) },
                    icon = { Icon(Icons.Filled.People, null) },
                    text = { Text("Employees", fontWeight = FontWeight.SemiBold) },
                    containerColor = Teal500,
                    contentColor = Color.White
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                // ── Stat cards ─────────────────────────────────
                item {
                    AnimatedVisibility(visible, enter = fadeIn(tween(400)) + slideInVertically(animationSpec = tween(400)) { 50 }) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader("Overview")
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                GradientStatCard("Employees", employeeCount.toString(), Icons.Filled.Groups,
                                    listOf(DeepPurple600, ElectricBlue), Modifier.weight(1f))
                                GradientStatCard("Avg Rating",
                                    if (avgRating > 0) String.format("%.1f★", avgRating) else "—",
                                    Icons.Filled.Star, listOf(Teal500, Green500), Modifier.weight(1f))
                            }
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                GradientStatCard("Completed", completedTasks.toString(), Icons.Filled.TaskAlt,
                                    listOf(Green500, Teal400), Modifier.weight(1f))
                                GradientStatCard("In Progress", inProgressTasks.toString(), Icons.Filled.Autorenew,
                                    listOf(ElectricBlue, DeepPurple300), Modifier.weight(1f))
                            }
                        }
                    }
                }

                // ── Quick actions ──────────────────────────────
                item {
                    AnimatedVisibility(visible, enter = fadeIn(tween(400, 150)) + slideInVertically(animationSpec = tween(400, 150)) { 50 }) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            SectionHeader("Quick Actions")
                            val actions = listOf(
                                Triple("Add Employee", Icons.Filled.PersonAdd, Screen.AddEmployee.route),
                                Triple("Analytics",    Icons.Filled.BarChart,   Screen.Analytics.route),
                                Triple("Leaderboard",  Icons.Filled.EmojiEvents,Screen.Leaderboard.route),
                                Triple("Attendance",   Icons.Filled.EventNote,  Screen.BatchAttendance.route),
                                Triple("Reports",      Icons.Filled.Description,Screen.Reports.route),
                                Triple("Notifications",Icons.Filled.Notifications, Screen.Notifications.route),
                            )
                            // 3-column grid
                            actions.chunked(3).forEach { row ->
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    row.forEach { (label, icon, route) ->
                                        GlossActionButton(label, icon, onClick = { navController.navigate(route) }, Modifier.weight(1f))
                                    }
                                    repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
                                }
                            }
                        }
                    }
                }

                // ── Top performers ─────────────────────────────
                item {
                    AnimatedVisibility(visible, enter = fadeIn(tween(400, 300))) {
                        SectionHeader("🏆 Top Performers")
                    }
                }

                if (topPerformers.isEmpty()) {
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Text("No performance data yet — start adding evaluations!",
                                modifier = Modifier.padding(18.dp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                } else {
                    items(topPerformers) { performer ->
                        GlossPerformerCard(performer, topPerformers.indexOf(performer) + 1)
                    }
                }

                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}

@Composable
fun GlossActionButton(label: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = GlassSurface),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.White.copy(.06f), Color.Transparent)))
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                Box(
                    modifier = Modifier.size(42.dp).clip(RoundedCornerShape(12.dp))
                        .background(Brush.linearGradient(listOf(DeepPurple500.copy(.4f), Teal400.copy(.3f)))),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = Teal300, modifier = Modifier.size(22.dp))
                }
                Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center, color = Color.White.copy(.85f))
            }
        }
    }
}

@Composable
fun GlossPerformerCard(performer: EmployeeRating, rank: Int) {
    val (medal, bg) = when (rank) {
        1 -> "🥇" to listOf(Color(0xFFFFD700).copy(.15f), Color(0xFFFFD700).copy(.05f))
        2 -> "🥈" to listOf(Color(0xFFC0C0C0).copy(.15f), Color(0xFFC0C0C0).copy(.05f))
        3 -> "🥉" to listOf(Color(0xFFCD7F32).copy(.15f), Color(0xFFCD7F32).copy(.05f))
        else -> "#$rank" to listOf(GlassSurface, GlassSurface)
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .background(Brush.horizontalGradient(bg))
                .border1dp()
                .padding(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(medal, style = MaterialTheme.typography.headlineSmall)
                AvatarCircle(performer.name, 46.dp, DeepPurple500)
                Column(Modifier.weight(1f)) {
                    Text(performer.name, fontWeight = FontWeight.Bold, color = Color.White,
                        style = MaterialTheme.typography.bodyLarge)
                    Text(performer.department, style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(.55f))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(String.format("%.1f", performer.avgRating ?: 0f),
                        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black,
                        color = Teal300)
                    Text("/ 5.0", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(.4f))
                }
            }
        }
    }
}

private fun Modifier.border1dp() = this.then(
    Modifier.background(GlassBorder, RoundedCornerShape(16.dp))
)
