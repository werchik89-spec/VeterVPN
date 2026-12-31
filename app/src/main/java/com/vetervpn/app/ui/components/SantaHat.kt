package com.vetervpn.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun SantaHat(
    modifier: Modifier = Modifier,
    hatColor: Color = Color(0xFFE53935),
    furColor: Color = Color.White
) {
    Canvas(
        modifier = modifier.size(80.dp, 50.dp)
    ) {
        val width = size.width
        val height = size.height
        
        // Hat body (triangle)
        val hatPath = Path().apply {
            moveTo(width * 0.3f, height * 0.2f)
            lineTo(width * 0.7f, height * 0.2f)
            lineTo(width * 0.5f, height * 0.9f)
            close()
        }
        
        drawPath(hatPath, hatColor)
        
        // Fur trim at bottom
        val furPath = Path().apply {
            moveTo(width * 0.25f, height * 0.85f)
            quadraticBezierTo(width * 0.5f, height * 1.1f, width * 0.75f, height * 0.85f)
            quadraticBezierTo(width * 0.5f, height * 0.95f, width * 0.25f, height * 0.85f)
        }
        
        drawPath(furPath, furColor)
        
        // Pom-pom
        drawCircle(
            color = furColor,
            radius = width * 0.12f,
            center = Offset(width * 0.5f, height * 0.15f)
        )
    }
}
