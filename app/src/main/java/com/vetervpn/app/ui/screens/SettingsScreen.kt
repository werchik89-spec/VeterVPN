package com.vetervpn.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vetervpn.app.service.VeterVpnService
import com.vetervpn.app.ui.theme.BackgroundEnd
import com.vetervpn.app.ui.theme.BackgroundStart
import com.vetervpn.app.ui.theme.NeonBlue
import com.vetervpn.app.ui.theme.White

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedStrategy by remember { mutableStateOf(VeterVpnService.STRATEGY_DEFAULT) }
    var autostartEnabled by remember { mutableStateOf(false) }
    var customDns by remember { mutableStateOf("1.1.1.1") }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                color = Color(0xFF070D1F)
            )
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = White
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Настройки",
                color = White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // DPI Presets
            Text(
                text = "Пресеты DPI",
                color = NeonBlue,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            StrategyOption(
                name = "По умолчанию",
                description = "-s1 -o1 -Ar -o1 -At -f-1 -r1+s -As",
                isSelected = selectedStrategy == VeterVpnService.STRATEGY_DEFAULT,
                onClick = { selectedStrategy = VeterVpnService.STRATEGY_DEFAULT }
            )
            
            StrategyOption(
                name = "Агрессивный",
                description = "Максимальное обход блокировок",
                isSelected = selectedStrategy == VeterVpnService.STRATEGY_AGGRESSIVE,
                onClick = { selectedStrategy = VeterVpnService.STRATEGY_AGGRESSIVE }
            )
            
            StrategyOption(
                name = "Стелс",
                description = "Минимальные модификации",
                isSelected = selectedStrategy == VeterVpnService.STRATEGY_STEALTH,
                onClick = { selectedStrategy = VeterVpnService.STRATEGY_STEALTH }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // DNS Settings
            Text(
                text = "DNS",
                color = NeonBlue,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            SettingCard {
                Column {
                    Text(
                        text = "DNS сервер",
                        color = White,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    androidx.compose.material3.OutlinedTextField(
                        value = customDns,
                        onValueChange = { customDns = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.Gray,
                            focusedTextColor = White,
                            unfocusedTextColor = White
                        )
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Autostart
            Text(
                text = "Автозапуск",
                color = NeonBlue,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            SettingCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Автозапуск при загрузке",
                            color = White,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Автоматически включать VPN",
                            color = White.copy(alpha = 0.6f),
                            fontSize = 12.sp
                        )
                    }
                    Switch(
                        checked = autostartEnabled,
                        onCheckedChange = { autostartEnabled = it },
                        colors = androidx.compose.material3.SwitchDefaults.colors(
                            checkedThumbColor = NeonBlue,
                            checkedTrackColor = NeonBlue.copy(alpha = 0.5f)
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun StrategyOption(
    name: String,
    description: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (isSelected) NeonBlue.copy(alpha = 0.2f) else Color(0x331A2540),
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) NeonBlue else Color(0x331A2540),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = name,
                color = White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = description,
                color = White.copy(alpha = 0.6f),
                fontSize = 12.sp
            )
        }
        
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Selected",
                tint = NeonBlue,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun SettingCard(
    content: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0x331A2540),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp)
    ) {
        content()
    }
}
