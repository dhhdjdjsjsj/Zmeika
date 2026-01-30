package com.example.minigta3d.network

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.Socket

class GameClient(private val serverAddress: InetAddress) {
    private var udpJob: Job? = null
    private var tcpJob: Job? = null
    private var udpSocket: DatagramSocket? = null
    private var tcpSocket: Socket? = null

    fun connect(playerId: String, onChat: (String) -> Unit) {
        udpJob = CoroutineScope(Dispatchers.IO).launch {
            udpSocket = DatagramSocket()
            val buffer = ByteArray(256)
            while (isActive) {
                val packet = DatagramPacket(buffer, buffer.size)
                udpSocket?.receive(packet)
            }
        }
        tcpJob = CoroutineScope(Dispatchers.IO).launch {
            tcpSocket = Socket(serverAddress, 9999)
            val writer = PrintWriter(tcpSocket!!.getOutputStream(), true)
            writer.println(playerId)
            val reader = BufferedReader(InputStreamReader(tcpSocket!!.getInputStream()))
            while (isActive) {
                val line = reader.readLine() ?: break
                onChat(line)
            }
        }
    }

    fun sendPosition(payload: ByteArray) {
        val packet = DatagramPacket(payload, payload.size, serverAddress, 8888)
        udpSocket?.send(packet)
    }

    fun sendChat(message: String) {
        tcpSocket?.getOutputStream()?.let { stream ->
            PrintWriter(stream, true).println(message)
        }
    }

    fun disconnect() {
        udpJob?.cancel()
        tcpJob?.cancel()
        udpSocket?.close()
        tcpSocket?.close()
    }
}
