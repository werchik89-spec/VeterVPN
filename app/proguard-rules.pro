# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep VPN Service
-keep class com.vetervpn.app.service.VeterVpnService { *; }

# Keep JNI classes
-keep class com.vetervpn.app.jni.** { *; }
