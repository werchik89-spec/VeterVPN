package com.vetervpn.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.vetervpn.app.ui.theme.NeonBlue
import com.vetervpn.app.ui.theme.NeonGreen
import com.vetervpn.app.ui.theme.White

@Composable
fun PowerButton(
    isConnected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val glowColor by animateColorAsState(
        targetValue = if (isConnected) NeonGreen else NeonBlue,
        animationSpec = tween(durationMillis = 300),
        label = "glowColor"
    )
    
    val scale by animateFloatAsState(
        targetValue = if (isConnected) 1.05f else 1f,
        animationSpec = tween(durationMillis = 300),
        label = "scale"
    )
    
    Box(
        modifier = modifier
            .size(120.dp)
            .scale(scale)
            .background(
                color = Color(0xFF1A2540),
                shape = CircleShape
            )
            .border(
                width = 3.dp,
                color = glowColor,
                shape = CircleShape
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.PowerSettingsNew,
            contentDescription = "Power",
            tint = White,
            modifier = Modifier.size(50.dp)
        )
    }
}
