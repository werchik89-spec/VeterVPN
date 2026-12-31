package com.vetervpn.app.jni

object CiadpiNative {
    init {
        System.loadLibrary("ciadpi")
    }

    external fun init(options: String): Int
    external fun cleanup()
    external fun processPacket(data: ByteArray, output: ByteArray): Int
    external fun setStrategy(strategy: Int): Int
    external fun getStrategy(): Int
}
