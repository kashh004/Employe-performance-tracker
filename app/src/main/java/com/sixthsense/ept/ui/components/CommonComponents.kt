package com.sixthsense.ept.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sixthsense.ept.data.entity.TaskPriority
import com.sixthsense.ept.data.entity.TaskStatus
import com.sixthsense.ept.ui.theme.*

// ─── Premium Glass Card with Gloss Effect ────────────────────────────────────
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(20.dp),
    elevation: Dp = 8.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = shape,
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
        colors = CardDefaults.cardColors(
            containerColor = GlassSurface,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.15f),
                            Color.Transparent,
                            Color.White.copy(alpha = 0.05f)
                        ),
                        start = Offset(0f, 0f),
                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                content = content
            )
        }
    }
}

// ─── Premium Gradient Stat Card with Glass Effect ────────────────────────────
@Composable
fun GradientStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = ShadowColored,
                spotColor = ShadowColored
            ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = gradientColors,
                        start = Offset.Zero,
                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                )
                .padding(20.dp)
        ) {
            // Premium gloss overlay effect
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.25f),
                                Color.White.copy(alpha = 0.15f),
                                Color.Transparent
                            ),
                            startY = 0f,
                            endY = 100f
                        )
                    )
            )
            
            // Chrome highlight effect
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(2.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = 8.dp)
                    .background(
                        ChromeHighlight,
                        shape = RoundedCornerShape(1.dp)
                    )
            )
            
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    icon, 
                    null, 
                    tint = Color.White.copy(alpha = 0.95f), 
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    value, 
                    style = MaterialTheme.typography.headlineSmall, 
                    fontWeight = FontWeight.Bold, 
                    color = Color.White
                )
                Text(
                    title, 
                    style = MaterialTheme.typography.bodySmall, 
                    color = Color.White.copy(alpha = 0.9f),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

// ─── Enhanced Stat Card with Premium Styling ───────────────────────────────────
@Composable
fun StatCard(
    title: String,
    value: String,
    icon: ImageVector,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = ShadowMedium,
                spotColor = ShadowMedium
            ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor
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
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    icon, 
                    null, 
                    tint = contentColor,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    value, 
                    style = MaterialTheme.typography.headlineSmall, 
                    fontWeight = FontWeight.Bold,
                    color = contentColor
                )
                Text(
                    title, 
                    style = MaterialTheme.typography.bodySmall, 
                    color = contentColor.copy(alpha = 0.8f)
                )
            }
        }
    }
}

// ─── Enhanced Section Header with Gradient ─────────────────────────────────────
@Composable
fun SectionHeader(title: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        
        // Gradient underline
        Box(
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .height(3.dp)
                .align(Alignment.BottomStart)
                .offset(y = 8.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        )
                    ),
                    shape = RoundedCornerShape(2.dp)
                )
        )
    }
}

// ─── Premium Avatar Circle with Glass Effect ────────────────────────────────────
@Composable
fun AvatarCircle(name: String, size: Dp = 48.dp, color: Color = MaterialTheme.colorScheme.primary) {
    Card(
        modifier = Modifier.size(size),
        shape = CircleShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            color,
                            color.copy(alpha = 0.8f),
                            color.copy(alpha = 0.6f)
                        ),
                        start = Offset.Zero,
                        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            // Glass gloss effect
            Box(
                modifier = Modifier
                    .fillMaxSize(0.7f)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.3f),
                                Color.Transparent
                            ),
                            radius = 1f
                        )
                    )
            )
            
            Text(
                text = name.trim().split(" ").take(2).mapNotNull { it.firstOrNull() }.joinToString("").uppercase().take(2),
                style = if (size >= 48.dp) MaterialTheme.typography.titleMedium else MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// ─── Star rating ──────────────────────────────────────────────────────────────
@Composable
fun StarRatingRow(
    rating: Float,
    onRatingChanged: ((Float) -> Unit)? = null,
    maxStars: Int = 5,
    starSize: Dp = 28.dp
) {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        for (i in 1..maxStars) {
            val filled = i <= rating
            if (onRatingChanged != null) {
                IconButton(onClick = { onRatingChanged(i.toFloat()) }, modifier = Modifier.size(starSize + 8.dp)) {
                    Icon(
                        imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                        contentDescription = "$i stars",
                        tint = if (filled) Amber500 else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(starSize)
                    )
                }
            } else {
                Icon(
                    imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                    contentDescription = null,
                    tint = if (filled) Amber500 else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(starSize)
                )
            }
        }
    }
}

// ─── Score slider ─────────────────────────────────────────────────────────────
@Composable
fun ScoreSliderRow(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        Brush.horizontalGradient(listOf(DeepPurple500, Teal400))
                    )
                    .padding(horizontal = 10.dp, vertical = 2.dp)
            ) {
                Text(
                    String.format("%.1f", value),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 1f..5f,
            steps = 3,
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = Teal400,
                activeTrackColor = Teal400,
                inactiveTrackColor = MaterialTheme.colorScheme.outlineVariant
            )
        )
    }
}

