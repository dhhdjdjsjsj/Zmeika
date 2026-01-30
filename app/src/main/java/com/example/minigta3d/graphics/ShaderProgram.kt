package com.example.minigta3d.graphics

import android.opengl.GLES30
import com.example.minigta3d.math.Matrix4

class ShaderProgram(vertexSrc: String, fragmentSrc: String) {
    private val programId = GLES30.glCreateProgram()

    init {
        val vertex = Shader(GLES30.GL_VERTEX_SHADER, vertexSrc)
        val fragment = Shader(GLES30.GL_FRAGMENT_SHADER, fragmentSrc)
        GLES30.glAttachShader(programId, vertex.id)
        GLES30.glAttachShader(programId, fragment.id)
        GLES30.glBindAttribLocation(programId, 0, "aPosition")
        GLES30.glLinkProgram(programId)
        GLES30.glDeleteShader(vertex.id)
        GLES30.glDeleteShader(fragment.id)
    }

    fun use() {
        GLES30.glUseProgram(programId)
    }

    fun setMatrix(name: String, matrix: Matrix4) {
        val location = GLES30.glGetUniformLocation(programId, name)
        GLES30.glUniformMatrix4fv(location, 1, false, matrix.toFloatArray(), 0)
    }
}
