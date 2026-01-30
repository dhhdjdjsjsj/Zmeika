package com.example.minigta3d.vehicle

import com.example.minigta3d.engine.Camera3D
import com.example.minigta3d.math.Vector3

class VehicleManager {
    private val vehicles = mutableListOf<VehicleModel>()
    private val controllers = mutableMapOf<VehicleModel, VehicleController>()

    init {
        val sedan = VehicleModel(VehicleType.SEDAN, Vector3(5f, 0f, 5f))
        val sports = VehicleModel(VehicleType.SPORTS, Vector3(-5f, 0f, 8f))
        vehicles.add(sedan)
        vehicles.add(sports)
        vehicles.forEach { controllers[it] = VehicleController(it) }
    }

    fun update(delta: Float) {
        vehicles.forEachIndexed { index, vehicle ->
            val throttle = if (index % 2 == 0) 0.4f else 0.2f
            val steering = if (index % 2 == 0) 0.3f else -0.3f
            controllers[vehicle]?.update(delta, throttle, steering)
        }
    }

    fun render(camera: Camera3D) {
        vehicles.forEach { it.render(camera) }
    }
}