// ─── Status chips ─────────────────────────────────────────────────────────────
@Composable
fun TaskStatusChip(status: TaskStatus) {
    val (label, bg, fg) = when (status) {
        TaskStatus.PENDING     -> Triple("Pending",     Red500.copy(.15f),    Red500)
        TaskStatus.IN_PROGRESS -> Triple("In Progress", Amber500.copy(.15f),  Amber500)
        TaskStatus.COMPLETED   -> Triple("Completed",   Green500.copy(.15f),  Green500)
        TaskStatus.REVIEWED    -> Triple("Reviewed",    Teal400.copy(.15f),   Teal400)
    }
    Surface(shape = RoundedCornerShape(20.dp), color = bg) {
        Text(label, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall, color = fg, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun PriorityChip(priority: TaskPriority) {
    val (label, color) = when (priority) {
        TaskPriority.LOW      -> "Low"      to Green400
        TaskPriority.MEDIUM   -> "Medium"   to Amber500
        TaskPriority.HIGH     -> "High"     to Orange500
        TaskPriority.CRITICAL -> "Critical" to Red500
    }
    Surface(shape = RoundedCornerShape(20.dp), color = color.copy(alpha = 0.15f)) {
        Text(label, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall, color = color, fontWeight = FontWeight.Bold)
    }
}

// ─── Premium Top App Bar with Glass Effect ────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EPTTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DeepPurple800,
                        DeepPurple700,
                        DeepPurple600
                    )
                )
            )
    ) {
        // Glass overlay effect
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.1f),
                            Color.Transparent,
                            Color.White.copy(alpha = 0.05f)
                        )
                    )
                )
        ) {
            TopAppBar(
                title = { 
                    Text(
                        title, 
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ) 
                },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack, 
                                "Back",
                                tint = Color.White
                            )
                        }
                    }
                },
                actions = actions,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    }
}

// ─── Enhanced Empty State with Glass Effect ────────────────────────────────────
@Composable
fun EmptyState(message: String, icon: ImageVector) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.size(100.dp),
            shape = CircleShape,
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            colors = CardDefaults.cardColors(
                containerColor = GlassSurface
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.1f),
                                Color.Transparent
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon, 
                    null, 
                    modifier = Modifier.size(48.dp), 
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            }
        }
        Text(
            message, 
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            fontWeight = FontWeight.Medium
        )
    }
}

// ─── Metric progress row ──────────────────────────────────────────────────────
@Composable
fun MetricRow(label: String, score: Float) {
    val color = when {
        score >= 4.5f -> Teal400
        score >= 3.5f -> Green400
        score >= 2.5f -> Amber500
        else          -> Red500
    }
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.width(105.dp),
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Box(modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(4.dp))
            .background(MaterialTheme.colorScheme.outlineVariant)) {
            Box(modifier = Modifier.fillMaxHeight()
                .fillMaxWidth(score / 5f)
                .background(Brush.horizontalGradient(listOf(color.copy(.7f), color)))
                .clip(RoundedCornerShape(4.dp))
            )
        }
        Text(String.format("%.1f", score), style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold, color = color, modifier = Modifier.width(28.dp))
    }
}

// ─── Loading skeleton shimmer ─────────────────────────────────────────────────
@Composable
fun ShimmerCard(modifier: Modifier = Modifier) {
    val shimmer = rememberInfiniteTransition(label = "shimmer")
    val offset by shimmer.animateFloat(
        initialValue = -1000f, targetValue = 1000f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing)),
        label = "offset"
    )
    val brush = Brush.linearGradient(
        colors = listOf(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
            MaterialTheme.colorScheme.surfaceVariant
        ),
        start = Offset(offset, offset),
        end = Offset(offset + 500f, offset + 500f)
    )
    Box(modifier = modifier.clip(RoundedCornerShape(16.dp)).background(brush))
}

// ─── Gradient background scaffold wrapper ─────────────────────────────────────
@Composable
fun GradientScaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    val gradient = Brush.verticalGradient(
        colors = listOf(DeepPurple900, Color(0xFF0F0720), Color(0xFF0A0515)),
        startY = 0f, endY = Float.POSITIVE_INFINITY
    )
    Box(modifier = Modifier.fillMaxSize().background(gradient)) {
        Scaffold(
            modifier = modifier,
            containerColor = Color.Transparent,
            topBar = topBar,
            floatingActionButton = floatingActionButton,
            content = content
        )
    }
}

// ─── Animated count-up number ─────────────────────────────────────────────────
@Composable
fun AnimatedCounter(target: Int, modifier: Modifier = Modifier, style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.headlineSmall, color: Color = Color.White) {
    val count by animateIntAsState(targetValue = target, animationSpec = tween(800, easing = FastOutSlowInEasing), label = "counter")
    Text(count.toString(), modifier = modifier, style = style, fontWeight = FontWeight.Bold, color = color)
}
