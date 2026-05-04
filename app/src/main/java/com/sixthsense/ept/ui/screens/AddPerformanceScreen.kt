package com.sixthsense.ept.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sixthsense.ept.data.entity.Performance
import com.sixthsense.ept.ui.components.EPTTopBar
import com.sixthsense.ept.ui.components.ScoreSliderRow
import com.sixthsense.ept.ui.components.StarRatingRow
import com.sixthsense.ept.viewmodel.EPTViewModel
import java.time.LocalDate

@Composable
fun AddPerformanceScreen(
    navController: NavController,
    employeeId: Long,
    vm: EPTViewModel = hiltViewModel()
) {
    var qualityScore by remember { mutableFloatStateOf(3f) }
    var timelinessScore by remember { mutableFloatStateOf(3f) }
    var attendanceScore by remember { mutableFloatStateOf(3f) }
    var communicationScore by remember { mutableFloatStateOf(3f) }
    var innovationScore by remember { mutableFloatStateOf(3f) }
    var overallRating by remember { mutableFloatStateOf(3f) }
    var remarks by remember { mutableStateOf("") }
    var showPreview by remember { mutableStateOf(false) }

    val averageScore = (qualityScore + timelinessScore + attendanceScore + communicationScore + innovationScore) / 5f
    val animatedAverageScore by animateFloatAsState(
        targetValue = averageScore,
        animationSpec = tween(durationMillis = 300),
        label = "average_score_animation"
    )

    LaunchedEffect(qualityScore, timelinessScore, attendanceScore, communicationScore, innovationScore) {
        overallRating = kotlin.math.round(averageScore * 2) / 2f
    }

    Scaffold(
        topBar = { 
            EPTTopBar(
                title = "Add Performance Review", 
                onBack = { navController.popBackStack() },
                actions = {
                    IconButton(onClick = { showPreview = !showPreview }) {
                        Icon(
                            if (showPreview) Icons.Filled.Edit else Icons.Filled.Visibility,
                            contentDescription = if (showPreview) "Edit" else "Preview",
                            tint = Color.White
                        )
                    }
                }
            ) 
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    vm.insertPerformance(
                        Performance(
                            employeeId = employeeId,
                            date = LocalDate.now().toString(),
                            qualityScore = qualityScore,
                            timelinessScore = timelinessScore,
                            attendanceScore = attendanceScore,
                            communicationScore = communicationScore,
                            innovationScore = innovationScore,
                            overallRating = overallRating,
                            remarks = remarks.trim()
                        )
                    )
                    navController.popBackStack()
                },
                icon = { Icon(Icons.Filled.Save, null) },
                text = { Text("Save Review") },
                containerColor = MaterialTheme.colorScheme.secondary,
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(8.dp))

            // Performance Summary Preview
            AnimatedVisibility(
                visible = showPreview,
                enter = fadeIn(animationSpec = tween(300)) + slideInVertically(
                    initialOffsetY = { -it },
                    animationSpec = tween(300)
                )
            ) {
                PerformancePreviewCard(
                    averageScore = animatedAverageScore,
                    overallRating = overallRating,
                    remarks = remarks
                )
            }

            // Metric Scores with Enhanced UI
            EnhancedMetricScoresCard(
                qualityScore = qualityScore,
                timelinessScore = timelinessScore,
                attendanceScore = attendanceScore,
                communicationScore = communicationScore,
                innovationScore = innovationScore,
                onQualityChange = { qualityScore = it },
                onTimelinessChange = { timelinessScore = it },
                onAttendanceChange = { attendanceScore = it },
                onCommunicationChange = { communicationScore = it },
                onInnovationChange = { innovationScore = it }
            )

            // Overall Rating with Visual Feedback
            EnhancedOverallRatingCard(
                averageScore = animatedAverageScore,
                overallRating = overallRating,
                onRatingChanged = { overallRating = it }
            )

            // Remarks with Character Counter
            EnhancedRemarksCard(
                remarks = remarks,
                onRemarksChange = { remarks = it }
            )

            // Quick Actions
            QuickActionsCard(
                onReset = {
                    qualityScore = 3f
                    timelinessScore = 3f
                    attendanceScore = 3f
                    communicationScore = 3f
                    innovationScore = 3f
                    overallRating = 3f
                    remarks = ""
                },
                onSetExcellent = {
                    qualityScore = 5f
                    timelinessScore = 5f
                    attendanceScore = 5f
                    communicationScore = 5f
                    innovationScore = 5f
                    overallRating = 5f
                }
            )

            Spacer(Modifier.height(80.dp))
        }
    }
}

