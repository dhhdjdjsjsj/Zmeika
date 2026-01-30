package com.example.minigta3d

import android.app.Activity
import android.opengl.GLSurfaceView
import android.os.Bundle
import android.view.MotionEvent
import android.widget.FrameLayout
import com.example.minigta3d.engine.GameRenderer
import com.example.minigta3d.input.InputManager
import com.example.minigta3d.ui.GameHud

class MainActivity : Activity() {
    private lateinit var glView: GLSurfaceView
    private lateinit var renderer: GameRenderer
    private lateinit var inputManager: InputManager
    private lateinit var gameHud: GameHud

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        glView = GLSurfaceView(this)
        glView.setEGLContextClientVersion(3)
        renderer = GameRenderer(this)
        glView.setRenderer(renderer)
        glView.renderMode = GLSurfaceView.RENDERMODE_CONTINUOUSLY

        inputManager = InputManager()
        gameHud = GameHud(this)

        val root = FrameLayout(this)
        root.addView(glView)
        root.addView(gameHud)
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        glView.onResume()
        renderer.onResume()
    }

    override fun onPause() {
        renderer.onPause()
        glView.onPause()
        super.onPause()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        return inputManager.onTouchEvent(event) || super.onTouchEvent(event)
    }
}
