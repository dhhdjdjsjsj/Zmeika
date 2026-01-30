package com.example.minigta3d.ui

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

class Minimap {
    private val paint = Paint().apply { color = Color.GREEN }

    fun render(canvas: Canvas, x: Float, y: Float) {
        canvas.drawRect(x, y, x + 120f, y + 120f, paint)
    }
}
