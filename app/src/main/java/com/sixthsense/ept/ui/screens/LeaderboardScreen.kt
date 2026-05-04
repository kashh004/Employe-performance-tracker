package com.sixthsense.ept.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.dao.EmployeeRating
import com.sixthsense.ept.data.entity.AttendanceStatus
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.components.AvatarCircle
import com.sixthsense.ept.ui.components.SectionHeader
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.EPTViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardScreen(
    navController: NavController,
    vm: EPTViewModel = hiltViewModel()
) {
    val topPerformers by vm.topPerformers.collectAsState()
    val allTasks by vm.allTasks.collectAsState()
    val allEmployees by vm.allEmployees.collectAsState()

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(100); visible = true }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Leaderboard", fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            "Performance Rankings",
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Podium for top 3
            if (topPerformers.size >= 3) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(GradientStart, GradientMid, GradientEnd),
                                        start = Offset.Zero,
                                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                                    )
                                )
                                .padding(20.dp)
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    "🏆 Top Performers",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(Modifier.height(20.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceEvenly,
                                    verticalAlignment = Alignment.Bottom
                                ) {
                                    // 2nd place
                                    PodiumPlace(
                                        performer = topPerformers[1],
                                        rank = 2,
                                        medal = "🥈",
                                        height = 90.dp,
                                        color = Gray400
                                    )
                                    // 1st place
                                    PodiumPlace(
                                        performer = topPerformers[0],
                                        rank = 1,
                                        medal = "🥇",
                                        height = 120.dp,
                                        color = Amber500
                                    )
                                    // 3rd place
                                    PodiumPlace(
                                        performer = topPerformers[2],
                                        rank = 3,
                                        medal = "🥉",
                                        height = 70.dp,
                                        color = Orange500
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Achievement Badges
            item { SectionHeader("🎖️ Achievements") }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val completedTasks = allTasks.count { it.status == TaskStatus.COMPLETED }
                    AchievementBadge(
                        emoji = "⚡",
                        title = "Tasks Done",
                        value = completedTasks.toString(),
                        color = Green500,
                        modifier = Modifier.weight(1f)
                    )
                    AchievementBadge(
                        emoji = "👥",
                        title = "Team Size",
                        value = allEmployees.size.toString(),
                        color = ElectricBlue,
                        modifier = Modifier.weight(1f)
                    )
                    AchievementBadge(
                        emoji = "⭐",
                        title = "Top Rating",
                        value = topPerformers.firstOrNull()?.let { String.format("%.1f", it.avgRating ?: 0f) } ?: "N/A",
                        color = Amber500,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Full rankings
            item { SectionHeader("📊 Full Rankings") }
            itemsIndexed(topPerformers) { index, performer ->
                RankingCard(
                    performer = performer,
                    rank = index + 1,
                    allTasks = allTasks
                )
            }

            item { Spacer(Modifier.height(32.dp)) }
        }
    }
}

@Composable
fun PodiumPlace(
    performer: EmployeeRating,
    rank: Int,
    medal: String,
    height: androidx.compose.ui.unit.Dp,
    color: Color
) {
    val scale = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(rank * 200L)
        scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.scale(scale.value)
    ) {
        Text(medal, fontSize = 32.sp)
        Spacer(Modifier.height(4.dp))
        AvatarCircle(name = performer.name, size = 48.dp)
        Spacer(Modifier.height(4.dp))
        Text(
            performer.name.split(" ").firstOrNull() ?: "",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            String.format("%.1f★", performer.avgRating ?: 0f),
            style = MaterialTheme.typography.labelSmall,
            color = Teal400
        )
        Spacer(Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(height)
                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .background(color.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "#$rank",
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun AchievementBadge(
    emoji: String,
    title: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(emoji, fontSize = 24.sp)
            Text(
                value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                title,
                style = MaterialTheme.typography.labelSmall,
                color = color.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun RankingCard(
    performer: EmployeeRating,
    rank: Int,
    allTasks: List<com.sixthsense.ept.data.entity.Task>
) {
    val medal = when (rank) { 1 -> "🥇"; 2 -> "🥈"; 3 -> "🥉"; else -> "#$rank" }
    val completedTasks = allTasks.count { it.employeeId == performer.id && it.status == TaskStatus.COMPLETED }
    val totalTasks = allTasks.count { it.employeeId == performer.id }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(medal, fontSize = 24.sp)
            AvatarCircle(name = performer.name, size = 42.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    performer.name,
                    fontWeight = FontWeight.SemiBold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        performer.department,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        "• $completedTasks/$totalTasks tasks",
                        style = MaterialTheme.typography.bodySmall,
                        color = Teal500
                    )
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    String.format("%.1f", performer.avgRating ?: 0f),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
                // Rating bar
                LinearProgressIndicator(
                    progress = { ((performer.avgRating ?: 0f) / 5f) },
                    modifier = Modifier
                        .width(50.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = Teal500,
                    trackColor = Gray200,
                )
            }
        }
    }
}