@Composable
fun PerformancePreviewCard(
    averageScore: Float,
    overallRating: Float,
    remarks: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Performance Preview",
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
                        String.format("%.1f", averageScore),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        "Average",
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
                        String.format("%.1f★", overallRating),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        "Overall",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            
            if (remarks.isNotBlank()) {
                HorizontalDivider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.3f))
                Text(
                    "💬 ${remarks.take(100)}${if (remarks.length > 100) "..." else ""}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Composable
fun EnhancedMetricScoresCard(
    qualityScore: Float,
    timelinessScore: Float,
    attendanceScore: Float,
    communicationScore: Float,
    innovationScore: Float,
    onQualityChange: (Float) -> Unit,
    onTimelinessChange: (Float) -> Unit,
    onAttendanceChange: (Float) -> Unit,
    onCommunicationChange: (Float) -> Unit,
    onInnovationChange: (Float) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Metric Scores (1–5)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                PerformanceLevelIndicator(
                    score = (qualityScore + timelinessScore + attendanceScore + communicationScore + innovationScore) / 5f
                )
            }
            
            ScoreSliderRow("Quality of Work", qualityScore) { onQualityChange(it) }
            ScoreSliderRow("Timeliness", timelinessScore) { onTimelinessChange(it) }
            ScoreSliderRow("Attendance", attendanceScore) { onAttendanceChange(it) }
            ScoreSliderRow("Communication", communicationScore) { onCommunicationChange(it) }
            ScoreSliderRow("Innovation / Initiative", innovationScore) { onInnovationChange(it) }
        }
    }
}

@Composable
fun PerformanceLevelIndicator(score: Float) {
    val (level, color) = when {
        score >= 4.5f -> "Excellent" to MaterialTheme.colorScheme.primary
        score >= 3.5f -> "Good" to MaterialTheme.colorScheme.secondary
        score >= 2.5f -> "Average" to MaterialTheme.colorScheme.tertiary
        else -> "Needs Improvement" to MaterialTheme.colorScheme.error
    }
    
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color, shape = CircleShape)
        )
        Text(
            level,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun EnhancedOverallRatingCard(
    averageScore: Float,
    overallRating: Float,
    onRatingChanged: (Float) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                "Overall Rating",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Computed from metrics: ${String.format("%.1f", averageScore)} / 5.0",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    )
                    Text(
                        "Manual override available",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    )
                }
                
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    StarRatingRow(rating = overallRating, onRatingChanged = onRatingChanged)
                    Text(
                        "${String.format("%.0f", overallRating)} stars",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}

@Composable
fun EnhancedRemarksCard(
    remarks: String,
    onRemarksChange: (String) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Comments & Feedback",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "${remarks.length}/500",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (remarks.length > 450) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            OutlinedTextField(
                value = remarks,
                onValueChange = { if (it.length <= 500) onRemarksChange(it) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 6,
                placeholder = { Text("Add detailed feedback, observations, or suggestions for improvement...") },
                supportingText = {
                    if (remarks.length > 450) {
                        Text(
                            "Approaching character limit",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            )
        }
    }
}

@Composable
fun QuickActionsCard(
    onReset: () -> Unit,
    onSetExcellent: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onReset,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.Refresh, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Reset")
                }
                
                Button(
                    onClick = onSetExcellent,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Icon(Icons.Filled.Star, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Excellent")
                }
            }
        }
    }
}
