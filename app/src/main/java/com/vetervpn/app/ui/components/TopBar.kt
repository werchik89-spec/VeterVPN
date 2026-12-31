package com.vetervpn.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vetervpn.app.ui.theme.NeonBlue
import com.vetervpn.app.ui.theme.White

@Composable
fun VeterTopBar(
    onMenuClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Menu button
        Icon(
            imageVector = Icons.Default.Menu,
            contentDescription = "Menu",
            tint = White,
            modifier = Modifier
                .size(28.dp)
                .clickable(onClick = onMenuClick)
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Logo
        Row(verticalAlignment = Alignment.CenterVertically) {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.size(32.dp)
            ) {
                // Shield icon
                androidx.compose.foundation.Canvas(
                    modifier = Modifier.size(32.dp)
                ) {
                    drawShield()
                }
            }
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Text(
                text = "Veter",
                color = White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = " VPN",
                color = NeonBlue,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Settings button
        Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = "Settings",
            tint = White,
            modifier = Modifier
                .size(28.dp)
                .clickable(onClick = onSettingsClick)
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawShield() {
    val path = androidx.compose.ui.graphics.Path().apply {
        moveTo(size.width * 0.5f, size.height * 0.1f)
        lineTo(size.width * 0.9f, size.height * 0.3f)
        lineTo(size.width * 0.9f, size.height * 0.7f)
        lineTo(size.width * 0.5f, size.height * 0.9f)
        lineTo(size.width * 0.1f, size.height * 0.7f)
        lineTo(size.width * 0.1f, size.height * 0.3f)
        close()
    }
    drawPath(path, NeonBlue)
    
    // Lock icon inside
    drawCircle(
        color = White,
        radius = size.width * 0.15f,
        center = androidx.compose.ui.geometry.Offset(size.width * 0.5f, size.height * 0.5f)
    )
}
