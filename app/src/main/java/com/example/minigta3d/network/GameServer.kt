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
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.ConcurrentHashMap

class GameServer {
    private val clients = ConcurrentHashMap<String, Socket>()
    private var udpJob: Job? = null
    private var tcpJob: Job? = null
    private var udpSocket: DatagramSocket? = null
    private var serverSocket: ServerSocket? = null

    fun start() {
        udpJob = CoroutineScope(Dispatchers.IO).launch {
            udpSocket = DatagramSocket(8888)
            val buffer = ByteArray(256)
            while (isActive) {
                val packet = DatagramPacket(buffer, buffer.size)
                udpSocket?.receive(packet)
            }
        }
        tcpJob = CoroutineScope(Dispatchers.IO).launch {
            serverSocket = ServerSocket(9999)
            while (isActive) {
                val socket = serverSocket?.accept() ?: continue
                val reader = BufferedReader(InputStreamReader(socket.getInputStream()))
                val id = reader.readLine() ?: "unknown"
                clients[id] = socket
                CoroutineScope(Dispatchers.IO).launch {
                    while (isActive) {
                        reader.readLine() ?: break
                    }
                    clients.remove(id)
                }
            }
        }
    }

    fun broadcastChat(message: String) {
        clients.forEach { (_, socket) ->
            PrintWriter(socket.getOutputStream(), true).println(message)
        }
    }

    fun stop() {
        udpJob?.cancel()
        tcpJob?.cancel()
        udpSocket?.close()
        serverSocket?.close()
        clients.values.forEach { it.close() }
        clients.clear()
    }
}
