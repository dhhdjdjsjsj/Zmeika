package com.example.minigta3d.combat

import com.example.minigta3d.math.Vector3

class DamageSystem {
    private val pool = ArrayDeque<Bullet>()
    private val active = mutableListOf<Bullet>()

    init {
        repeat(64) { pool.add(Bullet()) }
    }

    fun spawnBullet(start: Vector3, direction: Vector3) {
        val bullet = if (pool.isNotEmpty()) pool.removeFirst() else Bullet()
        bullet.spawn(start, direction)
        active.add(bullet)
    }

    fun update(delta: Float) {
        val iterator = active.iterator()
        while (iterator.hasNext()) {
            val bullet = iterator.next()
            bullet.update(delta)
            if (!bullet.active) {
                iterator.remove()
                pool.add(bullet)
            }
        }
    }
}
