package com.example.minigta3d.ai

import com.example.minigta3d.math.MathUtils
import com.example.minigta3d.math.Vector3

class PoliceAI {
    private var wantedLevel = 0
    private var decayTimer = 0f
    private var policePosition = Vector3(10f, 0f, 10f)

    fun update(delta: Float, playerPos: Vector3) {
        if (wantedLevel > 0) {
            decayTimer += delta
            if (decayTimer > 5f) {
                wantedLevel = MathUtils.clamp((wantedLevel - 1).toFloat(), 0f, 5f).toInt()
                decayTimer = 0f
            }
            val direction = Vector3(playerPos.x - policePosition.x, 0f, playerPos.z - policePosition.z).normalize()
            policePosition.add(direction.scale(delta * 3f))
        }
    }

    fun trigger(level: Int) {
        wantedLevel = MathUtils.clamp(level.toFloat(), 0f, 5f).toInt()
    }

    fun isActive(): Boolean = wantedLevel > 0
}
