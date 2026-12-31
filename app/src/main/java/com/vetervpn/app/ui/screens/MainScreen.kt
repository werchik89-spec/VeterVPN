package com.vetervpn.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vetervpn.app.ui.components.InfoCard
import com.vetervpn.app.ui.components.PowerButton
import com.vetervpn.app.ui.components.SantaHat
import com.vetervpn.app.ui.components.StatusIndicator
import com.vetervpn.app.ui.components.VeterTopBar
import com.vetervpn.app.ui.components.WinterBackground
import com.vetervpn.app.ui.theme.White
import com.vetervpn.app.viewmodel.MainViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel = viewModel(),
    onMenuClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val isConnected by viewModel.isConnected.collectAsState()
    val region by viewModel.region.collectAsState()
    val ipAddress by viewModel.ipAddress.collectAsState()
    
    WinterBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top section
            Column {
                VeterTopBar(
                    onMenuClick = onMenuClick,
                    onSettingsClick = onSettingsClick
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                StatusIndicator(
                    isConnected = isConnected,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
            
            // Center section - Power button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box {
                        SantaHat(
                            modifier = Modifier.align(
                                androidx.compose.ui.Alignment.TopCenter
                            )
                        )
                        PowerButton(
                            isConnected = isConnected,
                            onClick = { viewModel.toggleVpn() },
                            modifier = Modifier.padding(top = 30.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(
                        text = if (isConnected) "Нажмите, чтобы отключить VPN" else "Нажмите, чтобы включить VPN",
                        color = White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 32.dp)
                    )
                }
            }
            
            // Bottom section - Info card
            InfoCard(
                region = region,
                ipAddress = ipAddress,
                isSecure = isConnected,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
