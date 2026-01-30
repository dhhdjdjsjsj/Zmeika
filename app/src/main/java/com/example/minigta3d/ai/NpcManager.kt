package com.example.minigta3d.ai

import com.example.minigta3d.engine.Camera3D
import com.example.minigta3d.graphics.Mesh
import com.example.minigta3d.graphics.ShaderProgram
import com.example.minigta3d.math.Matrix4
import com.example.minigta3d.math.Vector3

class NpcManager {
    private val npcs = mutableListOf<NpcController>()
    private val police = PoliceAI()

    init {
        repeat(6) { index ->
            npcs.add(NpcController(Vector3(index * 2f - 5f, 0f, -3f)))
        }
    }

    fun update(delta: Float, playerPos: Vector3) {
        val fleeing = police.isActive()
        npcs.forEach { it.update(delta, playerPos, fleeing) }
        police.update(delta, playerPos)
    }

    fun render(camera: Camera3D) {
        npcs.forEach { npc ->
            shader.use()
            val model = Matrix4()
            val array = model.toFloatArray()
            array[12] = npc.position.x
            array[13] = npc.position.y
            array[14] = npc.position.z
            shader.setMatrix("uMVP", Matrix4().set(camera.getViewProjection()).multiply(model))
            mesh.draw()
        }
    }

    companion object {
        private val mesh: Mesh by lazy { Mesh.createCube().also { it.upload() } }
        private val shader: ShaderProgram by lazy {
            ShaderProgram(
                """
                #version 300 es
                layout(location = 0) in vec3 aPosition;
                uniform mat4 uMVP;
                void main() { gl_Position = uMVP * vec4(aPosition, 1.0); }
                """.trimIndent(),
                """
                #version 300 es
                precision mediump float;
                out vec4 fragColor;
                void main() { fragColor = vec4(0.2, 0.6, 0.3, 1.0); }
                """.trimIndent()
            )
        }
    }
}
