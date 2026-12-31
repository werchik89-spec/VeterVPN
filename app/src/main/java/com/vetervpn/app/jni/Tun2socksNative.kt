package com.vetervpn.app.jni

object Tun2socksNative {
    init {
        System.loadLibrary("tun2socks")
    }

    external fun tunCreate(dev: ByteArray): Int
    external fun tunRead(buf: ByteArray, len: Int): Int
    external fun tunWrite(buf: ByteArray, len: Int): Int
    external fun tunClose()
    external fun socksConnect(host: String, port: Int): Int
    external fun socksClose()
}
