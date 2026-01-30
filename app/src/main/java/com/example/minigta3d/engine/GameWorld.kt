package com.example.minigta3d.engine

import android.content.Context
import com.example.minigta3d.ai.NpcManager
import com.example.minigta3d.combat.DamageSystem
import com.example.minigta3d.math.Vector3
import com.example.minigta3d.network.NetworkManager
import com.example.minigta3d.particles.ParticleSystem
import com.example.minigta3d.player.PlayerController
import com.example.minigta3d.player.PlayerModel
import com.example.minigta3d.settings.SettingsManager
import com.example.minigta3d.vehicle.VehicleManager
import com.example.minigta3d.world.CityGenerator

class GameWorld(private val context: Context) {
    val camera = Camera3D()
    private val settings = SettingsManager(context)
    private val player = PlayerModel(Vector3(0f, 0f, 0f))
    private val playerController = PlayerController(player, camera)
    private val vehicleManager = VehicleManager()
    private val npcManager = NpcManager()
    private val city = CityGenerator().generate()
    private val particleSystem = ParticleSystem()
    private val damageSystem = DamageSystem()
    private val networkManager = NetworkManager()

    fun update(delta: Float) {
        playerController.update(delta)
        vehicleManager.update(delta)
        npcManager.update(delta, player.position)
        particleSystem.update(delta)
        damageSystem.update(delta)
        networkManager.update(delta, player)
        camera.update(delta, player.position)
    }

    fun render() {
        city.render(camera)
        vehicleManager.render(camera)
        npcManager.render(camera)
        player.render(camera)
        particleSystem.render(camera)
    }

    fun onResume() {
        if (settings.isMultiplayerEnabled()) {
            networkManager.startDiscovery(context)
        }
    }

    fun onPause() {
        networkManager.stop()
    }
}
