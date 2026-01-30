package com.example.minigta3d.engine

import android.content.Context
import android.opengl.GLES30
import android.opengl.GLSurfaceView
import com.example.minigta3d.math.Matrix4
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class GameRenderer(private val context: Context) : GLSurfaceView.Renderer {
    private lateinit var world: GameWorld
    private lateinit var loop: GameLoop
    private val projection = Matrix4()

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES30.glClearColor(0.5f, 0.7f, 0.9f, 1f)
        GLES30.glEnable(GLES30.GL_DEPTH_TEST)
        world = GameWorld(context)
        loop = GameLoop(world)
        loop.reset()
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES30.glViewport(0, 0, width, height)
        projection.setPerspective(60f, width.toFloat() / height.toFloat(), 0.1f, 200f)
        world.camera.setProjection(projection)
    }

    override fun onDrawFrame(gl: GL10?) {
        loop.tick()
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT or GLES30.GL_DEPTH_BUFFER_BIT)
        world.render()
    }

    fun onResume() {
        world.onResume()
    }

    fun onPause() {
        world.onPause()
    }
}
