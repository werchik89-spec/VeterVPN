package com.vetervpn.app.viewmodel

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.vetervpn.app.service.VeterVpnService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()
    
    private val _region = MutableStateFlow("Неизвестно")
    val region: StateFlow<String> = _region.asStateFlow()
    
    private val _ipAddress = MutableStateFlow("Неизвестно")
    val ipAddress: StateFlow<String> = _ipAddress.asStateFlow()
    
    fun toggleVpn() {
        viewModelScope.launch {
            if (_isConnected.value) {
                disconnectVpn()
            } else {
                connectVpn()
            }
        }
    }
    
    private fun connectVpn() {
        val intent = Intent(getApplication(), VeterVpnService::class.java).apply {
            action = VeterVpnService.ACTION_CONNECT
        }
        getApplication<Application>().startService(intent)
        _isConnected.value = true
        _region.value = "Локальный DPI"
        _ipAddress.value = "10.0.0.2"
    }
    
    private fun disconnectVpn() {
        val intent = Intent(getApplication(), VeterVpnService::class.java).apply {
            action = VeterVpnService.ACTION_DISCONNECT
        }
        getApplication<Application>().startService(intent)
        _isConnected.value = false
        _region.value = "Неизвестно"
        _ipAddress.value = "Неизвестно"
    }
}
