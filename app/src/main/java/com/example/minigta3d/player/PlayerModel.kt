package com.example.minigta3d.player

import android.opengl.GLES30
import com.example.minigta3d.engine.Camera3D
import com.example.minigta3d.graphics.Mesh
import com.example.minigta3d.graphics.ShaderProgram
import com.example.minigta3d.math.Matrix4
import com.example.minigta3d.math.Vector3

class PlayerModel(val position: Vector3) {
    var health = 100
    var armor = 100
    var stamina = 100f
    var state = PlayerState.IDLE
    var rotationY = 0f

    private val modelMatrix = Matrix4()

    fun render(camera: Camera3D) {
        shader.use()
        modelMatrix.setIdentity()
        modelMatrix.toFloatArray()[12] = position.x
        modelMatrix.toFloatArray()[13] = position.y
        modelMatrix.toFloatArray()[14] = position.z
        shader.setMatrix("uMVP", Matrix4().set(camera.getViewProjection()).multiply(modelMatrix))
        mesh.draw()
    }

    companion object {
        private val mesh: Mesh by lazy {
            Mesh.createCube().also { it.upload() }
        }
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
                void main() { fragColor = vec4(1.0, 0.8, 0.6, 1.0); }
                """.trimIndent()
            )
        }
    }
}

enum class PlayerState {
    IDLE, WALK, RUN
}
