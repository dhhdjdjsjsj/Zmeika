package com.example.minigta3d.graphics

import android.opengl.GLES30

class Shader(private val type: Int, private val source: String) {
    val id: Int = GLES30.glCreateShader(type)

    init {
        GLES30.glShaderSource(id, source)
        GLES30.glCompileShader(id)
    }
}
