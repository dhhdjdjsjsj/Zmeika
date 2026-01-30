package com.example.minigta3d.player

import com.example.minigta3d.math.Vector3

class RemotePlayer(val id: String, val model: PlayerModel) {
    var targetPosition = Vector3(0f, 0f, 0f)

    fun interpolate(alpha: Float) {
        model.position.x += (targetPosition.x - model.position.x) * alpha
        model.position.y += (targetPosition.y - model.position.y) * alpha
        model.position.z += (targetPosition.z - model.position.z) * alpha
    }
}
