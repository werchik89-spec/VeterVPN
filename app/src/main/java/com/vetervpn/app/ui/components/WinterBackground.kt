package com.vetervpn.app.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun WinterBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "snow")
    val snowOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 100f,
        animationSpec = infiniteRepeatable(
            animation = tween(5000),
            repeatMode = RepeatMode.Restart
        ),
        label = "snow"
    )
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0A1628),
                        Color(0xFF1A2F4A),
                        Color(0xFF0D1B2A)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawSnowflakes(snowOffset)
            drawChristmasTree()
        }
        
        content()
    }
}

private fun DrawScope.drawSnowflakes(offset: Float) {
    val snowflakes = listOf(
        Snowflake(0.1f, 0.2f, 3f, 1.0f),
        Snowflake(0.3f, 0.1f, 2f, 0.8f),
        Snowflake(0.5f, 0.3f, 4f, 1.2f),
        Snowflake(0.7f, 0.15f, 2.5f, 0.9f),
        Snowflake(0.9f, 0.25f, 3.5f, 1.1f),
        Snowflake(0.2f, 0.5f, 2f, 0.7f),
        Snowflake(0.8f, 0.6f, 3f, 1.0f),
        Snowflake(0.4f, 0.7f, 2.5f, 0.85f),
        Snowflake(0.6f, 0.8f, 3.5f, 1.15f),
        Snowflake(0.15f, 0.9f, 2f, 0.75f)
    )
    
    snowflakes.forEach { snowflake ->
        val x = snowflake.x * size.width
        val y = (snowflake.y * size.height + offset) % size.height
        val radius = snowflake.radius
        val alpha = snowflake.alpha
        
        drawCircle(
            color = Color.White.copy(alpha = alpha * 0.6f),
            radius = radius,
            center = Offset(x, y)
        )
    }
}

private fun DrawScope.drawChristmasTree() {
    val centerX = size.width * 0.5f
    val baseY = size.height * 0.85f
    val treeHeight = size.height * 0.4f
    val treeWidth = size.width * 0.3f
    
    // Tree trunk
    drawRect(
        color = Color(0xFF4A3728),
        topLeft = Offset(centerX - treeWidth * 0.05f, baseY - treeHeight * 0.1f),
        size = androidx.compose.ui.geometry.Size(treeWidth * 0.1f, treeHeight * 0.1f)
    )
    
    // Tree layers
    val layers = 5
    for (i in 0 until layers) {
        val layerHeight = treeHeight / layers
        val layerWidth = treeWidth * (1f - i * 0.15f)
        val layerY = baseY - treeHeight * 0.1f - (i + 1) * layerHeight
        
        val path = androidx.compose.ui.graphics.Path().apply {
            moveTo(centerX, layerY)
            lineTo(centerX - layerWidth / 2, layerY + layerHeight)
            lineTo(centerX + layerWidth / 2, layerY + layerHeight)
            close()
        }
        
        drawPath(
            path = path,
            color = Color(0xFF1B5E20).copy(alpha = 0.8f)
        )
        
        drawPath(
            path = path,
            color = Color.White.copy(alpha = 0.3f),
            style = Stroke(width = 2f)
        )
    }
    
    // Star on top
    val starY = baseY - treeHeight * 0.1f - treeHeight
    drawCircle(
        color = Color(0xFFFFD700),
        radius = 8f,
        center = Offset(centerX, starY)
    )
    
    // Lights
    val lightColors = listOf(
        Color(0xFFFF0000),
        Color(0xFF00FF00),
        Color(0xFF0000FF),
        Color(0xFFFFFF00),
        Color(0xFFFF00FF)
    )
    
    for (i in 0 until 20) {
        val angle = (i * 18f) * (Math.PI / 180f)
        val radius = treeWidth * 0.3f * (1f - (i % 5) * 0.15f)
        val x = centerX + (radius * cos(angle)).toFloat()
        val y = baseY - treeHeight * 0.2f - (radius * sin(angle)).toFloat()
        
        drawCircle(
            color = lightColors[i % lightColors.size].copy(alpha = 0.8f),
            radius = 3f,
            center = Offset(x, y)
        )
    }
}

data class Snowflake(
    val x: Float,
    val y: Float,
    val radius: Float,
    val alpha: Float
)
