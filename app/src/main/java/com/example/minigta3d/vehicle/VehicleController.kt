package com.example.minigta3d.vehicle

import com.example.minigta3d.math.MathUtils

class VehicleController(private val vehicle: VehicleModel) {
    fun update(delta: Float, throttle: Float, steering: Float) {
        vehicle.speed += throttle * delta * 4f
        vehicle.speed = MathUtils.clamp(vehicle.speed, -vehicle.type.maxSpeed, vehicle.type.maxSpeed)
        val turn = steering * (0.5f + kotlin.math.abs(vehicle.speed) / vehicle.type.maxSpeed)
        vehicle.rotationY += turn * delta
        vehicle.position.x += kotlin.math.sin(vehicle.rotationY) * vehicle.speed * delta
        vehicle.position.z += kotlin.math.cos(vehicle.rotationY) * vehicle.speed * delta
        vehicle.speed *= 0.98f
    }
}
