package com.example.minigta3d.network

import android.content.Context
import com.example.minigta3d.math.Vector3
import com.example.minigta3d.player.PlayerModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.net.InetAddress

class NetworkManager {
    private val discovery = NetworkDiscovery()
    private var server: GameServer? = null
    private var client: GameClient? = null
    private var sendJob: Job? = null
    private val playerId = "player-${System.currentTimeMillis()}"

    fun startHost() {
        server = GameServer().also { it.start() }
    }

    fun startClient(address: InetAddress) {
        client = GameClient(address).also { it.connect(playerId) {} }
    }

    fun startDiscovery(context: Context) {
        discovery.startDiscovery { address ->
            if (client == null) {
                startClient(address)
            }
        }
        discovery.broadcast()
    }

    fun update(delta: Float, player: PlayerModel) {
        sendJob = sendJob ?: CoroutineScope(Dispatchers.IO).launch {
            while (isActive) {
                client?.sendPosition(NetworkSerializer.encodePosition(playerId, player.position))
                kotlinx.coroutines.delay(33)
            }
        }
    }

    fun stop() {
        discovery.stop()
        server?.stop()
        client?.disconnect()
        sendJob?.cancel()
    }
}
