package com.example.minigta3d.combat

import com.example.minigta3d.math.Vector3

class Bullet {
    var active = false
    val position = Vector3(0f, 0f, 0f)
    val velocity = Vector3(0f, 0f, 0f)
    var lifetime = 0f

    fun spawn(start: Vector3, dir: Vector3) {
        active = true
        position.set(start)
        velocity.set(dir).normalize().scale(20f)
        lifetime = 2f
    }

    fun update(delta: Float) {
        if (!active) return
        position.add(velocity.copy().scale(delta))
        lifetime -= delta
        if (lifetime <= 0f) {
            active = false
        }
    }
}
