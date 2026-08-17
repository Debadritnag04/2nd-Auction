package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SplashScreen(onNavigateToLanding: () -> Unit) {
    val animationScale = remember { Animatable(0f) }
    val animationAlpha = remember { Animatable(0f) }
    val rotationAngle = remember { Animatable(180f) }

    LaunchedEffect(key1 = true) {
        // Sequence of animations
        animationScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
        rotationAngle.animateTo(
            targetValue = 0f,
            animationSpec = tween(durationMillis = 800, easing = FastOutSlowInEasing)
        )
        animationAlpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 500)
        )
        
        delay(800) // Hold
        
        // Exit animation
        animationAlpha.animateTo(0f, tween(300))
        animationScale.animateTo(1.5f, tween(300))
        
        onNavigateToLanding()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GeoBackground),
        contentAlignment = Alignment.Center
    ) {
        // Background geometric elements
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2, size.height / 2)
            drawCircle(
                color = GeoSurfaceVariant.copy(alpha = 0.3f),
                radius = size.width * 0.8f * animationScale.value,
                center = center,
                style = Stroke(width = 2.dp.toPx())
            )
            drawCircle(
                color = GeoAccentAmber.copy(alpha = 0.1f),
                radius = size.width * 0.5f * animationScale.value,
                center = center,
                style = Stroke(width = 4.dp.toPx())
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated Hexagon (Football shape vibe)
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .scale(animationScale.value)
                    .graphicsLayer { rotationZ = rotationAngle.value },
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val radius = size.width / 2
                    val path = Path()
                    for (i in 0 until 6) {
                        val angle = i * 60 * Math.PI / 180
                        val x = radius + radius * cos(angle).toFloat()
                        val y = radius + radius * sin(angle).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(
                        path = path,
                        color = GeoAccentAmber,
                        style = Stroke(width = 4.dp.toPx())
                    )
                    drawPath(
                        path = path,
                        color = GeoAccentAmber.copy(alpha = 0.2f)
                    )
                }
                // Inner shape
                Canvas(modifier = Modifier.size(50.dp)) {
                    val radius = size.width / 2
                    val path = Path()
                    for (i in 0 until 6) {
                        val angle = (i * 60 + 30) * Math.PI / 180
                        val x = radius + radius * cos(angle).toFloat()
                        val y = radius + radius * sin(angle).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(
                        path = path,
                        color = GeoAccentEmerald,
                        style = Stroke(width = 3.dp.toPx())
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Text Reveal
            Text(
                text = "FOOTBALL",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 4.sp,
                modifier = Modifier
                    .alpha(animationAlpha.value)
                    .offset(y = ((1f - animationAlpha.value) * 20).dp)
            )
            Text(
                text = "AUCTION",
                color = GeoAccentAmber,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 8.sp,
                modifier = Modifier
                    .alpha(animationAlpha.value)
                    .offset(y = ((1f - animationAlpha.value) * 20).dp)
            )
        }
    }
}
