package com.example.minigta3d.ai

import com.example.minigta3d.math.Vector3

class NpcController(val position: Vector3) {
    private var direction = Vector3(1f, 0f, 0f)
    private var timer = 0f

    fun update(delta: Float, playerPos: Vector3, fleeing: Boolean) {
        timer -= delta
        if (timer <= 0f) {
            timer = 2f
            direction = if (fleeing) {
                Vector3(position.x - playerPos.x, 0f, position.z - playerPos.z).normalize()
            } else {
                Vector3((Math.random().toFloat() - 0.5f), 0f, (Math.random().toFloat() - 0.5f)).normalize()
            }
        }
        position.add(direction.copy().scale(if (fleeing) 2.5f else 1.2f).scale(delta))
    }
}
