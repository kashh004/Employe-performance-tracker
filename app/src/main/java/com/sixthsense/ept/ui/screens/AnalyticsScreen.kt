package com.sixthsense.ept.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.dao.DepartmentRating
import com.sixthsense.ept.data.dao.EmployeeRating
import com.sixthsense.ept.ui.components.*
import com.sixthsense.ept.ui.theme.*
import com.sixthsense.ept.viewmodel.EPTViewModel

@Composable
fun AnalyticsScreen(navController: NavController, vm: EPTViewModel = hiltViewModel()) {
    val topPerformers    by vm.topPerformers.collectAsState()
    val lowPerformers    by vm.lowPerformers.collectAsState()
    val deptRatings      by vm.departmentRatings.collectAsState()
    val allPerformance   by vm.allPerformance.collectAsState()
    val employeeCount    by vm.employeeCount.collectAsState()
    val allTasks         by vm.allTasks.collectAsState()

    val avgOverall  = if (allPerformance.isNotEmpty()) allPerformance.map { it.overallRating }.average().toFloat() else 0f
    val completed   = allTasks.count { it.status == com.sixthsense.ept.data.entity.TaskStatus.COMPLETED }
    val total       = allTasks.size
    val completionPct = if (total > 0) completed * 100 / total else 0

    val bgBrush = Brush.verticalGradient(listOf(DeepPurple900, Color(0xFF080415)))

    Box(Modifier.fillMaxSize().background(bgBrush)) {
        Box(Modifier.size(300.dp).offset(x = 100.dp, y = 100.dp).blur(120.dp)
            .background(Brush.radialGradient(listOf(Teal400.copy(.2f), Color.Transparent)), CircleShape))

        Scaffold(containerColor = Color.Transparent,
            topBar = { EPTTopBar("Analytics & Insights", onBack = { navController.popBackStack() }) }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                // Summary stats
                item {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GradientStatCard("Employees",   employeeCount.toString(),    Icons.Filled.People,        listOf(DeepPurple600, ElectricBlue),   Modifier.weight(1f))
                        GradientStatCard("Reviews",     allPerformance.size.toString(), Icons.Filled.Assessment, listOf(Teal500, Green500),             Modifier.weight(1f))
                        GradientStatCard("Avg Rating",  if (avgOverall > 0) String.format("%.1f", avgOverall) else "—", Icons.Filled.Star,             listOf(Amber500, Orange500),           Modifier.weight(1f))
                    }
                }

                // Task completion donut
                item {
                    SectionHeader("📊 Task Completion")
                    GlassCard(Modifier.fillMaxWidth()) {
                        Row(
                            Modifier.fillMaxWidth().padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            AnimatedDonut(completionPct.toFloat(), Modifier.size(90.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("Task Completion Rate", style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold, color = Color.White)
                                Text("$completed of $total tasks completed",
                                    style = MaterialTheme.typography.bodySmall, color = Color.White.copy(.6f))
                                Spacer(Modifier.height(4.dp))
                                Text("$completionPct%", style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Black,
                                    color = if (completionPct >= 70) Green400 else if (completionPct >= 40) Amber500 else Red500)
                            }
                        }
                    }
                }

                // Top performers bar chart
                if (topPerformers.isNotEmpty()) {
                    item {
                        SectionHeader("⭐ Top Performers")
                        GlassCard(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                topPerformers.forEachIndexed { idx, p ->
                                    AnimatedPerformerBar(p, idx)
                                }
                            }
                        }
                    }
                }

                // Department ratings
                if (deptRatings.isNotEmpty()) {
                    item {
                        SectionHeader("🏢 Department Performance")
                        GlassCard(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                deptRatings.forEachIndexed { idx, dept ->
                                    DepartmentBar(dept, idx)
                                }
                            }
                        }
                    }
                }

                // Needs improvement
                if (lowPerformers.isNotEmpty()) {
                    item { SectionHeader("⚠️ Needs Improvement") }
                    items(lowPerformers) { performer ->
                        LowPerformerRow(performer)
                    }
                }

                if (allPerformance.isEmpty()) {
                    item { EmptyState("No performance data yet.\nAdd employee evaluations to see analytics.", Icons.Filled.BarChart) }
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
fun AnimatedDonut(percent: Float, modifier: Modifier = Modifier) {
    val animated by animateFloatAsState(percent, tween(1000, easing = FastOutSlowInEasing), label = "donut")
    val stroke = 10.dp
    val color  = if (percent >= 70) Green400 else if (percent >= 40) Amber500 else Red500
    Box(modifier.padding(8.dp), contentAlignment = Alignment.Center) {
        androidx.compose.foundation.Canvas(Modifier.fillMaxSize()) {
            drawArc(color = Color.White.copy(.1f), startAngle = 0f, sweepAngle = 360f, useCenter = false,
                style = androidx.compose.ui.graphics.drawscope.Stroke(stroke.toPx(), cap = StrokeCap.Round))
            drawArc(color = color, startAngle = -90f, sweepAngle = animated / 100f * 360f, useCenter = false,
                style = androidx.compose.ui.graphics.drawscope.Stroke(stroke.toPx(), cap = StrokeCap.Round))
        }
        Text("${percent.toInt()}%", style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold, color = color)
    }
}

@Composable
fun AnimatedPerformerBar(performer: EmployeeRating, idx: Int) {
    val rating = performer.avgRating ?: 0f
    val colors = listOf(
        listOf(DeepPurple500, ElectricBlue), listOf(Teal500, Green500),
        listOf(Amber500, Orange500), listOf(ElectricBlue, Teal400), listOf(NeonPurple, DeepPurple300)
    )
    val barColors = colors[idx % colors.size]
    val anim by animateFloatAsState(rating / 5f, tween(900, idx * 100, FastOutSlowInEasing), label = "bar$idx")
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(performer.name.split(" ").first(), Modifier.width(72.dp),
            style = MaterialTheme.typography.bodySmall, color = Color.White.copy(.8f),
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        Box(Modifier.weight(1f).height(12.dp).clip(RoundedCornerShape(6.dp))
            .background(Color.White.copy(.08f))) {
            Box(Modifier.fillMaxHeight().fillMaxWidth(anim).clip(RoundedCornerShape(6.dp))
                .background(Brush.horizontalGradient(barColors)))
        }
        Text(String.format("%.1f", rating), style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold, color = barColors[0], modifier = Modifier.width(28.dp))
    }
}

@Composable
fun DepartmentBar(dept: DepartmentRating, idx: Int) {
    val rating = dept.avgRating ?: 0f
    val color  = listOf(Teal400, ElectricBlue, DeepPurple300, Green400, Amber500)[idx % 5]
    val anim   by animateFloatAsState(rating / 5f, tween(900, idx * 100), label = "dept$idx")
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(Modifier.size(10.dp).clip(CircleShape).background(color))
        Text(dept.department.ifBlank { "Unknown" }, Modifier.width(90.dp),
            style = MaterialTheme.typography.bodySmall, color = Color.White.copy(.8f),
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        Box(Modifier.weight(1f).height(10.dp).clip(RoundedCornerShape(5.dp)).background(Color.White.copy(.08f))) {
            Box(Modifier.fillMaxHeight().fillMaxWidth(anim).clip(RoundedCornerShape(5.dp)).background(color))
        }
        Text(String.format("%.1f", rating), style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold, color = color, modifier = Modifier.width(28.dp))
    }
}

@Composable
fun LowPerformerRow(performer: EmployeeRating) {
    Box(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
            .background(Red500.copy(.1f)).border(1.dp, Red500.copy(.25f), RoundedCornerShape(14.dp))
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AvatarCircle(performer.name, 40.dp, Red500.copy(.7f))
            Column(Modifier.weight(1f)) {
                Text(performer.name, fontWeight = FontWeight.SemiBold, color = Color.White,
                    style = MaterialTheme.typography.bodyMedium)
                Text(performer.department, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(.5f))
            }
            Text(String.format("%.1f★", performer.avgRating ?: 0f),
                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Red500)
        }
    }
}
