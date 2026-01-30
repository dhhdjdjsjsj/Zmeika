package com.example.minigta3d.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import com.example.minigta3d.input.InputManager

class GameHud(context: Context) : View(context) {
    private val paint = Paint().apply {
        color = Color.WHITE
        textSize = 32f
        isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val state = InputManager.state
        canvas.drawText("HP: 100 ARM: 100", 20f, 40f, paint)
        canvas.drawText("Move: %.2f %.2f".format(state.moveX, state.moveY), 20f, 80f, paint)
        invalidate()
    }
}
