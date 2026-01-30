package com.example.minigta3d.ui

import java.net.InetAddress

class ServerBrowser {
    private val servers = mutableListOf<InetAddress>()

    fun addServer(address: InetAddress) {
        if (!servers.contains(address)) {
            servers.add(address)
        }
    }

    fun listServers(): List<InetAddress> = servers
}
