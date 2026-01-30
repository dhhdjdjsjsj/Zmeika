package com.example.minigta3d.network

import android.content.Context
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress

class NetworkDiscovery {
    private var job: Job? = null
    private var socket: DatagramSocket? = null

    fun startDiscovery(onServerFound: (InetAddress) -> Unit) {
        job = CoroutineScope(Dispatchers.IO).launch {
            socket = DatagramSocket(7777)
            val buffer = ByteArray(256)
            while (isActive) {
                val packet = DatagramPacket(buffer, buffer.size)
                socket?.receive(packet)
                onServerFound(packet.address)
            }
        }
    }

    fun broadcast() {
        CoroutineScope(Dispatchers.IO).launch {
            val data = "MINIGTA3D".toByteArray()
            val socket = DatagramSocket()
            socket.broadcast = true
            val packet = DatagramPacket(data, data.size, InetAddress.getByName("255.255.255.255"), 7777)
            socket.send(packet)
            socket.close()
        }
    }

    fun stop() {
        job?.cancel()
        socket?.close()
    }
}
