package com.example.minigta3d.world

import com.example.minigta3d.engine.Camera3D
import com.example.minigta3d.graphics.Mesh
import com.example.minigta3d.graphics.ShaderProgram
import com.example.minigta3d.math.Matrix4
import com.example.minigta3d.math.Vector3

class Road(private val position: Vector3, private val length: Float) {
    private val modelMatrix = Matrix4()

    fun render(camera: Camera3D) {
        shader.use()
        modelMatrix.setIdentity()
        val matrix = modelMatrix.toFloatArray()
        matrix[0] = length
        matrix[5] = 0.1f
        matrix[10] = 2f
        matrix[12] = position.x
        matrix[13] = position.y
        matrix[14] = position.z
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
                void main() { fragColor = vec4(0.1, 0.1, 0.1, 1.0); }
                """.trimIndent()
            )
        }
    }
}
