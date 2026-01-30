package com.example.minigta3d.particles

import com.example.minigta3d.engine.Camera3D

class ParticleSystem {
    private val emitters = mutableListOf<ParticleEmitter>()

    fun addEmitter(emitter: ParticleEmitter) {
        emitters.add(emitter)
    }

    fun update(delta: Float) {
        emitters.removeAll { !it.active }
    }

    fun render(camera: Camera3D) {
        // Particles would render here
    }
}
