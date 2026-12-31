package com.vetervpn.app.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import android.os.Build
import androidx.core.app.NotificationCompat
import com.vetervpn.app.MainActivity
import com.vetervpn.app.R
import com.vetervpn.app.jni.CiadpiNative
import com.vetervpn.app.jni.Tun2socksNative
import kotlinx.coroutines.*
import java.io.FileInputStream
import java.io.FileOutputStream

class VeterVpnService : VpnService() {
    private var vpnInterface: ParcelFileDescriptor? = null
    private var isRunning = false
    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    
    companion object {
        const val ACTION_CONNECT = "com.vetervpn.app.CONNECT"
        const val ACTION_DISCONNECT = "com.vetervpn.app.DISCONNECT"
        const val NOTIFICATION_ID = 1001
        const val CHANNEL_ID = "VeterVPN"
        
        const val STRATEGY_DEFAULT = 0
        const val STRATEGY_AGGRESSIVE = 1
        const val STRATEGY_STEALTH = 2
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_CONNECT -> startVpn()
            ACTION_DISCONNECT -> stopVpn()
        }
        return START_STICKY
    }

    private fun startVpn() {
        if (isRunning) return
        
        createNotificationChannel()
        startForeground(NOTIFICATION_ID, createNotification())
        
        serviceScope.launch {
            try {
                // Initialize ciadpi with default strategy
                CiadpiNative.init("-s1 -o1 -Ar -o1 -At -f-1 -r1+s -As")
                
                // Configure VPN interface
                val builder = Builder()
                    .setSession("VeterVPN")
                    .addAddress("10.0.0.2", 32)
                    .addRoute("0.0.0.0", 0)
                    .setMtu(1500)
                
                vpnInterface = builder.establish()
                
                if (vpnInterface != null) {
                    isRunning = true
                    runVpnLoop()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                stopVpn()
            }
        }
    }

    private fun runVpnLoop() {
        serviceScope.launch {
            val vpnInput = FileInputStream(vpnInterface!!.fileDescriptor)
            val vpnOutput = FileOutputStream(vpnInterface!!.fileDescriptor)
            val buffer = ByteArray(32767)
            
            while (isRunning) {
                try {
                    val bytesRead = vpnInput.read(buffer)
                    if (bytesRead > 0) {
                        // Process packet through ciadpi
                        val output = ByteArray(32767)
                        val processed = CiadpiNative.processPacket(
                            buffer.copyOf(bytesRead),
                            output
                        )
                        
                        if (processed > 0) {
                            vpnOutput.write(output, 0, processed)
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    break
                }
            }
        }
    }

    private fun stopVpn() {
        isRunning = false
        vpnInterface?.close()
        vpnInterface = null
        CiadpiNative.cleanup()
        stopForeground(true)
        stopSelf()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Veter VPN",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "VPN connection status"
            }
            
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun createNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Veter VPN")
            .setContentText("VPN подключен")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopVpn()
        serviceScope.cancel()
    }
}
