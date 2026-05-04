package com.sixthsense.ept.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sixthsense.ept.ui.navigation.Screen
import com.sixthsense.ept.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    val scale   = remember { Animatable(0f) }
    val alpha   = remember { Animatable(0f) }
    val ring1   = remember { Animatable(0.6f) }
    val ring2   = remember { Animatable(0.7f) }

    LaunchedEffect(Unit) {
        // Pulse rings
        ring1.animateTo(1.1f, infiniteRepeatable(tween(900, easing = EaseInOutSine), RepeatMode.Reverse))
    }
    LaunchedEffect(Unit) {
        ring2.animateTo(1.15f, infiniteRepeatable(tween(1200, 200, EaseInOutSine), RepeatMode.Reverse))
    }
    LaunchedEffect(Unit) {
        scale.animateTo(1f, spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMediumLow))
        alpha.animateTo(1f, tween(400))
        delay(1800)
        navController.navigate(Screen.Login.route) {
            popUpTo(Screen.Splash.route) { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(DeepPurple700, DeepPurple900, Color(0xFF050210)),
                    center = Offset(0.5f, 0.4f),
                    radius = 1200f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Glow blob behind logo
        Box(
            modifier = Modifier
                .size(240.dp)
                .blur(80.dp)
                .background(Brush.radialGradient(
                    colors = listOf(Teal400.copy(alpha = 0.35f), Color.Transparent)
                ), CircleShape)
        )
        // Pulse rings
        Box(modifier = Modifier.size(160.dp).scale(ring1.value).clip(CircleShape)
            .background(Teal400.copy(alpha = 0.06f)))
        Box(modifier = Modifier.size(200.dp).scale(ring2.value).clip(CircleShape)
            .background(DeepPurple300.copy(alpha = 0.05f)))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier.scale(scale.value)
        ) {
            // Logo circle with gradient
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(Teal400, ElectricBlue, DeepPurple500))),
                contentAlignment = Alignment.Center
            ) {
                // Inner gloss
                Box(modifier = Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.White.copy(.2f), Color.Transparent))
                ))
                Icon(Icons.Filled.Assessment, null, tint = Color.White, modifier = Modifier.size(56.dp))
            }

            Spacer(Modifier.height(4.dp))

            Text("PulseBoard", style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Black, color = Color.White)
            Text("Performance Tracker",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = Teal300)
            Text("Measure what matters",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.55f))

            Spacer(Modifier.height(20.dp))
            CircularProgressIndicator(
                color = Teal400, modifier = Modifier.size(28.dp), strokeWidth = 2.dp)
        }
    }
}
