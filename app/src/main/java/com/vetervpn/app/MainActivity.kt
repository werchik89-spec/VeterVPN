package com.vetervpn.app

import android.net.VpnService
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vetervpn.app.service.VeterVpnService
import com.vetervpn.app.ui.screens.MainScreen
import com.vetervpn.app.ui.screens.SettingsScreen
import com.vetervpn.app.ui.theme.VeterVPNTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val vpnPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            // Permission granted, start VPN
            Toast.makeText(this, "Разрешение получено", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            VeterVPNTheme {
                VeterApp(
                    onRequestVpnPermission = { requestVpnPermission() }
                )
            }
        }
    }
    
    private fun requestVpnPermission() {
        val intent = VpnService.prepare(this)
        if (intent != null) {
            vpnPermissionLauncher.launch(intent)
        }
    }
}

@Composable
fun VeterApp(
    onRequestVpnPermission: () -> Unit
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showMenu by remember { mutableStateOf(false) }
    
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                // Drawer menu items
                androidx.compose.material3.ListItem(
                    headlineText = { androidx.compose.material3.Text("О приложении") },
                    leadingContent = {
                        androidx.compose.material.icons.Icons.Outlined.Info
                    },
                    modifier = androidx.compose.foundation.layout.clickable { }
                )
                androidx.compose.material3.ListItem(
                    headlineText = { androidx.compose.material3.Text("Логи") },
                    leadingContent = {
                        androidx.compose.material.icons.Icons.Outlined.Description
                    },
                    modifier = androidx.compose.foundation.layout.clickable { }
                )
                androidx.compose.material3.ListItem(
                    headlineText = { androidx.compose.material3.Text("Выбор приложений") },
                    leadingContent = {
                        androidx.compose.material.icons.Icons.Outlined.Apps
                    },
                    modifier = androidx.compose.foundation.layout.clickable { }
                )
            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = "main",
            modifier = Modifier.fillMaxSize()
        ) {
            composable("main") {
                MainScreen(
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    },
                    onSettingsClick = {
                        navController.navigate("settings")
                    }
                )
            }
            composable("settings") {
                SettingsScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
